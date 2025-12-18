package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式分析版本表DTO
 * </p>
 *
 * @author zyj
 * @since 2025-08-20
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisVersionQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式分析版本主键
     */
    private String id;

    /**
     * 款式分析版本主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 款式工序分析主键
     */
    private String analysisId;

    /**
     * 款式工序主键列表
     */
    private List<String> analysisIdList;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 版本号
     */
    private Integer versionNumber;

    /**
     * 版本号
     */
    @QueryWrapperConfig(field = "version_number", queryWrapperEnum = QueryWrapperEnum.NE)
    private Integer neVersionNumber;

    /**
     * 版本号列表
     */
    private List<Integer> versionNumberList;


    /**
     * 生产货号
     */
    private String produceArticleNo;


    /**
     * 货号
     */
    private String articleNo;

    /**
     * 货号集合
     */
    private List<String> articleNoList;

    /**
     * 色域信息
     */
    private String colourDetails;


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
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
