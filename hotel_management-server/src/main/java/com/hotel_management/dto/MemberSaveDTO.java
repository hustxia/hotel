package com.hotel_management.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 会员信息保存 DTO（新增/修改）
 */
@Data
public class MemberSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long guestId;
    private Long levelId;
    @NotBlank(message = "会员卡号不能为空") @Size(max = 64, message = "会员卡号长度不能超过64")
    private String cardNo;
    private Integer points;
    private BigDecimal balance;
    private LocalDate joinDate;
    private LocalDate expireDate;
    @Size(max = 16, message = "状态长度不能超过16")
    private String status;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}