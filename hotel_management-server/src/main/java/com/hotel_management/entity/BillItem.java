package com.hotel_management.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 账单消费明细
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("bill_item")
public class BillItem extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 账单
     */
    private Long billId;

    /**
     * 项目类型:房费=1,餐饮=2,迷你吧=3,洗衣=4,赔偿=5,其他=6
     */
    private String itemType;

    /**
     * 项目名称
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
     * 入账时间
     */
    private LocalDateTime postTime;

    /**
     * 入账人
     */
    private String operatorName;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}