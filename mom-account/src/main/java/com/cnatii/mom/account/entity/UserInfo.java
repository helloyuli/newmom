package com.cnatii.mom.account.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.account.annotation.EncryptedField;
import com.cnatii.mom.account.annotation.EncryptedTable;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 *
 * </p>
 *
 * @author zhuangwj
 * @since 2024-08-30
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@EncryptedTable
public class UserInfo extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户序号
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 工号
     */
    private String workNo;


    /**
     * 姓名
     */
    private String name;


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
    @EncryptedField
    private String idNumber;


    /**
     * 联系电话
     */
    @EncryptedField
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
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;




    /**
     * 年龄
     */
    @TableField(exist = false)
    private Integer age;
    /**
     * 工龄
     */
    @TableField(exist = false)
    private String seniority;
}
