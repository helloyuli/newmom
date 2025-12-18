package com.cnatii.mom.report.vo.output;

import com.cnatii.mom.common.entity.vo.CellConfigVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 吊挂产量上报表VO
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂产量上报表VO")
public class YieldApproveGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "吊挂产量上报主键")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "工序库主键")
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
     * 部门ID
     */
    private String deptId;

    /**
     * 部门编号
     */
    private String deptCode;

    /**
     * 部门名称
     */
    private String deptName;

    @Schema(description = "员工ID")
    private String userId;
    /**
     * 员工工号
     */
    @Schema(description = "员工工号")
    private String userWorkCode;

    @Schema(description = "员工名称")
    private String userName;

    @Schema(description = "当日产量")
    private Integer dayNum;

    /**
     * 审核数量
     */
    @Schema(description = "报工产量")
    private Integer presentNum;
    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    private Integer reportType;

    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    private String reportTypeName;


    /**
     * 表格配置
     */
    @Schema(description = "表格配置")
    private transient CellConfigVo presentNum_cellConfig;

    @Schema(description = "报工日期(年月日)")
    private LocalDate presentDate;

    @Schema(description = "审核状态(默认0:未审核|1:待审核|2:已审核|99:已上报)")
    private Integer approveStatus;

    @Schema(description = "审核状态(默认0:未审核|1:待审核|2:已审核|99:已上报)")
    private String approveStatusName;
    /**
     * 同步时间
     */
    private LocalDateTime syncTime;

    @Schema(description = "提交人ID")
    private String renderUserId;

    @Schema(description = "提交人名称")
    private String renderUserName;

    @Schema(description = "提交时间")
    private LocalDateTime renderTime;

    @Schema(description = "审核人ID")
    private String approveUserId;

    @Schema(description = "审核人名称")
    private String approveUserName;

    @Schema(description = "审核时间")
    private LocalDateTime approveTime;

    @Schema(description = "账单日期(年月日)")
    private LocalDate billDate;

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

    @Schema(description = "差异数量")
    private Integer differenceNum;

    /**
     * 工序内累计的产量总数
     */
    @Schema(description = "工序数量")
    private Integer processLibTotalNum;

    /**
     * 员工做工序的产量的总数
     */
    @Schema(description = "员工累计产量")
    private Integer userTotalNum;

    /**
     * 领裁数
     */
    @Schema(description = "领裁数")
    private Integer lineTotalNum;
    /**
     * 超报提示
     */
    @Schema(description = "超报提示")
    private String exceedMessage;

    @Schema(description = "顺序号")
    private Integer printNextId;

    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remark;

    @Schema(description = "备注")
    private List<YieldApproveGetVo> secondList;


    @Schema(description = "阶段")
    private String stage;

    @Schema(description = "工价")
    private BigDecimal wages;

    @Schema(description = "件资")
    private BigDecimal pieceCost;
}
