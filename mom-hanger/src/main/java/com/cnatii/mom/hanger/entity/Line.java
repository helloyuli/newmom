package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 吊挂产线管理
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class Line extends TenantEntity {

    /**
     * 吊挂产线表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 产线编号
     */
    private String lineCode;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 产线状态(0:未启用|默认1:已启用)
     */
    private Boolean lineStatus;

    /**
     * 部门班组拼接(1,2,3)
     */
    private String deptId;
    /**
     * 部门班组拼接(1,2,3)
     */
    private String deptName;

    /**
     * 产线课长ID
     */
    private String sectionChiefId;
    /**
     * 产线课长name
     */
    private String sectionChiefName;

    /**
     * 产线负责CIID
     */
    private String sectionCiId;

    /**
     * 产线负责CIname
     */
    private String sectionCiName;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 产线类型code
     */
    private String lineTypeCode;

    /**
     * 产线类型name
     */
    private String lineTypeName;

    /**
     * 是否切线标识(0:否|默认1:是)
     */
    private Integer changeFlag;

    /**
     * 顺序号
     */
    private Integer sortNum;

    /**
     * 科室编号(来源:数据字典)
     */
    private String departmentCode;

    /**
     * 计划显示(0:否 1:是)
     */
    private Boolean displayFlag;

}
