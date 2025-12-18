package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 裁剪检验VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪检验VO")
public class InspectPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "检验类型:1裁片检验,2印绣花检验")
    @NotNull(message = "检验类型不能为空")
    private Byte type;


    @Schema(description = "裁片验片提交类型:0-正常提交,1-完工提交")
    private Boolean submitCompleteType;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款式基础信息颜色主键")
    private String modelColourGroupId;

    @Schema(description = "色域信息")
    private String colourDetails;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "包次id")
    //@NotBlank(message = "包次id不能为空")
    private String instructFormPrintId;

    @Schema(description = "包id")
    //@NotEmpty(message = "包id不能为空")
    private List<@NotBlank(message = "包id不能为空") String> bagIdList;

    @Schema(description = "换片编号")
    private String inspectSn;

    @Schema(description = "状态:0未换片,1已换片")
    private Byte status;

    @Schema(description = "工段主键")
    private String workshopId;

    @Schema(description = "检验项目")
    //@NotEmpty(message = "检验项目不能为空")
    private List<InspectRelationPostVo> inspectRelationList;

    @Schema(description = "裁片车ID")
    private String carId;

    @Schema(description = "裁片车编号")
    private String carCode;

    @Schema(description = "区域ID")
    private String regId;

    @Schema(description = "库位ID")
    private String locationId;


    @Schema(description = "裁剪指令单主键")
    private String productInstructCropId;

    @Schema(description = "裁剪任务单id")
    private String instructFormMarkerPropId;
}
