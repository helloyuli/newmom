package com.cnatii.mom.common.data.dto.view;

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
 * 数据字典详情表DTO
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
public class DataDictionaryDetailViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 数据字典详情表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 数据字典类型
     */
    private String dictionaryCode;

    /**
     * 编码
     */
    private String dictCode;

    /**
     * 名称
     */
    private String dictName;

    /**
     * 排序
     */
    private Integer dictSort;

    /**
     * 备注
     */
    private String memo;

    /**
     * 默认标志
     */
    private Boolean defaultFlag;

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
     * 是否可以操作,前端所需字段
     */
    private Boolean needOperation;
}
