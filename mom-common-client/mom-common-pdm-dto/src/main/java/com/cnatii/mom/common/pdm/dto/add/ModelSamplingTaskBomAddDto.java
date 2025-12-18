package com.cnatii.mom.common.pdm.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 开发订单打样物料数据DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-08
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelSamplingTaskBomAddDto implements Serializable {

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
     * 租户号
     */
    private String tenantId;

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
     * 面料功能性
     */
    private String fabricFunctionality;

    /**
     * 后整理
     */
    private String fabricFinish;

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
     * 品牌ID
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 针织或织造代码
     */
    private String knitWovenCode;

    /**
     * 针织或织造名称
     */
    private String knitWovenName;
}
