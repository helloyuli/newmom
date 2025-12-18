package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;


/**
 * <p>
 * 检验项目
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class QualityTestProject extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 检验项目主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 项目代码
     */
    private String code;

    /**
     * 项目名称
     */
    private String name;

    /**
     * 标签代码
     */
    private String labelCode;
    /**
     * 标签名称
     */
    private String labelName;

    /**
     * 质检分类主键
     */
    private String typeId;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 是否对外状态(1-是,0-否)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean foreignFlag;

    /**
     * 状态
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean status;

    /**
     * 备注
     */
    private String memo;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}
