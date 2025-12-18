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
 * 品牌表DTO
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
public class DataBrandViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 品牌表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 品牌代码
     */
    private String brandCode;

    /**
     * 品牌名称
     */
    private String brandName;
    /**
     * escm品牌名称
     */
    private String escmBrandName;

    /**
     * 来源标志
     */
    private String source;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 备注
     */
    private String memo;

    /**
     * 创建人
     */
    private String creator;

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
     * 创建人名称
     */
    private String createName;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 前端所需字段
     */
    private Boolean needOperation;

    /**
     * 来源名称
     */
    private String sourceName;

    /**
     * pdm展示
     * */
    private Integer pdmShow;

    /**
     * pdm展示中文
     * */
    private String pdmShowName;

    /**
     * 按钮类型
     * */
    private Integer btnsStatus;


    /**
     * 尺码类型代码
     * */
    private String sizeTypeCode;

    /**
     * 尺码类型名称
     * */
    private String sizeTypeName;

    /**
     * 品牌类别
     */
    private String brandCategories;

    /**
     * 启用标志（1-启用，0-禁用）
     */
    private Integer enableFlag;
    /**
     * 启用标志名称（1-是，0-否）
     */
    private String enableFlagName;
}
