package com.cnatii.mom.common.data.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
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
@Accessors(chain = true)
@Builder
public class BasicInfoConfigDto implements Serializable {

    private static final long serialVersionUID = 1L;
    private String id;
    /**
     * 租户编号
     */
    private String tenantId;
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
    private Boolean delFlag;
}
