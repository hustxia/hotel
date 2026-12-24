package com.hotel_management.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 换房记录保存 DTO（新增/修改）
 */
@Data
public class RoomChangeSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long checkInId;
    private Long oldRoomId;
    private Long newRoomId;
    @Size(max = 16, message = "换房类型长度不能超过16")
    private String changeType;
    private LocalDateTime changeTime;
    private BigDecimal priceDiff;
    @Size(max = 64, message = "经办人长度不能超过64")
    private String operatorName;
    @Size(max = 255, message = "换房原因长度不能超过255")
    private String changeReason;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}