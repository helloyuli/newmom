package com.cnatii.mom.product.vo.input;

import com.cnatii.mom.common.product.dto.view.ModelPartCraftAndCustomerDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;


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
public class ModelPartPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "应用授权主键")
//    @NotBlank(message = "应用授权主键不能为空")
    private String id;

    @Schema(description = "应用授权主键")
//    @NotBlank(message = "应用授权主键不能为空")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式基础信息主键")
    private String modelId;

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

//    @Schema(description = "工艺-字典表详情-name")
//    private String craftDictionaryDetailName;

    @Schema(description = "供应商(基础数据-客商-类型为印绣花供应商-主键)")
    private String customerId;

    @Schema(description = "供应商名称")
    private String customerName;


    /**
     * 生成菲票状态 0-否  1-是  默认是
     */
    @Schema(description = "生成菲票状态 0-否  1-是  默认是")
    private Boolean generatePrintStatus;

    @Schema(description = "套装标识单个")
    private String suit;


    @Schema(description = "裁片数量")
    private Integer partNum;

    @Schema(description = "小包生成菲票状态 0-否  1-是")
    private Boolean minGeneratePrintStatus;

    @Schema(description = "大包生成菲票状态 0-否  1-是")
    private Boolean maxGeneratePrintStatus;

    @Schema(description = "批量保存裁片列表")
    private List<ModelPartPutVo> partList;


    @Schema(description = " (长汀)卷包强制分包规则打印(0-否 1-是)")
    private Boolean clothPrintRulesStatus;

    /**
     * 裁片货号
     */
    @Schema(description = "裁片货号")
    private String articleNo;

    @Schema(description = "货号主键")
    private String colourGroupId;

    /**
     * 工艺和供应商
     */
    private List<ModelPartCraftAndCustomerDto> craftAndCustomerList;

}
