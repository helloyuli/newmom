package com.cnatii.mom.account.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

/**
 * <p>
 * 部门表
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class Dept extends TenantEntity {

    /**
     * 部门序号
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 部门名称
     */
    private String name;

    /**
     * 部门代码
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
     * 部门层级代码
     */
    private String wholeCode;

    private String wholeName;

    /**
     * 上级部门序号
     */
    private String parentId;

    /**
     * 工段id
     */
    private String workshopId;

    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 删除标识(1-已删除,0-未删除)
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

    /**
     * 顺序号
     */
    private Integer sortNum;

    /**
     * MDM组织编码
     */
    private String mdmCode;

}
