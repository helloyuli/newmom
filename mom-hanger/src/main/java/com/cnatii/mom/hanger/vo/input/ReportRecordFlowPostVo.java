package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 线外单件流报工表VO
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增线外单件流报工表VO")
public class ReportRecordFlowPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "派工主键")
    private String dispatchId;

    @Schema(description = "工序编码")
    private String processCode;

    @Schema(description = "报工数量")
    private Integer reportNum;

    @Schema(description = "检验类型(1-组检,2-总检)")
    private Integer checkType;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "可报工数量")
    private Integer allowReportNum;

}
