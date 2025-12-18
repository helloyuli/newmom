package com.cnatii.mom.product.vo.query;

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
 * 采购申请VO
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
@Schema(description = "采购申请VO")
public class PurchaseRequestQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "采购申请主键")
    private String id;

    @Schema(description = "采购申请主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "采购申请单号")
    private String requestNumber;

    @Schema(description = "待采购订单主键")
    private String procurementOrderId;

    @Schema(description = "采购订单编号")
    private String purchaseNumber;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编号")
    private String modelCode;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "季度查询集合")
    private List<String> quarterDictionaryDetailCodeList;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "材料厂")
    private String materialsFactory;

    @Schema(description = "材料厂查询集合")
    private List<String> materialsFactoryList;

    @Schema(description = "申请人")
    private String applicantName;

    @Schema(description = "申请时间")
    private LocalDateTime applicationTime;

    @Schema(description = "状态(1:待审批 2:通过 3:已取消 4:驳回)")
    private Integer requestStatus;

    @Schema(description = "状态查询集合")
    private List<Integer> requestStatusList;

    @Schema(description = "驳回原因")
    private String rejectRemark;

    @Schema(description = "审批流按钮是否可用(0:显示取消按钮 1:显示通过，驳回按钮 2:不显示通过，驳回按钮)")
    private Integer btnsStatus;

    @Schema(description = "联查条件")
    private String selectParam;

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

    @Schema(description = "品牌id")
    private List<String> brandIdList;

    @Schema(description = "阶段")
    private List<String> stageDictionaryDetailCodeList;

    @Schema(description = "申请类型(0:普通 1:让步接收)")
    private Integer requestType;

    @Schema(description = "让步接收检验id")
    private String qualityId;

}
