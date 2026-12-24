package com.hotel_management.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 房价日历保存 DTO（新增/修改）
 */
@Data
public class RoomPriceSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long roomTypeId;
    @NotNull(message = "价格日期不能为空")
    private LocalDate priceDate;
    private BigDecimal salePrice;
    private Integer roomCount;
    @Size(max = 16, message = "价格类型长度不能超过16")
    private String priceType;
    @Size(max = 16, message = "状态长度不能超过16")
    private String status;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}