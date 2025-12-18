package com.cnatii.mom.hanger.vo.output;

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
public class OverhaulGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "吊挂检修主键")
    private String id;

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

    @Schema(description = "检修类型Name")
    private String overhaulTypeName;

    @Schema(description = "检修状态(0:瑕疵|默认1:合格)")
    private Boolean overhaulStatus;

    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "产线Name")
    private String lineName;

    @Schema(description = "检修站位ID")
    private String stationId;

    @Schema(description = "检修站位编码")
    private String stationCode;

    @Schema(description = "检修站位名称")
    private String stationName;

    @Schema(description = "检修是否完成(0:否|1:是|2:废弃)")
    private Integer finishStatus;

    @Schema(description = "检修完成状态")
    private String finishStatusName;

    @Schema(description = "检修疵点项数量")
    private Integer flawNum;

    @Schema(description = "检修疵点工序数量")
    private Integer processNum;

    @Schema(description = "检修次数(单件流检修次数)")
    private Integer overhaulNum;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "颜色")
    private String color;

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

    @Schema(description = "产线类型: 1线内, 2线外")
    private Integer lineType;

    @Schema(description = "产线类型Name")
    private String lineTypeName;


}
