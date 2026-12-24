package com.hotel_management.dto;

import java.time.LocalDateTime;
import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 夜审记录保存 DTO（新增/修改）
 */
@Data
public class NightAuditSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @NotNull(message = "营业日期不能为空")
    private LocalDate businessDate;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    @Size(max = 16, message = "夜审状态长度不能超过16")
    private String auditStatus;
    private Integer abnormalCount;
    @Size(max = 500, message = "夜审结果长度不能超过500")
    private String auditResult;
    private Long auditEmployeeId;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}