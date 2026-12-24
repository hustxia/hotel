package com.hotel_management.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 客人账单保存 DTO（新增/修改）
 */
@Data
public class BillSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @NotBlank(message = "账单号不能为空") @Size(max = 32, message = "账单号长度不能超过32")
    private String billNo;
    private Long checkInId;
    private Long guestId;
    private BigDecimal totalAmount;
    private BigDecimal paidAmount;
    private BigDecimal discountAmount;
    @Size(max = 16, message = "账单状态长度不能超过16")
    private String billStatus;
    private LocalDateTime settleTime;
    @Size(max = 64, message = "收银员长度不能超过64")
    private String cashierName;
    @Size(max = 500, message = "备注长度不能超过500")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}