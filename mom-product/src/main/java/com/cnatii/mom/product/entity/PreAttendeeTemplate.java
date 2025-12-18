package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 产前会议-参会人员模板表
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PreAttendeeTemplate extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}
