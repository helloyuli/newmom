package com.cnatii.mom.common.crop.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁剪班组分配DTO
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ClassMeteViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String itemColour;

    /**
     * 数量
     */
    private Integer number;

    /**
     * 裁剪计划id
     */
    private String cropPlanId;

    /**
     * 裁剪计划单号
     */
    private String cropPlanNo;

    /**
     * 裁次数量
     */
    private Integer cropNumber;

    /**
     * 上市时间
     */
    private LocalDateTime launchTime;

    /**
     * 裁片需求时间
     */
    private LocalDateTime cropNeedTime;

    /**
     * 状态:0待分配,1已分配
     */
    private Byte status;

    private String statusName;

    /**
     * 部门主键
     */
    private String deptId;

    /**
     * 部门名字
     */
    private String deptName;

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


    private String styleClassifyName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailName;
}
