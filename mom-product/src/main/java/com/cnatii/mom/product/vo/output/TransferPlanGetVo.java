package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalDate;


/**
 * <p>
 * 转款计划表VO
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "转款计划表VO")
public class TransferPlanGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "待排产订单池主表id")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "主计划id")
    private String masterPlanId;

    @Schema(description = "待排产订单池主表合并id")
    private String waitOrderPoolId;

    @Schema(description = "班组产线主键")
    private String lineId;

    /**
     * 班组产线code
     */
    @Schema(description = "班组产线code")
    private String lineCode;

    @Schema(description = "班组产线name")
    private String lineName;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式code(新款)")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "品牌-name")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "下线旧款主键")
    private String oldModelId;

    @Schema(description = "下线旧款code")
    private String oldModelCode;

    @Schema(description = "订单总数")
    private Integer orderNum;

    @Schema(description = "分配数量")
    private Integer allocationNum;

    @Schema(description = "新款上线/老款下线(时间节点)")
    private LocalDate handoverTime;

    @Schema(description = "培训时间")
    private LocalDate trainTime;

    @Schema(description = "销售订单id")
    private String orderId;

    @Schema(description = "待排产订单池主表绑定id")
    private String waitOrderPoolBindId;

    @Schema(description = "合同交期")
    private LocalDate contractDeliveryTime;

    @Schema(description = "面料交期")
    private LocalDate fabricProcureDeliveryTime;

    @Schema(description = "辅料交期")
    private LocalDate materialProcureDeliveryTime;

    @Schema(description = "裁片配套日期")
    private LocalDate cropMatingTime;

    @Schema(description = "裁剪配齐日期")
    private LocalDate cropCompleteTime;

    @Schema(description = "产前样/报补裁日期")
    private LocalDate produceBeforeSupplementTime;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


    /**
     * 上线状态 0-待上线 1-已上线
     */
    @Schema(description = "上线状态 0-待上线 1-已上线")
    private Boolean startLineStatus;
    private String startLineStatusName;
}
