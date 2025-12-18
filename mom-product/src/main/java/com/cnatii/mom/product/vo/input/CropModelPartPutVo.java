package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;


/**
 * <p>
 * 款式基础信息-部位表VO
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
@Schema(description = "更新款式基础信息-部位表VO")
public class CropModelPartPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式基础信息主键")
    @NotBlank(message = "款式基础信息主键不能为空")
    private String modelId;

    @Schema(description = "复制款式基础信息主键")
    @NotBlank(message = "复制款式基础信息主键不能为空")
    private String copyModelId;

    @Schema(description = "裁片部位code")
    private String partCode;

    @Schema(description = "裁片部位名称")
    private String partName;

    @Schema(description = "分包数量")
    private Integer itemNumber;

    @Schema(description = "大包分包数量")
    private Integer maxItemNumber;

    @Schema(description = "对应布料名称")
    private String materialName;

    @Schema(description = "基础数据物料主键")
    private String materialId;

    @Schema(description = "物料分类id")
    private String materialClassifyId;

    @Schema(description = "工艺字典表code")
    private String craftDictionaryCode;

    @Schema(description = "工艺-字典表详情-code")
    private String craftDictionaryDetailCode;

    @Schema(description = "供应商(基础数据-客商-类型为印绣花供应商-主键)")
    private String customerId;

    /**
     * 生成菲票状态 0-否  1-是  默认是
     */
    @Schema(description = "生成菲票状态 0-否  1-是  默认是")
    private Boolean generatePrintStatus;;

}
