package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 采购销售订单VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "采购销售订单VO")
public class ProcurementOrderQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "采购销售订单表主键")
    private String id;

    @Schema(description = "采购销售订单表主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "销售订单表主键")
    private String productOrderId;

    @Schema(description = "销售订单表主键集合")
    private List<String> productOrderIdList;

    @Schema(description = "销售订单号")
    private String orderNumber;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编号")
    private String modelCode;

    @Schema(description = "审批状态(0:待提交 1:待审批 2:已通过 3:已取消 4:驳回)")
    private Integer approvalStatus;

    @Schema(description = "品牌")
    private String brandId;

    @Schema(description = "阶段code")
    private String stageDictionaryDetailCode;

    @Schema(description = "订单批次")
    private String orderBatch;

    @Schema(description = "国家主键")
    private String countryId;

    @Schema(description = "季度code")
    private String  quarterDictionaryDetailCode;

    @Schema(description = "品名")
    private String  styleClassifyName;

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

    @Schema(description = "联查条件")
    private String selectParam;

    @Schema(description = "品牌列表")
    private List<String> brandIdList;

    @Schema(description = "阶段列表")
    private List<String> stageList;

    @Schema(description = "国家列表")
    private List<String> countryCodeList;

    @Schema(description = "季度列表")
    private List<String> quarterCodeList;

    @Schema(description = "状态列表")
    private List<Integer> approvalStatusList;
}
