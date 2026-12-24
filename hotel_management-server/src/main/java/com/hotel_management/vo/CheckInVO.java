package com.hotel_management.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * 入住登记单 VO
 */
@Data
public class CheckInVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String checkinNo;
    private Long reservationId;
    private Long guestId;
    private Long roomId;
    private Long roomTypeId;
    private LocalDateTime arriveTime;
    private LocalDateTime leaveTime;
    private LocalDateTime planLeaveTime;
    private Integer guestCount;
    private BigDecimal dailyPrice;
    private BigDecimal deposit;
    private String checkinStatus;
    private String operatorName;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}