package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 产前计划-尺码DTO
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PrePlanSizeViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 产前计划主键
     */
    private String planId;

    /**
     * 产前任务id
     */
    private String preJobId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String colorDetail;

    /**
     * 尺码
     */
    private String measure;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 封样数量
     */
    private Integer sealedSampleNum;

    /**
     * 培训样/技转样数量
     */
    private Integer trainingSampleNum;

    /**
     * 产前样数量
     */
    private Integer preProductSampleNum;

    /**
     * 内检数量
     */
    private Integer internalInspectNum;

    /**
     * 外检数量
     */
    private Integer externalInspectNum;

    /**
     * 汇总数量
     */
    private Integer sumNum;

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
     * 对接人名称
     * */
    private String contactPersonName;


    /**
     * 其他数量
     * */
    private Integer otherNum;

    /**
     * 备注
     * */
    private String memo;


    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 品牌-name
     */
    private String brandName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 颜色
     */
    private String color;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;


    /**
     * 任务单号
     */
    private String jobNo;

    /**
     *交期
     */
    private LocalDate deliveryDate;

    /**
     * 已报工数量
     */
    private Integer reorptCount;
}
