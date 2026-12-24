package com.hotel_management.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 餐饮消费单保存 DTO（新增/修改）
 */
@Data
public class RestaurantOrderSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @NotBlank(message = "餐饮单号不能为空") @Size(max = 32, message = "餐饮单号长度不能超过32")
    private String orderNo;
    private Long checkInId;
    private Long roomId;
    private Long guestId;
    @Size(max = 16, message = "订单类型长度不能超过16")
    private String orderType;
    private BigDecimal totalAmount;
    @Size(max = 16, message = "订单状态长度不能超过16")
    private String orderStatus;
    private LocalDateTime orderTime;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}