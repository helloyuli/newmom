package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工作指令单裁款式国家订单VO
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Schema(description = "工作指令单裁款式国家订单VO")
public class InstructSettingOrderQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "工作指令单款式设置主键")
    private String instructSettingSortId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "订单数量")
    private Integer orderNum;

    @Schema(description = "加裁数量")
    private Integer cutNum;

    @Schema(description = "合计数量")
    private Integer sumNum;

    @Schema(description = "裁剪数量")
    private Integer cropNum;

    @Schema(description = "差异数量")
    private Integer diffNum;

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

    @Schema(description = "裁剪指令单主表id")
    private String productInstructCropId;

    @Schema(description = "裁剪指令单类型(1-销售订单 2-补裁 3-培训样)")
    private Integer instructCropType;

}
