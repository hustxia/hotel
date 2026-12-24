package com.hotel_management.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 失物招领
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("lost_found")
public class LostFound extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 物品名称
     */
    private String itemName;

    /**
     * 拾获地点
     */
    private String foundPlace;

    /**
     * 所在房间
     */
    private Long roomId;

    /**
     * 拾获时间
     */
    private LocalDateTime foundTime;

    /**
     * 拾获人
     */
    private String foundBy;

    /**
     * 物品状态:待认领=1,已认领=2,已上交=3,已处理=4
     */
    private String itemStatus;

    /**
     * 认领人
     */
    private String claimName;

    /**
     * 认领电话
     */
    private String claimPhone;

    /**
     * 认领时间
     */
    private LocalDateTime claimTime;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}