package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 工作指令单裁款式设置DTO
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructSettingSortViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 工作指令单主键
     */
    private String instructFormId;
    /**
     * 国家合并规则品牌主键
     */
    private String mergingRuleBrandId;
    /**
     * 国家合并规则城市关联主键拼接(1,2,3)
     */
    private String countryIdJoint;

    /**
     * 国家合并规则城市关联名称拼接(中国,美国,其他)
     */
    private String countryNameJoint;

    /***
     * 品牌名称
     */
    private String brandName;


    /**
     * 手工维护,最大顺序号
     */
    private Integer maxNumber;

    /**
     * 唛架配比批次表主键
     */
    private String markerPropBatchId;
    /**
     * 唛架批次
     */
    private String batchNo;


    /**
     * 布种
     */
    private String partCode;

    /**
     * 最大件数
     */
    private Integer maxNum;

    /**
     * 最小件数
     */
    private Integer minNum;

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
