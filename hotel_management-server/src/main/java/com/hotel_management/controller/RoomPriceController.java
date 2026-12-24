package com.hotel_management.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hotel_management.dto.RoomPricePageDTO;
import com.hotel_management.dto.RoomPriceSaveDTO;
import com.hotel_management.service.RoomPriceService;
import com.hotel_management.entity.RoomPrice;
import com.hotel_management.vo.RoomPriceVO;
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
 * 房价日历 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "房价日历管理", description = "房价日历管理")
@RestController
@RequestMapping("/room_price")
public class RoomPriceController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private RoomPriceService roomPriceService;
    // 导出列中文翻译（字典在表配置后补挂，生成器未注入时在此补齐）
    @Autowired
    private com.hotel_management.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">
    @Autowired
    private JdbcTemplate jdbcTemplate;

@Operation(summary = "分页查询房价日历")
@PostMapping("/page")
public Result<Page<RoomPriceVO>> page(@RequestBody RoomPricePageDTO dto) {
    Page<RoomPrice> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<RoomPrice> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(RoomPrice::getId);
    roomPriceService.page(page, wrapper);
    Page<RoomPriceVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<RoomPriceVO> records = page.getRecords().stream()
            .map(e -> {
                RoomPriceVO vo = new RoomPriceVO();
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

@Operation(summary = "导出房价日历 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) RoomPricePageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<RoomPrice> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(RoomPrice::getId);
    List<RoomPrice> rows = roomPriceService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("房价日历");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("房型");
        header.createCell(1).setCellValue("价格日期");
        header.createCell(2).setCellValue("售价");
        header.createCell(3).setCellValue("可售房量");
        header.createCell(4).setCellValue("价格类型");
        header.createCell(5).setCellValue("状态");
        header.createCell(6).setCellValue("备注");
        int rowIndex = 1;
        for (RoomPrice e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getRoomTypeId()));
            row.createCell(1).setCellValue(cellText(e.getPriceDate()));
            row.createCell(2).setCellValue(cellNum(e.getSalePrice()));
            row.createCell(3).setCellValue(cellNum(e.getRoomCount()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(4).setCellValue(e.getPriceType() == null ? "" : dictTexts.label("hotel_management_room_price_price_type", String.valueOf(e.getPriceType())));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(5).setCellValue(e.getStatus() == null ? "" : dictTexts.label("hotel_management_room_price_status", String.valueOf(e.getStatus())));
            row.createCell(6).setCellValue(cellText(e.getRemark()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("房价日历.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询房价日历")
@GetMapping("/{id}")
public Result<RoomPriceVO> getById(@PathVariable("id") Long id) {
    RoomPrice entity = roomPriceService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    RoomPriceVO vo = new RoomPriceVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增房价日历")
@Log(title = "房价日历", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody RoomPriceSaveDTO dto) {
    RoomPrice entity = new RoomPrice();
    BeanUtils.copyProperties(dto, entity);
    roomPriceService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改房价日历")
@Log(title = "房价日历", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody RoomPriceSaveDTO dto) {
    RoomPrice entity = new RoomPrice();
    BeanUtils.copyProperties(dto, entity);
    roomPriceService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除房价日历")
@Log(title = "房价日历", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    roomPriceService.removeById(id);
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