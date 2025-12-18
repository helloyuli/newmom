package com.cnatii.mom.common.crop.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 质检分类DTO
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
public class QualityTestTypeViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 质检分类主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 分类代码
     */
    private String code;

    /**
     * 分类名称
     */
    private String name;
    /**
     * 工段
     */
    private String workshopId;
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
