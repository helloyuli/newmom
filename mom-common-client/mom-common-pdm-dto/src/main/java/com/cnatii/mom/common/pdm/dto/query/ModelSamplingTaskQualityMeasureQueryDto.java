package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 任务质检款式尺寸尺码表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelSamplingTaskQualityMeasureQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式代码
     */
    private String modelCode;


    /**
     * 款式代码(模糊查询)
     */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeModelCode;



    /**
     * 打样任务id
     */
    private String sampleingTaskId;


    /**
     * 打样任务id
     */
    private List<String> sampleingTaskIdList;



    /**
     * 尺码
     */
    private String measure;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 货号(模糊查询)
     */
    @QueryWrapperConfig(field = "article_no", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeArticleNo;

    /**
     * 颜色名称
     */
    private String colorName;


    /**
     * 样衣编号
     */
    private String sampleNo;



    /**
     * 样衣编号(模糊查询)
     */
    @QueryWrapperConfig(field = "sample_no", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeSampleNo;

    /**
     * 样衣编号列表
     */
    private List<String> sampleNoList;

    /**
     * 样衣报工人
     */
    private String seamingReportPersonId;

    /**
     * 样衣报工人name
     */
    @QueryWrapperConfig(field = "seaming_report_person_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String seamingReportPersonName;

    /**
     * 质检报工人
     */
    private String qualityReportPersonId;

    /**
     * 质检报工人name
     */
    private String qualityReportPersonName;

    /**
     * 质检报工时间
     */
    private LocalDate qualityReportDate;

    /**
     * 打印状态(0:待打印|1:已打印)
     */
    private Boolean samplePrintStatus;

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

    /**
     * 品类主键名称
     */
    private String styleClassifyName;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;
    private List<String> brandIdList;


    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;
    private List<String> quarterDictionaryDetailCodeList;


    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;
    private List<String> stageDictionaryDetailCodeList;


    /**
     * 查询时间区间
     */
    private List<String> createTimeList;
    /**
     * 业务板块-字典表详情-code
     */
    private String businessPieceId;

    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenCode;


    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 套装标识单个列表
     */
    private List<String> suitList;
}
