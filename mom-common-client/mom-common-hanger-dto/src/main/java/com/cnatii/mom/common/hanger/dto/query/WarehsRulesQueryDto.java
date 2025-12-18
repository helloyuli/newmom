package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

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
public class WarehsRulesQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 吊挂衣架表主键
     */
    private String id;

    /**
     * 吊挂衣架表主键列表
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> idList;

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
     * 组别字段名
     */
    private String rulesLineField;

    /**
     * 组别字段名称
     */
    private String rulesLineName;

    /**
     * 组合字段编号
     */
    private String rulesGroup;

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
     * 创建时间起
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime endCreateTime;

}
