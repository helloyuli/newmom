package com.cnatii.mom.common.data.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 收货仓DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataReceiveWarehouseViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 收货仓主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 收货仓代码
     */
    private String code;

    /**
     * 收货仓名称
     */
    private String name;

    /**
     * 交期提前量(天)
     */
    private Integer advanceDays;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 来源
     */
    private String source;

    /**
     * 备注
     */
    private String memo;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     * */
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
     * */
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
     * 是否可以操作,前端所需字段
     */
    private Boolean needOperation;

    /**
     * 来源名称
     */
    private String sourceName;
}
