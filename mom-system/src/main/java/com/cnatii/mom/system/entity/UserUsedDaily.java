package com.cnatii.mom.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDate;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import com.cnatii.mom.common.tenant.core.TenantEntity;

/**
 * <p>
 *
 * </p>
 *
 * @author zhuangwj
 * @since 2024-09-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class UserUsedDaily extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;


    /**
     * 账号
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
     * 菜单名称
     */
    private String moduleName;
    /**
     * 功能路径
     */
    private String functionPath;

    /**
     * 功能名称
     */
    private String functionName;


    /**
     * 点击频率
     */
    private Integer clickFrequency;

    /**
     * 登录日期
     */
    private LocalDate usedDate;
}
