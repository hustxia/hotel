package com.hotel_management.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hotel_management.dto.CheckInPageDTO;
import com.hotel_management.dto.CheckInSaveDTO;
import com.hotel_management.service.CheckInService;
import com.hotel_management.entity.CheckIn;
import com.hotel_management.vo.CheckInVO;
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
 * 入住登记单 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "入住登记单管理", description = "入住登记单管理")
@RestController
@RequestMapping("/check_in")
public class CheckInController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private CheckInService checkInService;
    // 导出列中文翻译（字典在表配置后补挂，生成器未注入时在此补齐）
    @Autowired
    private com.hotel_management.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">
    @Autowired
    private JdbcTemplate jdbcTemplate;

@Operation(summary = "分页查询入住登记单")
@PostMapping("/page")
public Result<Page<CheckInVO>> page(@RequestBody CheckInPageDTO dto) {
    Page<CheckIn> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<CheckIn> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(CheckIn::getId);
    checkInService.page(page, wrapper);
    Page<CheckInVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<CheckInVO> records = page.getRecords().stream()
            .map(e -> {
                CheckInVO vo = new CheckInVO();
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

@Operation(summary = "导出入住登记单 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) CheckInPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<CheckIn> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(CheckIn::getId);
    List<CheckIn> rows = checkInService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("入住登记单");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("入住单号");
        header.createCell(1).setCellValue("关联预订");
        header.createCell(2).setCellValue("主客人");
        header.createCell(3).setCellValue("房间");
        header.createCell(4).setCellValue("房型");
        header.createCell(5).setCellValue("入住时间");
        header.createCell(6).setCellValue("实际离店时间");
        header.createCell(7).setCellValue("预计离店时间");
        header.createCell(8).setCellValue("入住人数");
        header.createCell(9).setCellValue("房价");
        header.createCell(10).setCellValue("押金");
        header.createCell(11).setCellValue("入住状态");
        header.createCell(12).setCellValue("办理人");
        header.createCell(13).setCellValue("备注");
        int rowIndex = 1;
        for (CheckIn e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getCheckinNo()));
            row.createCell(1).setCellValue(cellNum(e.getReservationId()));
            row.createCell(2).setCellValue(cellNum(e.getGuestId()));
            row.createCell(3).setCellValue(cellNum(e.getRoomId()));
            row.createCell(4).setCellValue(cellNum(e.getRoomTypeId()));
            row.createCell(5).setCellValue(cellText(e.getArriveTime()));
            row.createCell(6).setCellValue(cellText(e.getLeaveTime()));
            row.createCell(7).setCellValue(cellText(e.getPlanLeaveTime()));
            row.createCell(8).setCellValue(cellNum(e.getGuestCount()));
            row.createCell(9).setCellValue(cellNum(e.getDailyPrice()));
            row.createCell(10).setCellValue(cellNum(e.getDeposit()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(11).setCellValue(e.getCheckinStatus() == null ? "" : dictTexts.label("hotel_management_check_in_checkin_status", String.valueOf(e.getCheckinStatus())));
            row.createCell(12).setCellValue(cellText(e.getOperatorName()));
            row.createCell(13).setCellValue(cellText(e.getRemark()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("入住登记单.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询入住登记单")
@GetMapping("/{id}")
public Result<CheckInVO> getById(@PathVariable("id") Long id) {
    CheckIn entity = checkInService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    CheckInVO vo = new CheckInVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增入住登记单")
@Log(title = "入住登记单", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody CheckInSaveDTO dto) {
    CheckIn entity = new CheckIn();
    BeanUtils.copyProperties(dto, entity);
    checkInService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改入住登记单")
@Log(title = "入住登记单", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody CheckInSaveDTO dto) {
    CheckIn entity = new CheckIn();
    BeanUtils.copyProperties(dto, entity);
    checkInService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除入住登记单")
@Log(title = "入住登记单", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    checkInService.removeById(id);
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