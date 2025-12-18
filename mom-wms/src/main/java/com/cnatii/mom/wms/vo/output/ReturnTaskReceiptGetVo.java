package com.cnatii.mom.wms.vo.output;

import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.wms.dto.view.ReturnTaskDetailsReceiptViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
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
@Schema(description = "退货任务VO")
public class ReturnTaskReceiptGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "退货任务id")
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

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "退货状态名称")
    private String returnStatusName;
    private String returnStatusName_color;

    @Schema(description = "退货进度")
    private String returnProgress;

    @Schema(description = " 0：显示编辑，取消 1：显示编辑 2：不显示")
    private Integer btnsStatus;

    @Schema(description = "款式信息")
    private List<ModelViewDto> modelViewDtoList;

    @Schema(description = "退货明细")
    private List<ReturnTaskDetailsReceiptViewDto> returnTaskDetails;

}
