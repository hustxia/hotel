package com.hotel_management.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 客人投诉 VO
 */
@Data
public class ComplaintVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String complaintNo;
    private Long guestId;
    private Long checkInId;
    private String complaintType;
    private String content;
    private String handleStatus;
    private Long handleEmployeeId;
    private String handleResult;
    private LocalDateTime handleTime;
    private String satisfaction;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}