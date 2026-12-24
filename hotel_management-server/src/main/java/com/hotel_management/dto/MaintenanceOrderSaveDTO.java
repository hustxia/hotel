package com.hotel_management.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 维修工单保存 DTO（新增/修改）
 */
@Data
public class MaintenanceOrderSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @NotBlank(message = "工单号不能为空") @Size(max = 32, message = "工单号长度不能超过32")
    private String orderNo;
    private Long roomId;
    @Size(max = 16, message = "故障类型长度不能超过16")
    private String faultType;
    @Size(max = 500, message = "故障描述长度不能超过500")
    private String faultDesc;
    @Size(max = 64, message = "报修人长度不能超过64")
    private String reportName;
    private LocalDateTime reportTime;
    private Long maintainEmployeeId;
    @Size(max = 16, message = "工单状态长度不能超过16")
    private String orderStatus;
    private LocalDateTime finishTime;
    private BigDecimal costAmount;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}