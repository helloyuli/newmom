package com.cnatii.mom.common.hanger.dto.view;

import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 领裁日志
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ReceiveLogViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;
    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 产线ID
     */
    private String lineId;

    /**
     * 产线编号
     */
    private String lineCode;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 包ID
     */
    private String printId;

    /**
     * 顺序号
     */
    private Integer nextId;

    /**
     * 数量
     */
    private Integer num;
    /**
     * 租户编号
     */
    private String tenantId;

    /**
     * 创建者
     */
    private String creator;
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新者
     */
    private String updater;
    private String updateName;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

}
