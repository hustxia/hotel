package com.hotel_management.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 房型
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("room_type")
public class RoomType extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 所属酒店
     */
    private Long hotelId;

    /**
     * 房型编码
     */
    private String typeCode;

    /**
     * 房型名称
     */
    private String typeName;

    /**
     * 床型:大床=1,双床=2,单床=3,亲子=4
     */
    private String bedType;

    /**
     * 面积（平方米）
     */
    private BigDecimal area;

    /**
     * 可住人数
     */
    private Integer maxGuest;

    /**
     * 有无窗:有窗=1,无窗=0
     */
    private String windowFlag;

    /**
     * 挂牌价
     */
    private BigDecimal listPrice;

    /**
     * 房型说明
     */
    private String description;

    /**
     * 状态:启用=1,停用=0
     */
    private String status;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}