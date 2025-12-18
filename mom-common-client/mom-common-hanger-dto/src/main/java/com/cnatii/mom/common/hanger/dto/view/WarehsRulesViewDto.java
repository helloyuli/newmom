package com.cnatii.mom.common.hanger.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 入库规则DTO
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class WarehsRulesViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 吊挂衣架表主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 入库规则编号
     */
    private String rulesCode;

    /**
     * 入库规则名称
     */
    private String rulesName;

    /**
     * 国家字段名
     */
    private String rulesCountry;

    /**
     * 国家字段名称
     */
    private String rulesCountryName;

    /**
     * 款式字段名
     */
    private String rulesStyle;

    /**
     * 款式字段名称
     */
    private String rulesStyleName;

    /**
     * 货号字段名
     */
    private String rulesArticle;

    /**
     * 货号字段名称
     */
    private String rulesArticleName;

    /**
     * 尺码字段名
     */
    private String singleFlowMeasures;

    /**
     * 尺码字段名称
     */
    private String singleFlowMeasuresName;

    /**
     * 产线字段名
     */
    private String rulesLineField;

    /**
     * 产线字段名称
     */
    private String rulesLineName;

    /**
     * 组合字段编号
     */
    private String rulesGroup;

    /**
     * 入库规则集合
     */
    private List<String> rulesGroups;

    /**
     * 组合字段名称
     */
    private String rulesGroupName;

    /**
     * 规则状态(0:未启用|默认1:已启用)
     */
    private Boolean rulesStatus;

    /**
     * 规则描述
     */
    private String rulesRemark;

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

}
