package com.hotel_management.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 客人档案
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("guest")
public class Guest extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 客人姓名
     */
    private String guestName;

    /**
     * 性别:男=1,女=2
     */
    private String gender;

    /**
     * 证件类型:身份证=1,护照=2,港澳通行证=3,台胞证=4
     */
    private String idCardType;

    /**
     * 证件号码
     */
    private String idCardNo;

    /**
     * 手机号码
     */
    private String mobile;

    /**
     * 出生日期
     */
    private LocalDate birthday;

    /**
     * 联系地址
     */
    private String address;

    /**
     * 客源类型:散客=1,会员=2,协议单位=3,团队=4
     */
    private String guestSource;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}