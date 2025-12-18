package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 鸟勾存储站位库存明细(衣架级别)
 * </p>
 *
 * @author lfh
 * @since 2024-03-28
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class BirdStorageDetails extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 鸟勾存储站位库存明细id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 关联鸟勾存储站位库存id
     */
    private String birdStorageId;

    /**
     * 衣架id
     */
    private String carrierId;

    /**
     * 衣架编号
     */
    private String carrierCode;

    /**
     * 站位id
     */
    private String stationId;

    /**
     * 站位编号
     */
    private String stationCode;

    /**
     * 站位名称
     */
    private String stationName;

    /**
     * 产线id
     */
    private String lineId;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 产线编号
     */
    private String lineCode;

    /**
     * 款号
     */
    private String style;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 国家名称
     */
    private String countryName;

    /**
     * 国家编号
     */
    private String countryCode;

    /**
     * 排序队列值
     */
    private Long trainSort;

    /**
     * 鸟勾衣架在库状态(0:未出库1:已出库)
     */
    private Long bridStorageDetailsStatus;

    /**
     * 单件流id
     */
    private String singleFlowId;

    /**
     * 单件流编号
     */
    private String singleFlowCode;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 是否已生成呼叫任务(0:未生成1:已生成)
     */
    private Integer bridStorageDetailsCreatTask;

}
