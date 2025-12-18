package com.cnatii.mom.common.hanger.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 入库规则DTO
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class WarehsRulesModifyDto implements Serializable {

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
     * 入库规则表主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 入库规则编号
     */
    private String rulesCode;

    /**
     * 入库规则名称
     */
    private String rulesName;

    /**
     * 组合字段编号
     */
    private String rulesGroup;

    /**
     * 规则组
     */
    private List<String> rulesGroups;

    /**
     * 组合字段名称
     */
    private String rulesGroupName;

    /**
     * 规则状态(0:未启用|默认1:已启用)
     */
    private Boolean rulesStatus;

    /**
     * 规则描述
     */
    private String rulesRemark;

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

}
