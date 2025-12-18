package com.cnatii.mom.wms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.cnatii.mom.common.wms.dto.add.FabricPickingDetailAddDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 面料领料单
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class FabricPicking extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 面料领料单主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 裁剪指令单主键
     */
    private String instructFormId;

    /**
     * 领料单号
     */
    private String pickingNumber;

    /**
     * 出库类型: 1面料领料单
     */
    private Integer outType;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 颜色
     */
    private String color;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 1 自动，0 手动
     */
    private Integer orderFrom;

    /**
     * 裁剪计划主键
     */
    private String cropPlanId;

    /**
     * 裁剪单号
     */
    private String cropCode;
    /**
     * 裁次  裁次是裁剪指令单的
     */
    private Integer cropTimes;

    /**
     * 裁剪计划裁次表主键
     */
    private String cropPlanTimesId;


    /**
     * 裁剪流水id
     */
    private Integer flowingId;

    /**
     * 状态 1正在发货，0未发货，2已发货
     */
    private Integer status;

    /**
     * 应用码
     */
    private BigDecimal appNumber;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 领料单明细
     */
    @TableField(exist = false)
    private List<FabricPickingDetailAddDto> fabricPickingDetailAddDtoList;


    /**
     * 尺码/顺序号(5xl:1-50)
     */
    private String sizeOrderNum;

    /**
     * 领料单汇总主表主键
     */
    private String fabricPickingHeaderId;
}
