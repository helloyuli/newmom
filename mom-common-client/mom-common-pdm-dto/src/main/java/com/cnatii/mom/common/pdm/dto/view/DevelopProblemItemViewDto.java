package com.cnatii.mom.common.pdm.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 开发问题汇总明细表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DevelopProblemItemViewDto implements Serializable {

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
     * 开发问题汇总主表主键
     */
    private String developProblemId;

    /**
     * 基础数据流程配置表Id
     */
    private String dataProcessConfigId;

    /**
     * 流程名称
     */
    private String processName;

    /**
     * 问题描述
     */
    private String problemDescribe;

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
     * 问题分类代码
     */
    private String problemReasonCode;

    /**
     * 问题分类名称
     * */
    private String problemReasonName;

    /**
     * 阶段
     */
    private String stageCode;

    /**
     * 季度
     */
    private String quarterCode;
}
