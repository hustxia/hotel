package com.hotel_management.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 同住人登记
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("check_in_guest")
public class CheckInGuest extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 入住单
     */
    private Long checkInId;

    /**
     * 同住客人
     */
    private Long guestId;

    /**
     * 姓名
     */
    private String guestName;

    /**
     * 证件号码
     */
    private String idCardNo;

    /**
     * 与主客关系
     */
    private String relation;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}