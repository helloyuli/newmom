package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 款式基础信息-部位表
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelPart extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 款式基础信息-部位主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
     * 物料中类分类-name
     */
    private String midCategoryName;


    /**
     * 工艺-字典表详情-code
     */
    private String craftDictionaryDetailCode;

    /**
     * 工艺-字典表详情-name
     */
    private String craftDictionaryDetailName;


    /**
     * 供应商(基础数据-客商-类型为印绣花供应商-主键)
     */
    private String customerId;
    private String customerName;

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
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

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
}
