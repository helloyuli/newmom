package com.cnatii.mom.common.account.dto.view;

import com.cnatii.mom.common.entity.vo.BasicVO;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-08-30
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class UserInfoViewDto extends BasicVO {

    private static final long serialVersionUID = 1L;

    /**
     * 用户序号
     */
    private String id;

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
     * 删除标识
     */
    private Boolean delFlag;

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
     * 离职类型Name(辞职，自离，晋升，开除。)
     */
    private String leavingTypeName;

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
    private LocalDate entryDate;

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
    private LocalDate checkOutDate;

    /**
     * 劳动合同起始日期
     */
    private LocalDate laborContractStartDate;

    /**
     * 劳动合同终止日期
     */
    private LocalDate laborContractEndDate;

    /**
     * 社保日期
     */
    private LocalDate socialSecurityDate;

    /**
     * 职位
     */
    private String positionName;

    /**
     * 职称
     */
    private String highestEducation;
    /**
     * 年龄
     */
    private String age;
    /**
     * 工龄
     */
    private String seniority;
}
