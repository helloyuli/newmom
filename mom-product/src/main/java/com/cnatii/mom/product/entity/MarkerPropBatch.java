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
 * 唛架配比批次表
 * </p>
 *
 * @author WangY
 * @since 2023-09-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MarkerPropBatch extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 唛架配比批次表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 款式主键
     */
    private String styleId;

    /**
     * 批次编码
     */
    private String batchNo;

    /**
     * 批次名称
     */
    private String batchName;

    /**
     * 批次备注
     */
    private String memo;


    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;


    /**
     * 合并规则品牌表id
     */
    private String mergingRuleBrandId;

    /**
     * 推送并检查(0-未推送  1-已检查推送)
     */
    private Boolean checkPushStatus;

    /**
     * 检查推送人员
     */
    private String checkPushUser;

}
