package com.cnatii.mom.product.vo.input;

import com.cnatii.mom.common.product.dto.modify.ModelTemplateModifyDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 模板管理主表VO
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新模板管理主表VO")
public class ModelTemplatePutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "申请单号")
    private String applyNo;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "季度代码")
    private String quarterCode;

    @Schema(description = "季度名称")
    private String quarterName;

    @Schema(description = "申请类型(0-大货申请,1-研发申请,2-补充申请,3-产前申请,4-销样申请)")
    private Integer applyType;

    @Schema(description = "数据类型(0-待设计,1-待制版,2-待领用,3-已完成,4-已回收)")
    private Integer dataStatus;

    @Schema(description = "申请日期")
    private LocalDate applyDate;

    @Schema(description = "计划完成日期")
    private LocalDate planFinishDate;

    @Schema(description = "实际完成日期")
    private LocalDate realFinishDate;

    @Schema(description = "设计日期")
    private LocalDate designDate;

    @Schema(description = "制版日期")
    private LocalDate patternMakeDate;

    @Schema(description = "领用日期")
    private LocalDate receiveDate;

    @Schema(description = "工艺师主键")
    private String craftsmanId;

    @Schema(description = "工艺师名称")
    private String craftsmanName;

    @Schema(description = "设计师主键")
    private String designerId;

    @Schema(description = "设计师名称")
    private String designerName;

    @Schema(description = "制版师主键")
    private String patternMakerId;

    @Schema(description = "制版师名称")
    private String patternMakerName;

    @Schema(description = "通知人主键")
    private String noticeId;

    @Schema(description = "通知人名称")
    private String noticeName;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "领用详情列表")
    private List<ModelTemplateDetailPutVo> detailList;

    @Schema(description = "工艺师主键")
    private List<String> craftsmanIdList;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

}
