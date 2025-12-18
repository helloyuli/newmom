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

/**
 * <p>
 * 款式-加工方案-工段分配表VO
 * </p>
 *
 * @author hcy
 * @since 2023-12-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式-加工方案-工段分配表VO")
public class ModelWorkshopAllocationGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式加工方案裁片分配主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "款式加工方案主键")
    private String workSchemeId;

    @Schema(description = "责任人id")
    private String accountUserId;

    @Schema(description = "责任人name")
    private String accountUserName;

    @Schema(description = "分配类型(1-工段, 2-包装备注 --> type=2,工段相关的数据为空)")
    private Integer type;

    @Schema(description = "基础数据工段code")
    private String dataWorkshopCode;

    @Schema(description = "基础数据工段主键")
    private String dataWorkshopId;

    @Schema(description = "基础数据工段名称")
    private String dataWorkshopName;

    @Schema(description = "基础数据工段-简称(缩写)")
    private String dataWorkshopAbbreviation;

    @Schema(description = "状态(1-待完善,2-待审核, 3-审核通过(已审核),4-审核不通过(拒绝))")
    private Integer status;
    private String statusName;

    @Schema(description = "statuus=3,拒绝原因")
    private String rejectReason;

    @Schema(description = "完善时间(填写时间)")
    private LocalDateTime perfectTime;

    @Schema(description = "确认时间(审核确认时间)")
    private LocalDateTime confirmTime;

    @Schema(description = "计划完成时间")
    private LocalDateTime planCompleteTime;

    @Schema(description = "更改责任人显示状态  0-显示(查看、更改责任人)  1-显示(查看)")
    private Integer btnsStatus;
}
