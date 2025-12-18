package com.cnatii.mom.product.vo.output;


import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesDetailViewDto;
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
 * 裁剪计划裁次表VO
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "裁剪计划裁次表VO")
@NoArgsConstructor
@AllArgsConstructor
public class CropPlanTimesGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪计划详情表主键")
    private String id;

    @Schema(description = "裁剪计划主键")
    private String cropPlanId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "部件代码备注")
    private String partCodeMemo;

    @Schema(description = "工作指令单主键")
    private String instructFormId;

    @Schema(description = "工作指令单床次")
    private Integer instructFormBedNum;

    @Schema(description = "唛架批次主键")
    private String markerBatchId;

    @Schema(description = "唛架批次")
    private String markerBatchName;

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

    @Schema(description = "裁剪应用码数")
    private BigDecimal cropYard;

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

    @Schema(description = "裁次详情列表")
    private List<CropPlanTimesDetailGetVo> timesDetailList;

    @Schema(description = "裁次详情展现列表")
    private transient Object showTimesDetailList;

    @Schema(description = "马克配比")
    private Integer markerProp;

    @Schema(description = "马克合计")
    private BigDecimal markerSum;

    @Schema(description = "总码量")
    private BigDecimal yardSum;

    @Schema(description = "门幅")
    private String materialWidth;

    @Schema(description = "布种规格")
    private String fabricSpecs;

    @Schema(description = "裁剪单号")
    private String cropCode;


}
