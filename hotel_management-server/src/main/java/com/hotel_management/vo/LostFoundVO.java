package com.hotel_management.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 失物招领 VO
 */
@Data
public class LostFoundVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String itemName;
    private String foundPlace;
    private Long roomId;
    private LocalDateTime foundTime;
    private String foundBy;
    private String itemStatus;
    private String claimName;
    private String claimPhone;
    private LocalDateTime claimTime;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}