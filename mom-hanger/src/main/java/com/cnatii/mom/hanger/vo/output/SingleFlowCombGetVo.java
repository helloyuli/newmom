package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 组合裁片上架单件流VO
 * </p>
 *
 * @author csy
 * @since 2023-11-29
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "组合裁片上架单件流VO")
public class SingleFlowCombGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "当日已完成数量")
    private Integer todayFinishedNum;

    @Schema(description = "当前包剩余未上架数量")
    private Integer leaveNum;

    @Schema(description = "当前包总数量")
    private Integer totalNum;

    @Schema(description = "当前包顺序号")
    private Integer nextId;

    @Schema(description = "当前包包号")
    private String pgNumber;

    //@Schema(description = "当前包单件流集合")
    //private List<SingleFlowGetVo> singleFlowGetVoList;
}
