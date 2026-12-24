package com.hotel_management.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hotel_management.dto.HotelInfoPageDTO;
import com.hotel_management.dto.HotelInfoSaveDTO;
import com.hotel_management.service.HotelInfoService;
import com.hotel_management.entity.HotelInfo;
import com.hotel_management.vo.HotelInfoVO;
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
 * 酒店信息 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "酒店信息管理", description = "酒店信息管理")
@RestController
@RequestMapping("/hotel_info")
public class HotelInfoController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private HotelInfoService hotelInfoService;
    // 导出列中文翻译（字典在表配置后补挂，生成器未注入时在此补齐）
    @Autowired
    private com.hotel_management.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询酒店信息")
@PostMapping("/page")
public Result<Page<HotelInfoVO>> page(@RequestBody HotelInfoPageDTO dto) {
    Page<HotelInfo> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<HotelInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(HotelInfo::getId);
    hotelInfoService.page(page, wrapper);
    Page<HotelInfoVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<HotelInfoVO> records = page.getRecords().stream()
            .map(e -> {
                HotelInfoVO vo = new HotelInfoVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出酒店信息 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) HotelInfoPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<HotelInfo> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(HotelInfo::getId);
    List<HotelInfo> rows = hotelInfoService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("酒店信息");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("酒店名称");
        header.createCell(1).setCellValue("酒店编码");
        header.createCell(2).setCellValue("星级");
        header.createCell(3).setCellValue("酒店地址");
        header.createCell(4).setCellValue("联系电话");
        header.createCell(5).setCellValue("开业日期");
        header.createCell(6).setCellValue("客房总数");
        header.createCell(7).setCellValue("酒店简介");
        header.createCell(8).setCellValue("状态");
        int rowIndex = 1;
        for (HotelInfo e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getHotelName()));
            row.createCell(1).setCellValue(cellText(e.getHotelCode()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(2).setCellValue(e.getStarLevel() == null ? "" : dictTexts.label("hotel_management_hotel_info_star_level", String.valueOf(e.getStarLevel())));
            row.createCell(3).setCellValue(cellText(e.getAddress()));
            row.createCell(4).setCellValue(cellText(e.getContactPhone()));
            row.createCell(5).setCellValue(cellText(e.getOpenDate()));
            row.createCell(6).setCellValue(cellNum(e.getRoomTotal()));
            row.createCell(7).setCellValue(cellText(e.getIntro()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(8).setCellValue(e.getStatus() == null ? "" : dictTexts.label("hotel_management_hotel_info_status", String.valueOf(e.getStatus())));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("酒店信息.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询酒店信息")
@GetMapping("/{id}")
public Result<HotelInfoVO> getById(@PathVariable("id") Long id) {
    HotelInfo entity = hotelInfoService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    HotelInfoVO vo = new HotelInfoVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增酒店信息")
@Log(title = "酒店信息", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody HotelInfoSaveDTO dto) {
    HotelInfo entity = new HotelInfo();
    BeanUtils.copyProperties(dto, entity);
    hotelInfoService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改酒店信息")
@Log(title = "酒店信息", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody HotelInfoSaveDTO dto) {
    HotelInfo entity = new HotelInfo();
    BeanUtils.copyProperties(dto, entity);
    hotelInfoService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除酒店信息")
@Log(title = "酒店信息", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    hotelInfoService.removeById(id);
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