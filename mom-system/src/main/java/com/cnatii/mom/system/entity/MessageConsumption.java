package com.cnatii.mom.system.entity;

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
 * 消息消费表
 * </p>
 *
 * @author WangY
 * @since 2024-07-03
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MessageConsumption extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 消息主键
     */
    private String messageId;


    /**
     * 消费者主键
     */
    private String consumerId;


    /**
     * 消费者名称
     */
    private String consumerName;


    /**
     * 状态(0-未读,1-已读)
     */
    private Integer status;

    /**
     * 标题
     * */
    private String topic;
}
