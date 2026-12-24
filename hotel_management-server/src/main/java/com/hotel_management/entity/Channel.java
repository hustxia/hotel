package com.hotel_management.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 预订渠道
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("channel")
public class Channel extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 渠道名称
     */
    private String channelName;

    /**
     * 渠道类型:直客=1,OTA=2,旅行社=3,协议单位=4
     */
    private String channelType;

    /**
     * 佣金比例（如 0.15）
     */
    private BigDecimal commissionRate;

    /**
     * 联系电话
     */
    private String contactPhone;

    /**
     * 状态:启用=1,停用=0
     */
    private String status;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}