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
 * 裁片库存表DTO
 * </p>
 *
 * @author csy
 * @since 2023-11-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SupermarketStockViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式部位主键
     */
    private String modelPartId;

    /**
     * 款式部位编码
     */
    private String modelPartCode;

    /**
     * 款式部位名称
     */
    private String modelPartName;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 面料code
     */
    private String materialCode;

    /**
     * 面料名称
     */
    private String materialName;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 件数
     */
    private Integer number;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 季度code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 季度name
     */
    private String quarterDictionaryDetailName;

    /**
     * 品牌主键
     */
    private String brandId;


    /**
     * 品牌主键
     */
    private String brandName;

    /**
     * 国家名称
     * */
    private String countryName;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String colour;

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
