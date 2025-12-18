package com.cnatii.mom.system.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 接口列表
 * </p>
 *
 * @author lfh
 * @since 2024-09-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InterfaceTabulation extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 接口列表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 接口名称
     */
    private String interfaceName;


    /**
     * 请求方式(0:post 1:get 2:put 3.delete,数据来源：数据字典)
     */
    private String requestType;


    /**
     * 路径
     */
    private String interfaceRoute;


    /**
     * 功能描述
     */
    private String functionDescription;


    /**
     * 备注
     */
    private String remark;


}
