package com.cnatii.mom.common.pdm.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * pdm物料档案DTO
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MaterialModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 物料档案主键
     */
    private String id;

    /**
     * 租户主键
     */
    private String tenantId;

    /**
     * 物料id
     */
    private String dataMaterialId;

    /**
     * 物料代码
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 供应商主键
     */
    private String customerId;

    /**
     * 供应商名称
     */
    private String customerName;

    /**
     * 颜色
     */
    private String color;

    /**
     * 库存数量
     */
    private Integer inventoryNumber;

    /**
     * 计量单位
     */
    private String unit;

    /**
     * 计量单位名称
     */
    private String unitName;

    /**
     * 采购单位
     */
    private String purchaseUnit;

    /**
     * 规格
     */
    private String specs;

    /**
     * 入库来源类型(1-采购入库 5-其他)
     */
    private Integer sourceType;

    /**
     * 大类名称
     */
    private String bigCategoryName;

    /**
     * 备注
     */
    private String memo;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 功能性
     */
    private String functionality;


    /**
     * 后整理
     */
    private String fabricFinish;


    /**
     * 阶段
     */
    private String stageDetailCode;



    /**
     * 防止查询唯一方便(用库表后期数据多方便)
     * 物料编号,物料名称,颜色,后整理,功能性,阶段汇总
     */
    private String combinationSummary;

    /**
     * 收货数量
     */
    private BigDecimal deliveryQty;


}
