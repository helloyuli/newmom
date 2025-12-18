package com.cnatii.mom.common.third.dto.wage;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 件资用户同步
 * </p>
 *
 * @author zhuangweijie
 * @since 2023-09-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ThirdUserSyncDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 工号
     */
    private String workNo;

    /**
     * 姓名
     */
    private String name;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 考勤号
     */
    private String presentNum;

    /**
     * 部门编码
     */
    private String deptCode;
    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 账号状态(0-正常,1-禁用)
     */
    private String status;

    /**
     * 性别
     */
    private String sex;
    /**
     * 出生日期
     */
    private LocalDate birthDate;
    /**
     * 离职日期
     */
    private LocalDate leavingDate;
    /**
     * 离职类型(辞职，自离，晋升，开除。)
     */
    private String leavingType;
    /**
     * 婚否
     */
    private String maritalStatus;
    /**
     * 政治面貌
     */
    private String politicalStatus;
    /**
     * 身份证
     */
    private String idNumber;
    /**
     * 联系电话
     */
    private String contactNumber;
    /**
     * 籍贯
     */
    private String nativePlace;
    /**
     * 民族
     */
    private String nation;
    /**
     * 家庭住址
     */
    private String homeAddress;
    /**
     * 毕业院校
     */
    private String graduationSchool;
    /**
     * 专业
     */
    private String major;
    /**
     * 学历
     */
    private String education;
    /**
     * 毕业时间
     */
    private LocalDate graduationDate;
    /**
     * 入厂日期
     */
    private LocalDateTime entryDate;
    /**
     * 全部门链路
     */
    private String allDeptPath;
    /**
     * 职类（计时,计件）
     */
    private String jobType;
    /**
     * 职称
     */
    private String jobTitle;
    /**
     * 宿舍类别（放空是外宿）
     */
    private String dormitoryType;
    /**
     * 退宿时间
     */
    private LocalDateTime checkOutDate;
    /**
     * 劳动合同起始日期
     */
    private LocalDateTime laborContractStartDate;
    /**
     * 劳动合同终止日期
     */
    private LocalDateTime laborContractEndDate;
    /**
     * 社保日期
     */
    private LocalDateTime socialSecurityDate;
    /**
     * 职位
     */
    private String positionName;
    /**
     * 职称
     */
    private String highestEducation;
}
