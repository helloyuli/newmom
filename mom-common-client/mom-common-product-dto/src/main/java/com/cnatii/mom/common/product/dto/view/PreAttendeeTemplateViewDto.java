package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 产前会议-参会人员模板表DTO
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
public class PreAttendeeTemplateViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 版本id
     */
    private String templateVersionId;

    /**
     * 版本名称
     */
    private String templateVersionName;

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
     * 责任人集合
     */
    private List<String> responsiblePersonList;

    /**
     * 默认下拉用户数据
     */
    private List<Map<String, String>> defaultUserList;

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
