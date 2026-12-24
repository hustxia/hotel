package com.hotel_management.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 餐饮消费明细
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("restaurant_order_item")
public class RestaurantOrderItem extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 餐饮单
     */
    private Long restaurantOrderId;

    /**
     * 菜品名称
     */
    private String itemName;

    /**
     * 数量
     */
    private BigDecimal quantity;

    /**
     * 单价
     */
    private BigDecimal unitPrice;

    /**
     * 金额
     */
    private BigDecimal amount;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}