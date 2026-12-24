package com.hotel_management.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hotel_management.dto.DailyReportPageDTO;
import com.hotel_management.dto.DailyReportSaveDTO;
import com.hotel_management.service.DailyReportService;
import com.hotel_management.entity.DailyReport;
import com.hotel_management.vo.DailyReportVO;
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
 * 营业日报 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "营业日报管理", description = "营业日报管理")
@RestController
@RequestMapping("/daily_report")
public class DailyReportController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private DailyReportService dailyReportService;
    // 导出列中文翻译（字典在表配置后补挂，生成器未注入时在此补齐）
    @Autowired
    private com.hotel_management.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询营业日报")
@PostMapping("/page")
public Result<Page<DailyReportVO>> page(@RequestBody DailyReportPageDTO dto) {
    Page<DailyReport> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<DailyReport> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(DailyReport::getId);
    dailyReportService.page(page, wrapper);
    Page<DailyReportVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<DailyReportVO> records = page.getRecords().stream()
            .map(e -> {
                DailyReportVO vo = new DailyReportVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出营业日报 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) DailyReportPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<DailyReport> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(DailyReport::getId);
    List<DailyReport> rows = dailyReportService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("营业日报");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("营业日期");
        header.createCell(1).setCellValue("客房总数");
        header.createCell(2).setCellValue("已售房数");
        header.createCell(3).setCellValue("可售房数");
        header.createCell(4).setCellValue("出租率");
        header.createCell(5).setCellValue("房费收入");
        header.createCell(6).setCellValue("其他收入");
        header.createCell(7).setCellValue("营业总收入");
        header.createCell(8).setCellValue("平均房价");
        header.createCell(9).setCellValue("每间可售房收入");
        header.createCell(10).setCellValue("到店人数");
        header.createCell(11).setCellValue("离店人数");
        header.createCell(12).setCellValue("状态");
        header.createCell(13).setCellValue("备注");
        int rowIndex = 1;
        for (DailyReport e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getReportDate()));
            row.createCell(1).setCellValue(cellNum(e.getRoomTotal()));
            row.createCell(2).setCellValue(cellNum(e.getRoomSold()));
            row.createCell(3).setCellValue(cellNum(e.getRoomAvailable()));
            row.createCell(4).setCellValue(cellNum(e.getOccupancyRate()));
            row.createCell(5).setCellValue(cellNum(e.getRoomRevenue()));
            row.createCell(6).setCellValue(cellNum(e.getOtherRevenue()));
            row.createCell(7).setCellValue(cellNum(e.getTotalRevenue()));
            row.createCell(8).setCellValue(cellNum(e.getAdr()));
            row.createCell(9).setCellValue(cellNum(e.getRevpar()));
            row.createCell(10).setCellValue(cellNum(e.getGuestArrivals()));
            row.createCell(11).setCellValue(cellNum(e.getGuestDepartures()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(12).setCellValue(e.getReportStatus() == null ? "" : dictTexts.label("hotel_management_daily_report_report_status", String.valueOf(e.getReportStatus())));
            row.createCell(13).setCellValue(cellText(e.getRemark()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("营业日报.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询营业日报")
@GetMapping("/{id}")
public Result<DailyReportVO> getById(@PathVariable("id") Long id) {
    DailyReport entity = dailyReportService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    DailyReportVO vo = new DailyReportVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增营业日报")
@Log(title = "营业日报", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody DailyReportSaveDTO dto) {
    DailyReport entity = new DailyReport();
    BeanUtils.copyProperties(dto, entity);
    dailyReportService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改营业日报")
@Log(title = "营业日报", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody DailyReportSaveDTO dto) {
    DailyReport entity = new DailyReport();
    BeanUtils.copyProperties(dto, entity);
    dailyReportService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除营业日报")
@Log(title = "营业日报", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    dailyReportService.removeById(id);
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