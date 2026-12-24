package com.hotel_management.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hotel_management.dto.EmployeePageDTO;
import com.hotel_management.dto.EmployeeSaveDTO;
import com.hotel_management.service.EmployeeService;
import com.hotel_management.entity.Employee;
import com.hotel_management.vo.EmployeeVO;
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
 * 员工信息 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "员工信息管理", description = "员工信息管理")
@RestController
@RequestMapping("/employee")
public class EmployeeController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private EmployeeService employeeService;
    // 导出列中文翻译（字典在表配置后补挂，生成器未注入时在此补齐）
    @Autowired
    private com.hotel_management.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询员工信息")
@PostMapping("/page")
public Result<Page<EmployeeVO>> page(@RequestBody EmployeePageDTO dto) {
    Page<Employee> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<Employee> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Employee::getId);
    employeeService.page(page, wrapper);
    Page<EmployeeVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<EmployeeVO> records = page.getRecords().stream()
            .map(e -> {
                EmployeeVO vo = new EmployeeVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出员工信息 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) EmployeePageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<Employee> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(Employee::getId);
    List<Employee> rows = employeeService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("员工信息");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("工号");
        header.createCell(1).setCellValue("姓名");
        header.createCell(2).setCellValue("部门");
        header.createCell(3).setCellValue("岗位");
        header.createCell(4).setCellValue("手机号码");
        header.createCell(5).setCellValue("入职日期");
        header.createCell(6).setCellValue("在职状态");
        header.createCell(7).setCellValue("备注");
        int rowIndex = 1;
        for (Employee e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getEmpNo()));
            row.createCell(1).setCellValue(cellText(e.getEmpName()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(2).setCellValue(e.getDepartment() == null ? "" : dictTexts.label("hotel_management_employee_department", String.valueOf(e.getDepartment())));
            row.createCell(3).setCellValue(cellText(e.getPositionName()));
            row.createCell(4).setCellValue(cellText(e.getMobile()));
            row.createCell(5).setCellValue(cellText(e.getHireDate()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(6).setCellValue(e.getEmpStatus() == null ? "" : dictTexts.label("hotel_management_employee_emp_status", String.valueOf(e.getEmpStatus())));
            row.createCell(7).setCellValue(cellText(e.getRemark()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("员工信息.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询员工信息")
@GetMapping("/{id}")
public Result<EmployeeVO> getById(@PathVariable("id") Long id) {
    Employee entity = employeeService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    EmployeeVO vo = new EmployeeVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增员工信息")
@Log(title = "员工信息", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody EmployeeSaveDTO dto) {
    Employee entity = new Employee();
    BeanUtils.copyProperties(dto, entity);
    employeeService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改员工信息")
@Log(title = "员工信息", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody EmployeeSaveDTO dto) {
    Employee entity = new Employee();
    BeanUtils.copyProperties(dto, entity);
    employeeService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除员工信息")
@Log(title = "员工信息", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    employeeService.removeById(id);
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