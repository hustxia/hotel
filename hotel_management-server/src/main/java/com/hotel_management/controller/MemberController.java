package com.hotel_management.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hotel_management.dto.MemberPageDTO;
import com.hotel_management.dto.MemberSaveDTO;
import com.hotel_management.service.MemberService;
import com.hotel_management.entity.Member;
import com.hotel_management.vo.MemberVO;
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
 * 会员信息 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "会员信息管理", description = "会员信息管理")
@RestController
@RequestMapping("/member")
public class MemberController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private MemberService memberService;
    // 导出列中文翻译（字典在表配置后补挂，生成器未注入时在此补齐）
    @Autowired
    private com.hotel_management.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">
    @Autowired
    private JdbcTemplate jdbcTemplate;

@Operation(summary = "分页查询会员信息")
@PostMapping("/page")
public Result<Page<MemberVO>> page(@RequestBody MemberPageDTO dto) {
    Page<Member> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<Member> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Member::getId);
    memberService.page(page, wrapper);
    Page<MemberVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<MemberVO> records = page.getRecords().stream()
            .map(e -> {
                MemberVO vo = new MemberVO();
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

@Operation(summary = "导出会员信息 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) MemberPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<Member> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(Member::getId);
    List<Member> rows = memberService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("会员信息");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("客人档案");
        header.createCell(1).setCellValue("会员等级");
        header.createCell(2).setCellValue("会员卡号");
        header.createCell(3).setCellValue("积分余额");
        header.createCell(4).setCellValue("储值余额");
        header.createCell(5).setCellValue("入会日期");
        header.createCell(6).setCellValue("有效期至");
        header.createCell(7).setCellValue("状态");
        header.createCell(8).setCellValue("备注");
        int rowIndex = 1;
        for (Member e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getGuestId()));
            row.createCell(1).setCellValue(cellNum(e.getLevelId()));
            row.createCell(2).setCellValue(cellText(e.getCardNo()));
            row.createCell(3).setCellValue(cellNum(e.getPoints()));
            row.createCell(4).setCellValue(cellNum(e.getBalance()));
            row.createCell(5).setCellValue(cellText(e.getJoinDate()));
            row.createCell(6).setCellValue(cellText(e.getExpireDate()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(7).setCellValue(e.getStatus() == null ? "" : dictTexts.label("hotel_management_member_status", String.valueOf(e.getStatus())));
            row.createCell(8).setCellValue(cellText(e.getRemark()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("会员信息.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询会员信息")
@GetMapping("/{id}")
public Result<MemberVO> getById(@PathVariable("id") Long id) {
    Member entity = memberService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    MemberVO vo = new MemberVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增会员信息")
@Log(title = "会员信息", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody MemberSaveDTO dto) {
    Member entity = new Member();
    BeanUtils.copyProperties(dto, entity);
    memberService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改会员信息")
@Log(title = "会员信息", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody MemberSaveDTO dto) {
    Member entity = new Member();
    BeanUtils.copyProperties(dto, entity);
    memberService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除会员信息")
@Log(title = "会员信息", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    memberService.removeById(id);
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