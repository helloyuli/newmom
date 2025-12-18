package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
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
 * 打样任务-色组节点操作记录VO
 * </p>
 *
 * @author lfh
 * @since 2025-02-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "打样任务-色组节点操作记录VO")
public class NodeOperationRecordGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    @Schema(description = "款式色组id")
    private String colorGroupId;

    @Schema(description = "货号")
    private String colourArticleNo;

    @Schema(description = "色组名称")
    private String colorGroupName;

    @Schema(description = "流程配置id")
    private String taskProocessId;

    @Schema(description = "流程配置节点名称")
    private String taskProcessName;

    @Schema(description = "完成时间")
    private LocalDateTime completionTime;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
