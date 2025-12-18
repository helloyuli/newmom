package com.cnatii.mom.common.report.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂产量上报表DTO
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YieldApproveAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 工序库主键
     */
    private String processLibId;

    /**
     * 工序编码
     */
    private String processLibCode;

    /**
     * 工序名
     */
    private String processLibName;

    /**
     * 产线ID
     */
    private String lineId;

    /**
     * 产线编号
     */
    private String lineCode;

    /**
     * 产线名称
     */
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


    /**
     * 员工ID
     */
    private String userId;

    /**
     * 员工名称
     */
    private String userName;

    /**
     * 员工工号
     */
    private String userWorkCode;

    /**
     * 当日产量
     */
    private Integer dayNum;

    /**
     * 报工产量
     */
    private Integer presentNum;

    /**
     * 报工日期(年月日)
     */
    private LocalDate presentDate;

    /**
     * 审核状态(默认0:未审核|1:待审核|2:已审核)
     */
    private Integer approveStatus;

    /**
     * 提交人ID
     */
    private String renderUserId;

    /**
     * 提交人名称
     */
    private String renderUserName;

    /**
     * 提交时间
     */
    private LocalDateTime renderTime;

    /**
     * 审核人ID
     */
    private String approveUserId;

    /**
     * 审核人名称
     */
    private String approveUserName;

    /**
     * 审核时间
     */
    private LocalDateTime approveTime;

    /**
     * 账单日期(年月日)
     */
    private LocalDate billDate;


    /**
     * 报工类型 1-线内报工  2-线外报工
     */
    private Integer reportType;

    /**
     * 顺序号
     */
    private Integer printNextId;
    /**
     * 备注
     */
    private String remark;

    /**
     * 来源ID
     */
    private String sourceId;


}
