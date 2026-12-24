package com.hotel_management.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 迷你吧商品
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("mini_bar_item")
public class MiniBarItem extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 商品名称
     */
    private String itemName;

    /**
     * 商品类型:饮料=1,零食=2,酒水=3,日用品=4
     */
    private String itemType;

    /**
     * 单位
     */
    private String unit;

    /**
     * 销售价
     */
    private BigDecimal salePrice;

    /**
     * 成本价
     */
    private BigDecimal costPrice;

    /**
     * 库存数量
     */
    private Integer stockQty;

    /**
     * 状态:上架=1,下架=0
     */
    private String status;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}