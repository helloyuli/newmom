package com.cnatii.mom.report.vo.output;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂产量上报汇总表VO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂产量上报汇总表VO")
public class YieldApproveSummaryGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "货号")
    private String articleNo;
    /**
     * 工序ID
     */
    private String processLibId;

    @Schema(description = "工序编码")
    private String processLibCode;

    @Schema(description = "工序名")
    private String processLibName;

    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "产线编号")
    private String lineCode;

    @Schema(description = "产线名称")
    private String lineName;
    /**
     * 领裁数
     */
    @Schema(description = "领裁数")
    private Integer lineTotalNum;
    @Schema(description = "未报工数量")
    private Integer undoneNum;

    @Schema(description = "差异数量")
    private Integer differenceNum;

    @Schema(description = "汇总产量")
    private Integer summaryNum;
    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    @ExcelProperty(value = "报工类型")
    private Integer reportType;
    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    private String reportTypeName;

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


}
