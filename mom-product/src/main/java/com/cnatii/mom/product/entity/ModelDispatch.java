package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

/**
 * <p>
 * 款式信息-派工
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
public class ModelDispatch extends TenantEntity {

    /**
     * 主键
     */
    private String id;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    private String modelCode;

    /**
     * 工序库主键
     */
    private String processLibId;

    /**
     * 派工人id,多个逗号隔开
     */
    private String userIds;

    /**
     * 派工人name,多个逗号隔开
     */
    private String userNames;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

}
