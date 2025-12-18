package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 吊挂产线班组详情表
 * </p>
 *
 * @author hcy
 * @since 2024-08-08
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class LineDept extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 吊挂产线班组主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
     * 组别代码
     * */
    private String deptCode;
}
