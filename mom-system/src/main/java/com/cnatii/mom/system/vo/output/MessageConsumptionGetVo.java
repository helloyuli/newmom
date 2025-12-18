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
import java.util.Map;

/**
 * <p>
 * 消息消费表VO
 * </p>
 *
 * @author WangY
 * @since 2024-07-03
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "消息消费表VO")
public class MessageConsumptionGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "消息主键")
    private String messageId;

    @Schema(description = "消费者主键")
    private String consumerId;

    @Schema(description = "消费者名称")
    private String consumerName;

    @Schema(description = "状态(0-未读,1-已读)")
    private Integer status;

    @Schema(description = "状态中文")
    private String statusName;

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

    @Schema(description = "标题")
    private String topic;

    @Schema(description = "查询参数")
    private String selectParams;

    @Schema(description = "消息内容")
    private String content;

    @Schema(description = "菜单名称")
    private String menuName;

    @Schema(description = "消息通道")
    private String channel;

    @Schema(description = "消息通道中文")
    private String channelStr;

    @Schema(description = "收件人")
    private String recipient;

    @Schema(description = "参数键值对")
    private transient Map<String, Object> selectParamsMap;

    @Schema(description = "消息类型")
    private Integer msgType;

    @Schema(description = "消息类型名称")
    private String msgTypeName;

    @Schema(description = "未读数量")
    private Long noReadNum;

    @Schema(description = "图片列表")
    private List<String> imageUrl;

    @Schema(description = "二级标题")
    private String secondTitle;

    @Schema(description = "前端所用动态按钮状态")
    private Integer btnsStatus;

    /**
     * 预警类型
     * */
    @Schema(description = "预警类型")
    private String warningType;
}
