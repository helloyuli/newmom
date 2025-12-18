package com.cnatii.mom.common.crop.dto.query;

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
 * 裁剪检验关联表DTO
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InspectRelationQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
    * 精准匹配
    */
    private String  eqTenantId;

    /**
     * crop_inspect表id
     */
    private String inspectId;
    private List<String> inspectIdList;
    /**
    * 精准匹配
    */
    private String  eqInspectId;

    /**
     * crop_quality_test_project表id
     */
    private String qualityTestProjectId;
    /**
    * 精准匹配
    */
    private String  eqQualityTestProjectId;

    /**
     * 项目代码
     */
    private String qualityTestProjectCode;
    /**
    * 精准匹配
    */
    private String  eqQualityTestProjectCode;

    /**
     * 项目名称
     */
    private String qualityTestProjectName;
    /**
    * 精准匹配
    */
    private String  eqQualityTestProjectName;

    /**
     * 数量
     */
    private Integer number;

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

}
