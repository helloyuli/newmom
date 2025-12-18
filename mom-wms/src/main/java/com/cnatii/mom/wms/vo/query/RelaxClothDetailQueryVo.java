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
 * WMS松布管理明细VO
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "WMS松布管理明细VO")
public class RelaxClothDetailQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "松布管理明细id")
    private String id;

    @Schema(description = "松布管理明细id列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "松布管理id")
    private String relaxClothId;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "码长")
    private BigDecimal codeLength;

    @Schema(description = "松布开始时间")
    private LocalDateTime relaxClothStartTime;

    @Schema(description = "松布结束时间")
    private LocalDateTime relaxClothEndTime;

    @Schema(description = "松布静置完成日期")
    private LocalDateTime relaxClothQuietTime;

    @Schema(description = "备注")
    private String remarks;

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

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

}
