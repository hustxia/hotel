package com.hotel_management.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalDate;

/**
 * 夜审记录 VO
 */
@Data
public class NightAuditVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private LocalDate businessDate;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String auditStatus;
    private Integer abnormalCount;
    private String auditResult;
    private Long auditEmployeeId;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}