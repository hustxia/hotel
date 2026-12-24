package com.hotel_management.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 客房预订
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("reservation")
public class Reservation extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 预订号
     */
    private String reservationNo;

    /**
     * 客人
     */
    private Long guestId;

    /**
     * 房型
     */
    private Long roomTypeId;

    /**
     * 预订渠道
     */
    private Long channelId;

    /**
     * 协议单位
     */
    private Long corporateId;

    /**
     * 预订间数
     */
    private Integer roomCount;

    /**
     * 预计到店日期
     */
    private LocalDate arriveDate;

    /**
     * 预计离店日期
     */
    private LocalDate leaveDate;

    /**
     * 预订房价
     */
    private BigDecimal dailyPrice;

    /**
     * 预订定金
     */
    private BigDecimal deposit;

    /**
     * 预订状态:待确认=1,已确认=2,已入住=3,已取消=4,未到=5
     */
    private String reserveStatus;

    /**
     * 联系电话
     */
    private String contactPhone;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}