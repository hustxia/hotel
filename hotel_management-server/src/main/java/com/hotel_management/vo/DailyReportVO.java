package com.hotel_management.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 营业日报 VO
 */
@Data
public class DailyReportVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private LocalDate reportDate;
    private Integer roomTotal;
    private Integer roomSold;
    private Integer roomAvailable;
    private BigDecimal occupancyRate;
    private BigDecimal roomRevenue;
    private BigDecimal otherRevenue;
    private BigDecimal totalRevenue;
    private BigDecimal adr;
    private BigDecimal revpar;
    private Integer guestArrivals;
    private Integer guestDepartures;
    private String reportStatus;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}