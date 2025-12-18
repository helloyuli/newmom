package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 裁片库存表
 * </p>
 *
 * @author csy
 * @since 2023-11-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SupermarketStock extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 品牌主键
     */
    private String brandId;


    /**
     * 国家code
     * */
    private String countryCode;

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
     * 删除标识
     */
    private Boolean delFlag;

}
