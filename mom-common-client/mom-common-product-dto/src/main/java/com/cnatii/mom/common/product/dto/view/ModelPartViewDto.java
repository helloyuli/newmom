package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式基础信息-部位表DTO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelPartViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 应用授权主键
     */
    private String id;

    /**
     * key
     */
    private String key;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;


    /**
     * 裁片部位code
     */
    private String partCode;

    /**
     * 裁片部位名称
     */
    private String partName;


    /**
     * 分包数量
     */
    private Integer itemNumber;

    /**
     * 大包分包数量
     */
    private Integer maxItemNumber;

    /**
     * 对应布料名称
     */
    private String materialName;

    /**
     * 基础数据物料主键
     */
    private String materialId;

    /**
     * 物料中类分类id
     */
    private String midCategory;


    /**
     * 工艺-字典表详情-code
     */
    private String craftDictionaryDetailCode;

    /**
     * 工艺-字典表详情-名称
     */
    private String craftDictionaryDetailName;

    /**
     * 供应商(基础数据-客商-类型为印绣花供应商-主键)
     */
    private String customerId;
    /**
     * 供应商name
     */
    private String customerName;


    /**
     * 基础数据工段-简称(缩写)
     */
    private String dataWorkshopAbbreviation;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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
     * 加工方案 勾选 外发印花/外发绣花   判断是否是 * N  ,拆成几个菲票数据
     * 是否需要拆分 0-否 1-是
     */
    private Boolean splitPrintStatus;

    /**
     * 拆分数量
     */
    private Integer splitQuantity;

    /**
     * 生成菲票状态 0-否  1-是  默认是
     */
    private Boolean generatePrintStatus;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 裁片数量
     */
    private Integer partNum;

    /**
     * 小包生成菲票状态 0-否  1-是
     */
    private Boolean minGeneratePrintStatus;



    /**
     * 大包生成菲票状态 0-否  1-是
     */
    private Boolean maxGeneratePrintStatus;



    /**
     * (长汀)卷包强制分包规则打印(0-否 1-是)
     */
    private Boolean clothPrintRulesStatus;


    /**
     * 裁片货号
     */
    private String articleNo;


    /**
     * 工艺和供应商
     */
    private List<ModelPartCraftAndCustomerDto> craftAndCustomerList;
}
