package com.cnatii.mom.common.account.dto.view;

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
public class AccountDeptViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 部门序号
     */
    private String id;
    private String accountDeptId;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 部门名称
     */
    private String name;

    /**
     * 部门编码
     */
    private String deptCode;

    /**
     * 部门等级
     */
    private Byte deptLevel;
    /**
     * 部门类型 DeptTypeEnum
     */
    private Integer deptType;
    /**
     * 部门类型 DeptTypeEnum
     */
    private String deptTypeName;

    /**
     * 部门层级代码
     */
    private String wholeCode;

    private String wholeName;

    /**
     * 上级部门序号
     */
    private String parentId;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识(1-已删除,0-未删除)
     */
    private Boolean delFlag;

    private int userNum = 0;

    /**
     * 下拉框所用属性
     */
    private String key;

    /**
     * 下拉框所用属性
     */
    private String value;

    /**
     * 下拉框所用属性
     */
    private String title;

    /**
     * 子节点列表
     */
    private List<AccountDeptViewDto> children;

    /**
     * 工段id
     */
    private String workshopId;

    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 顺序号
     */
    private Integer sortNum;

    /**
     * MDM组织编码
     */
    private String mdmCode;
}
