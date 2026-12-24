package com.hotel_management.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 失物招领保存 DTO（新增/修改）
 */
@Data
public class LostFoundSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @NotBlank(message = "物品名称不能为空") @Size(max = 128, message = "物品名称长度不能超过128")
    private String itemName;
    @Size(max = 128, message = "拾获地点长度不能超过128")
    private String foundPlace;
    private Long roomId;
    private LocalDateTime foundTime;
    @Size(max = 64, message = "拾获人长度不能超过64")
    private String foundBy;
    @Size(max = 16, message = "物品状态长度不能超过16")
    private String itemStatus;
    @Size(max = 64, message = "认领人长度不能超过64")
    private String claimName;
    @Size(max = 32, message = "认领电话长度不能超过32")
    private String claimPhone;
    private LocalDateTime claimTime;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}