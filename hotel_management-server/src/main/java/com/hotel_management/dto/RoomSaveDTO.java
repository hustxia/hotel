package com.hotel_management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 客房房间保存 DTO（新增/修改）
 */
@Data
public class RoomSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long buildingId;
    private Long roomTypeId;
    @NotBlank(message = "房号不能为空") @Size(max = 32, message = "房号长度不能超过32")
    private String roomNo;
    private Integer floorNo;
    @Size(max = 16, message = "朝向长度不能超过16")
    private String orientation;
    @Size(max = 16, message = "房态长度不能超过16")
    private String roomStatus;
    @Size(max = 8, message = "可售标记长度不能超过8")
    private String saleFlag;
    @Size(max = 255, message = "备注长度不能超过255")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}