package com.cnatii.mom.product.vo.input;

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

/**
 * <p>
 * 款式基础信息-关联色域VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新款式基础信息-关联色域VO")
public class ModelColourGroupPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "应用授权主键")
//    @NotBlank(message = "应用授权主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "色域信息")
    private String colourDetails;

//    @Schema(description = "色域-字典表详情-name")
//    private String colourDictionaryDetailName;

    @Schema(description = "色域-字典表详情-code")
    private String colourDictionaryDetailCode;


//    @Schema(description = "色域信息排序")
//    private Integer sort;

//    @Schema(description = "创建人")
//    private String creator;
//
//    @Schema(description = "创建人名称")
//    private String createName;
//
//    @Schema(description = "修改人")
//    private String updater;
//
//    @Schema(description = "修改人名称")
//    private String updateName;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "fob价格")
    private BigDecimal fobPrice;

    @Schema(description = "预计面料到厂时间")
    private LocalDate fabricPlanFinishTime;

    @Schema(description = "预计辅料到厂时间")
    private LocalDate accessoriesPlanFinishTime;

    @Schema(description = "预计印花回期时间")
    private LocalDate expectedPrintingTime;

    @Schema(description = "面料备注")
    private String fabricRemarks;

    @Schema(description = "辅料备注")
    private String auxiliaryMaterialRemarks;

    @Schema(description = "上线时间")
    private LocalDate releaseTime;

}
