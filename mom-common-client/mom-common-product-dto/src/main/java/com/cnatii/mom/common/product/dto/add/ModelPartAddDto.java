package com.cnatii.mom.common.product.dto.add;

import com.cnatii.mom.common.product.dto.view.ModelPartCraftAndCustomerDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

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
public class ModelPartAddDto implements Serializable {

    private static final long serialVersionUID = 1L;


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
     * 生成菲票状态 0-否  1-是  默认是
     */
    private Boolean generatePrintStatus = true;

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
