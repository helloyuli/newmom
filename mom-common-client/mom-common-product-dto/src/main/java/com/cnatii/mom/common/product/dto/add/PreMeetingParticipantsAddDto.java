package com.cnatii.mom.common.product.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 产前会议-参会人员DTO
 * </p>
 *
 * @author lfh
 * @since 2025-10-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PreMeetingParticipantsAddDto implements Serializable {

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
     * 租户号
     */
    private String tenantId;

    /**
     * 会议主键
     */
    private String prePlanMeetingId;

    /**
     * 任务code(数据来源:数据字典)
     */
    private String taskCode;

    /**
     * 任务名称(数据来源:数据字典)
     */
    private String taskName;

    /**
     * 责任人(员工id,员工id)
     */
    private String responsiblePersons;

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
     * 责任人(员工id,员工id)集合
     */
    private List<String> responsiblePersonList;

}
