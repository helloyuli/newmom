package com.cnatii.mom.common.pdm.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 样衣品质分析DTO
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SampleClothingQualityModifyDto implements Serializable {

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
     * 款式主键
     */
    private String modelId;

    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 品牌id
     */
    private String brandId;

    /**
     * 品牌name
     */
    private String brandName;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 季度-name
     */
    private String quarterName;

    /**
     * 季度-code
     */
    private String quarterCode;

    /**
     * 阶段-name
     */
    private String stageName;

    /**
     * 阶段-code
     */
    private String stageCode;

    /**
     * 开发数
     */
    private Integer developQuantity;

    /**
     * 合格数
     */
    private Integer qualifiedQuantity;

    /**
     * 品质反馈
     */
    private String qualityFeedback;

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
     * 品质原因代码
     * */
    private String qualityReasonCode;

    /**
     * 品质原因名称
     * */
    private String qualityReasonName;
}
