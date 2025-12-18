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
 * 开发订单印绣花任务表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新开发订单印绣花任务表VO")
public class ModelSamplingTaskEmbroideryPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "应用授权主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "打样任务主键")
    private String sampleingTaskId;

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

    @Schema(description = "物料颜色")
    private String itemColor;

    @Schema(description = "大类代码")
    private String bigCategoryCode;

    @Schema(description = "大类名称")
    private String bigCategoryName;

    @Schema(description = "印绣花类型")
    private String printEmbroideryType;

    @Schema(description = "印绣花编号")
    private String printEmbroideryNo;

    @Schema(description = "印绣花工艺要求")
    private String printEmbroiderySpecification;

    @Schema(description = "印绣花尺寸")
    private String printEmbroiderySize;

    @Schema(description = "适用部位")
    private String usePart;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "个数")
    private Integer number;

    @Schema(description = "供应商(印绣花厂)")
    private String customerName;

    @Schema(description = "温度")
    private BigDecimal temperature;

    @Schema(description = "送出时间")
    private LocalDate sendOutTime;

    @Schema(description = "预计回期")
    private LocalDate expectRecycleTime;

    @Schema(description = "实际回期")
    private LocalDate actualRecycleTime;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "ID集合")
    private List<String> idList;

}
