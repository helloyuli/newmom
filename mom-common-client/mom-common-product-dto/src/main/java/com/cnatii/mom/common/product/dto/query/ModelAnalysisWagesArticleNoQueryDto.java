package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工序工价提交货号记录表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-19
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisWagesArticleNoQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 工序分析主键
     */
    private String analysisId;


    /**
     * 套装标识单个
     */
    private String suit;


    /**
     * 工段
     */
    private String workshop;


    /**
     * 工段代码
     */
    private String workshopNo;


    /**
     * 工段名称
     */
    private String workshopName;


    /**
     * 工段类型 1-线内报工  2-线外报工
     */
    private Boolean workshopType;

    /**
     * 是否拆分(默认0:否 1:是)
     */
    private Boolean splitArticleNoStatus;

    /**
     * 推送类型(1-正常 2-正常拆分货号 3-套装正常 4-套装拆分)
     */
    private Integer pushType;

    /**
     * 货号
     */
    private String articleNo;


    /**
     * 生产货号
     */
    private String produceArticleNo;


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
