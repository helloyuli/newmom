package com.cnatii.mom.crop.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 菲票打印卷包绑定表VO
 * </p>
 *
 * @author hcy
 * @since 2024-03-23
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "菲票打印卷包绑定表VO")
public class InstructFormClothBindQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;
    private String id;

    @Schema(description = "列表")
    private List<String> idList;
    private String tenantId;

    @Schema(description = "裁剪任务id")
    private String instructFormId;

    @Schema(description = "关联拉布详情主键")
    private String instructSpreaderDetailId;

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "裁剪计划裁次主键")
    private String cropPlanTimesId;

    @Schema(description = "床次")
    private Integer bedNumber;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "顺序号")
    private Integer nextId;

    @Schema(description = "件数")
    private Integer number;

    @Schema(description = "包次")
    private String piecesCopy;

    @Schema(description = "件份")
    private String pgNumber;

    @Schema(description = "菲票编号")
    private String code;


}
