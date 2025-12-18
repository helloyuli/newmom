package com.cnatii.mom.system.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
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
 * 消息通知表VO
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "消息通知表VO")
public class MessageGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "消息类型")
    private Integer msgType;

    @Schema(description = "主题")
    private String topic;

    @Schema(description = "查询参数")
    private String selectParams;

    @Schema(description = "消息内容")
    private String content;

    @Schema(description = "状态(0-未读,1-已读,2-撤回)")
    private Integer status;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "菜单名称")
    private String menuName;

    @Schema(description = "消息通道")
    private String channel;

    @Schema(description = "消息id,用于钉钉撤回消息")
    private String taskId;

    @Schema(description = "消息类型列表")
    private List<String> channelList;

    @Schema(description = "收件人列表")
    private List<String> recipientList;

    @Schema(description = "二级标题")
    private String secondTitle;

    @Schema(description = "消息类型名称")
    private String channelStr;

    @Schema(description = "状态名称")
    private String statusName;

    @Schema(description = "按钮状态")
    private Integer btnsStatus;

    @Schema(description = "预警类型")
    private String warningType;

    @Schema(description = "钉钉正文")
    private String dingTalkContent;
}
