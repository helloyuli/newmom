package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 开发订单表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "开发订单表VO")
public class ModelDevelopOrderGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "款图")
    private String modelImage;

    @Schema(description = "品主键")
    private String styleClassifyId;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌")
    private String brandName;

    @Schema(description = "季度code")
    private String quarterDetailCode;

    @Schema(description = "季度")
    private String quarterDetailName;

    @Schema(description = "阶段code")
    private String stageDetailCode;

    @Schema(description = "阶段")
    private String stageDetailName;

    @Schema(description = "是否急单(0-否 1-是)")
    private Boolean urgentOrderStatus;

    @Schema(description = "复版(0-否 1-是)")
    private Boolean repeatType;

    @Schema(description = "跟单员")
    private String merchandiser;

    @Schema(description = "跟单员name")
    private String merchandiserName;

    @Schema(description = "版师")
    private String patternMaker;

    @Schema(description = "版师name")
    private String patternMakerName;

    @Schema(description = "交期")
    private LocalDate deliveryTime;

    @Schema(description = "当前流程(流程节点)")
    private String currentProcessNode;

    @Schema(description = "开发订单状态(1-正常 2-暂停  3-中止 4-急单)")
    private Integer developOrderStatus;

    @Schema(description = "开发订单状态(1-正常 2-暂停  3-中止 4-急单)")
    private String developOrderStatusName;

    @Schema(description = "任务确认状态(1-待确定   2-已确定)")
    private Integer taskStatus;

    @Schema(description = "任务确认状态(1-待确定   2-已确定)")
    private String taskStatusName;

    @Schema(description = "数据来源(1-款同步新增  2-款式新增 3-款式复版 4-订单新增)")
    private Integer sourceType;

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

    @Schema(description = "原因")
    private String reason;

    /**
     * 前端按钮
     * 1-流程配置
     * 2-流程配置 暂定|中止
     * 3-流程配置 取消暂定
     * 4-流程配置 取消中止
     * 5-空
     */
    @Schema(description = "前端按钮")
    private String btnsStatus;

    @Schema(description = "样衣总数")
    private Integer totalQuantity;

    @Schema(description = "sku数据")
    private Integer measureAndTypeCount;

    @Schema(description = "完成数量")
    private Integer completeQuantity;
}
