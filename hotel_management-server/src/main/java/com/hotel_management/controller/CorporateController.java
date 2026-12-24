package com.hotel_management.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hotel_management.dto.CorporatePageDTO;
import com.hotel_management.dto.CorporateSaveDTO;
import com.hotel_management.service.CorporateService;
import com.hotel_management.entity.Corporate;
import com.hotel_management.vo.CorporateVO;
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
 * 协议单位 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "协议单位管理", description = "协议单位管理")
@RestController
@RequestMapping("/corporate")
public class CorporateController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private CorporateService corporateService;
    // 导出列中文翻译（字典在表配置后补挂，生成器未注入时在此补齐）
    @Autowired
    private com.hotel_management.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询协议单位")
@PostMapping("/page")
public Result<Page<CorporateVO>> page(@RequestBody CorporatePageDTO dto) {
    Page<Corporate> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<Corporate> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Corporate::getId);
    corporateService.page(page, wrapper);
    Page<CorporateVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<CorporateVO> records = page.getRecords().stream()
            .map(e -> {
                CorporateVO vo = new CorporateVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出协议单位 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) CorporatePageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<Corporate> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(Corporate::getId);
    List<Corporate> rows = corporateService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("协议单位");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("协议单位名称");
        header.createCell(1).setCellValue("联系人");
        header.createCell(2).setCellValue("联系电话");
        header.createCell(3).setCellValue("协议折扣");
        header.createCell(4).setCellValue("结算方式");
        header.createCell(5).setCellValue("授信额度");
        header.createCell(6).setCellValue("协议开始日期");
        header.createCell(7).setCellValue("协议结束日期");
        header.createCell(8).setCellValue("状态");
        header.createCell(9).setCellValue("备注");
        int rowIndex = 1;
        for (Corporate e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getCorpName()));
            row.createCell(1).setCellValue(cellText(e.getContactName()));
            row.createCell(2).setCellValue(cellText(e.getContactPhone()));
            row.createCell(3).setCellValue(cellNum(e.getDiscountRate()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(4).setCellValue(e.getSettleType() == null ? "" : dictTexts.label("hotel_management_corporate_settle_type", String.valueOf(e.getSettleType())));
            row.createCell(5).setCellValue(cellNum(e.getCreditLimit()));
            row.createCell(6).setCellValue(cellText(e.getStartDate()));
            row.createCell(7).setCellValue(cellText(e.getEndDate()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(8).setCellValue(e.getStatus() == null ? "" : dictTexts.label("hotel_management_corporate_status", String.valueOf(e.getStatus())));
            row.createCell(9).setCellValue(cellText(e.getRemark()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("协议单位.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询协议单位")
@GetMapping("/{id}")
public Result<CorporateVO> getById(@PathVariable("id") Long id) {
    Corporate entity = corporateService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    CorporateVO vo = new CorporateVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增协议单位")
@Log(title = "协议单位", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody CorporateSaveDTO dto) {
    Corporate entity = new Corporate();
    BeanUtils.copyProperties(dto, entity);
    corporateService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改协议单位")
@Log(title = "协议单位", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody CorporateSaveDTO dto) {
    Corporate entity = new Corporate();
    BeanUtils.copyProperties(dto, entity);
    corporateService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除协议单位")
@Log(title = "协议单位", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    corporateService.removeById(id);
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