package com.cnatii.mom.data.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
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
 * 品牌订单标准比例表VO
 * </p>
 *
 * @author lfh
 * @since 2025-04-03
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "品牌订单标准比例表VO")
public class BrandStandardRatioQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "标准比例表主键")
    private String id;

    @Schema(description = "标准比例表主键列表")
    private List<String> idList;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "品牌id")
    private String brandId;

    @Schema(description = "工段id")
    private String workshopId;

    @Schema(description = "品牌大类")
    private String brandCategories;

    @Schema(description = "订单数大于等于")
    private BigDecimal minOrderNum;

    @Schema(description = "订单数小于")
    private BigDecimal maxOrderNum;

    @Schema(description = "标准比例值")
    private BigDecimal standardRatio;

    @Schema(description = "订单类别")
    private String orderCategory;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
