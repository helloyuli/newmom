package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式消息记录表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式消息记录表VO")
public class ModelMessageRecordPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "打样任务单号")
    private String samplingTaskNo;

    @Schema(description = "收件人主键")
    private List<String> recipientIdList;

    @Schema(description = "消息内容")
    private String content;

    @Schema(description = "图片列表")
    private List<String> imageList;

    @Schema(description = "一级消息的主键")
    private String pid;

    @Schema(description = "发起节点")
    private String startNode;
}
