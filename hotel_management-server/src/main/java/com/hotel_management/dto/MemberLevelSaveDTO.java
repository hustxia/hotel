package com.hotel_management.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 会员等级保存 DTO（新增/修改）
 */
@Data
public class MemberLevelSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @NotBlank(message = "等级名称不能为空") @Size(max = 64, message = "等级名称长度不能超过64")
    private String levelName;
    @Size(max = 32, message = "等级编码长度不能超过32")
    private String levelCode;
    private BigDecimal discountRate;
    private Integer pointThreshold;
    @Size(max = 500, message = "会员权益长度不能超过500")
    private String benefit;
    private Integer sortNo;
    @Size(max = 16, message = "状态长度不能超过16")
    private String status;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}