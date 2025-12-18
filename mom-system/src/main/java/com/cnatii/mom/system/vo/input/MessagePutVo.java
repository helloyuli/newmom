package com.cnatii.mom.system.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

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
@Schema(description = "更新消息通知表VO")
public class MessagePutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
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

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "菜单名称")
    private String menuName;

    @Schema(description = "消息通道")
    private String channel;
}
