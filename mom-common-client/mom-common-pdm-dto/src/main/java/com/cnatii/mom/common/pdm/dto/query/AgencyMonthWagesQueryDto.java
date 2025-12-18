package com.cnatii.mom.common.pdm.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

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
public class AgencyMonthWagesQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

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
     * 员工名称-模糊
     */
    private String likeUserName;


    /**
     * 员工工号
     */
    private String workNo;

    /**
     * 员工工号-模糊
     */
    private String likeWorkNo;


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
     * 机构编码-模糊
     */
    private String likeAgencyCode;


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
     * 评分
     */
    private BigDecimal rating;

    /**
     * 分值/元
     */
    private BigDecimal scorePerYuan;

    /**
     * 固定薪资
     */
    private BigDecimal fixedPay;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 同步状态(0:待审核|1:已审核|99:已同步)
     */
    private Integer syncStatus;

}
