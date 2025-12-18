package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.*;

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
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 配套齐套进度记录表
 * </p>
 *
 * @author hcy
 * @since 2025-08-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MatingKittingProgress extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;

    /**
     * 套装款号
     */
    private String suitModelCode;

    /**
     * 套装标识单个
     */
    private String suit;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 尺码
     */
    private String measures;


    /**
     * 颜色
     */
    private String color;


    /**
     * 品名
     */
    private String styleClassifyName;


    /**
     * 国家主键
     */
    private String countryId;


    /**
     * 国家代码
     */
    private String countryCode;


    /**
     * 国家名称
     */
    private String countryName;


    /**
     * 裁剪指令单id
     */
    private String productInstructCropId;


    /**
     * 裁剪指令单号
     */
    private String productInstructCropCode;


    /**
     * 订单总数
     */
    private Integer orderNum;


    /**
     * 裁剪报工数
     */
    private Integer cropReportNum;


    /**
     * 编号报工数
     */
    private Integer bianhaoReportNum;


    /**
     * 裁片验片数
     */
    private Integer inspectNum;

    /**
     * 裁片是否外发(0-不外发|1-外发)
     */
    private Boolean dispatchStatus;

    /**
     * 裁片外发数
     */
    private Integer dispatchOutNum;


    /**
     * 裁片回收数
     */
    private Integer dispatchInNum;


    /**
     * 回收验片数
     */
    private Integer dispatchInspectNum;


    /**
     * 配套报工数
     */
    private Integer cropReportRecordNum;

    /**
     * 配套是否报工(0-不报工|1-报工)
     */
    private Boolean cropReportRecordStatus;


    /**
     * 配套数
     */
    private Integer kittingNum;


    /**
     * 配套交接数
     */
    private Integer kittingDeliverNum;


    /**
     * 累计配套数
     */
    private Integer accumulateKittingNum;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}
