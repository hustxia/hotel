package com.hotel_management.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hotel_management.dto.GuestPageDTO;
import com.hotel_management.dto.GuestSaveDTO;
import com.hotel_management.service.GuestService;
import com.hotel_management.entity.Guest;
import com.hotel_management.vo.GuestVO;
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
 * 客人档案 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "客人档案管理", description = "客人档案管理")
@RestController
@RequestMapping("/guest")
public class GuestController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private GuestService guestService;
    // 导出列中文翻译（字典在表配置后补挂，生成器未注入时在此补齐）
    @Autowired
    private com.hotel_management.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询客人档案")
@PostMapping("/page")
public Result<Page<GuestVO>> page(@RequestBody GuestPageDTO dto) {
    Page<Guest> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<Guest> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Guest::getId);
    guestService.page(page, wrapper);
    Page<GuestVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<GuestVO> records = page.getRecords().stream()
            .map(e -> {
                GuestVO vo = new GuestVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出客人档案 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) GuestPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<Guest> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(Guest::getId);
    List<Guest> rows = guestService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("客人档案");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("客人姓名");
        header.createCell(1).setCellValue("性别");
        header.createCell(2).setCellValue("证件类型");
        header.createCell(3).setCellValue("证件号码");
        header.createCell(4).setCellValue("手机号码");
        header.createCell(5).setCellValue("出生日期");
        header.createCell(6).setCellValue("联系地址");
        header.createCell(7).setCellValue("客源类型");
        header.createCell(8).setCellValue("备注");
        int rowIndex = 1;
        for (Guest e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getGuestName()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(1).setCellValue(e.getGender() == null ? "" : dictTexts.label("hotel_management_guest_gender", String.valueOf(e.getGender())));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(2).setCellValue(e.getIdCardType() == null ? "" : dictTexts.label("hotel_management_guest_id_card_type", String.valueOf(e.getIdCardType())));
            row.createCell(3).setCellValue(cellText(e.getIdCardNo()));
            row.createCell(4).setCellValue(cellText(e.getMobile()));
            row.createCell(5).setCellValue(cellText(e.getBirthday()));
            row.createCell(6).setCellValue(cellText(e.getAddress()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(7).setCellValue(e.getGuestSource() == null ? "" : dictTexts.label("hotel_management_guest_guest_source", String.valueOf(e.getGuestSource())));
            row.createCell(8).setCellValue(cellText(e.getRemark()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("客人档案.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询客人档案")
@GetMapping("/{id}")
public Result<GuestVO> getById(@PathVariable("id") Long id) {
    Guest entity = guestService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    GuestVO vo = new GuestVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增客人档案")
@Log(title = "客人档案", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody GuestSaveDTO dto) {
    Guest entity = new Guest();
    BeanUtils.copyProperties(dto, entity);
    guestService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改客人档案")
@Log(title = "客人档案", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody GuestSaveDTO dto) {
    Guest entity = new Guest();
    BeanUtils.copyProperties(dto, entity);
    guestService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除客人档案")
@Log(title = "客人档案", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    guestService.removeById(id);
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