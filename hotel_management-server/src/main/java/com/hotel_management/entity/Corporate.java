package com.hotel_management.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 协议单位
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("corporate")
public class Corporate extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 协议单位名称
     */
    private String corpName;

    /**
     * 联系人
     */
    private String contactName;

    /**
     * 联系电话
     */
    private String contactPhone;

    /**
     * 协议折扣（如 0.85）
     */
    private BigDecimal discountRate;

    /**
     * 结算方式:现结=1,月结=2,季结=3
     */
    private String settleType;

    /**
     * 授信额度
     */
    private BigDecimal creditLimit;

    /**
     * 协议开始日期
     */
    private LocalDate startDate;

    /**
     * 协议结束日期
     */
    private LocalDate endDate;

    /**
     * 状态:有效=1,失效=0
     */
    private String status;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}