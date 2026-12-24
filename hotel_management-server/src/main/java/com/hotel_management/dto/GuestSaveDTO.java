package com.hotel_management.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 客人档案保存 DTO（新增/修改）
 */
@Data
public class GuestSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @NotBlank(message = "客人姓名不能为空") @Size(max = 64, message = "客人姓名长度不能超过64")
    private String guestName;
    @Size(max = 8, message = "性别长度不能超过8")
    private String gender;
    @Size(max = 16, message = "证件类型长度不能超过16")
    private String idCardType;
    @Size(max = 64, message = "证件号码长度不能超过64")
    private String idCardNo;
    @Size(max = 32, message = "手机号码长度不能超过32")
    private String mobile;
    private LocalDate birthday;
    @Size(max = 255, message = "联系地址长度不能超过255")
    private String address;
    @Size(max = 16, message = "客源类型长度不能超过16")
    private String guestSource;
    @Size(max = 500, message = "备注长度不能超过500")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}