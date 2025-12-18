package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 检修衣架号对应工序VO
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
@Schema(description = "检修衣架号对应工序VO")
public class OverhaulProcessGetVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "工序ID")
    private String processLibId;

    @Schema(description = "工序编码")
    private String processLibCode;

    @Schema(description = "工序名称")
    private String processLibName;

    @Schema(description = "是否检修完成")
    private Boolean finishStatus;

    @Schema(description = "站位编码")
    private String stationCode;

    @Schema(description = "检修疵点ID")
    private String flawId;

    @Schema(description = "产线类型: 1线内, 2线外")
    private Integer lineType;

}
