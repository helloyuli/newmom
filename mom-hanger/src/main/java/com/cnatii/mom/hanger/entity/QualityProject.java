package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 吊挂检验项目
 * </p>
 *
 * @author liyang
 * @since 2024-04-28
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class QualityProject extends TenantEntity implements Serializable {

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
     * 排序
     */
    private Integer sort;

    /**
     * 是否对外状态(1-是,0-否)
     */
    private Boolean foreignFlag;

    /**
     * 状态
     */
    private Boolean status;

    /**
     * 备注
     */
    private String memo;

    /**
     * 删除标记
     */
    @TableLogic
    private Boolean delFlag;

}
