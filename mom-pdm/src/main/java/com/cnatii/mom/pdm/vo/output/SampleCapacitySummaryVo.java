package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 班组管理表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "样衣产能汇总VO")
public class SampleCapacitySummaryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "班组主键")
    private String workTeamId;

    @Schema(description = "班组主键列表")
    private List<String> workTeamIdList;

    @Schema(description = "班组名称")
    private String workTeamName;

    @Schema(description = "品牌")
    private String brandId;

    @Schema(description = "品牌列表")
    private List<String> brandIdList;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "阶段")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段列表")
    private List<String> stageDictionaryDetailCodeList;

    @Schema(description = "阶段名称")
    private String stageDictionaryDetailName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailCode;

    @Schema(description = "季度列表")
    private List<String> quarterDictionaryDetailCodeList;

    @Schema(description = "季度名称")
    private String quarterDictionaryDetailName;

    @Schema(description = "生产中订单数")
    private Integer productionOrderNum;

    @Schema(description = "已完成订单数")
    private Integer completeOrderNum;

    @Schema(description = "总订单数")
    private Integer totalOrderNum;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "生产状态名称")
    private String samplingStatusName;

    @Schema(description = "色组")
    private String colorName;

    @Schema(description = "样衣数量")
    private Integer sampleQuantity;

    @Schema(description = "色组个数")
    private Integer colorGroupNum;

    @Schema(description = "款交期")
    private LocalDate deliveryDate;

    @Schema(description = "缝制上线日期")
    private LocalDate releaseTime;

    @Schema(description = "缝制完成日期")
    private LocalDate reportCompleteDate;

    @Schema(description = "日期查询区间(冗余前端传值)")
    private List<String> dayDateList;
}
