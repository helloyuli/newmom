package com.cnatii.mom.account.vo.input;


import cn.afterturn.easypoi.excel.annotation.Excel;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

/**
 * 用户批量导入对象
 *
 * @author leon
 * @date 2023/02/02
 */
@Data
public class EasyPoiAccountUser {

    @Excel(name = "姓名")
    @NotBlank(message = "姓名不能为空")
    private String name;

    @Excel(name = "工号")
    @NotBlank(message = "工号不能为空")
    private String workNo;

    @Excel(name = "考勤号")
    private String presentNum;

    /**
     * 所属部门序号
     */
    private String deptId;

    @Excel(name = "所属部门")
    @NotBlank(message = "所属部门不能为空")
    private String deptName;

    /**
     * 所属岗位序号
     */
    private String postId;

    @Excel(name = "岗位")
    private String postName;


    @Excel(name = "手机号")
    private String phone;

    @Excel(name = "邮箱")
    private String email;

    @Excel(name = "部门负责人")
    private String leaderFlag;

    @Excel(name = "账号权限")
    private String roleName;

    private List<String> roleList;
}
