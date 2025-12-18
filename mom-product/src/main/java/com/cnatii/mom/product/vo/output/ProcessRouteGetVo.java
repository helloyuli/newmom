package com.cnatii.mom.product.vo.output;

import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工艺路线表VO
 * </p>
 *
 * @author dsj
 * @since 2025-06-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工艺路线表VO")
public class ProcessRouteGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键id")
    private String id;

    @Schema(description = "前端逻辑比较ID")
    private String key;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "款式code")
    private String styleCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "工厂code")
    private String factoryCode;

    @Schema(description = "工序")
    private String processes;

    @Schema(description = "控制码")
    private String controlCode;

    @Schema(description = "工作中心")
    private String workCenter;

    @Schema(description = "标准文本码")
    private String standardText;

    @Schema(description = "工序描述")
    private String processDes;

    @Schema(description = "外发净价")
    private BigDecimal priceOut;

    @Schema(description = "基本数量")
    private BigDecimal basicNumber;

    @Schema(description = "标准工时")
    private BigDecimal standTime;

    @Schema(description = "单位/分钟")
    private String unitMin;

    @Schema(description = "评估工时")
    private BigDecimal evaluateTime;

    @Schema(description = "评估工时单位/分钟")
    private String evaluateTimeUnit;

    @Schema(description = "计件工价")
    private BigDecimal pieceRate;

    @Schema(description = "单位/块")
    private String unitPiece;

    @Schema(description = "制造费用")
    private BigDecimal manufactureCost;

    @Schema(description = "制造费用单位/块")
    private String costUnit;

    @Schema(description = "外发物料组")
    private String materialsOut;

    @Schema(description = "外发成本要素")
    private String costElementsOut;

    @Schema(description = "供应商简称")
    private String simpleName;

    @Schema(description = "外发供应商")
    private String suppliersOut;

    @Schema(description = "sap同步状态(0=未同步,1=已同步)")
    private Boolean sapSyncStatus;

    @Schema(description = "sap同步返回消息")
    private String sapSyncReturnMessage;

    @Schema(description = "sap同步状态名称")
    private String sapSyncStatusName;

    @Schema(description = "创建者id")
    private String creator;

    @Schema(description = "创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改者id")
    private String updater;

    @Schema(description = "修改者名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "款式色域集合")
    private List<ModelColourGroupViewDto> modelColourGroupList;
}
