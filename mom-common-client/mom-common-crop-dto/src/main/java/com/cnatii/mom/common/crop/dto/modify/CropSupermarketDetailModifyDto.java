package com.cnatii.mom.common.crop.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁片超市详情DTO
 * </p>
 *
 * @author csy
 * @since 2023-11-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CropSupermarketDetailModifyDto implements Serializable {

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
     * 款号
     */
    private String modelCode;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 区域名称
     */
    private String regName;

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
}
