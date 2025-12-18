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
public class ModelWorkshopAllocationQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "款式加工方案裁片流向主键")
    private String id;

    @Schema(description = "款式加工方案裁片流向主键列表")
    private List<String> idList;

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

    @Schema(description = "状态(1-待填写,2-待确认, 3-已确认,4-已拒绝)")
    private Integer status;

    @Schema(description = "statuus=3,拒绝原因")
    private String rejectReason;

    @Schema(description = "完善时间(填写时间)")
    private LocalDateTime perfectTime;

    @Schema(description = "确认时间(审核确认时间)")
    private LocalDateTime confirmTime;

    @Schema(description = "计划完成时间")
    private LocalDateTime planCompleteTime;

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

}
