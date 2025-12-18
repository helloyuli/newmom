package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式工序法分析部件表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisComponentViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 款式工序分析部件表主键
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
     * 款式工序分析表主键
     */
    private String analysisId;

    /**
     * 部件主键
     */
    private String componentId;

    /**
     * 部件代码
     */
    private String componentCode;

    /**
     * 部件名称
     */
    private String componentName;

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
     * 部件做工说明
     */
    private String componentExplain;

    /**
     * 部件类型
     */
    private String componentType;

    /**
     * 款式类型
     */
    private String modelType;

    /**
     * 0：未关联工序不弹窗提醒;1：已关联工序则弹窗提醒
     */
    private Integer isShowPopups;

    /**
     * 是否展示删除按钮1：展示;0:不展示
     */
    private Integer btnsStatus;

    /**
     * 排序序号
     */
    private Integer sortNumber;
}
