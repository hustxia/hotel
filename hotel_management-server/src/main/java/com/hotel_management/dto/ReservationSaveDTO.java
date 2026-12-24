package com.hotel_management.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 客房预订保存 DTO（新增/修改）
 */
@Data
public class ReservationSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @NotBlank(message = "预订号不能为空") @Size(max = 32, message = "预订号长度不能超过32")
    private String reservationNo;
    private Long guestId;
    private Long roomTypeId;
    private Long channelId;
    private Long corporateId;
    private Integer roomCount;
    private LocalDate arriveDate;
    private LocalDate leaveDate;
    private BigDecimal dailyPrice;
    private BigDecimal deposit;
    @Size(max = 16, message = "预订状态长度不能超过16")
    private String reserveStatus;
    @Size(max = 32, message = "联系电话长度不能超过32")
    private String contactPhone;
    @Size(max = 500, message = "备注长度不能超过500")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}