package com.hotel_management.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 酒店信息
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("hotel_info")
public class HotelInfo extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 酒店名称
     */
    private String hotelName;

    /**
     * 酒店编码
     */
    private String hotelCode;

    /**
     * 星级:五星=5,四星=4,三星=3,精品=7
     */
    private String starLevel;

    /**
     * 酒店地址
     */
    private String address;

    /**
     * 联系电话
     */
    private String contactPhone;

    /**
     * 开业日期
     */
    private LocalDate openDate;

    /**
     * 客房总数
     */
    private Integer roomTotal;

    /**
     * 酒店简介
     */
    private String intro;

    /**
     * 状态:营业中=1,停业=0
     */
    private String status;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}