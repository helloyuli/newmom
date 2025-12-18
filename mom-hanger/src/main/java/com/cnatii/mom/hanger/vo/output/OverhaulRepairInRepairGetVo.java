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
public class OverhaulRepairInRepairGetVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "返回站位")
    private String stationCode;

    @Schema(description = "返回站位工序")
    private String processLibName;

    @Schema(description = "当前衣架编号")
    private String carrierCode;

    @Schema(description = "已返修工序")
    private List<OverhaulProcessGetVo> doneOverhaulProcessGetVos;

    @Schema(description = "未返修工序")
    private List<OverhaulProcessGetVo> willDoOverhaulProcessGetVos;
}
