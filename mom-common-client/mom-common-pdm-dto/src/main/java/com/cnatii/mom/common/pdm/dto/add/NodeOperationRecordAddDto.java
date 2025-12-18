package com.cnatii.mom.common.pdm.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 打样任务-色组节点操作记录DTO
 * </p>
 *
 * @author lfh
 * @since 2025-02-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class NodeOperationRecordAddDto implements Serializable {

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
     * 租户号
     */
    private String tenantId;

    /**
     * 打样任务id
     */
    private String sampleingTaskId;

    /**
     * 款式色组id
     */
    private String colorGroupId;

    /**
     * 货号
     */
    private String colourArticleNo;

    /**
     * 色组名称
     */
    private String colorGroupName;

    /**
     * 流程配置id
     */
    private String taskProocessId;

    /**
     * 流程配置节点名称
     */
    private String taskProcessName;

    /**
     * 完成时间
     */
    private LocalDateTime completionTime;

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
     * 当前流程节点
     */
    private String currentProcessNode;

    /**
     * 当前流程节点名称
     */
    private String currentProcessNodeName;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 基础数据流程配置表Id
     */
    private String dataProcessConfigId;

}
