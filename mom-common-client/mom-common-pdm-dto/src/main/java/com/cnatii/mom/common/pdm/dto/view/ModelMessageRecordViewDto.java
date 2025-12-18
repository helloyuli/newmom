package com.cnatii.mom.common.pdm.dto.view;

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
 * 款式消息记录表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelMessageRecordViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 打样任务单号
     * */
    private String samplingTaskNo;

    /**
     * 父级主键,如果是一级消息则为0
     */
    private String pid;

    /**
     * 发件人主键
     */
    private String senderId;

    /**
     * 发送人
     */
    private String sender;

    /**
     * 收件人主键
     */
    private String recipientId;

    /**
     * 收件人
     */
    private String recipient;

    /**
     * 消息内容
     */
    private String content;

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
     */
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
     * 子消息列表
     */
    private List<ModelMessageRecordViewDto> sonList;

    /**
     * 品类名称
     * */
    private String styleClassifyName;

    /**
     * 品牌名称
     * */
    private String brandName;

    /**
     * 季度
     * */
    private String quarterDictionaryDetailName;

    /**
     * 阶段
     * */
    private String stageDictionaryDetailName;

    /**
     * 款式图片列表
     * */
    private List<String> modelImageUrlList;

    /**
     * 消息图片列表
     * */
    private List<String> messageImageUrlList;


    /**
     * 发起节点
     * */
    private String startNode;

}
