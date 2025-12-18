package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDate;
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
 * 封样物料管理
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PreSampleMaterialManagement extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 产前任务主键
     */
    private String preJobId;


    /**
     * 款式bomid
     */
    private String modelBomId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 部位代码
     */
    private String partCode;


    /**
     * 使用部位
     */
    private String usedPart;


    /**
     * 物料类型
     */
    private String materialType;


    /**
     * 物料编码(基础数据-物料code)
     */
    private String materialCode;


    /**
     * 物料名称(基础数据-物料name)
     */
    private String materialName;


    /**
     * 物料颜色
     */
    private String materialColor;


    /**
     * 单件用量
     */
    private String oneAmountUsed;


    /**
     * 每色组用量
     */
    private String colorGroupUsed;


    /**
     * 指定缸号
     */
    private String specifyCylinderNumber;


    /**
     * 编辑日期(指定缸号编辑最新时间)
     */
    private LocalDateTime specifyCylinderNumberEditTime;


    /**
     * 预计来料时间
     */
    private LocalDate expectedDeliveryDate;


    /**
     * 编辑日期(预计来料时间编辑最新时间)
     */
    private LocalDateTime expectedDeliveryDateEditTime;


    /**
     * 到料时间
     */
    private LocalDate deliveryDate;


    /**
     * 编辑日期(到料时间编辑最新时间)
     */
    private LocalDateTime deliveryDateEditTime;


    /**
     * 单位
     */
    private String unit;


    /**
     * 用量
     */
    private BigDecimal amountUsed;

    /**
     * 发料时间
     */
    private LocalDate issueDeliveryDate;

    /**
     * 封样单件用量
     */
    private BigDecimal sealedSampleAmountUsed;

    /**
     * 封样单件用量单位
     */
    private String sealedUnit;

    /**
     * 印绣花检测
     */
    private String embroideryDetection;

    /**
     * 备注
     */
    private String memo;

}
