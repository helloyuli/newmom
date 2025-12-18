package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 吊挂指定打站记录表VO
 * </p>
 *
 * @author csy
 * @since 2023-12-06
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂指定打站记录表VO")
public class AssignGoalQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "指定打站表主键")
    private String id;

    @Schema(description = "指定打站表主键列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "单件流ID")
    private String singleFlowId;

    @Schema(description = "单件流编码")
    private String singleFlowCode;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "吊挂衣架表主键")
    private String carrierId;

    @Schema(description = "衣架编号")
    private String carrierCode;

    @Schema(description = "衣架对应产线ID")
    private String lineId;

    @Schema(description = "衣架对应产线编码")
    private String lineCode;

    @Schema(description = "衣架对应产线名称")
    private String lineName;

    @Schema(description = "衣架对应当前站位ID")
    private String currentStationId;

    @Schema(description = "衣架对应当前站位编码")
    private String currentStationCode;

    @Schema(description = "衣架对应当前站位名称")
    private String currentStationName;

    @Schema(description = "指定打站目标站位ID")
    private String goalStationId;

    @Schema(description = "指定打站目标站位编码")
    private String goalStationCode;

    @Schema(description = "指定打站目标站位名称")
    private String goalStationName;

    @Schema(description = "完成状态(0未完成,1已完成)")
    private Integer finishStatus;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间区间")
    private List<String> createTimeList;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
