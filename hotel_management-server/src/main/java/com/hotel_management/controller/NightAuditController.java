package com.hotel_management.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hotel_management.dto.NightAuditPageDTO;
import com.hotel_management.dto.NightAuditSaveDTO;
import com.hotel_management.service.NightAuditService;
import com.hotel_management.entity.NightAudit;
import com.hotel_management.vo.NightAuditVO;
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

/**
 * 夜审记录 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "夜审记录管理", description = "夜审记录管理")
@RestController
@RequestMapping("/night_audit")
public class NightAuditController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private NightAuditService nightAuditService;
    // 导出列中文翻译（字典在表配置后补挂，生成器未注入时在此补齐）
    @Autowired
    private com.hotel_management.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询夜审记录")
@PostMapping("/page")
public Result<Page<NightAuditVO>> page(@RequestBody NightAuditPageDTO dto) {
    Page<NightAudit> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<NightAudit> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(NightAudit::getId);
    nightAuditService.page(page, wrapper);
    Page<NightAuditVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<NightAuditVO> records = page.getRecords().stream()
            .map(e -> {
                NightAuditVO vo = new NightAuditVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出夜审记录 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) NightAuditPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<NightAudit> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(NightAudit::getId);
    List<NightAudit> rows = nightAuditService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("夜审记录");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("营业日期");
        header.createCell(1).setCellValue("夜审开始时间");
        header.createCell(2).setCellValue("夜审结束时间");
        header.createCell(3).setCellValue("夜审状态");
        header.createCell(4).setCellValue("异常数量");
        header.createCell(5).setCellValue("夜审结果");
        header.createCell(6).setCellValue("审核员工");
        header.createCell(7).setCellValue("备注");
        int rowIndex = 1;
        for (NightAudit e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getBusinessDate()));
            row.createCell(1).setCellValue(cellText(e.getStartTime()));
            row.createCell(2).setCellValue(cellText(e.getEndTime()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(3).setCellValue(e.getAuditStatus() == null ? "" : dictTexts.label("hotel_management_night_audit_audit_status", String.valueOf(e.getAuditStatus())));
            row.createCell(4).setCellValue(cellNum(e.getAbnormalCount()));
            row.createCell(5).setCellValue(cellText(e.getAuditResult()));
            row.createCell(6).setCellValue(cellNum(e.getAuditEmployeeId()));
            row.createCell(7).setCellValue(cellText(e.getRemark()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("夜审记录.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询夜审记录")
@GetMapping("/{id}")
public Result<NightAuditVO> getById(@PathVariable("id") Long id) {
    NightAudit entity = nightAuditService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    NightAuditVO vo = new NightAuditVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增夜审记录")
@Log(title = "夜审记录", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody NightAuditSaveDTO dto) {
    NightAudit entity = new NightAudit();
    BeanUtils.copyProperties(dto, entity);
    nightAuditService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改夜审记录")
@Log(title = "夜审记录", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody NightAuditSaveDTO dto) {
    NightAudit entity = new NightAudit();
    BeanUtils.copyProperties(dto, entity);
    nightAuditService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除夜审记录")
@Log(title = "夜审记录", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    nightAuditService.removeById(id);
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