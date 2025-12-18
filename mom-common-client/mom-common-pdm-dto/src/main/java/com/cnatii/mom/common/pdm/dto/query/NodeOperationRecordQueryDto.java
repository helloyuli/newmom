package com.cnatii.mom.common.pdm.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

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
public class NodeOperationRecordQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 打样任务id
     */
    private String sampleingTaskId;

    /**
     * 打样任务id集合
     */
    private List<String> sampleingTaskIdList;


    /**
     * 款式色组id
     */
    private String colorGroupId;

    /**
     * 款式色组id集合
     */
    private List<String> colorGroupIdList;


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
     * 流程配置id
     */
    private List<String> taskProocessIdList;

    /**
     * 流程配置节点名称
     */
    private String taskProcessName;


    /**
     * 完成时间
     */
    private LocalDateTime completionTime;

    /**
     * 开始完成时间
     */
    private LocalDateTime startCompletionTime;

    /**
     * 结束完成时间
     */
    private LocalDateTime endCompletionTime;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 款式主键
     */
    private String modelId;


//    /**
//     * 基础数据流程配置表Id
//     */
//    private String dataProcessConfigId;
}
