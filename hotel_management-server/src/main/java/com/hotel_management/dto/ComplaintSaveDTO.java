package com.hotel_management.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 客人投诉保存 DTO（新增/修改）
 */
@Data
public class ComplaintSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 32, message = "投诉单号长度不能超过32")
    private String complaintNo;
    private Long guestId;
    private Long checkInId;
    @Size(max = 16, message = "投诉类型长度不能超过16")
    private String complaintType;
    @Size(max = 1000, message = "投诉内容长度不能超过1000")
    private String content;
    @Size(max = 16, message = "处理状态长度不能超过16")
    private String handleStatus;
    private Long handleEmployeeId;
    @Size(max = 500, message = "处理结果长度不能超过500")
    private String handleResult;
    private LocalDateTime handleTime;
    @Size(max = 16, message = "满意度长度不能超过16")
    private String satisfaction;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}