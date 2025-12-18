package com.cnatii.mom.common.product.dto.add;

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
public class ModelColourGroupAddDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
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
     * 创建人名称
     */
    private String createName;

    /**
     * 色域-字典表详情-name
     */
    private String colourDictionaryDetailName;

    /**
     * 色域-字典表详情-code
     */
    private String colourDictionaryDetailCode;

    /**
     * 货号别名
     */
    private String articleNoAlias;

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
     * 备注
     */
    private String remark;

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

}
