package com.cnatii.mom.pdm.vo.output;

import com.cnatii.mom.pdm.vo.input.DevelopProblemItemPostVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 开发问题汇总主表VO
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "开发问题汇总主表VO")
public class DevelopProblemGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "品牌id")
    private String brandId;

    @Schema(description = "品牌name")
    private String brandName;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "季度-name")
    private String quarterName;

    @Schema(description = "季度-code")
    private String quarterCode;

    @Schema(description = "阶段-name")
    private String stageName;

    @Schema(description = "阶段-code")
    private String stageCode;

    @Schema(description = "复版次数")
    private Integer reproduceTimes;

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

    @Schema(description = "列表回显对象")
    private transient List<DevelopProblemGetVo> modelModelViewDtoList;

    @Schema(description = "问题开发汇总明细")
    private transient List<DevelopProblemItemGetVo> developProblemItemList;

}
