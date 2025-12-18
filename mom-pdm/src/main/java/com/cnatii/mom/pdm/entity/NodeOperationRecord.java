package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 打样任务-色组节点操作记录
 * </p>
 *
 * @author lfh
 * @since 2025-02-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class NodeOperationRecord extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
     * 款式主键
     */
    private String modelId;


//    /**
//     * 基础数据流程配置表Id
//     */
//    private String dataProcessConfigId;
}
