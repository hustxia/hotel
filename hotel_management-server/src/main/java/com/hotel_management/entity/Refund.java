package com.hotel_management.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 退款单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("refund")
public class Refund extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 退款单号
     */
    private String refundNo;

    /**
     * 账单
     */
    private Long billId;

    /**
     * 退款方式:现金=1,微信=2,支付宝=3,银行卡=4
     */
    private String refundType;

    /**
     * 退款金额
     */
    private BigDecimal refundAmount;

    /**
     * 退款时间
     */
    private LocalDateTime refundTime;

    /**
     * 审核状态:待审核=1,已通过=2,已驳回=3
     */
    private String auditStatus;

    /**
     * 退款原因
     */
    private String refundReason;

    /**
     * 经办人
     */
    private String operatorName;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}