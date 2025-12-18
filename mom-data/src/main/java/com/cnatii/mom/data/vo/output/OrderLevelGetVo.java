package com.cnatii.mom.data.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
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
@Schema(description = "订单系数VO")
@AllArgsConstructor
@NoArgsConstructor
public class OrderLevelGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "订单系数主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "数量起")
    private Integer orderNumberBegin;

    @Schema(description = "数量止")
    private Integer orderNumberEnd;

    @Schema(description = "订单系数")
    private BigDecimal orderLevel;

    @Schema(description = "品牌Id")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "工段Id")
    private String workshopId;

    @Schema(description = "工段Id列表")
    private List<String> workshopIdList;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人名称")
    private String updateName;
}
