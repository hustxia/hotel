package com.hotel_management.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 营业日报保存 DTO（新增/修改）
 */
@Data
public class DailyReportSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @NotNull(message = "营业日期不能为空")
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
    @Size(max = 16, message = "状态长度不能超过16")
    private String reportStatus;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}