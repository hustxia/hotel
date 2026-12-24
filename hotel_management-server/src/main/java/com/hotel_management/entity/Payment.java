package com.hotel_management.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 收款单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("payment")
public class Payment extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 收款单号
     */
    private String paymentNo;

    /**
     * 账单
     */
    private Long billId;

    /**
     * 收款方式:现金=1,微信=2,支付宝=3,银行卡=4,挂账=5,储值=6
     */
    private String payType;

    /**
     * 收款金额
     */
    private BigDecimal payAmount;

    /**
     * 收款时间
     */
    private LocalDateTime payTime;

    /**
     * 交易流水号
     */
    private String tradeNo;

    /**
     * 收款人
     */
    private String cashierName;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}