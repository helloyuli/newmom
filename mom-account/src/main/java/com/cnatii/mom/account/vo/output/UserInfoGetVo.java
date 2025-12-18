package com.cnatii.mom.account.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.cnatii.mom.account.annotation.Sensitive;
import com.cnatii.mom.common.entity.vo.BasicVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDate;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-08-30
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "VO")
@ExcelIgnoreUnannotated
public class UserInfoGetVo extends BasicVO {

    private static final long serialVersionUID = 1L;

    @Schema(description = "用户序号")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "工号")
    @ExcelProperty(value = "工号", order = 1)
    private String workNo;

    @Schema(description = "姓名")
    @ExcelProperty(value = "姓名", order = 2)
    private String name;

    @Schema(description = "性别")
    private String sex;

    @Schema(description = "出生日期")
    private LocalDate birthDate;

    @Schema(description = "离职日期")
    private LocalDate leavingDate;

    @Schema(description = "离职类型(辞职，自离，晋升，开除。)")
    private String leavingType;

    @Schema(description = "离职类型(辞职，自离，晋升，开除。)")
    private String leavingTypeName;

    @Schema(description = "婚否")
    private String maritalStatus;

    @Schema(description = "政治面貌")
    private String politicalStatus;

    @Schema(description = "身份证")
    @Sensitive(type = Sensitive.SensitiveType.ID_CARD)
    private String idNumber;

    @Schema(description = "联系电话")
    @Sensitive(type = Sensitive.SensitiveType.MOBILE )
    private String contactNumber;

    @Schema(description = "籍贯")
    private String nativePlace;

    @Schema(description = "民族")
    private String nation;

    @Schema(description = "家庭住址")
    @Sensitive(type = Sensitive.SensitiveType.GENERAL)
    private String homeAddress;

    @Schema(description = "毕业院校")
    private String graduationSchool;

    @Schema(description = "专业")
    private String major;

    @Schema(description = "学历")
    private String education;

    @Schema(description = "毕业时间")
    private LocalDate graduationDate;

    @Schema(description = "入厂日期")
    private LocalDate entryDate;

    @Schema(description = "全部门链路")
    private String allDeptPath;

    @Schema(description = "职类（计时,计件）")
    private String jobType;

    @Schema(description = "职称")
    private String jobTitle;

    @Schema(description = "宿舍类别（放空是外宿）")
    private String dormitoryType;

    @Schema(description = "退宿时间")
    private LocalDate checkOutDate;

    @Schema(description = "劳动合同起始日期")
    private LocalDate laborContractStartDate;

    @Schema(description = "劳动合同终止日期")
    private LocalDate laborContractEndDate;

    @Schema(description = "社保日期")
    private LocalDate socialSecurityDate;

    @Schema(description = "职位")
    private String positionName;

    @Schema(description = "职称")
    private String highestEducation;
    /**
     * 年龄
     */
    @Schema(description = "年龄")
    private Integer age;
    /**
     * 工龄
     */
    @Schema(description = "工龄")
    private String seniority;

}
