package com.cnatii.mom.common.product.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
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
public class PrePlanInspectModifyDto implements Serializable {

    @Serial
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
     * 内检日期
     */
    private LocalDateTime internalInspecDate;

    /**
     * 检验日期(同安)
     */
    private LocalDate taInternalInspecDate;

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
     * 0-内检,1-外检
     */
    private Integer sign;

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
}
