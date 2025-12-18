package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 检修衣架号对应单件流VO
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
@Schema(description = "检修衣架号对应单件流VO")
public class OverhaulSingleFlowGetVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "单件流主键")
    private String singleFlowId;

    @Schema(description = "单件流编号")
    private String singleFlowCode;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "当前衣架编号")
    private String carrierCode;

    @Schema(description = "单件流对应工序")
    private List<OverhaulProcessGetVo> overhaulProcessGetVos;

    @Schema(description = "线外对应工序")
    private List<OutLineProcessGetVo> outLineProcessGetVos;
}
