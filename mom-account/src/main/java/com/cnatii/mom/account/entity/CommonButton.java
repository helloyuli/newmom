package com.cnatii.mom.account.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;

/**
 * <p>
 * 公共按钮表
 * </p>
 *
 * @author WangY
 * @since 2024-03-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class CommonButton extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 订单系数主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 公共按钮代码
     */
    private String commonButtonCode;

    /**
     * 公共按钮名称
     */
    private String commonButtonName;

    /**
     * 公共按钮类型(1-页面按钮,2-行内按钮)
     */
    private Integer commonButtonType;

}
