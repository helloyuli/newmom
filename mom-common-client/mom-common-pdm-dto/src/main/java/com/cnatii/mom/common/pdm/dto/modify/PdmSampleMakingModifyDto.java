package com.cnatii.mom.common.pdm.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 样衣打样管理DTO
 * </p>
 *
 * @author csy
 * @since 2024-06-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PdmSampleMakingModifyDto implements Serializable {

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
     * 打样ID
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 样衣名称
     */
    private String sampleName;

    /**
     * 创建人ID
     */
    private String creator;

    /**
     * 创建人名
     */
    private String createName;

    /**
     * 修改人ID
     */
    private String updater;

    /**
     * 修改人名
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
