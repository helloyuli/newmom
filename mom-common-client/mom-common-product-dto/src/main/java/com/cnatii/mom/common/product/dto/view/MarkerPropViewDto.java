package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 唛架配比主表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MarkerPropViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 唛架配比主表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String styleId;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 货号色域信息-颜色
     */
    private String colourDetails;

    /**
     * 面料名称
     */
    private String fabricName;

    /**
     * 面料编号
     */
    private String fabricCode;

    /**
     * 面料颜色
     */
    private String fabricColor;

    /**
     * 幅宽
     */
    private BigDecimal fabricWidth;

    /**
     * 克重
     */
    private BigDecimal fabricWeight;

    /**
     * 采购
     */
    private BigDecimal fabricProcure;

    /**
     * 实耗
     */
    private BigDecimal fabricUse;

    /**
     * 损耗
     */
    private BigDecimal fabricLoss;

    /**
     * 单位
     */
    private String fabricUnit;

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

    /**
     * 唛架批次
     * */
    private String batchId;

    /**
     * 部位
     */
    private String component;

    /**
     * 部位代码备注
     * */
    private String partCodeMemo;

    /**
     * 唛架床次
     */
    private List<MarkerPropBedViewDto> bedList;

    /**
     * 通码状态 0-不是通码  1-是通码
     */
    private Boolean makeCodeStatus;

    /**
     * 布种
     */
    private String partCode;


    /**
     * 老的套装货号
     */
    private String oldArticleNo;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 分部件排版
     */
    private Boolean separateStatus;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailName;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 国家
     */
    private String countryName;

    /**
     * 批次名称
     */
    private String batchName;

    /**
     * 裁剪损耗
     */
    private BigDecimal cropLoss;

    /**
     * 物料计量单位
     */
    private String unit;
}
