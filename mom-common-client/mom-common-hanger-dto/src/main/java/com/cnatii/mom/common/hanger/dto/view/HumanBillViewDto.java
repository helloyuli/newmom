package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 手工打菲DTO
 * </p>
 *
 * @author csy
 * @since 2024-07-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class HumanBillViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 手工打菲主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 吊挂产线ID
     */
    private String lineId;

    /**
     * 吊挂产线名称
     */
    private String lineName;

    /**
     * 吊挂产线编号
     */
    private String lineCode;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 颜色
     */
    private String color;

    /**
     * 顺序号
     */
    private Integer nextId;

    /**
     * 总件数
     */
    private Integer number;

    /**
     * 校准状态(默认0:未同步|1:已同步)
     */
    private Boolean alignStatus;

    /**
     * 同步人
     */
    private String alignUpdater;

    /**
     * 同步时间
     */
    private LocalDateTime alignTime;

    /**
     * 单件流生成状态(默认0:未生成|1:已生成)
     */
    private Boolean makeStatus;

    /**
     * 单件流生成人
     */
    private String makeUpdater;

    /**
     * 单件流生成时间
     */
    private LocalDateTime makeTime;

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

}
