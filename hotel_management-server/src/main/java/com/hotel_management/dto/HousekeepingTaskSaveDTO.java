package com.hotel_management.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 客房清洁任务保存 DTO（新增/修改）
 */
@Data
public class HousekeepingTaskSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long roomId;
    @Size(max = 16, message = "任务类型长度不能超过16")
    private String taskType;
    @Size(max = 16, message = "优先级长度不能超过16")
    private String priority;
    @Size(max = 16, message = "任务状态长度不能超过16")
    private String taskStatus;
    private Long assignEmployeeId;
    private LocalDateTime planTime;
    private LocalDateTime finishTime;
    @Size(max = 16, message = "检查结果长度不能超过16")
    private String checkResult;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}