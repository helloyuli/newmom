package com.cnatii.mom.common.pdm.dto.query;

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
 * 缝制报工用户汇总表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SeamingReportUserSummaryQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式id
     */
    private String modelId;


    /**
     * 款式编码
     */
    private String modelCode;
    /**
     * 款式编码(模糊)
     */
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
     * 班组主键
     */
    private String workTeamId;


    /**
     * 班组名称
     */
    private String workTeamName;


    /**
     * 报工人id
     */
    private String reportPersonId;

    /**
     * 报工人id
     */
    private List<String> reportPersonIdList;


    /**
     * 工号
     */
    @QueryWrapperConfig(field = "report_person_work_no", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String reportPersonWorkNo;


    /**
     * 报工人名称
     */
    @QueryWrapperConfig(field = "report_person_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String reportPersonName;


    /**
     * 报工数量
     */
    private Integer reportNum;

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

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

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
}
