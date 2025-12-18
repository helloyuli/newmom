package com.cnatii.mom.common.system.dto.view;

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
 * 消息消费表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-07-03
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MessageConsumptionViewDto implements Serializable {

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
     * 消息主键
     */
    private String messageId;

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
     * 状态中文
     * */
    private String statusName;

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
     * 标题
     * */
    private String topic;


    /**
     * 查询参数
     */
    private String selectParams;


    /**
     * 消息内容
     */
    private String content;

    /**
     * 菜单名称
     * */
    private String menuName;

    /**
     * 消息通道
     * */
    private String channel;

    /**
     * 消息通道中文
     * */
    private String channelStr;

    /**
     * 收件人
     * */
    private String recipient;

    /**
     * 参数键值对
     * */
    private transient Map<String, Object> selectParamsMap;

    /**
     * 消息类型
     * */
    private Integer msgType;

    /**
     * 消息类型名称
     * */
    private String msgTypeName;

    /**
     * 未读数量
     */
    private Long noReadNum;

    /**
     * 图片列表
     * */
    private List<String> imageUrl;

    /**
     * 二级标题
     * */
    private String secondTitle;

    /**
     * 前端所用动态按钮状态
     * */
    private Integer btnsStatus;

    /**
     * 预警类型
     * */
    private String warningType;
}
