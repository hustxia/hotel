package com.hotel_management.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 预订房间明细保存 DTO（新增/修改）
 */
@Data
public class ReservationRoomSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long reservationId;
    private Long roomId;
    private Long roomTypeId;
    private BigDecimal dailyPrice;
    @Size(max = 8, message = "是否锁定长度不能超过8")
    private String lockFlag;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}