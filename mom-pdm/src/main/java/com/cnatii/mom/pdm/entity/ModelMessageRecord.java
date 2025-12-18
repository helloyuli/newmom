package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 款式消息记录表
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelMessageRecord extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 打样任务单号
     * */
    private String samplingTaskNo;

    /**
     * 父级主键,如果是一级消息则为0
     */
    private String pid;


    /**
     * 发件人主键
     */
    private String senderId;


    /**
     * 发送人
     */
    private String sender;


    /**
     * 收件人主键
     */
    private String recipientId;


    /**
     * 收件人
     */
    private String recipient;


    /**
     * 发起节点
     * */
    private String startNode;

    /**
     * 消息内容
     */
    private String content;
    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
