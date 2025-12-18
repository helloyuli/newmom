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
@Schema(description = "款式消息记录表VO")
public class ModelMessageRecordGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "打样任务单号")
    private String samplingTaskNo;

    @Schema(description = "父级主键,如果是一级消息则为0")
    private String pid;

    @Schema(description = "发件人主键")
    private String senderId;

    @Schema(description = "发送人")
    private String sender;

    @Schema(description = "收件人主键")
    private String recipientId;

    @Schema(description = "收件人")
    private String recipient;

    @Schema(description = "消息内容")
    private String content;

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

    @Schema(description = "子消息列表")
    private List<ModelMessageRecordGetVo> sonList;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "款式图片列表")
    private List<String> modelImageUrlList;

    @Schema(description = "消息图片列表")
    private List<String> messageImageUrlList;

    @Schema(description = "发起节点")
    private String startNode;
}
