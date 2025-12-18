package com.cnatii.mom.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 *
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-20
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class UserLoginDaily extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;


    /**
     * 使用年月
     */
    private String usedDate;


    /**
     * 工号
     */
    private String workNo;


    /**
     * 用户名
     */
    private String userName;


    /**
     * 用户类型
     */
    private Integer userType;


    /**
     * 部门ID
     */
    private String deptId;


    /**
     * 部门编码
     */
    private String deptCode;


    /**
     * 部门名称
     */
    private String deptName;


    /**
     * 使用天数
     */
    private Integer usageDays;


}
