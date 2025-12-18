package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 订单系数VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "新增订单系数VO")
@AllArgsConstructor
@NoArgsConstructor
public class OrderLevelPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号", required = true)
    private String tenantId;

    @Schema(description = "数量起", required = true)
    @NotNull(message = "数量起不能为空")
    private Integer orderNumberBegin;

    @Schema(description = "数量止")
    private Integer orderNumberEnd;

    @Schema(description = "订单系数", required = true)
    @NotNull(message = "订单系数不能为空")
    private BigDecimal orderLevel;

    @Schema(description = "品牌Id")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "工段Id")
    private String workshopId;

    @Schema(description = "工段ID列表")
    private List<String> workshopIdList;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "备注", required = true)
    private String memo;

    @Schema(description = "创建人", required = true)
    private String creator;

    @Schema(description = "修改人", required = true)
    private String updater;

}
