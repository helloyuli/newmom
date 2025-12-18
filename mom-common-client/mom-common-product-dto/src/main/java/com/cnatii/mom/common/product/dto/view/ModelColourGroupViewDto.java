package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式基础信息-关联色域DTO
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
public class ModelColourGroupViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 应用授权主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 色域货号
     */
    private String colourArticleNo;

    /**
     * 主身布种代码
     * 非套装默认A,只有A,套装根据BOM的使用部位判断哪些是主身
     */
    private String indexPartCode;

    /**
     * 老的套装货号
     */
    private String oldArticleNo;

    /**
     * 套装标识
     */
    private String suit;

    /**
     * 色域信息
     */
    private String colourDetails;

    /**
     * 色域-字典表详情-code
     */
    private String colourDictionaryDetailCode;
    /**
     * 色域-字典表详情-name
     */
    private String colourDictionaryDetailName;

    /**
     * 色域信息排序
     */
    private Integer sort;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 货号别名
     */
    private String articleNoAlias;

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
     * 双周计划排序
     */
    private Integer biweeklySort;

    /**
     * 是否存在生产中人机的状态
     */
    private Integer productRankFlag;

    /**
     * 备注
     */
    private String remark;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品牌id
     */
    private String brandName;

    /**
     * 季度
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段
     */
    private String stageDictionaryDetailName;

    /**
     * fob价格
     */
    private BigDecimal fobPrice;

    /**
     * 是否置灰的标志
     */
    private Boolean disabled;

    /**
     * 预计面料到厂时间
     */
    private LocalDate fabricPlanFinishTime;

    /**
     * 预计辅料到厂时间
     */
    private LocalDate accessoriesPlanFinishTime;
    /**
     * 预计印花回期时间
     */
    private LocalDate expectedPrintingTime;

    /**
     * bom列表
     */
    private List<ModelBomViewDto> bomList;

    /**
     * 面料备注
     */
    private String fabricRemarks;

    /**
     * 辅料备注
     */
    private String auxiliaryMaterialRemarks;


    /**
     * 上线时间
     */
    private LocalDate releaseTime;
}
