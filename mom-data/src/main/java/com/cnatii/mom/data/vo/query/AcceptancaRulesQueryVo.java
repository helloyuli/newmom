package com.cnatii.mom.data.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 仓储允收规则VO
 * </p>
 *
 * @author lfh
 * @since 2024-07-05
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "仓储允收规则VO")
public class AcceptancaRulesQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "仓储允收规则主键")
    private String id;

    @Schema(description = "仓储允收规则主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "物料档案主键")
    private String materialId;

    @Schema(description = "订单数量大于等于")
    private BigDecimal orderQuantityGeEt;

    @Schema(description = "订单数量小于")
    private BigDecimal orderQuantityLt;

    @Schema(description = "计量单位主键")
    private String unitId;

    @Schema(description = "固定值")
    private BigDecimal fixedValue;

    @Schema(description = "接收范围(%)")
    private BigDecimal receivingRange;

    @Schema(description = "不超过")
    private BigDecimal notMoreThan;

    @Schema(description = "是否启用(1-启用,0-禁用)")
    private Boolean enebleFlag;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "物料分类列表")
    private List<String> categoryList;

    @Schema(description = "单位名称")
    private String unitName;
}
