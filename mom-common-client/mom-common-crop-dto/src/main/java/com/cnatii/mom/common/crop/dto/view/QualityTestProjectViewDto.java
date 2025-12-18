package com.cnatii.mom.common.crop.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 检验项目DTO
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class QualityTestProjectViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 检验项目主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 项目代码
     */
    private String code;

    /**
     * 项目名称
     */
    private String name;
    /**
     * 标签代码
     */
    private String labelCode;
    /**
     * 标签名称
     */
    private String labelName;

    /**
     * 质检分类主键
     */
    private String typeId;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 是否对外状态(1-是,0-否)
     */
    private Boolean foreignFlag;

    /**
     * 状态
     */
    private Boolean status;

    /**
     * 备注
     */
    private String memo;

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
