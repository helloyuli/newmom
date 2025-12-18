package com.cnatii.mom.product.vo.output;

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

/**
 * <p>
 * 唛架配比主表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "唛架配比主表VO")
@AllArgsConstructor
@NoArgsConstructor
public class MarkerPropGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "唛架配比主表主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String styleId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "面料名称")
    private String fabricName;

    @Schema(description = "面料编号")
    private String fabricCode;

    @Schema(description = "面料颜色")
    private String fabricColor;

    @Schema(description = "幅宽")
    private BigDecimal fabricWidth;

    @Schema(description = "克重")
    private BigDecimal fabricWeight;

    @Schema(description = "采购")
    private BigDecimal fabricProcure;

    @Schema(description = "实耗")
    private BigDecimal fabricUse;

    @Schema(description = "损耗")
    private BigDecimal fabricLoss;

    @Schema(description = "单位")
    private String fabricUnit;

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

    @Schema(description = "唛架批次")
    private String batchId;

    @Schema(description = "部位")
    private String component;

    @Schema(description = "部位备注")
    private String partCodeMemo;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "国家")
    private String countryName;

    @Schema(description = "批次名称")
    private String batchName;

    @Schema(description = "颜色名称")
    private String colourDetails;

    @Schema(description = "裁剪指令单主表id")
    private String productInstructCropId;

    @Schema(description = "裁剪下发明细状态(1-待唛架 2-待下发 4-已下发)")
    private Integer cropDetailStatus;

    @Schema(description = "裁剪损耗")
    private BigDecimal cropLoss;
}
