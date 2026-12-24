package com.hotel_management.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * 维修工单 VO
 */
@Data
public class MaintenanceOrderVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String orderNo;
    private Long roomId;
    private String faultType;
    private String faultDesc;
    private String reportName;
    private LocalDateTime reportTime;
    private Long maintainEmployeeId;
    private String orderStatus;
    private LocalDateTime finishTime;
    private BigDecimal costAmount;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}