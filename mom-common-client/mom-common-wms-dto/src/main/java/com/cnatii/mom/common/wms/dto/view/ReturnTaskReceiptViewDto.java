package com.cnatii.mom.common.wms.dto.view;

import com.cnatii.mom.common.product.dto.view.ModelViewDto;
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
 * 退货任务DTO
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReturnTaskReceiptViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 退货任务id
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 退货任务单号
     */
    private String returnTaskNumber;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 退货状态(0:待开始 1:进行中 2:已完成 3:已取消)
     */
    private Integer returnStatus;

    /**
     * 退货状态(0:待开始 1:进行中 2:已完成 3:已取消)
     */
    private String returnStatusName;
    private String returnStatusName_color;

    /**
     * 退货进度
     */
    private String returnProgress;

    /**
     * 退货原因
     */
    private String returnReason;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 0：显示编辑，取消 1：显示编辑 2：不显示 3:不显示
     */
    private Integer btnsStatus;

    /**
     * 款式信息
     */
    private List<ModelViewDto> modelViewDtoList;

    /**
     * 退货任务明细
     */
    private List<ReturnTaskDetailsReceiptViewDto> returnTaskDetails;

}
