package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 订单时效信息VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增订单时效信息VO")
public class OrderEfficiencyPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "班组定位主键")
    private String teamPositioningId;

    @Schema(description = "班组主键")
    private String lineId;

    @Schema(description = "款式品类主键")
    private String dataStyleClassifyId;

    @Schema(description = "款式品类主键集合")
    private List<String> dataStyleClassifyIdList;

    @Schema(description = "订单数量")
    @NotNull(message = "订单数量不能为空")
    private Integer orderQuantity;

    @Schema(description = "10小时计划效率")
    @NotNull(message = "订单数量不能为空")
    private BigDecimal tenHoursEfficiency;

    @Schema(description = "前端参数配置(btnStatus,rowSpan,rowKey)")
    private String frontEndParameters;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
