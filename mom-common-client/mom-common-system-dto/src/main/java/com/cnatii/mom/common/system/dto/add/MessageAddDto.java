package com.cnatii.mom.common.system.dto.add;

import lombok.Data;
import lombok.Builder;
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
public class MessageAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;
    /**
    * 是否跳过自动填充数据（更新人，更新时间等）
    */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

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
     * 钉钉消息内容
     * */
    private String dingTalkContent;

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
     * */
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
     * 消息通道
     * */
    private String channel;

    /**
     * 收件人
     * */
    private String recipient;

    /**
     * 收件人列表
     * */
    private List<String> recipientList;

    /**
     * 消息通道(1-站内信,2-钉钉,3-邮件)
     * */
    private List<Integer> channelList;

    /**
     * 消息id,用于钉钉撤回消息
     * */
    private String taskId;


    /**
     * 二级标题
     * */
    private String secondTitle;


    /**
     * 图片列表
     */
    private List<String> imageUrlList;

    /**
     * 预警类型
     * */
    private String warningType;

    /**
     * 是否为定时任务通知
     * */
    private Boolean jobNotice;
}
