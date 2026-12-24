package com.hotel_management.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 收款单保存 DTO（新增/修改）
 */
@Data
public class PaymentSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @NotBlank(message = "收款单号不能为空") @Size(max = 32, message = "收款单号长度不能超过32")
    private String paymentNo;
    private Long billId;
    @Size(max = 16, message = "收款方式长度不能超过16")
    private String payType;
    private BigDecimal payAmount;
    private LocalDateTime payTime;
    @Size(max = 64, message = "交易流水号长度不能超过64")
    private String tradeNo;
    @Size(max = 64, message = "收款人长度不能超过64")
    private String cashierName;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}