package com.cnatii.mom.common.account.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 用户表DTO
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
public class AccountUserQueryDto implements Serializable {

    @Serial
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
     * 不等于的ID列表
     */
    private List<String> neIdList;

    /**
     * 用户序号列表
     */
    private List<String> idList;

    /**
     * 用户序号
     */
    private String id;
    private String eqId;
    private String neId;

    /**
     * 角色ID
     */
    @QueryWrapperConfig(ignore = true)
    private String roleId;

    @QueryWrapperConfig(ignore = true)
    private String neRoleId;

    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 工号
     */
    @QueryWrapperConfig(field = "work_no", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String workNo;
    /**
     * 手机号
     */
    private String phone;
    /**
     * 精准匹配
     */
    private String eqPhone;

    /**
     * 工号集合
     */
    private List<String> workNoList;
    /**
     * 用户类型
     */
    private Integer userType;
    /**
     * 精准匹配
     */
    private String eqWorkNo;

    /**
     * 工号
     */
    @QueryWrapperConfig(ignore = true)
    private String orWorkNo;

    /**
     * 姓名
     */
    @QueryWrapperConfig(field = "name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String name;

    /**
     * 姓名集合
     */
    @QueryWrapperConfig(field = "name", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> nameList;

    /**
     * 精准匹配
     */
    private String eqName;

    /**
     * 邮箱
     */
    private String email;

    private String eqEmail;

    /**
     * 考勤号
     */
    private String presentNum;
    /**
     * 精准匹配
     */
    private String eqPresentNum;

    /**
     * 部门序号
     */
    private String deptId;

    /**
     * 部门id 集合
     */
    private List<String> deptIdList;

    /**
     * 精准匹配
     */
    private String eqDeptId;

    /**
     * 岗位序号
     */
    private String postId;
    /**
     * 精准匹配
     */
    private String eqPostId;

    /**
     * 岗位主键列表
     */
    private List<String> postIdList;

    /**
     * 账号状态(0-正常,1-禁用)
     */
    private Integer status;
    /**
     * 账号状态(0-正常,1-禁用)
     */
    private Integer neStatus;

    /**
     * 账号状态(0-正常,1-禁用，2-冻结)
     */
    private List<Integer> statusList;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 更新时间起
     */
    private LocalDateTime startUpdateTime;

    /**
     * 更新时间止
     */
    private LocalDateTime endUpdateTime;

    /**
     * 部门序号id
     */
    @QueryWrapperConfig(field = "dept_id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> depatIdList;

    /**
     * 登录信息聚合
     */
    @QueryWrapperConfig(field = "info_gather", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String infoGather;

    /**
     * 菜单id
     */
    @QueryWrapperConfig(ignore = true)
    private String menuId;

    /**
     * 部门代码
     */
    @QueryWrapperConfig(ignore = true)
    private String deptCode;

    /**
     * 岗位名称
     */
    @QueryWrapperConfig(ignore = true)
    private String postName;

    /**
     * 工号和姓名组合查询
     */
    @QueryWrapperConfig(ignore = true)
    private String combinedQuery;


    /**
     * 部门代码列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> deptCodeList;
}
