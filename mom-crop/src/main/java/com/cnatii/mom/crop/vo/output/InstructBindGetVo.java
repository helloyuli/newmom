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
 * 裁剪拉布菲票B布种绑定记录VO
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
@Schema(description = "裁剪拉布菲票B布种绑定记录VO")
public class InstructBindGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "拉布记录主键")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "裁剪任务单主键")
    private String instructFormId;

    @Schema(description = "裁剪计划主键")
    private String cropPlanId;

    @Schema(description = "裁剪计划裁次表主键")
    private String cropPlanTimesId;

    @Schema(description = "拉布主键")
    private String spreaderDetailId;

    @Schema(description = "拉布床次")
    private Integer bedNum;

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
