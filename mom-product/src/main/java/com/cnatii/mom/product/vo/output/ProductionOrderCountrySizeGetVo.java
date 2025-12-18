package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 生产订单关联国家VO
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "生产订单关联国家尺码VO")
public class ProductionOrderCountrySizeGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
    private String id;

    /**
     * 生产订单主键
     */
    @Schema(description = "生产订单主键")
    private String productionOrderCountryId;

    /**
     * 货号(款号+色组)
     */
    @Schema(description = "货号(款号+色组)")
    private String articleNo;

    /**
     * 尺码
     */
    @Schema(description = "尺码")
    private String measures;

    /**
     * 颜色
     */
    @Schema(description = "颜色")
    private String colour;

    /**
     * 数量
     */
    @Schema(description = "数量")
    private Long number;

    /**
     * sap 尺码行号
     */
    @Schema(description = "sap 尺码行号")
    private String vbelp;

    @Schema(description = "创建人主键")
    private String creator;

    @Schema(description = "创建人姓名")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人主键")
    private String updater;

    @Schema(description = "修改人姓名")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
