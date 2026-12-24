package com.hotel_management.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalDate;

/**
 * 酒店信息 VO
 */
@Data
public class HotelInfoVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String hotelName;
    private String hotelCode;
    private String starLevel;
    private String address;
    private String contactPhone;
    private LocalDate openDate;
    private Integer roomTotal;
    private String intro;
    private String status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}