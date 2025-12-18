package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "款式基础信息-部位表VO")
@AllArgsConstructor
@NoArgsConstructor
public class ModelPartGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "应用授权主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "裁片部位code")
    private String partCode;

    @Schema(description = "裁片部位名称")
    private String partName;

    @Schema(description = "对应布料名称")
    private String materialName;

    @Schema(description = "基础数据物料主键")
    private String materialId;

    @Schema(description = "物料分类id")
    private String materialClassifyId;

    @Schema(description = "工艺-字典表详情-code")
    private String craftDictionaryDetailCode;
    @Schema(description = "工艺-字典表详情-name")
    private String craftDictionaryDetailName;

    @Schema(description = "供应商(基础数据-客商-类型为印绣花供应商-主键)")
    private String customerId;
    @Schema(description = "供应商(基础数据-客商-类型为印绣花供应商-name)")
    private String customerName;

//    @Schema(description = "创建人")
//    private String creator;
//
//    @Schema(description = "创建人名称")
//    private String createName;
//
//    @Schema(description = "创建时间")
//    private LocalDateTime createTime;
//
//    @Schema(description = "修改人")
//    private String updater;
//
//    @Schema(description = "修改人名称")
//    private String updateName;
//
//    @Schema(description = "修改时间")
//    private LocalDateTime updateTime;


}
