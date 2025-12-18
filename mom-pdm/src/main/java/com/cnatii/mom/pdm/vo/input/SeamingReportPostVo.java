package com.cnatii.mom.pdm.vo.input;

import cn.hutool.json.JSONObject;
import com.alibaba.nacos.shaded.com.google.gson.JsonObject;
import com.fasterxml.jackson.databind.node.ObjectNode;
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
 * 缝制报工表VO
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
@Schema(description = "新增缝制报工表VO")
public class SeamingReportPostVo implements Serializable {

    private static final long serialVersionUID = 1L;



    @Schema(description = "打样任务id")
//    @NotBlank(message = "打样任务id不能为空")
    private String sampleingTaskId;

    @Schema(description = "款条码主键")
//    @NotBlank(message = "款条码主键不能为空")
    private String modelBarcodeId;


    @Schema(description = "领料表id")
//    @NotBlank(message = "领料表id不能为空")
    private String pickMaterialId;


    /**
     * 报工人id
     */
    @Schema(description = "报工人id")
    private String reportPersonId;

    /**
     * 报工人名称
     */
    @Schema(description = "报工人名称")
    private String reportPersonName;

    @Schema(description = "报工备注")
    private String memo;

    @Schema(description = "报工数量")
//    @NotNull(message = "报工数量不能为空")
    private Integer reportNum;


    /**
     * 报工人员列表
     */
    private List<ObjectNode> reportPersonList;

    /**
     * 套装标识单个
     */
    private String suit;


    /**
     * 款条码主键
     */
    private List<String> modelBarcodeIdList;

    /**
     * 打样任务id
     */
    private List<String> sampleingTaskIdList;


}
