package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 封样品检DTO
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PrePlanInspectViewDto implements Serializable {

    @Serial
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
     * 产前任务主键
     */
    private String preJobId;

    /**
     * 检验单号
     */
    private String inspectNo;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;

    /**
     * 品牌-name
     */
    private String brandName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 内检结果(0-待检测,1-合格,2-不合格)
     */
    private Byte internalInspecResult;


    /**
     * 内检结果中文
     */
    private String internalInspecResultName;

    /**
     * 内检日期
     */
    private LocalDateTime internalInspecDate;

    /**
     * 内检人
     */
    private String internalInspecPerson;

    /**
     * 内检人名称
     */
    private String internalInspecPersonName;

    /**
     * 内检备注
     */
    private String internalInspecMemo;

    /**
     * 外检结果(0-待检测,1-合格,2-不合格)
     */
    private Byte externalInspecResult;

    /**
     * 外检结果中文
     */
    private String externalInspecResultName;


    /**
     * 外检日期
     */
    private LocalDateTime externalInspecDate;

    /**
     * 外检人
     */
    private String externalInspecPerson;

    /**
     * 外检人名称
     */
    private String externalInspecPersonName;

    /**
     * 外检备注
     */
    private String externalInspecMemo;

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
     * 内检附件
     */
    private List<String> internalInspecFileUrl;

    /**
     * 外检附件
     */
    private List<String> externalInspecFileUrl;

    /**
     * 检验任务状态(0-准备中,1-进行中)
     * */
    private Integer inspectJobStatus;


    /**
     * 任务单号
     */
    private String jobNo;

    /**
     * 任务类型(0:封样|1:产前样)
     */
    private String taskTypeName;

    /**
     * 尺码数量
     */
    private String taskSizeNumbers;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;
}
