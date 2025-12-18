package com.cnatii.mom.system.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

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
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "消息通知表VO")
public class MessageQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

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

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "菜单名称")
    private String menuName;

    @Schema(description = "消息通道")
    private String channel;

    @Schema(description = "通知标题模糊查询")
    private String likeTopic;

    @Schema(description = "创建时间起止期列表")
    private List<LocalDateTime> createTimeList;
}
