package com.cnatii.mom.pdm.vo.output;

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
 * 款式消息消费表VO
 * </p>
 *
 * @author WangY
 * @since 2024-07-08
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式消息消费表VO")
public class ModelMessageConsumptionGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "消息父主键")
    private String messagePidId;

    @Schema(description = "消费者主键")
    private String consumerId;

    @Schema(description = "消费者名称")
    private String consumerName;

    @Schema(description = "状态(0-未读,1-已读)")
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

    @Schema(description = "发送人主键")
    private String senderId;

    @Schema(description = "发送人名称")
    private String sender;

    @Schema(description = "收件人")
    private String recipient;

    @Schema(description = "收件人中文列表")
    private String recipientStr;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "正文")
    private String content;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "季度名称")
    private String quarterName;

    @Schema(description = "阶段名称")
    private String stageName;

    @Schema(description = "款式图片列表")
    private List<String> modelImageUrl;

    @Schema(description = "图片列表")
    private List<String> imageUrl;

    @Schema(description = "二级标题")
    private String secondTitle;
}
