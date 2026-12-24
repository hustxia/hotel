package com.hotel_management.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 员工信息保存 DTO（新增/修改）
 */
@Data
public class EmployeeSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @NotBlank(message = "工号不能为空") @Size(max = 32, message = "工号长度不能超过32")
    private String empNo;
    @NotBlank(message = "姓名不能为空") @Size(max = 64, message = "姓名长度不能超过64")
    private String empName;
    @Size(max = 16, message = "部门长度不能超过16")
    private String department;
    @Size(max = 64, message = "岗位长度不能超过64")
    private String positionName;
    @Size(max = 32, message = "手机号码长度不能超过32")
    private String mobile;
    private LocalDate hireDate;
    @Size(max = 16, message = "在职状态长度不能超过16")
    private String empStatus;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}