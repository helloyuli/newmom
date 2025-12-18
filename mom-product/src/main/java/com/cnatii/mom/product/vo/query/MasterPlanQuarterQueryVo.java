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
 * 主计划-季度计划VO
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
@Schema(description = "主计划-季度计划VO")
public class MasterPlanQuarterQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主计划表主键id")
    private String id;

    @Schema(description = "主计划表主键id列表")
    private List<String> idList;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "款式code")
    private String likeModelCode;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;


    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "品类ID-code")
    private String styleClassifyId;

    @Schema(description = "班组主键")
    private String teamId;

    @Schema(description = "计划状态(1-待排产 2-排产中 3-已排产)")
    private Integer planStatus;
}
