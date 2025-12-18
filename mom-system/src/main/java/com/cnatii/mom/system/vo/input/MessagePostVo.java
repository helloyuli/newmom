package com.cnatii.mom.system.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;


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
@Schema(description = "新增消息通知表VO")
public class MessagePostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "主题")
    @NotBlank(message = "主题不能为空")
    private String topic;

    @Schema(description = "消息内容")
    private String content;

    @Schema(description = "二级标题")
    private String secondTitle;

    @Schema(description = "消息通道(1-站内信,2-钉钉,3-邮件)")
    @NotEmpty(message = "消息通道不能为空")
    private List<Integer> channelList;

    @Schema(description = "菜单名称")
    private String menuName;

    @Schema(description = "收件人列表")
    @NotEmpty(message = "收件人不能为空")
    private List<String> recipientList;

}
