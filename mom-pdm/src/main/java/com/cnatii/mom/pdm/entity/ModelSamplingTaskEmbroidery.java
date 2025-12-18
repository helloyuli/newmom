package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * <p>
 * 开发订单印绣花任务表
 * </p>
 *
 * @author hcy
 * @since 2025-06-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelSamplingTaskEmbroidery extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 应用授权主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 打样任务主键
     */
    private String sampleingTaskId;


    /**
     * 款式基础信息主键
     */
    private String modelId;


    /**
     * 款式号
     */
    private String modelCode;


    /**
     * 颜色组主键
     */
    private String colorGroupId;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色名称
     */
    private String colorName;


    /**
     * 基础数据物料主键
     */
    private String materialId;


    /**
     * 材料编码(基础数据-物料code)
     */
    private String materialCode;


    /**
     * 材料名称(基础数据-物料name)
     */
    private String materialName;


    /**
     * 物料颜色
     */
    private String itemColor;


    /**
     * 大类代码
     */
    private String bigCategoryCode;


    /**
     * 大类名称
     */
    private String bigCategoryName;


    /**
     * 印绣花类型
     */
    private String printEmbroideryType;


    /**
     * 印绣花编号
     */
    private String printEmbroideryNo;


    /**
     * 印绣花工艺要求
     */
    private String printEmbroiderySpecification;


    /**
     * 印绣花尺寸
     */
    private String printEmbroiderySize;


    /**
     * 适用部位
     */
    private String usePart;


    /**
     * 部位代码
     */
    private String partCode;


    /**
     * 单位
     */
    private String unit;


    /**
     * 个数
     */
    private Integer number;


    /**
     * 供应商(印绣花厂)
     */
    private String customerName;


    /**
     * 温度
     */
    private BigDecimal temperature;


    /**
     * 送出时间
     */
    private LocalDate sendOutTime;


    /**
     * 预计回期
     */
    private LocalDate expectRecycleTime;


    /**
     * 实际回期
     */
    private LocalDate actualRecycleTime;

    /**
     * 备注
     */
    private String memo;

    /**
     * 针梭织名称
     */
    private String knitWovenName;

    /**
     * 针梭织代码
     */
    private String knitWovenCode;

    /**
     * 季度名称
     */
    private String quarterDictionaryDetailName;

    /**
     * 季度代码
     */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段名称
     */
    private String stageDictionaryDetailName;

    /**
     * 阶段代码
     */
    private String stageDictionaryDetailCode;

    /**
     * 品牌id
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 系列主键
     */
    private String seriesId;

    /**
     * 系列名称
     */
    private String seriesName;

    /**
     * 业务板块主键
     */
    private String businessPieceId;

    /**
     * 业务板块名称
     */
    private String businessPieceName;

    @TableLogic
    private Boolean delFlag;

    /**
     * 产品线
     */
    private String productLine;

    /**
     * 复版(0-否 1-是)
     */
    private Boolean repeatType;
}
