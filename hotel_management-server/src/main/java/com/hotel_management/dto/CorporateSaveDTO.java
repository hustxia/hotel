package com.hotel_management.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 协议单位保存 DTO（新增/修改）
 */
@Data
public class CorporateSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @NotBlank(message = "协议单位名称不能为空") @Size(max = 128, message = "协议单位名称长度不能超过128")
    private String corpName;
    @Size(max = 64, message = "联系人长度不能超过64")
    private String contactName;
    @Size(max = 32, message = "联系电话长度不能超过32")
    private String contactPhone;
    private BigDecimal discountRate;
    @Size(max = 16, message = "结算方式长度不能超过16")
    private String settleType;
    private BigDecimal creditLimit;
    private LocalDate startDate;
    private LocalDate endDate;
    @Size(max = 16, message = "状态长度不能超过16")
    private String status;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}