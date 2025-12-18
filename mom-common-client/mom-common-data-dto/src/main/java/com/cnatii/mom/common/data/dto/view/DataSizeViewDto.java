package com.cnatii.mom.common.data.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 尺码表DTO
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
public class DataSizeViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 尺码主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 尺码名称
     */
    private String name;

    /**
     * 尺码类型
     */
    private String sizeType;

    /**
     * 尺码类型的枚举主键
     */
    private String sizeTypeDictId;

    /**
     * 尺码类型名称
     */
    private String sizeTypeName;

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
     * 创建人名称
     * */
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

    /**
     * 前端所需字段2
     * */
    private Integer btnsStatus;

    /**
     * 来源名称
     */
    private String sourceName;


    /**
     * 特殊码标志(0-否,1-是)
     */
    private Integer specialFlag;

    /**
     * 基码标志(0-否,1-是)
     * */
    private Integer basicSizeFlag;


    /**
     * 特殊码标志名称
     */
    private String specialFlagName;

    /**
     * 基码标志名称
     * */
    private String basicSizeFlagName;

    /**
     * 子集数据
     */
    private List<DataSizeViewDto> children;
}
