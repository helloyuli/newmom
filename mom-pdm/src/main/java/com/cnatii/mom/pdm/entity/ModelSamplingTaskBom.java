package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;

/**
 * <p>
 * 开发订单打样物料数据
 * </p>
 *
 * @author hcy
 * @since 2025-06-08
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelSamplingTaskBom extends TenantEntity implements Serializable {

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
     * 材料商(基础数据-客商-主键)
     */
    private String customerId;


    /**
     * 材料商(基础数据-客商-name)
     */
    private String customerName;


    /**
     * 部位代码(来源字典数据)
     */
    private String partCode;


    /**
     * 大类代码
     */
    private String bigCategoryCode;


    /**
     * 大类名称
     */
    private String bigCategoryName;


    /**
     * escm 布种
     */
    private String escmPartCode;


    /**
     * 使用部位
     */
    private String usedPart;


    /**
     * 计量单位
     */
    private String unit;

    /**
     * 采购单位
     */
    private String purchaseUnit;


    /**
     * 物料颜色
     */
    private String itemColor;


    /**
     * 套装标识类型名称
     */
    private String suitTypeName;

    /**
     * 后整理
     */
    private String fabricFinish;


    /**
     * 面料功能性
     */
    private String fabricFunctionality;


    /**
     * 材料使用说明
     */
    private String materialsDesc;


    /**
     * 阶段
     */
    private String stageDetailCode;


    /**
     * 下单数量
     */
    private BigDecimal expectedQty;


    /**
     * 收货数量
     */
    private BigDecimal deliveryQty;


    /**
     * 原始复期
     */
    private LocalDate originalDate;


    /**
     * 最新复期
     */
    private LocalDate lastQty;


    /**
     * 收货日期
     */
    private LocalDate deliveryDate;


    /**
     * 物料编号,物料名称,颜色,后整理,功能性,阶段汇总
     */
    private String combinationSummary;


    @TableLogic
    private Boolean delFlag;
}
