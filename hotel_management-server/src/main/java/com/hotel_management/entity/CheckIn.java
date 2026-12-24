package com.hotel_management.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 入住登记单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("check_in")
public class CheckIn extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 入住单号
     */
    private String checkinNo;

    /**
     * 关联预订
     */
    private Long reservationId;

    /**
     * 主客人
     */
    private Long guestId;

    /**
     * 房间
     */
    private Long roomId;

    /**
     * 房型
     */
    private Long roomTypeId;

    /**
     * 入住时间
     */
    private LocalDateTime arriveTime;

    /**
     * 实际离店时间
     */
    private LocalDateTime leaveTime;

    /**
     * 预计离店时间
     */
    private LocalDateTime planLeaveTime;

    /**
     * 入住人数
     */
    private Integer guestCount;

    /**
     * 房价
     */
    private BigDecimal dailyPrice;

    /**
     * 押金
     */
    private BigDecimal deposit;

    /**
     * 入住状态:在住=1,已离店=2,已退房=3,已取消=4
     */
    private String checkinStatus;

    /**
     * 办理人
     */
    private String operatorName;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}