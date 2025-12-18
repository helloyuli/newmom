package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 封样物料管理VO
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "封样物料管理VO")
public class PreSampleMaterialManagementQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "产前任务主键")
    private String preJobId;

    @Schema(description = "款式bomid")
    private String modelBomId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号-模糊匹配")
    private String likeModelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "使用部位")
    private String usedPart;

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "物料编码(基础数据-物料code)")
    private String materialCode;

    @Schema(description = "物料编码-模糊匹配")
    private String likeMaterialCode;

    @Schema(description = "物料名称(基础数据-物料name)")
    private String materialName;

    @Schema(description = "物料颜色")
    private String materialColor;

    @Schema(description = "单件用量")
    private String oneAmountUsed;

    @Schema(description = "每色组用量")
    private String colorGroupUsed;

    @Schema(description = "指定缸号")
    private String specifyCylinderNumber;

    @Schema(description = "编辑日期(指定缸号编辑最新时间)")
    private LocalDateTime specifyCylinderNumberEditTime;

    @Schema(description = "预计来料时间")
    private LocalDate expectedDeliveryDate;

    @Schema(description = "编辑日期(预计来料时间编辑最新时间)")
    private LocalDateTime expectedDeliveryDateEditTime;

    @Schema(description = "到料时间")
    private LocalDate deliveryDate;

    @Schema(description = "编辑日期(到料时间编辑最新时间)")
    private LocalDateTime deliveryDateEditTime;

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

    @Schema(description = "发料时间")
    private LocalDate issueDeliveryDate;

    @Schema(description = "封样单件用量")
    private BigDecimal sealedSampleAmountUsed;

    @Schema(description = "封样单件用量单位")
    private String sealedUnit;

    @Schema(description = "印绣花检测")
    private String embroideryDetection;

    @Schema(description = "备注")
    private String memo;
}
