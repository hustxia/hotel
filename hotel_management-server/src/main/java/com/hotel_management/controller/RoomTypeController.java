package com.hotel_management.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hotel_management.dto.RoomTypePageDTO;
import com.hotel_management.dto.RoomTypeSaveDTO;
import com.hotel_management.service.RoomTypeService;
import com.hotel_management.entity.RoomType;
import com.hotel_management.vo.RoomTypeVO;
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
 * 房型 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "房型管理", description = "房型管理")
@RestController
@RequestMapping("/room_type")
public class RoomTypeController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private RoomTypeService roomTypeService;
    // 导出列中文翻译（字典在表配置后补挂，生成器未注入时在此补齐）
    @Autowired
    private com.hotel_management.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询房型")
@PostMapping("/page")
public Result<Page<RoomTypeVO>> page(@RequestBody RoomTypePageDTO dto) {
    Page<RoomType> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<RoomType> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(RoomType::getId);
    roomTypeService.page(page, wrapper);
    Page<RoomTypeVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<RoomTypeVO> records = page.getRecords().stream()
            .map(e -> {
                RoomTypeVO vo = new RoomTypeVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出房型 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) RoomTypePageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<RoomType> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(RoomType::getId);
    List<RoomType> rows = roomTypeService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("房型");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("所属酒店");
        header.createCell(1).setCellValue("房型编码");
        header.createCell(2).setCellValue("房型名称");
        header.createCell(3).setCellValue("床型");
        header.createCell(4).setCellValue("面积");
        header.createCell(5).setCellValue("可住人数");
        header.createCell(6).setCellValue("有无窗");
        header.createCell(7).setCellValue("挂牌价");
        header.createCell(8).setCellValue("房型说明");
        header.createCell(9).setCellValue("状态");
        int rowIndex = 1;
        for (RoomType e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getHotelId()));
            row.createCell(1).setCellValue(cellText(e.getTypeCode()));
            row.createCell(2).setCellValue(cellText(e.getTypeName()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(3).setCellValue(e.getBedType() == null ? "" : dictTexts.label("hotel_management_room_type_bed_type", String.valueOf(e.getBedType())));
            row.createCell(4).setCellValue(cellNum(e.getArea()));
            row.createCell(5).setCellValue(cellNum(e.getMaxGuest()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(6).setCellValue(e.getWindowFlag() == null ? "" : dictTexts.label("hotel_management_room_type_window_flag", String.valueOf(e.getWindowFlag())));
            row.createCell(7).setCellValue(cellNum(e.getListPrice()));
            row.createCell(8).setCellValue(cellText(e.getDescription()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(9).setCellValue(e.getStatus() == null ? "" : dictTexts.label("hotel_management_room_type_status", String.valueOf(e.getStatus())));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("房型.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询房型")
@GetMapping("/{id}")
public Result<RoomTypeVO> getById(@PathVariable("id") Long id) {
    RoomType entity = roomTypeService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    RoomTypeVO vo = new RoomTypeVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增房型")
@Log(title = "房型", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody RoomTypeSaveDTO dto) {
    RoomType entity = new RoomType();
    BeanUtils.copyProperties(dto, entity);
    roomTypeService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改房型")
@Log(title = "房型", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody RoomTypeSaveDTO dto) {
    RoomType entity = new RoomType();
    BeanUtils.copyProperties(dto, entity);
    roomTypeService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除房型")
@Log(title = "房型", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    roomTypeService.removeById(id);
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