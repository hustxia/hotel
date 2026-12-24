package com.hotel_management.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * 换房记录 VO
 */
@Data
public class RoomChangeVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private Long checkInId;
    private Long oldRoomId;
    private Long newRoomId;
    private String changeType;
    private LocalDateTime changeTime;
    private BigDecimal priceDiff;
    private String operatorName;
    private String changeReason;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}