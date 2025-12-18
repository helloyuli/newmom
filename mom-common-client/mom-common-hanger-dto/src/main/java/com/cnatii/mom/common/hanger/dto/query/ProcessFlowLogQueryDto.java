package com.cnatii.mom.common.hanger.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式工序流日志表DTO
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProcessFlowLogQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 款式工序流日志主键
     */
    private String id;

    /**
     * 款式工序流日志主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 日志序号
     */
    private String logNo;
    /**
     * 精准匹配
     */
    private String eqLogNo;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 变更时间
     */
    private LocalDateTime chengeTime;

    /**
     * 修改人主键
     */
    private String chengePersonId;
    /**
     * 精准匹配
     */
    private String eqChengePersonId;

    /**
     * 修改人名称
     */
    private String changePersonName;
    /**
     * 精准匹配
     */
    private String eqChangePersonName;

    /**
     * 修改类型
     */
    private Byte changeType;

    /**
     * 变更字段
     */
    private String changeField;
    /**
     * 精准匹配
     */
    private String eqChangeField;

    /**
     * 变更前
     */
    private String changeBefore;
    /**
     * 精准匹配
     */
    private String eqChangeBefore;

    /**
     * 变更后
     */
    private String changeAfter;
    /**
     * 精准匹配
     */
    private String eqChangeAfter;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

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

}
