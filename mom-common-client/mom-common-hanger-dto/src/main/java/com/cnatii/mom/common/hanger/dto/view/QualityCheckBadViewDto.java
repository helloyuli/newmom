package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class QualityCheckBadViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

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
     * 主表ID
     */
    private String checkId;

    /**
     * 疵点ID
     */
    private String defectId;

    /**
     * 疵点
     */
    private String defectName;

    /**
     * 疵点
     */
    private String defectCode;

    /**
     * 部位编码
     */
    private String partCode;

    /**
     * 部位
     */
    private String partName;

    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 疵点类型
     */
    private Integer defectType;

}
