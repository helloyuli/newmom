package com.cnatii.mom.wms.vo.input;

import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.wms.vo.output.StockDetailsReceiptGetVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 退货任务VO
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
@Schema(description = "更新退货任务VO")
public class ReturnTaskReceiptPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "退货任务id")
    @NotBlank(message = "退货任务id不能为空")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "退货任务单号")
    private String returnTaskNumber;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "退货状态(0:待开始 1:进行中 2:已完成 3:已取消)")
    private Integer returnStatus;

    @Schema(description = "退货原因")
    private String returnReason;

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

    @Schema(description = "退货明细")
    private List<StockDetailsReceiptGetVo> returnTaskDetails;

    @Schema(description = "款式信息")
    private List<ModelViewDto> modelViewDtoList;


}
