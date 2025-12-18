package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
public class NodeOperationRecordQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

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

    @Schema(description = "完成时间")
    private LocalDateTime completionTime;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;


    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "基础数据流程配置表Id")
    private String dataProcessConfigId;



    @Schema(description = "面料或辅料状态(0:面料 1:辅料)")
    private Boolean fabricOrAccessoriesStatus;



}
