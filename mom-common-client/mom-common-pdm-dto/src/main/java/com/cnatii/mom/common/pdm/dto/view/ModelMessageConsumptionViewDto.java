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
 * 款式消息消费表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-07-08
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelMessageConsumptionViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 消息父主键
     */
    private String messagePidId;

    /**
     * 消费者主键
     */
    private String consumerId;

    /**
     * 消费者名称
     */
    private String consumerName;

    /**
     * 状态(0-未读,1-已读)
     */
    private Integer status;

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
     * 发送人主键
     * */
    private String senderId;

    /**
     * 发送人名称
     * */
    private String sender;

    /**
     * 收件人
     * */
    private String recipient;

    /**
     * 收件人中文列表
     * */
    private String recipientStr;

    /**
     * 款式主键
     * */
    private String modelId;

    /**
     * 款式代码
     * */
    private String modelCode;

    /**
     * 正文
     * */
    private String content;

    /**
     * 品名
     * */
    private String styleClassifyName;

    /**
     * 品牌名称
     * */
    private String brandName;

    /**
     * 季度名称
     * */
    private String quarterName;

    /**
     * 阶段名称
     * */
    private String stageName;

    /**
     * 款式图片列表
     * */
    private List<String> modelImageUrl;

    /**
     * 图片列表
     */
    private List<String> imageUrl;

    /**
     * 二级标题
     * */
    private String secondTitle;
}
