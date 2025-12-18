package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 基础信息配置
 * </p>
 *
 * @author zhuangwj
 * @since 2023-10-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class BasicInfoConfig extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 类型（tree，grid）
     */
    private String type;
    /**
     * 父级id
     */
    private String parentId;
    /**
     * 备注
     */
    private String remark;
    /**
     * 排序
     */
    private Integer sort;

    /**
     * 代码
     */
    private String code;
    /**
     * 名称
     */
    private String name;
    /**
     * 扩展字段
     */
    private String exdStr1;
    /**
     * 扩展字段
     */
    private String exdStr2;
    /**
     * 扩展字段
     */
    private String exdStr3;
    /**
     * 扩展字段
     */
    private String exdStr4;
    /**
     * 扩展字段
     */
    private String exdStr5;
    /**
     * 扩展字段
     */
    private String exdStr6;
    /**
     * 扩展字段
     */
    private String exdStr7;
    /**
     * 扩展字段
     */
    private String exdStr8;
    /**
     * 扩展字段
     */
    private String exdStr9;
    /**
     * 扩展字段
     */
    private String exdStr10;
    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
