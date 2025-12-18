package com.cnatii.mom.report.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 线外工序单价维护表VO
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "线外工序单价维护表VO")
public class OutsidePriceMaintainQueryVo extends CommonQueryVo implements Serializable {

    @Serial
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

    @Schema(description = "月份")
    private String month;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailCode;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "自动机工价")
    private BigDecimal automatedMachineLaborPrice;

    @Schema(description = "工段备注")
    private String workshopMemo;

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
