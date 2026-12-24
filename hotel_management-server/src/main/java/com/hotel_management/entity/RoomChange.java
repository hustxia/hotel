package com.hotel_management.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 换房记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("room_change")
public class RoomChange extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 入住单
     */
    private Long checkInId;

    /**
     * 原房间
     */
    private Long oldRoomId;

    /**
     * 新房间
     */
    private Long newRoomId;

    /**
     * 换房类型:升级=1,降级=2,维修=3,其他=4
     */
    private String changeType;

    /**
     * 换房时间
     */
    private LocalDateTime changeTime;

    /**
     * 差价
     */
    private BigDecimal priceDiff;

    /**
     * 经办人
     */
    private String operatorName;

    /**
     * 换房原因
     */
    private String changeReason;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}