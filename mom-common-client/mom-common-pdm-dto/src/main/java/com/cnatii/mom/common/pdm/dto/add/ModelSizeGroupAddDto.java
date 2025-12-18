package com.cnatii.mom.common.pdm.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式尺寸表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelSizeGroupAddDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 尺码组主键
     */
    private String sizeGroupId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 详情编号
     */
    private String detailNo;

    /**
     * 部位名称
     */
    private String partName;

    /**
     * 国家
     */
    private String country;

    /**
     * 度量方法
     */
    private String measurementMethhod;

    /**
     * 规格单位
     */
    private String specificationUnit;

    /**
     * 公差
     */
    private String tolerance;

    /**
     * 排序号
     */
    private Integer sortNum;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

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
