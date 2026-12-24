package com.hotel_management.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 房型保存 DTO（新增/修改）
 */
@Data
public class RoomTypeSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long hotelId;
    @NotBlank(message = "房型编码不能为空") @Size(max = 32, message = "房型编码长度不能超过32")
    private String typeCode;
    @NotBlank(message = "房型名称不能为空") @Size(max = 64, message = "房型名称长度不能超过64")
    private String typeName;
    @Size(max = 16, message = "床型长度不能超过16")
    private String bedType;
    private BigDecimal area;
    private Integer maxGuest;
    @Size(max = 8, message = "有无窗长度不能超过8")
    private String windowFlag;
    private BigDecimal listPrice;
    @Size(max = 500, message = "房型说明长度不能超过500")
    private String description;
    @Size(max = 16, message = "状态长度不能超过16")
    private String status;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}