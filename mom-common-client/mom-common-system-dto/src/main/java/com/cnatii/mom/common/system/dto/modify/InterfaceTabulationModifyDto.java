package com.cnatii.mom.common.system.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 接口列表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-09-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InterfaceTabulationModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 接口列表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 接口名称
     */
    private String interfaceName;

    /**
     * 请求方式(0:post 1:get 2:put 3.delete,数据来源：数据字典)
     */
    private String requestType;

    /**
     * 路径
     */
    private String interfaceRoute;

    /**
     * 功能描述
     */
    private String functionDescription;

    /**
     * 备注
     */
    private String remark;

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
     * 删除标识(默认0:未删除|1:已删除)
     */
    private Boolean delFlag;

}
