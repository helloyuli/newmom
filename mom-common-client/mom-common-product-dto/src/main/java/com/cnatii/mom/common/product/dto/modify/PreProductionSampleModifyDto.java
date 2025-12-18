package com.cnatii.mom.common.product.dto.modify;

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
 * 产前样技术DTO
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PreProductionSampleModifyDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键集合
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 产前任务主键
     */
    private String preJobId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 任务状态(0:待分配|1:已分配|2:已完成)
     */
    private Integer taskStatus;

    /**
     * 节点(0:制版|1:唛架)
     */
    private Integer tsakNode;

    /**
     * 分配人(员工id,员工id)
     */
    private String assigneePeoples;

    /**
     * 分配人集合
     */
    private List<String> assigneePeoplesList;

    /**
     * 完成人
     */
    private String completePeople;

    /**
     * 完成时间
     */
    private LocalDateTime completeTime;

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

}
