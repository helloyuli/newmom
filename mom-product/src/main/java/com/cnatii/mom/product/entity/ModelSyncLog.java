package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;


/**
 * <p>
 * 款式信息同步日志
 * </p>
 *
 * @author zhuangwj
 * @since 2024-02-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelSyncLog extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 订单批次-字典表详情-code
     */
    private String  orderBatchDictionaryDetailCode;
    /**
     * 订单批次-字典表详情-name
     */
    private String  orderBatchDictionaryDetailName;
    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;
    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailName;

    /**
     * 品牌
     */
    private String brandName;

    /**
     * 品牌
     */
    private String brandId;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailName;
    /**
     * 信息
     */
    private String message;
    /**
     * 信息
     */
    private int syncType;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

}
