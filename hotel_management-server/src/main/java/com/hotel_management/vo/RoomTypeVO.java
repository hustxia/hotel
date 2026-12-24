package com.hotel_management.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * 房型 VO
 */
@Data
public class RoomTypeVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private Long hotelId;
    private String typeCode;
    private String typeName;
    private String bedType;
    private BigDecimal area;
    private Integer maxGuest;
    private String windowFlag;
    private BigDecimal listPrice;
    private String description;
    private String status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}