package com.hotel_management.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 客房房间
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("room")
public class Room extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 所属楼栋
     */
    private Long buildingId;

    /**
     * 所属房型
     */
    private Long roomTypeId;

    /**
     * 房号
     */
    private String roomNo;

    /**
     * 楼层
     */
    private Integer floorNo;

    /**
     * 朝向:朝南=1,朝北=2,朝东=3,朝西=4
     */
    private String orientation;

    /**
     * 房态:空净=1,已住=2,待清洁=3,维修中=4,自用房=5
     */
    private String roomStatus;

    /**
     * 可售标记:可售=1,不可售=0
     */
    private String saleFlag;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}