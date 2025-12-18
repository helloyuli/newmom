package com.cnatii.mom.report.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 吊挂产量上报汇总查询VO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂产量上报汇总查询VO")
public class YieldApproveSummaryReportQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "产线ID")
    private String lineId;
    @Schema(description = "员工工号")
    private String userWorkCode;
    /**
     * 报工日期(年月日)
     */
    @Schema(description = "报工日期(年月日)")
    private List<String> presentDates;
    /**
     * 报工日期起
     */
    private LocalDate startPresentDate;

    /**
     * 报工日期止
     */
    private LocalDate endPresentDate;

    /**
     * 员工主键
     * */
    private String userId;

    @Schema(description = "工序编码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;
}
