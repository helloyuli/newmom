package com.cnatii.mom.pdm.vo.output;


import com.cnatii.mom.common.entity.vo.BasicVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;

/**
 * <p>
 * 用户表VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "用户表VO")
public class AccountUserGetVo extends BasicVO {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "用户序号")
    private String id;


    @Schema(description = "工号")
    private String workNo;
    @Schema(description = "用户类型")
    private Integer userType;
    @Schema(description = "用户类型名称")
    private String userTypeName;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "姓名工号")
    private String nameWorkNo;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "部门序号")
    private String deptId;

    @Schema(description = "岗位序号")
    private String postId;


    @Schema(description = "账号状态(0-正常,1-禁用)")
    private Integer status;


    /**
     * 账号状态名称
     */
    private String statusName;

    /**
     * 部门名称
     */
    private String departmentName;

    /**
     * 用户id
     */
    private String accountUserId;


    @Schema(description = "员工已被选择(0-未选择,1-已选择)")
    private Boolean exist;


}
