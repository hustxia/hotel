package com.hotel_management.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 预订房间明细
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("reservation_room")
public class ReservationRoom extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 预订
     */
    private Long reservationId;

    /**
     * 房间
     */
    private Long roomId;

    /**
     * 房型
     */
    private Long roomTypeId;

    /**
     * 房价
     */
    private BigDecimal dailyPrice;

    /**
     * 是否锁定:锁房=1,不锁=0
     */
    private String lockFlag;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}