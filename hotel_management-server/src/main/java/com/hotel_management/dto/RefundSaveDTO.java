package com.hotel_management.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 退款单保存 DTO（新增/修改）
 */
@Data
public class RefundSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @NotBlank(message = "退款单号不能为空") @Size(max = 32, message = "退款单号长度不能超过32")
    private String refundNo;
    private Long billId;
    @Size(max = 16, message = "退款方式长度不能超过16")
    private String refundType;
    private BigDecimal refundAmount;
    private LocalDateTime refundTime;
    @Size(max = 16, message = "审核状态长度不能超过16")
    private String auditStatus;
    @Size(max = 255, message = "退款原因长度不能超过255")
    private String refundReason;
    @Size(max = 64, message = "经办人长度不能超过64")
    private String operatorName;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}