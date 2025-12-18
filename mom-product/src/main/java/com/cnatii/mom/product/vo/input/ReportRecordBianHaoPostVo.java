package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 报工记录表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增报工记录表VO")
public class ReportRecordBianHaoPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "工序信息列表")
    @NotEmpty(message = "工序信息列表不能为空")
    private transient List<BianHaoInfoList> bianHaoInfoList;

    /**
     * 编号报工列表
     */
    @Data
    public static class BianHaoInfoList {
        @Schema(description = "裁剪指令单主键")
        private String productInstructCropId;
        @Schema(description = "裁剪任务id")
        private String cropInstructFormMarkerPropId;
        @Schema(description = "裁剪任务床次id")
        private String cropInstructFormBedId;
        @Schema(description = "布种")
        private String partCode;
        @Schema(description = "款id")
        private String modelId;
        @Schema(description = "款号")
        private String modelCode;
        @Schema(description = "套装")
        private String suit;
        @Schema(description = "套装款号")
        private String suitModelCode;
        @Schema(description = "货号")
        private String articleNo;
        @Schema(description = "颜色")
        private String color;
        @Schema(description = "国家")
        private String country;
        @Schema(description = "床次")
        private Integer bedNumber;
        @Schema(description = "尺码")
        private String measures;
        @Schema(description = "尺码排序")
        private String measuresSort;
        @Schema(description = "数量")
        private Integer number;

        @Schema(description = "包的唯一性")
        private String bagUnique;
    }

}
