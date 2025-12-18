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
 * 产前计划-尺码DTO
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PrePlanSizeQueryDto extends CommonQueryDto implements Serializable {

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
     * 产前计划主键
     */
    private String planId;

    /**
     * 产前任务id
     */
    private String preJobId;


    /**
     * 产前任务id
     */
    private List<String> preJobIdList;

    /**
     * 产前计划主键集合
     */
    private List<String> planIdList;


    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式主键集合
     */
    private List<String> modelIdList;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色
     */
    private String colorDetail;


    /**
     * 尺码
     */
    private String measure;


    /**
     * 封样数量
     */
    private Integer sealedSampleNum;

    /**
     * 培训样/技转样数量
     */
    private Integer trainingSampleNum;

    /**
     * 产前样数量
     */
    private Integer preProductSampleNum;

    /**
     * 内检数量
     */
    private Integer internalInspectNum;

    /**
     * 外检数量
     */
    private Integer externalInspectNum;

    /**
     * 汇总数量
     */
    private Integer sumNum;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 款号品名组合字段
     */
    @QueryWrapperConfig(ignore = true)
    private String modelCodeClassifyName;

}
