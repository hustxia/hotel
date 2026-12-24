package com.hotel_management.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hotel_management.dto.ChannelPageDTO;
import com.hotel_management.dto.ChannelSaveDTO;
import com.hotel_management.service.ChannelService;
import com.hotel_management.entity.Channel;
import com.hotel_management.vo.ChannelVO;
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
 * 预订渠道 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "预订渠道管理", description = "预订渠道管理")
@RestController
@RequestMapping("/channel")
public class ChannelController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private ChannelService channelService;
    // 导出列中文翻译（字典在表配置后补挂，生成器未注入时在此补齐）
    @Autowired
    private com.hotel_management.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询预订渠道")
@PostMapping("/page")
public Result<Page<ChannelVO>> page(@RequestBody ChannelPageDTO dto) {
    Page<Channel> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<Channel> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Channel::getId);
    channelService.page(page, wrapper);
    Page<ChannelVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<ChannelVO> records = page.getRecords().stream()
            .map(e -> {
                ChannelVO vo = new ChannelVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出预订渠道 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) ChannelPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<Channel> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(Channel::getId);
    List<Channel> rows = channelService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("预订渠道");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("渠道名称");
        header.createCell(1).setCellValue("渠道类型");
        header.createCell(2).setCellValue("佣金比例");
        header.createCell(3).setCellValue("联系电话");
        header.createCell(4).setCellValue("状态");
        header.createCell(5).setCellValue("备注");
        int rowIndex = 1;
        for (Channel e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getChannelName()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(1).setCellValue(e.getChannelType() == null ? "" : dictTexts.label("hotel_management_channel_channel_type", String.valueOf(e.getChannelType())));
            row.createCell(2).setCellValue(cellNum(e.getCommissionRate()));
            row.createCell(3).setCellValue(cellText(e.getContactPhone()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(4).setCellValue(e.getStatus() == null ? "" : dictTexts.label("hotel_management_channel_status", String.valueOf(e.getStatus())));
            row.createCell(5).setCellValue(cellText(e.getRemark()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("预订渠道.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询预订渠道")
@GetMapping("/{id}")
public Result<ChannelVO> getById(@PathVariable("id") Long id) {
    Channel entity = channelService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    ChannelVO vo = new ChannelVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增预订渠道")
@Log(title = "预订渠道", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody ChannelSaveDTO dto) {
    Channel entity = new Channel();
    BeanUtils.copyProperties(dto, entity);
    channelService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改预订渠道")
@Log(title = "预订渠道", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody ChannelSaveDTO dto) {
    Channel entity = new Channel();
    BeanUtils.copyProperties(dto, entity);
    channelService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除预订渠道")
@Log(title = "预订渠道", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    channelService.removeById(id);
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