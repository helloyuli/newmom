package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * pdm物料档案VO
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "pdm物料档案VO")
public class MaterialQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "物料档案主键")
    private String id;

    @Schema(description = "物料档案主键列表")
    private List<String> idList;

    @Schema(description = "租户主键")
    private String tenantId;

    @Schema(description = "物料id")
    private String dataMaterialId;

    @Schema(description = "物料代码")
    private String materialCode;

    @Schema(description = "物料代码-模糊")
    private String likeMaterialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料名称-模糊")
    private String likeMaterialName;

    @Schema(description = "供应商主键")
    private String customerId;

    @Schema(description = "供应商名称")
    private String customerName;

    @Schema(description = "供应商名称-模糊")
    private String likeCustomerName;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "库存数量")
    private Integer inventoryNumber;

    @Schema(description = "计量单位")
    private String unit;

    @Schema(description = "计量单位名称")
    private String unitName;

    @Schema(description = "规格")
    private String specs;

    @Schema(description = "入库来源类型(1-采购入库 5-其他)")
    private Integer sourceType;

    @Schema(description = "大类名称")
    private String bigCategoryName;

    @Schema(description = "款式编码-模糊")
    private String likeModelCode;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "针梭织代码")
    private String knitWovenCode;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "基础数据业务板块-主键")
    private String businessPieceId;

    @Schema(description = "阶段")
    private String stageDetailCode;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
