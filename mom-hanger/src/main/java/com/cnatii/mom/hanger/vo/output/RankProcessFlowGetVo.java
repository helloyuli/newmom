package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 人机排位工序流VO
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "人机排位工序流VO")
public class RankProcessFlowGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "部件主键")
    private String componentId;

    @Schema(description = "部件代码")
    private String componentCode;

    @Schema(description = "部件名称")
    private String componentName;

    @Schema(description = "工序主键")
    private String processId;

    @Schema(description = "工序code")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "标准工时")
    private Integer standTime;

    @Schema(description = "排单时间")
    private Integer leadTime;

    @Schema(description = "设备主键")
    private String workshopId;

    @Schema(description = "设备名称")
    private String workshopName;

    @Schema(description = "工序顺序号")
    private Integer sortNum;

    @Schema(description = "产线类型")
    private Byte lineType;

    @Schema(description = "下道工序所属部件")
    private String nextComponentProcessId;

    @Schema(description = "下道工序主键")
    private String nextProcessId;

    @Schema(description = "上道工序所属部件主键以及工序主键(部件主键-工序主键,部件主键-工序主键)")
    private String beforeProcessIdStr;

    @Schema(description = "人机排位主键")
    private String rankId;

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

    @Schema(description = "回流标志(0-不回流,1-回流)")
    private Integer reflowFlag;

    @Schema(description = "回流标志中文")
    private String reflowFlagName;

    @Schema(description = "是否停用标志(1-启用,0-停用)")
    private Integer disableFlag;

    @Schema(description = "前端所需动态显示颜色字段")
    private Integer rowColorType;

    @Schema(description = "是否为关键工序(0-否,1-是)")
    private Integer importantProcessFlag;

    @Schema(description = "派工人员列表")
    private List<DispatchProcessPersonGetVo> personList;

    @Schema(description = "工序已报工的数量")
    private Integer alreadyReportNum;

    @Schema(description = "允许报工数量")
    private Integer allowReportNum;

    @Schema(description = "报工数量")
    private Integer reportNum;

    @Schema(description = "报工人主键")
    private String dispatchUserId;

    @Schema(description = "报工人名称")
    private String dispatchUserName;

    @Schema(description = "默认的关键工序标识(0-否，1-是)")
    private Integer defaultImportantProcessFlag;

    @Schema(description = "冗余班组名称")
    private String deptName;

    @Schema(description = "冗余颜色")
    private String color;
}
