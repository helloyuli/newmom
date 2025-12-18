package com.cnatii.mom.crop.entity;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

/**
 * <p>
 * 裁剪检验关联表
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InspectRelation extends TenantEntity {


    /**
     * 主键
     */
    private String id;

    /**
     * crop_inspect表id
     */
    private String inspectId;

    /**
     * crop_quality_test_project表id
     */
    private String qualityTestProjectId;

    /**
     * 项目代码
     */
    private String qualityTestProjectCode;

    /**
     * 项目名称
     */
    private String qualityTestProjectName;

    /**
     * 数量
     */
    private Integer number;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}
