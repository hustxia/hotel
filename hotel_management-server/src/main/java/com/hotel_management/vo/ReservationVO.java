package com.hotel_management.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 客房预订 VO
 */
@Data
public class ReservationVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String reservationNo;
    private Long guestId;
    private Long roomTypeId;
    private Long channelId;
    private Long corporateId;
    private Integer roomCount;
    private LocalDate arriveDate;
    private LocalDate leaveDate;
    private BigDecimal dailyPrice;
    private BigDecimal deposit;
    private String reserveStatus;
    private String contactPhone;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}