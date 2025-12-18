package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 开发订单表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增开发订单表VO")
public class ModelDevelopOrderPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "款图")
    private String modelImage;

    @Schema(description = "品主键")
    private String styleClassifyId;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌")
    private String brandName;

    @Schema(description = "季度code")
    private String quarterDetailCode;

    @Schema(description = "季度")
    private String quarterDetailName;

    @Schema(description = "阶段code")
    @NotBlank(message = "阶段code不能为空")
    private String stageDetailCode;

    @Schema(description = "阶段")
    private String stageDetailName;

    @Schema(description = "是否急单(0-否 1-是)")
    private Boolean urgentOrderStatus;

    @Schema(description = "复版(0-否 1-是)")
    private Boolean repeatType;

    @Schema(description = "跟单员")
    private String merchandiser;

    @Schema(description = "跟单员name")
    private String merchandiserName;

    @Schema(description = "版师")
    private String patternMaker;

    @Schema(description = "版师name")
    private String patternMakerName;

    @Schema(description = "交期")
    @NotNull(message = "交期不能为空")
    private LocalDate deliveryTime;

    @Schema(description = "当前流程(流程节点)")
    private String currentProcessNode;

    @Schema(description = "开发订单状态(1-正常 2-暂停  3-中止 4-急单)")
    private Integer developOrderStatus;

    @Schema(description = "任务确认状态(1-待确定   2-已确定)")
    private Integer taskStatus;

    @Schema(description = "数据来源(1-款同步新增  2-款式新增 3-款式复版 4-订单新增)")
    private Integer sourceType;


    @Schema(description = "新增订单样衣尺码细码保存")
    private Object tableConfig;


}
