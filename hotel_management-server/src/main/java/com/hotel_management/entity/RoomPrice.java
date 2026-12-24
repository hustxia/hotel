package com.hotel_management.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 房价日历
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("room_price")
public class RoomPrice extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 房型
     */
    private Long roomTypeId;

    /**
     * 价格日期
     */
    private LocalDate priceDate;

    /**
     * 售价
     */
    private BigDecimal salePrice;

    /**
     * 可售房量
     */
    private Integer roomCount;

    /**
     * 价格类型:平日=1,周末=2,节假日=3,协议=4
     */
    private String priceType;

    /**
     * 状态:生效=1,失效=0
     */
    private String status;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}