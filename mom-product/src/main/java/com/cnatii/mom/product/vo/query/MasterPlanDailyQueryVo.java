package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 主计划-日计划VO
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "主计划-日计划VO")
public class MasterPlanDailyQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主计划表主键id")
    private String id;

    @Schema(description = "主计划表主键id列表")
    private List<String> idList;

    @Schema(description = "款式code")
    private String likeModelCode;

    @Schema(description = "班组主键")
    private String teamId;

    @Schema(description = "计划日期")
    private List<String> planDateList;

}
