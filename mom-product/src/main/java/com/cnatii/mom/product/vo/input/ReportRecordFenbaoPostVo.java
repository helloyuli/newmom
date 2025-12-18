package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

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
public class ReportRecordFenbaoPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "工序库主键")
 //   @NotEmpty(message = "工序库主键不能为空")
    private List<@NotBlank String> processLibIdList;


    @Schema(description = "床次信息")
    @NotEmpty(message = "床次信息不能为空")
    private transient List<@Valid CropBedInfo> cropBedInfoList;

    @Data
    public static class CropBedInfo{

        @Schema(description = "款式主键")
        @NotBlank(message = "款式主键不能为空")
        private String modelId;

        @Schema(description = "裁剪指令单主键")
        @NotBlank(message = "裁剪指令单主键不能为空")
        private String instructFormId;

        @Schema(description = "(床次)")
        @NotNull(message = "(床次)不能为空")
        private Integer bedNum;

        @Schema(description = "款式号")
        @NotBlank(message = "款式号不能为空")
        private String modelCode;

        @Schema(description = "裁剪单号")
        @NotBlank(message = "裁剪单号不能为空")
        private String cropCode;

        @Schema(description = "货号")
        @NotBlank(message = "货号不能为空")
        private String articleNo;

        @Schema(description = "颜色")
        @NotBlank(message = "颜色不能为空")
        private String color;

        @Schema(description = "布种")
        @NotBlank(message = "布种不能为空")
        private String partCode;

        @Schema(description = "裁次")
        @NotNull(message = "裁次不能为空")
        private Integer cropTimes;
    }

}
