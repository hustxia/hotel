package com.hotel_management.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hotel_management.dto.ShiftSchedulePageDTO;
import com.hotel_management.dto.ShiftScheduleSaveDTO;
import com.hotel_management.service.ShiftScheduleService;
import com.hotel_management.entity.ShiftSchedule;
import com.hotel_management.vo.ShiftScheduleVO;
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
 * 员工排班 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "员工排班管理", description = "员工排班管理")
@RestController
@RequestMapping("/shift_schedule")
public class ShiftScheduleController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private ShiftScheduleService shiftScheduleService;
    // 导出列中文翻译（字典在表配置后补挂，生成器未注入时在此补齐）
    @Autowired
    private com.hotel_management.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">
    @Autowired
    private JdbcTemplate jdbcTemplate;

@Operation(summary = "分页查询员工排班")
@PostMapping("/page")
public Result<Page<ShiftScheduleVO>> page(@RequestBody ShiftSchedulePageDTO dto) {
    Page<ShiftSchedule> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<ShiftSchedule> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(ShiftSchedule::getId);
    shiftScheduleService.page(page, wrapper);
    Page<ShiftScheduleVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<ShiftScheduleVO> records = page.getRecords().stream()
            .map(e -> {
                ShiftScheduleVO vo = new ShiftScheduleVO();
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

@Operation(summary = "导出员工排班 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) ShiftSchedulePageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<ShiftSchedule> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(ShiftSchedule::getId);
    List<ShiftSchedule> rows = shiftScheduleService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("员工排班");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("员工");
        header.createCell(1).setCellValue("排班日期");
        header.createCell(2).setCellValue("班次");
        header.createCell(3).setCellValue("开始时间");
        header.createCell(4).setCellValue("结束时间");
        header.createCell(5).setCellValue("状态");
        header.createCell(6).setCellValue("备注");
        int rowIndex = 1;
        for (ShiftSchedule e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getEmployeeId()));
            row.createCell(1).setCellValue(cellText(e.getShiftDate()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(2).setCellValue(e.getShiftType() == null ? "" : dictTexts.label("hotel_management_shift_schedule_shift_type", String.valueOf(e.getShiftType())));
            row.createCell(3).setCellValue(cellText(e.getStartTime()));
            row.createCell(4).setCellValue(cellText(e.getEndTime()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(5).setCellValue(e.getScheduleStatus() == null ? "" : dictTexts.label("hotel_management_shift_schedule_schedule_status", String.valueOf(e.getScheduleStatus())));
            row.createCell(6).setCellValue(cellText(e.getRemark()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("员工排班.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询员工排班")
@GetMapping("/{id}")
public Result<ShiftScheduleVO> getById(@PathVariable("id") Long id) {
    ShiftSchedule entity = shiftScheduleService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    ShiftScheduleVO vo = new ShiftScheduleVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增员工排班")
@Log(title = "员工排班", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody ShiftScheduleSaveDTO dto) {
    ShiftSchedule entity = new ShiftSchedule();
    BeanUtils.copyProperties(dto, entity);
    shiftScheduleService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改员工排班")
@Log(title = "员工排班", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody ShiftScheduleSaveDTO dto) {
    ShiftSchedule entity = new ShiftSchedule();
    BeanUtils.copyProperties(dto, entity);
    shiftScheduleService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除员工排班")
@Log(title = "员工排班", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    shiftScheduleService.removeById(id);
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