package com.hotel_management.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 同住人登记保存 DTO（新增/修改）
 */
@Data
public class CheckInGuestSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long checkInId;
    private Long guestId;
    @Size(max = 64, message = "姓名长度不能超过64")
    private String guestName;
    @Size(max = 64, message = "证件号码长度不能超过64")
    private String idCardNo;
    @Size(max = 32, message = "与主客关系长度不能超过32")
    private String relation;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}