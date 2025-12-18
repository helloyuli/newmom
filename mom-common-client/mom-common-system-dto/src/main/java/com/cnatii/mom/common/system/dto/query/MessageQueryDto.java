package com.cnatii.mom.common.system.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 消息通知表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MessageQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 消息类型
     */
    private Integer msgType;

    /**
     * 主题
     */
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
     * 状态(0-未读,1-已读,2-撤回)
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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 菜单名称
     * */
    private String menuName;

    /**
     * 消息通道
     * */
    private String channel;

    /**
     * 消息id,用于钉钉撤回消息
     * */
    private String taskId;

    /**
     * 通知标题模糊查询
     * */
    private String likeTopic;

    /**
     * 创建时间起止期列表
     * */
    private List<LocalDateTime> createTimeList;

    /**
     * 收件人id
     */
    private String recipient;
}
