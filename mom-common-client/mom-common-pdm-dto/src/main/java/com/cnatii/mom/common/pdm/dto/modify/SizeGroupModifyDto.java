package com.cnatii.mom.common.pdm.dto.modify;

import com.cnatii.mom.common.pdm.dto.add.SizeGroupMeasureAddDto;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式尺寸库DTO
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
public class SizeGroupModifyDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类名称
     */
    private String styleClassifyName;

    /**
     * 品牌主键
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 性别代码
     */
    private String sexCode;

    /**
     * 性别名称
     */
    private String sexName;

    /**
     * 上下装名称
     */
    private String udClothingName;

    /**
     * 上下装代码
     */
    private String udClothingCode;

    /**
     * 针梭织名称
     */
    private String knitWovenName;

    /**
     * 针梭织代码
     */
    private String knitWovenCode;

    /**
     * 版本名称
     */
    private String versonName;

    /**
     * 尺码列表
     */
    private String measureList;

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
    /**
     * 尺码列表
     */
    private List<SizeGroupMeasureAddDto> sizeGroupMeasureList;
}
