package com.hotel_management.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 餐饮消费单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("restaurant_order")
public class RestaurantOrder extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 餐饮单号
     */
    private String orderNo;

    /**
     * 入住单
     */
    private Long checkInId;

    /**
     * 房间
     */
    private Long roomId;

    /**
     * 客人
     */
    private Long guestId;

    /**
     * 订单类型:早餐=1,午餐=2,晚餐=3,酒水=4,送餐=5
     */
    private String orderType;

    /**
     * 订单金额
     */
    private BigDecimal totalAmount;

    /**
     * 订单状态:待确认=1,制作中=2,已完成=3,已取消=4
     */
    private String orderStatus;

    /**
     * 下单时间
     */
    private LocalDateTime orderTime;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}