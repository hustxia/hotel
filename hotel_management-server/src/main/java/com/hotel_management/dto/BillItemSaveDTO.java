package com.hotel_management.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 账单消费明细保存 DTO（新增/修改）
 */
@Data
public class BillItemSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long billId;
    @Size(max = 16, message = "项目类型长度不能超过16")
    private String itemType;
    @Size(max = 128, message = "项目名称长度不能超过128")
    private String itemName;
    private BigDecimal quantity;
    private BigDecimal unitPrice;
    private BigDecimal amount;
    private LocalDateTime postTime;
    @Size(max = 64, message = "入账人长度不能超过64")
    private String operatorName;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}