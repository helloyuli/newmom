package com.cnatii.mom.common.system.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 消息通知表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MessageViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 菜单名称
     * */
    private String menuName;


    /**
     * 状态(0-未读,1-已读,2-撤回)
     */
    private String statusName;

    /**
     * 通知状态
     */
    private String noticStatus;

    /**
     * 消息通道
     * */
    private String channel;


    /**
     * 消息类型列表
     * */
    private List<String> channelList;

    /**
     * 消息类型名称
     * */
    private String channelStr;

    /**
     * 收件人
     * */
    private String recipient;

    /**
     * 收件人列表
     * */
    private List<String> recipientList;

    /**
     * 消息id,用于钉钉撤回消息
     * */
    private String taskId;

    /**
     * 二级标题
     * */
    private String secondTitle;

    /**
     * 按钮状态
     * */
    private Integer btnsStatus;

    /**
     * 预警类型
     * */
    private String warningType;

    /**
     * 钉钉正文
     * */
    private String dingTalkContent;
}
