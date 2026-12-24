package com.hotel_management.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 迷你吧商品保存 DTO（新增/修改）
 */
@Data
public class MiniBarItemSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @NotBlank(message = "商品名称不能为空") @Size(max = 128, message = "商品名称长度不能超过128")
    private String itemName;
    @Size(max = 16, message = "商品类型长度不能超过16")
    private String itemType;
    @Size(max = 16, message = "单位长度不能超过16")
    private String unit;
    private BigDecimal salePrice;
    private BigDecimal costPrice;
    private Integer stockQty;
    @Size(max = 16, message = "状态长度不能超过16")
    private String status;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}