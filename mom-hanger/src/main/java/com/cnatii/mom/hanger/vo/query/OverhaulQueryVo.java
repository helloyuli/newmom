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
 * 吊挂检修表VO
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂检修表VO")
public class OverhaulQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "吊挂检修主键")
    private String id;

    @Schema(description = "吊挂检修主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "单件流ID")
    private String singleFlowId;

    @Schema(description = "单件流编码")
    private String singleFlowCode;

    @Schema(description = "衣架编号")
    private String carrierCode;

    @Schema(description = "检修类型(1:组检|2:返修:3:终检)")
    private Integer overhaulType;

    @Schema(description = "检修状态(0:瑕疵|默认1:合格)")
    private Boolean overhaulStatus;

    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "检修站位ID")
    private String stationId;

    @Schema(description = "检修站位编码")
    private String stationCode;

    @Schema(description = "检修站位名称")
    private String stationName;

    @Schema(description = "检修是否完成(0:否|1:是|2:废弃)")
    private Integer finishStatus;

    @Schema(description = "检修疵点项数量")
    private Integer flawNum;

    @Schema(description = "检修疵点工序数量")
    private Integer processNum;

    @Schema(description = "检修次数(单件流检修次数)")
    private Integer overhaulNum;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
