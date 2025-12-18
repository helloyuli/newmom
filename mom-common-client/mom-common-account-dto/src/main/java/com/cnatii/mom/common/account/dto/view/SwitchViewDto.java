package com.cnatii.mom.common.account.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 功能开关表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-03-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SwitchViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 开关表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 开关代码
     */
    private String switchCode;

    /**
     * 开关名称
     */
    private String switchName;

    /**
     * 开关状态
     */
    private Integer switchFlag;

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
