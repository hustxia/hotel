package com.hotel_management.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hotel_management.dto.RestaurantOrderItemPageDTO;
import com.hotel_management.dto.RestaurantOrderItemSaveDTO;
import com.hotel_management.service.RestaurantOrderItemService;
import com.hotel_management.entity.RestaurantOrderItem;
import com.hotel_management.vo.RestaurantOrderItemVO;
import com.hotel_management.common.result.Result;
import com.hotel_management.common.log.Log;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import com.hotel_management.common.exception.BusinessException;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 餐饮消费明细 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "餐饮消费明细管理", description = "餐饮消费明细管理")
@RestController
@RequestMapping("/restaurant_order_item")
public class RestaurantOrderItemController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private RestaurantOrderItemService restaurantOrderItemService;
    // <gen:begin key="controller-body">
    @Autowired
    private JdbcTemplate jdbcTemplate;

@Operation(summary = "分页查询餐饮消费明细")
@PostMapping("/page")
public Result<Page<RestaurantOrderItemVO>> page(@RequestBody RestaurantOrderItemPageDTO dto) {
    Page<RestaurantOrderItem> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<RestaurantOrderItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(RestaurantOrderItem::getId);
    restaurantOrderItemService.page(page, wrapper);
    Page<RestaurantOrderItemVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<RestaurantOrderItemVO> records = page.getRecords().stream()
            .map(e -> {
                RestaurantOrderItemVO vo = new RestaurantOrderItemVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "关联下拉选项（通用，按 ref_table 远程搜索）")
@GetMapping("/options")
public Result<List<Map<String, Object>>> options(@RequestParam("refTable") String refTable,
                                                @RequestParam(value = "label", required = false) String label,
                                                @RequestParam(value = "keyword", required = false) String keyword) {
    if (refTable == null || !refTable.matches("[A-Za-z0-9_]+")) {
        throw new BusinessException(400, "非法关联表名");
    }
    String labelCol = label == null || !label.matches("[A-Za-z0-9_]+") ? "name" : label;
    String base = "SELECT id, " + labelCol + " AS label FROM " + refTable;
    String like = keyword == null || keyword.isBlank() ? null : "%" + keyword.trim() + "%";
    // 无关键字是「列表页翻译 ID 为名称」，要一次拉够；有关键字是下拉搜索，20 条足够
    int limit = like == null ? 500 : 20;
    String sql = base + " WHERE deleted = 0" + (like == null ? "" : " AND " + labelCol + " LIKE ?")
            + " ORDER BY id DESC LIMIT " + limit;
    try {
        return Result.ok(like == null
                ? jdbcTemplate.queryForList(sql)
                : jdbcTemplate.queryForList(sql, like));
    } catch (Exception e) {
        // 关联表没有 deleted 列（如关联表）时降级为不带软删条件
        String fallback = base + (like == null ? "" : " WHERE " + labelCol + " LIKE ?")
                + " ORDER BY id DESC LIMIT " + limit;
        return Result.ok(like == null
                ? jdbcTemplate.queryForList(fallback)
                : jdbcTemplate.queryForList(fallback, like));
    }
}

@Operation(summary = "导出餐饮消费明细 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) RestaurantOrderItemPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<RestaurantOrderItem> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(RestaurantOrderItem::getId);
    List<RestaurantOrderItem> rows = restaurantOrderItemService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("餐饮消费明细");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("餐饮单");
        header.createCell(1).setCellValue("菜品名称");
        header.createCell(2).setCellValue("数量");
        header.createCell(3).setCellValue("单价");
        header.createCell(4).setCellValue("金额");
        header.createCell(5).setCellValue("备注");
        int rowIndex = 1;
        for (RestaurantOrderItem e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getRestaurantOrderId()));
            row.createCell(1).setCellValue(cellText(e.getItemName()));
            row.createCell(2).setCellValue(cellNum(e.getQuantity()));
            row.createCell(3).setCellValue(cellNum(e.getUnitPrice()));
            row.createCell(4).setCellValue(cellNum(e.getAmount()));
            row.createCell(5).setCellValue(cellText(e.getRemark()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("餐饮消费明细.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询餐饮消费明细")
@GetMapping("/{id}")
public Result<RestaurantOrderItemVO> getById(@PathVariable("id") Long id) {
    RestaurantOrderItem entity = restaurantOrderItemService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    RestaurantOrderItemVO vo = new RestaurantOrderItemVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增餐饮消费明细")
@Log(title = "餐饮消费明细", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody RestaurantOrderItemSaveDTO dto) {
    RestaurantOrderItem entity = new RestaurantOrderItem();
    BeanUtils.copyProperties(dto, entity);
    restaurantOrderItemService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改餐饮消费明细")
@Log(title = "餐饮消费明细", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody RestaurantOrderItemSaveDTO dto) {
    RestaurantOrderItem entity = new RestaurantOrderItem();
    BeanUtils.copyProperties(dto, entity);
    restaurantOrderItemService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除餐饮消费明细")
@Log(title = "餐饮消费明细", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    restaurantOrderItemService.removeById(id);
    return Result.ok();
}
    // <gen:end key="controller-body">

    private static String cellText(Object value) {
        return value == null ? "" : String.valueOf(value);
    }

    private static double cellNum(Object value) {
        return value instanceof Number number ? number.doubleValue() : 0D;
    }

    private static String text(Row row, Integer col) {
        if (col == null || row == null) {
            return null;
        }
        String value = cellText(row.getCell(col)).trim();
        return value.isEmpty() ? null : value;
    }
    // ===== 以下为手写区：自定义接口写在这里，重新生成不会被覆盖 =====
}