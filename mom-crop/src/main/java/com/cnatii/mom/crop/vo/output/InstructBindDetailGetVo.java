package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 顺序号以及对应的件数	VO
 * </p>
 *
 * @author fyname
 * @since 2023-12-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "顺序号以及对应的件数VO")
public class InstructBindDetailGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "拉布记录主键")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "裁剪任务单主键")
    private String instructFormId;

    @Schema(description = "拉布绑定主键")
    private String instructBindId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "顺序号集合")
    private String next;

    @Schema(description = "裁次详情主键")
    private String cropPlanTimesId;

    @Schema(description = "计划层数")
    private Integer currentStorey;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "唛架配比")
    private Integer sizeMarker;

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
