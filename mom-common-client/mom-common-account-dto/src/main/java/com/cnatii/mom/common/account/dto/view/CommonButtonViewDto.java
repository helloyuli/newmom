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
 * 公共按钮表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-03-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CommonButtonViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 订单系数主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 公共按钮代码
     */
    private String commonButtonCode;

    /**
     * 公共按钮名称
     */
    private String commonButtonName;

    /**
     * 公共按钮类型(1-页面按钮,2-行内按钮)
     */
    private Integer commonButtonType;

    /**
     * 公共按钮类型中文
     * */
    private String commonButtonTypeName;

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
