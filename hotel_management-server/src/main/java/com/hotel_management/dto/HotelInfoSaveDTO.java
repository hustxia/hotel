package com.hotel_management.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 酒店信息保存 DTO（新增/修改）
 */
@Data
public class HotelInfoSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @NotBlank(message = "酒店名称不能为空") @Size(max = 100, message = "酒店名称长度不能超过100")
    private String hotelName;
    @NotBlank(message = "酒店编码不能为空") @Size(max = 32, message = "酒店编码长度不能超过32")
    private String hotelCode;
    @Size(max = 16, message = "星级长度不能超过16")
    private String starLevel;
    @Size(max = 255, message = "酒店地址长度不能超过255")
    private String address;
    @Size(max = 32, message = "联系电话长度不能超过32")
    private String contactPhone;
    private LocalDate openDate;
    private Integer roomTotal;
    @Size(max = 500, message = "酒店简介长度不能超过500")
    private String intro;
    @Size(max = 16, message = "状态长度不能超过16")
    private String status;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}