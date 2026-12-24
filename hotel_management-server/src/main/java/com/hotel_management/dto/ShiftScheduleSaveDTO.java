package com.hotel_management.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 员工排班保存 DTO（新增/修改）
 */
@Data
public class ShiftScheduleSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long employeeId;
    private LocalDate shiftDate;
    @Size(max = 16, message = "班次长度不能超过16")
    private String shiftType;
    @Size(max = 16, message = "开始时间长度不能超过16")
    private String startTime;
    @Size(max = 16, message = "结束时间长度不能超过16")
    private String endTime;
    @Size(max = 16, message = "状态长度不能超过16")
    private String scheduleStatus;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}