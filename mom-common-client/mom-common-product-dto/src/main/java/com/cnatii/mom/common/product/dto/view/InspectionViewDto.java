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
 * 巡检管理主表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InspectionViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 巡检管理主键
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 巡检单号
     */
    private String inspectionNumber;

    /**
     * 班组id
     */
    private String lineId;

    /**
     * 检验类型(数据来源:数据字典)
     */
    private String inspectionTypeCode;

    /**
     * 检验类型(数据来源:数据字典)
     */
    private String inspectionTypeName;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 检验尺码
     */
    private String sizeName;

    /**
     * 结果裁定
     */
    private String resultRuling;

    /**
     * 检验结果
     */
    private String inspectionResults;

    /**
     * 改善建议
     */
    private String recommendation;

    /**
     * 备注
     */
    private String remark;

    /**
     * 排序
     */
    private Integer sort;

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
     * 生产班组名称
     */
    private String lineName;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 订单数量
     */
    private Long number;
}
