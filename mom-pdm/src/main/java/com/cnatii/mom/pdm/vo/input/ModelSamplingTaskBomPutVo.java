package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 开发订单打样物料数据VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-08
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新开发订单打样物料数据VO")
public class ModelSamplingTaskBomPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "应用授权主键")
//    @NotBlank(message = "应用授权主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "打样任务主键")
    private String sampleingTaskId;

    @Schema(description = "打样任务主键")
    private List<String> sampleingTaskIdList;

    @Schema(description = "开发订单组主键")
    private List<String> developOrderGroupIdList;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "款式号")
    private String modelCode;

    @Schema(description = "颜色组主键")
    private String colorGroupId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色名称")
    private String colorName;

    @Schema(description = "基础数据物料主键")
    private String materialId;

    @Schema(description = "材料编码(基础数据-物料code)")
    private String materialCode;

    @Schema(description = "材料名称(基础数据-物料name)")
    private String materialName;

    @Schema(description = "材料商(基础数据-客商-主键)")
    private String customerId;

    @Schema(description = "材料商(基础数据-客商-name)")
    private String customerName;

    @Schema(description = "部位代码(来源字典数据)")
    private String partCode;

    @Schema(description = "大类代码")
    private String bigCategoryCode;

    @Schema(description = "大类名称")
    private String bigCategoryName;

    @Schema(description = "escm 布种")
    private String escmPartCode;

    @Schema(description = "使用部位")
    private String usedPart;

    @Schema(description = "计量单位")
    private String unit;

    @Schema(description = "物料颜色")
    private String itemColor;

    @Schema(description = "套装标识类型名称")
    private String suitTypeName;

    @Schema(description = "面料功能性")
    private String fabricFunctionality;

    @Schema(description = "后整理")
    private String fabricFinish;

    @Schema(description = "材料使用说明")
    private String materialsDesc;

    @Schema(description = "阶段")
    private String stageDetailCode;

    @Schema(description = "下单数量")
    private BigDecimal expectedQty;

    @Schema(description = "收货数量")
    private BigDecimal deliveryQty;

    @Schema(description = "原始复期")
    private LocalDate originalDate;

    @Schema(description = "最新复期")
    private LocalDate lastQty;

    @Schema(description = "收货日期")
    private LocalDate deliveryDate;

    @Schema(description = "物料编号,物料名称,颜色,后整理,功能性,阶段汇总")
    private String combinationSummary;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
