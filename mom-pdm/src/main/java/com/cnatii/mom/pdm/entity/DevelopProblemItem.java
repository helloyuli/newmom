package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 开发问题汇总明细表
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class DevelopProblemItem extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 开发问题汇总主表主键
     */
    private String developProblemId;


    /**
     * 基础数据流程配置表Id
     */
    private String dataProcessConfigId;


    /**
     * 流程名称
     */
    private String processName;


    /**
     * 问题描述
     */
    private String problemDescribe;



    /**
     * 问题分类代码
     */
    private String problemReasonCode;

    /**
     * 问题分类名称
     * */
    private String problemReasonName;
}
