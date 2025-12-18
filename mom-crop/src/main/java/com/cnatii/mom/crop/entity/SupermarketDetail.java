package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 裁片超市详情
 * </p>
 *
 * @author csy
 * @since 2023-11-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SupermarketDetail extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 出入库类型(0:出库|1:入库)
     */
    private Integer inOutType;

    /**
     * 裁片超市ID
     */
    private String supermarketId;

    /**
     * 件数
     */
    private Integer number;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 品牌
     */
    private String brandId;

    /**
     * 季度code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 国家id
     * */
    private String countryId;

    /**
     * 国家名称
     * */
    private String countryName;

    /**
     * 尺码
     * */
    private String measures;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 区域名称
     */
    private String regName;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}
