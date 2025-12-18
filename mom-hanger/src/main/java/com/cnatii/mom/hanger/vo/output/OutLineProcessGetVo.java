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
 * 检修衣架号对应工序VO
 * </p>
 *
 * @author liyang
 * @since 2023-12-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "检修衣架号对应线外工序VO")
public class OutLineProcessGetVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "工序ID")
    private String processLibId;

    @Schema(description = "工序编码")
    private String processLibCode;

    @Schema(description = "工序名称")
    private String processLibName;

    @Schema(description = "是否检修完成")
    private Boolean finishStatus;

    @Schema(description = "检修疵点记录")
    private List<OverhaulFlawGetVo> overhaulFlawList;
}
