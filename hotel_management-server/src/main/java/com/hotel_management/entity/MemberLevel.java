package com.hotel_management.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 会员等级
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("member_level")
public class MemberLevel extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 等级名称
     */
    private String levelName;

    /**
     * 等级编码
     */
    private String levelCode;

    /**
     * 折扣率（如 0.90）
     */
    private BigDecimal discountRate;

    /**
     * 积分门槛
     */
    private Integer pointThreshold;

    /**
     * 会员权益
     */
    private String benefit;

    /**
     * 排序号
     */
    private Integer sortNo;

    /**
     * 状态:启用=1,停用=0
     */
    private String status;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}