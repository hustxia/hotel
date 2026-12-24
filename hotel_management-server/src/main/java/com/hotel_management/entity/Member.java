package com.hotel_management.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 会员信息
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("member")
public class Member extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 客人档案
     */
    private Long guestId;

    /**
     * 会员等级
     */
    private Long levelId;

    /**
     * 会员卡号
     */
    private String cardNo;

    /**
     * 积分余额
     */
    private Integer points;

    /**
     * 储值余额
     */
    private BigDecimal balance;

    /**
     * 入会日期
     */
    private LocalDate joinDate;

    /**
     * 有效期至
     */
    private LocalDate expireDate;

    /**
     * 状态:正常=1,冻结=2,注销=3
     */
    private String status;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}