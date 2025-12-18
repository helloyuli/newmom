package com.cnatii.mom.common.pdm.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 研发机构月工资表DTO
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AgencyMonthWagesModifyDto implements Serializable {

    private static final long serialVersionUID=1L;
    /**
    * 是否跳过自动填充数据（更新人，更新时间等）
    */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 员工名称
     */
    private String userName;

    /**
     * 员工工号
     */
    private String workNo;

    /**
     * 班组主键
     */
    private String deptId;

    /**
     * 班组Code
     */
    private String deptCode;

    /**
     * 班组名称
     */
    private String deptName;

    /**
     * 机构编码(字典表)
     */
    private String agencyCode;

    /**
     * 机构名称(字典表)
     */
    private String agencyName;

    /**
     * 月份
     */
    private String month;

    /**
     * 账单日期
     */
    private LocalDate billDate;

    /**
     * 固定薪资
     */
    private BigDecimal fixedPay;

    /**
     * 评分
     */
    private BigDecimal rating;

    /**
     * 分值/元
     */
    private BigDecimal scorePerYuan;

    /**
     * 计件薪资
     */
    private BigDecimal pieceRateSalary;

    /**
     * 加班时长
     */
    private BigDecimal overtimeHours;

    /**
     * 加班单价
     */
    private Integer overtimeUnitPrice;

    /**
     * 加班工资
     */
    private BigDecimal overtimePay;

    /**
     * 补贴
     */
    private BigDecimal subsidy;

    /**
     * 扣款
     */
    private BigDecimal deduction;

    /**
     * 最终工资
     */
    private BigDecimal finalSalary;

    /**
     * 备注
     */
    private String memo;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 同步状态(0:待审核|1:已审核|99:已同步)
     */
    private Integer syncStatus;
}
