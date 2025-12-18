package com.cnatii.mom.product.vo.output;

import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 生产订单表VO
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "生产订单表VO")
public class ProductionOrderGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "生产订单号")
    private String productionNumber;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "套装款号")
    private String suitModelCode;

    @Schema(description = "预订单数量")
    private Integer preOrderQuantity;

    @Schema(description = "初订单数量")
    private Integer firstOrderQuantity;

    @Schema(description = "最终订单数量")
    private Integer finalOrderQuantity;

    @Schema(description = "正式订单数量")
    private Integer confirmOrderQuantity;

    @Schema(description = "订单数量")
    private Integer orderQuantity;

    @Schema(description = "生产状态")
    private Integer productionStatus;

    @Schema(description = "创建人主键")
    private String creator;

    @Schema(description = "创建人姓名")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人主键")
    private String updater;

    @Schema(description = "修改人姓名")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "翻单状态(0-否,1-是)")
    private Integer replicationStatus;

    @Schema(description = "季度代码")
    private String quarterCode;

    @Schema(description = "季度名称")
    private String quarterName;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "阶段名称")
    private String stageName;

    @Schema(description = "针梭织")
    private String knitWovenName;

    @Schema(description = "业务板块")
    private String businessPieceName;

    @Schema(description = "系列名称")
    private String seriesName;

    @Schema(description = "故事包")
    private String storyPack;

    @Schema(description = "生产状态名称")
    private String productionStatusName;

    @Schema(description = "短出数")
    private Integer shortageQuantity;

    @Schema(description = "排产状态")
    private Integer schedulingStatus;

    @Schema(description = "排产状态名称")
    private Integer schedulingStatusName;

    @Schema(description = "款式色域集合")
    private List<ModelColourGroupViewDto> modelColourGroupList;

    @Schema(description = "btnsStatus： 0： 展示手工完成按钮， 1：不展示")
    private Integer btnsStatus;

    @Schema(description = "翻单状态名称")
    private String replicationStatusName;

    @Schema(description = "最后订单批次")
    private String lastOrderBatch;

    @Schema(description = "最后订单批次名称")
    private String lastOrderBatchName;

    @Schema(description = "套装标识单个")
    private String suit;

}
