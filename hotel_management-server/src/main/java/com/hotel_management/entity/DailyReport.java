package com.hotel_management.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 营业日报
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("daily_report")
public class DailyReport extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 营业日期
     */
    private LocalDate reportDate;

    /**
     * 客房总数
     */
    private Integer roomTotal;

    /**
     * 已售房数
     */
    private Integer roomSold;

    /**
     * 可售房数
     */
    private Integer roomAvailable;

    /**
     * 出租率（%）
     */
    private BigDecimal occupancyRate;

    /**
     * 房费收入
     */
    private BigDecimal roomRevenue;

    /**
     * 其他收入
     */
    private BigDecimal otherRevenue;

    /**
     * 营业总收入
     */
    private BigDecimal totalRevenue;

    /**
     * 平均房价
     */
    private BigDecimal adr;

    /**
     * 每间可售房收入
     */
    private BigDecimal revpar;

    /**
     * 到店人数
     */
    private Integer guestArrivals;

    /**
     * 离店人数
     */
    private Integer guestDepartures;

    /**
     * 状态:草稿=1,已审核=2
     */
    private String reportStatus;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}