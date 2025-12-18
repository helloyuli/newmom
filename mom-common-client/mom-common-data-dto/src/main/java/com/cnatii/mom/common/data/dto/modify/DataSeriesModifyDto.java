package com.cnatii.mom.common.data.dto.modify;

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
 * 系列表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataSeriesModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 系列表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 系列代码
     */
    private String code;

    /**
     * 系列名称
     */
    private String name;

    /**
     * 所属板块主键列表
     */
    private List<String> businessPieceIdList;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 来源
     */
    private String source;

    /**
     * 备注
     */
    private String memo;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}
