package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁片收发消息提醒VO
 * </p>
 *
 * @author csy
 * @since 2023-10-31
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "裁片收发消息提醒VO")
public class DispatchMsgGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪指令单包次打印记录ID")
    private String instructFormPrintId;

    @Schema(description = "消息内容")
    private String content;
}
