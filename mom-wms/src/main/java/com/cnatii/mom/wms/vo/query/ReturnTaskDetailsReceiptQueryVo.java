package com.cnatii.mom.wms.vo.query;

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
 * 退货任务明细(退货单)VO
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "退货任务明细(退货单)VO")
public class ReturnTaskDetailsReceiptQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "退货任务明细id")
    private String id;

    @Schema(description = "退货任务明细id列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "退货明细单号")
    private String returnDetailNumber;

    @Schema(description = "退货数量")
    private BigDecimal returnQuantity;

    @Schema(description = "退货是否完成(0:未完成,1:已完成)")
    private Integer returnDetailStatus;

    @Schema(description = "库存明细主键")
    private String stockDetailsReceiptId;

    @Schema(description = "发货明细id(物料二维码)")
    private String shippingOrderDetailsId;

    @Schema(description = "备注")
    private String remark;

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

    @Schema(description = "退货任务id")
    private String returnTaskReceiptId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "供应商")
    private String customer;

    @Schema(description = "采购单号")
    private String procureCode;

    @Schema(description = "操作时间区间")
    private List<String> updateTimeList;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;


}
