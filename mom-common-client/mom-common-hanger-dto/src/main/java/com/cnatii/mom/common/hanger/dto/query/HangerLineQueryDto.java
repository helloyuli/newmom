package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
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
public class HangerLineQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 吊挂产线表主键
     */
    private String id;

    /**
     * 吊挂产线表主键列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;
    /**
    * 精准匹配
    */
    private String  eqTenantId;

    /**
     * 产线编号
     */
    private String lineCode;
    /**
    * 精准匹配
    */
    private String  eqLineCode;

    /**
     * 产线名称
     */
    private String lineName;
    /**
    * 精准匹配
    */
    private String  eqLineName;

    /**
     * 产线名称列表
     * */
    private List<String> lineNameList;

    /**
     * 产线状态(0:未启用|默认1:已启用)
     */
    private Boolean lineStatus;

    /**
     * 部门班组ID
     */
    private String deptId;
    /**
    * 精准匹配
    */
    private String  eqDeptId;

    /**
     * 部门班组名称
     */
    private List<String> likeDeptNameList;

    /**
     * 备注
     */
    private String remarks;
    /**
    * 精准匹配
    */
    private String  eqRemarks;

    /**
     * 创建人
     */
    private String creator;
    /**
    * 精准匹配
    */
    private String  eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
    * 精准匹配
    */
    private String  eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
    * 精准匹配
    */
    private String  eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
    * 精准匹配
    */
    private String  eqUpdateName;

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
     * 科室编号集合(来源:数据字典)
     */
    private List<String> departmentCodeList;

    /**
     * 产线负责CIID
     */
    private String sectionCiId;

    /**
     * 产线负责CIname
     */
    private String sectionCiName;

    /**
     * 计划显示(0:否 1:是)
     */
    private Boolean displayFlag;

}
