package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 吊挂产线管理DTO
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class HangerLineViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 吊挂产线表主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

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
     * 产线负责CIID列表
     */
    private List<String> sectionCiIdList;

    /**
     * 备注
     */
    private String remarks;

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

    /**
     * 产线类型code
     */
    private String lineTypeCode;

    /**
     * 产线类型name
     */
    private String lineTypeName;

    /**
     * 顺序号
     */
    private Integer sortNum;

    /**
     * 科室编号(来源:数据字典)
     */
    private String departmentCode;

    /**
     * 科室Name(来源:数据字典)
     */
    private String departmentCodeName;

    /**
     * 计划显示(0:否 1:是)
     */
    private Boolean displayFlag;

    /**
     * 吊挂产线部门班组关联表
     */
    private List<LineDeptViewDto> lineDeptList;

}
