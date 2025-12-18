package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 模板管理主表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelTemplateQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     *
     */
    private String creator;

    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;


    /**
     * 申请单号
     */
    private String applyNo;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式代码
     */
    private String modelCode;


    /**
     * 品类主键
     */
    private String styleClassifyId;


    /**
     * 品类名称
     */
    private String styleClassifyName;


    /**
     * 季度代码
     */
    private String quarterCode;


    /**
     * 季度名称
     */
    private String quarterName;

    /**
     * 阶段代码
     */
    private String stageCode;

    /**
     * 阶段名称
     */
    private String stageName;


    /**
     * 申请类型(0-大货申请,1-研发申请,2-补充申请,3-产前申请,4-销样申请)
     */
    private Integer applyType;

    /**
     * 数据类型(0-待设计,1-待制版,2-待领用,3-已完成,4-已回收)
     */
    private Integer dataStatus;

    /**
     * 数据类型(0-待设计,1-待制版,2-待领用,3-已完成,4-已回收)
     */
    @QueryWrapperConfig(ignore = true)
    private Integer queryDataStatus;

    /**
     * 申请日期
     */
    private LocalDate applyDate;

    /**
     * 计划完成日期
     */
    private LocalDate planFinishDate;

    /**
     * 计划完成日期list
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> planFinishDateList;

    /**
     * 款号品名组合字段
     */
    @QueryWrapperConfig(field = "search_criteria", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String searchCriteria;

    /**
     * 实际完成日期
     */
    private LocalDate realFinishDate;

    /**
     * 设计日期
     */
    private LocalDate designDate;

    /**
     * 制版日期
     */
    private LocalDate patternMakeDate;

    /**
     * 领用日期
     */
    private LocalDate receiveDate;

    /**
     * 工艺师主键
     */
    private String craftsmanId;


    /**
     * 工艺师名称
     */
    private String craftsmanName;


    /**
     * 设计师主键
     */
    private String designerId;


    /**
     * 设计师名称
     */
    private String designerName;


    /**
     * 制版师主键
     */
    private String patternMakerId;


    /**
     * 制版师名称
     */
    private String patternMakerName;


    /**
     * 通知人主键
     */
    private String noticeId;


    /**
     * 通知人名称
     */
    private String noticeName;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 申请创建时间起
     */
    @QueryWrapperConfig(field = "apply_date", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDate applyCreateTime;

    /**
     * 申请创建时间止
     */
    @QueryWrapperConfig(field = "apply_date", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDate applyEndCreateTime;

    /**
     * 领用创建时间起
     */
    @QueryWrapperConfig(field = "receive_date", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDate receiveCreateTime;

    /**
     * 领用创建时间止
     */
    @QueryWrapperConfig(field = "receive_date", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDate receiveEndCreateTime;

    /**
     * 计划完成创建时间起
     */
    @QueryWrapperConfig(field = "plan_finish_date", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDate planCreateTime;

    /**
     * 计划完成创建时间止
     */
    @QueryWrapperConfig(field = "plan_finish_date", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDate planEndCreateTime;

    /**
     * 申请时间list
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> applyDateList;

    /**
     * 领用时间list
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> receiveDateList;

    /**
     * 设计人与制版人组合字段
     */
    @QueryWrapperConfig(field = "design_pattern_maker_id", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String designPatternMakerId;

    /**
     * 模板状态集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<Integer> countStatusList;

    /**
     * 审核状态(0-待审核 1-审核中 2-审核通过 3-审核驳回)
     */
    private Integer auditStatus;

    /**
     * 当前审核人ID
     */
    private String auditPerson;

}
