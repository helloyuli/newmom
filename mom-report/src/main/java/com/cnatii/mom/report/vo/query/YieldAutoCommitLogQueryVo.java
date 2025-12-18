package com.cnatii.mom.report.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-11-28
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "VO")
public class YieldAutoCommitLogQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "顺序号(仅线外类型有当前字段)")
    private Integer printNextId;

    @Schema(description = "报工日期(年月日)")
    private LocalDate presentDate;
    /**
     * 报工日期(年月日)
     */
    private List<String> presentDates;
    /**
     * 报工日期起
     */
    private LocalDate startPresentDate;

    /**
     * 报工日期止
     */
    private LocalDate endPresentDate;


    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "产线编号")
    private String lineCode;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "状态(默认0:未处理|已处理:99)")
    private Integer approveStatus;

    @Schema(description = "报工类型 1-线内报工  2-线外报工")
    private Integer reportType;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
