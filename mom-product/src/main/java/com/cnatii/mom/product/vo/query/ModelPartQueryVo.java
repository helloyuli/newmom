package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "款式基础信息-部位表VO")
public class ModelPartQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "应用授权主键")
    private String id;

    @Schema(description = "应用授权主键列表")
    private List<String> idList;

//    @Schema(description = "租户号")
//    private String tenantId;

    @Schema(description = "款式基础信息主键")
    private String modelId;
    @Schema(description = "款式基础信息主键")
    private String neModelId;

    @Schema(description = "裁片名称")
    private String partName;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "裁片名称-模糊查询")
    private String likePartName;
//
//    @Schema(description = "部位名称")
//    private String partName;
//
//    @Schema(description = "对应布料名称")
//    private String materialName;
//
//    @Schema(description = "基础数据物料主键")
//    private String materialId;
//
//    @Schema(description = "物料分类id")
//    private String materialClassifyId;
//
//    @Schema(description = "工艺字典表code")
//    private String craftDictionaryCode;
//
//    @Schema(description = "工艺-字典表详情-code")
//    private String craftDictionaryDetailCode;
//
//    @Schema(description = "供应商(基础数据-客商-类型为印绣花供应商-主键)")
//    private String customerId;
//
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
//
//    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
//    private LocalDateTime startCreateTime;
//
//    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
//    private LocalDateTime endCreateTime;

    /**
     * 裁片货号
     */
    @Schema(description = "裁片货号")
    private String articleNo;

    @Schema(description = "(模糊查询)裁片货号")
    private String likeArticleNo;
}
