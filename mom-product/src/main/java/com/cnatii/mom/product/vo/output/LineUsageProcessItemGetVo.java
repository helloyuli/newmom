package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 线用量工序明细VO
 * </p>
 *
 * @author hucj
 * @since 2025-11-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "线用量工序明细VO")
public class LineUsageProcessItemGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
    private String id;

    @Schema(description = "租户主键")
    private String tenantId;

    @Schema(description = "线用量主表ID")
    private String lineUsageId;

    @Schema(description = "线用量item ID")
    private String lineUsageProcessId;

    @Schema(description = "面线材长度")
    private BigDecimal faceLength;

    @Schema(description = "面线材颜色")
    private String faceColour;

    @Schema(description = "面线材质类型")
    private String faceMaterialType;

    @Schema(description = "底线材长度")
    private BigDecimal bottomLength;

    @Schema(description = "底线材颜色")
    private String bottomColour;

    @Schema(description = "底线材质类型")
    private String bottomMaterialType;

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


}
