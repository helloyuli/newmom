package com.cnatii.mom.pdm.vo.input;

import cn.hutool.json.JSONObject;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 打样管理样衣质检返工表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增打样管理样衣质检返工表VO")
public class ModelSamplingTaskQualityPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "色域信息")
    private String colourDetails;

    @Schema(description = "打样任务id")
//    @NotBlank(message = "打样任务id不能为空")
    private String sampleingTaskId;

    @Schema(description = "部位")
    private String partName;

    @Schema(description = "部位编码")
    private String partCode;

    @Schema(description = "其他部位")
    private String otherPartName;

    @Schema(description = "疵点")
    private String defectName;

    @Schema(description = "疵点编码")
    private String defectCode;

    @Schema(description = "其他疵点")
    private String otherDefectName;

    @Schema(description = "备注")
    private String memo;



    /**
     * 部位代码列表
     * */
    private List<String> partCodeList;

    /**
     * 疵点列表
     * */
    private List<String> defectCodeList;

    /**
     * 疵点列表
     * */
    private List<JSONObject> partDefectRelations;


    @Schema(description = "套装标识列表")
    private List<String> suitList;

    @Schema(description = "套装标识")
    private String suit;

    @Schema(description = "打样管理样衣质检返工表VO列表")
    private List<ModelSamplingTaskQualityPostVo> modelSamplingTaskQualityList;

}
