package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

/**
 * <p>
 * 款式基础信息-部件表
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelComponent extends TenantEntity {

    /**
     * 应用授权主键
     */
    private String id;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 部件主键
     */
    private String componentId;

    /**
     * 部件代码
     */
    private String componentCode;

    /**
     * 部件名称
     */
    private String componentName;
    /**
     * 阶段(1:工序分析;2:工序编排;3:工价创建;)
     */
    private Byte stage;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 排序序号
     */
    private Integer sortNumber;

}
