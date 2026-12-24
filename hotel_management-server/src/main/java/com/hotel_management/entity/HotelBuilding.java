package com.hotel_management.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 酒店楼栋
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("hotel_building")
public class HotelBuilding extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 所属酒店
     */
    private Long hotelId;

    /**
     * 楼栋名称
     */
    private String buildingName;

    /**
     * 楼栋编码
     */
    private String buildingCode;

    /**
     * 楼层数
     */
    private Integer floorCount;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}