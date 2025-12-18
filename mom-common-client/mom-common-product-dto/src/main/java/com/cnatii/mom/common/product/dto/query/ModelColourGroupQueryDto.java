package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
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
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelColourGroupQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 色域-字典表详情-code
     */
    private String colourDictionaryDetailCode;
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
     * 色域货号
     */
    private String colourArticleNo;

    /**
     * 色域货号(模糊)
     */
    private String likeColourArticleNo;
    /**
     * 色域货号（不等于）
     */
    private String neColourArticleNo;

    /**
     * 主身布种代码
     * 非套装默认A,只有A,套装根据BOM的使用部位判断哪些是主身
     */
    private String indexPartCode;

    private String mhColourArticleNo;
    /**
     * 老的套装货号
     */
    private String oldArticleNo;
    /**
     * 老的套装货号列表
     */
    private List<String> oldArticleNoList;

    /**
     * 套装标识单个
     */
    private String suit;


    /**
     * 套装标识单个list
     */
    private List<String> suitList;

    /**
     * 排除的货号
     */
    private String excludeColourArticleNo;

    /**
     * 色域货号
     */
    private List<String> colourArticleNoList;

    private List<String> neColourArticleNoList;


    /**
     * 排除的modelid
     */
    private String excludeModelId;
    /**
     * 款式基础信息主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;
    /**
     * 排除
     */
    private String neModelId;
    /**
     * 精准匹配
     */
    private String eqModelCode;
    /**
     * 款式id集合
     */
    private List<String> modelIdList;


    /**
     * 色域信息
     */
    private String colourDetails;


    /**
     * 色域信息排序
     */
    private Integer sort;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 双周计划排序
     */
    private Integer biweeklySort;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    @QueryWrapperConfig(ignore = true)
    private String articleNo;

    /**
     * 品牌id
     */
    private String brandId;

    /**
     * 季度
     */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段
     */
    private String stageDictionaryDetailCode;

    /**
     * 阶段不等于
     */
    private List<String> noStageDictionaryDetailCode;

    /**
     * fob价格
     */
    private BigDecimal fobPrice;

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

    /**
     * 上线开始时间
     */
    private LocalDate startReleaseTime;

    /**
     * 上线结束时间
     */
    private LocalDate endReleaseTime;

}
