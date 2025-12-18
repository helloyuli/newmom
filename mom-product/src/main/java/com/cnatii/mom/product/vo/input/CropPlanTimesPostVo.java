package com.cnatii.mom.product.vo.input;


import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;


/**
 * <p>
 * 裁剪计划裁次表VO
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪计划裁次表VO")
public class CropPlanTimesPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪计划主键")
    private String cropPlanId;

    @Schema(description = "裁剪计划裁次主键")
    private String cropPlanTimesId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式主键, 前端需要字段")
    private String styleId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "工作指令单主键")
    private String instructFormId;

    @Schema(description = "工作指令单床次")
    private Integer instructFormBedNum;

    @Schema(description = "唛架批次主键")
    private String markerBatchId;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "是否为主身面料(1-是,0-否)")
    private Boolean mainFlag;

    @Schema(description = "裁剪指令单号")
    private String cropInstructFormCode;

    @Schema(description = "裁剪指令单顺序号")
    private String cropInstructFormSort;

    @Schema(description = "唛架床次")
    private Integer markerBedNum;

    @Schema(description = "唛架长度")
    private BigDecimal markerLength;

    @Schema(description = "本次层数")
    private Integer currentStorey;

    @Schema(description = "动态表格")
    private transient Object tableConfig;

    @Schema(description = "数据类型(1-工作指令单,2-唛架配比)")
    private Integer dataType;

    @Schema(description = "裁剪单号")
    private String cropCode;
}
