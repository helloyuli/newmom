package com.cnatii.mom.common.account.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 部门表DTO
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AccountDeptQueryDto implements Serializable {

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
     * 部门序号
     */
    private String id;

    private String neId;

    @QueryWrapperConfig(ignore = true)
    private List<String> neIdList;

    /**
     * 部门序号列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 部门名称
     */
    private String name;
    /**
     * 精准匹配
     */
    private String eqName;

    /**
     * 部门编码
     */
    @QueryWrapperConfig(field = "dept_code", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String deptCode;

    /**
     * 精准匹配
     */
    private String eqDeptCode;

    /**
     * 部门类型 DeptTypeEnum
     */
    private Integer deptType;

    /**
     * 部门编码集合
     */
    @QueryWrapperConfig(field = "dept_code", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> deptCodeList;

    /**
     * 部门等级
     */
    private Byte deptLevel;

    /**
     * 部门层级代码
     */
    private String wholeCode;
    /**
     * 精准匹配
     */
    private String eqWholeCode;

    /**
     * 部门层级代码集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> wholeCodeList;

    /**
     * 上级部门序号
     */
    private String parentId;
    /**
     * 精准匹配
     */
    private String eqParentId;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识(1-已删除,0-未删除)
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
     * parent_id 为空
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean parentIdNullFlag;

    /**
     * 部门名称列表
     */
    private List<String> nameList;

    /**
     * 部门层级代码右模糊查询匹配
     */
    @QueryWrapperConfig(ignore = true)
    private String rightWholeCode;

    /**
     * 工段id
     */
    private String workshopId;

    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 上级部门id列表
     */
    private List<String> parentIdList;

    /**
     * 产线id
     */
    @QueryWrapperConfig(ignore = true)
    private String lineId;

    /**
     * 顺序号
     */
    private Integer sortNum;

    /**
     * MDM组织编码
     */
    private String mdmCode;
}
