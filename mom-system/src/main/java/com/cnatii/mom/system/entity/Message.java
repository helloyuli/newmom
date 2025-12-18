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
 * 消息通知表
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class Message extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 消息类型
     */
    private Integer msgType;


    /**
     * 主题
     */
    private String topic;


    /**
     * 查询参数
     */
    private String selectParams;


    /**
     * 消息内容
     */
    private String content;


    /**
     * 状态(0-未读,1-已读,2-撤回)
     */
    private Integer status;

    /**
     * 菜单名称
     * */
    private String menuName;

    /**
     * 消息通道
     * */
    private String channel;

    /**
     * 收件人
     * */
    private String recipient;

    /**
     * 消息id,用于钉钉撤回消息
     * */
    private String taskId;

    /**
     * 二级标题
     * */
    private String secondTitle;

    /**
     * 预警类型
     * */
    private String warningType;

    /**
     * 钉钉正文
     * */
    private String dingTalkContent;
}
