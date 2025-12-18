package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 工艺路线表VO
 * </p>
 *
 * @author dsj
 * @since 2025-06-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工艺路线表VO")
public class ProcessRouteQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键id")
    private String id;

    @Schema(description = "主键id列表")
    private List<String> idList;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "款式主键列表")
    private List<String> modelIdList;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "工厂code")
    private String factoryCode;

    @Schema(description = "工序")
    private String processes;

    @Schema(description = "控制码")
    private String controlCode;

    @Schema(description = "工作中心")
    private String workCenter;

    @Schema(description = "标准文本码")
    private String standardText;

    @Schema(description = "工序描述")
    private String processDes;

    @Schema(description = "外发净价")
    private BigDecimal priceOut;

    @Schema(description = "基本数量")
    private BigDecimal basicNumber;

    @Schema(description = "标准工时")
    private BigDecimal standTime;

    @Schema(description = "单位/分钟")
    private String unitMin;

    @Schema(description = "评估工时")
    private BigDecimal evaluateTime;

    @Schema(description = "评估工时单位/分钟")
    private String evaluateTimeUnit;

    @Schema(description = "计件工价")
    private BigDecimal pieceRate;

    @Schema(description = "单位/块")
    private String unitPiece;

    @Schema(description = "制造费用")
    private BigDecimal manufactureCost;

    @Schema(description = "制造费用单位/块")
    private String costUnit;

    @Schema(description = "外发物料组")
    private String materialsOut;

    @Schema(description = "外发成本要素")
    private String costElementsOut;

    @Schema(description = "外发供应商")
    private String suppliersOut;

    @Schema(description = "创建者id")
    private String creater;

    @Schema(description = "创建者姓名")
    private String createrName;

    @Schema(description = "修改者id")
    private String updater;

    @Schema(description = "修改者名称")
    private String updaterName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
