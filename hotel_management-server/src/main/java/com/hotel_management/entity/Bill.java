package com.hotel_management.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 客人账单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("bill")
public class Bill extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 账单号
     */
    private String billNo;

    /**
     * 入住单
     */
    private Long checkInId;

    /**
     * 客人
     */
    private Long guestId;

    /**
     * 应收金额
     */
    private BigDecimal totalAmount;

    /**
     * 已收金额
     */
    private BigDecimal paidAmount;

    /**
     * 优惠金额
     */
    private BigDecimal discountAmount;

    /**
     * 账单状态:未结=1,已结=2,挂账=3,已作废=4
     */
    private String billStatus;

    /**
     * 结账时间
     */
    private LocalDateTime settleTime;

    /**
     * 收银员
     */
    private String cashierName;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}