package com.cnatii.mom.common.hanger.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂产线班组详情表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-08-08
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class LineDeptModifyDto implements Serializable {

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
     * 吊挂产线班组主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 吊挂产线主键
     */
    private String hangerLineId;

    /**
     * 部门班组ID
     */
    private String deptId;

    /**
     * 部门班组Name
     */
    private String deptName;

    /**
     * 组长id
     */
    private String leaderId;

    /**
     * 组长name
     */
    private String leaderName;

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
     * 组别代码
     * */
    private String deptCode;
}
