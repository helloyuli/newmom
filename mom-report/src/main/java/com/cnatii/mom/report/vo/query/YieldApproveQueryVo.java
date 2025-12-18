package com.cnatii.mom.report.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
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
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "吊挂产量上报表VO")
public class YieldApproveQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号-模糊")
    private String likeModelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "货号-模糊")
    private String likeArticleNo;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "工序编码")
    private String processLibCode;

    @Schema(description = "工序编码-模糊")
    private String likeProcessLibCode;

    @Schema(description = "工序名-模糊")
    private String likeProcessLibName;

    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "产线编号")
    private String lineCode;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "员工ID")
    private String userId;

    @Schema(description = "员工工号")
    private String userWorkCode;

    @Schema(description = "员工工号-模糊")
    private String likeUserWorkCode;

    @Schema(description = "员工名称")
    private String userName;

    @Schema(description = "员工名称-模糊")
    private String likeUserName;

    @Schema(description = "报工日期(年月日)")
    private LocalDate presentDate;
    /**
     * 报工日期(年月日)
     */
    private List<String> presentDates;

    /**
     * 创建时间集合
     */
    private List<String> createTimeList;
    /**
     * 报工日期起
     */
    private LocalDate startPresentDate;

    /**
     * 报工日期止
     */
    private LocalDate endPresentDate;

    @Schema(description = "审核状态(默认0:未审核|1:待审核|2:已审核)")
    private Integer approveStatus;

    @Schema(description = "审核状态列表，枚举值同审核状态")
    private List<Integer> approveStatusList;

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

    /**
     * 账单日期(年月日)
     */
    private List<String> billDates;
    /**
     * 账单日期起
     */
    private LocalDate startBillDate;

    /**
     * 账单日期止
     */
    private LocalDate endBillDate;

    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    private Integer reportType;
    @Schema(description = "顺序号")
    private Integer printNextId;
    @Schema(description = "顺序号列表")
    private List<Integer> printNextIdList;

    @Schema(description = "停用标志(0-启用,1-停用)")
    private Integer disableFlag;

    @Schema(description = "重新汇算时间")
    private LocalDate reSummarizeDate;

    @Schema(description = "工序代码精准查询")
    private String eqProcessLibCode;
}
