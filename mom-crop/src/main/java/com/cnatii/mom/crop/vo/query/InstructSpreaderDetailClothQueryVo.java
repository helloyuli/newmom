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
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 拉布记录卷包明细表VO
 * </p>
 *
 * @author hcy
 * @since 2024-01-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "拉布记录卷包明细表VO")
public class InstructSpreaderDetailClothQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "拉布记录卷包明细主键")
    private String id;

    @Schema(description = "拉布记录卷包明细主键列表")
    private List<String> idList;
    private String tenantId;

    @Schema(description = "关联拉布详情主键")
    private String instructSpreaderDetailId;

    @Schema(description = "关联拉布详情主键列表")
    private List<String> instructSpreaderDetailIdList;

    @Schema(description = "裁剪任务单分配id")
    private String cropInstructFormAllocationId;

    @Schema(description = "裁剪任务单主键")
    private String instructFormId;

    @Schema(description = "床次")
    private Integer bedNumber;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "唛架配比")
    private Integer sizeMarker;

    @Schema(description = "裁剪任务单主表id")
    private String cropInstructFormMarkerPropId;

    @Schema(description = "裁剪任务单床次主表id")
    private String cropInstructFormBedId;
}
