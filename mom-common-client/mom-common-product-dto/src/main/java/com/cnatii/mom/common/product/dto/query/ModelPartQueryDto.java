package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
public class ModelPartQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 应用授权主键
     */
    private String id;

    /**
     * 应用授权主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;
    /**
     * 款式基础信息主键
     */
    private String neModelId;


    /**
     * 款式主键列表
     * */
    private List<String> modelIdList;

    /**
     * 部位code
     */
    private String partCode;
    private List<String> partCodeList;
    /**
     * 精准匹配
     */
    private String eqPartCode;

    /**
     * 部位名称
     */
    private String partName;
    /**
     * 精准匹配
     */
    private String eqPartName;


    /**
     * 分包数量
     */
    private Integer itemNumber;

    /**
     * 对应布料名称
     */
    private String materialName;
    /**
     * 精准匹配
     */
    private String eqMaterialName;

    /**
     * 基础数据物料主键
     */
    private String materialId;
    /**
     * 精准匹配
     */
    private String eqMaterialId;

    /**
     * 物料中类分类id
     */
    private String midCategory;
    /**
     * 精准匹配
     */
    private String eqMidCategory;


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
    /**
     * 精准匹配
     */
    private String eqCustomerId;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 生成菲票状态 0-否  1-是  默认是
     */
    private Boolean generatePrintStatus;

    /**
     * 裁片名称-模糊查询
     */
    @QueryWrapperConfig(field = "part_name",queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likePartName;

    /**
     * 小包生成菲票状态 0-否  1-是
     */
    private Boolean minGeneratePrintStatus;



    /**
     * 大包生成菲票状态 0-否  1-是
     */
    private Boolean maxGeneratePrintStatus;

    /**
     * (模糊查询)裁片货号
     */
    private String likeArticleNo;

    /**
     * 裁片货号
     */
    private String articleNo;
    /**
     * 裁片货号
     */
    private String neArticleNo;
}
