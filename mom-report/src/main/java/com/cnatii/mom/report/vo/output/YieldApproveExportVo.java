package com.cnatii.mom.report.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂产量上报表VO
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Data
@ToString
@ExcelIgnoreUnannotated
public class YieldApproveExportVo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "款号")
    @ExcelProperty(value = "款号", order = 2)
    private String modelCode;

    @Schema(description = "阶段")
    @ExcelProperty(value = "阶段", order = 3)
    private String stage;

    @Schema(description = "货号")
    @ExcelProperty(value = "货号", order = 4)
    private String articleNo;

    @Schema(description = "颜色")
    @ExcelProperty(value = "颜色", order = 3)
    private String color;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "工序编码")
    @ExcelProperty(value = "工序编码", order = 5)
    private String processLibCode;

    @Schema(description = "工序名")
    @ExcelProperty(value = "工序名称", order = 6)
    private String processLibName;

    @Schema(description = "工价")
    @ExcelProperty(value = "工价", order = 7)
    private Double wages;

    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "产线编号")
    private String lineCode;

    @Schema(description = "产线名称")
    @ExcelProperty(value = "产线名称", order = 1)
    private String lineName;

    @Schema(description = "员工ID")
    private String userId;
    /**
     * 员工工号
     */
    @Schema(description = "员工工号")
    @ExcelProperty(value = "员工工号", order = 7)
    private String userWorkCode;

    @Schema(description = "员工姓名")
    @ExcelProperty(value = "员工姓名", order = 8)
    private String userName;
    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    @ExcelProperty(value = "报工类型", order = 8)
    private String reportTypeName;

    @Schema(description = "当日产量")
    @ExcelProperty(value = "当日产量", order = 9)
    private Integer dayNum;

    /**
     * 审核数量
     */
    @Schema(description = "报工产量")
    @ExcelProperty(value = "报工产量", order = 10)
    private Integer presentNum;

    @Schema(description = "件资")
    @ExcelProperty(value = "件资", order = 10)
    private Integer pieceCost;

    @Schema(description = "报工日期(年月日)")
    @ExcelProperty(value = "报工日期", order = 12)
    private LocalDate presentDate;

    @Schema(description = "审核状态(默认0:未审核|1:待审核|2:已审核|99:已上报)")
    private Integer approveStatus;

    @Schema(description = "审核状态(默认0:未审核|1:待审核|2:已审核|99:已上报)")
    @ExcelProperty(value = "审核状态", order = 14)
    private String approveStatusName;

    @Schema(description = "提交人ID")
    private String renderUserId;

    @Schema(description = "提交人名称")
    @ExcelProperty(value = "提交人名称", order = 18)
    private String renderUserName;

    @Schema(description = "提交时间")
    @ExcelProperty(value = "提交时间", order = 19)
    private LocalDateTime renderTime;

    @Schema(description = "审核人ID")
    private String approveUserId;

    @Schema(description = "审核人名称")
    @ExcelProperty(value = "审核人姓名", order = 20)
    private String approveUserName;

    @Schema(description = "审核时间")
    @ExcelProperty(value = "审核时间", order = 21)
    private LocalDateTime approveTime;

    @Schema(description = "账单日期(年月日)")
    @ExcelProperty(value = "账单日期", order = 13)
    private LocalDate billDate;

    @Schema(description = "差异数量")
    @ExcelProperty(value = "差异数量", order = 11)
    private Integer differenceNum;

    /**
     * 工序内累计的产量总数
     */
    @Schema(description = "工序数量")
    @ExcelProperty(value = "工序累计产量", order = 16)
    private Integer processLibTotalNum;

    /**
     * 员工做工序的产量的总数
     */
    @Schema(description = "员工累计产量")
    @ExcelProperty(value = "员工累计产量", order = 17)
    private Integer userTotalNum;

    /**
     * 领裁数
     */
    @Schema(description = "领裁数")
    @ExcelProperty(value = "领裁数", order = 15)
    private Integer lineTotalNum;
    /**
     * 顺序号
     */
    @ExcelProperty(value = "顺序号", order = 11)
    private Integer printNextId;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注", order = 11)
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty(value = "创建时间", order = 22)
    private LocalDateTime createTime;
}
