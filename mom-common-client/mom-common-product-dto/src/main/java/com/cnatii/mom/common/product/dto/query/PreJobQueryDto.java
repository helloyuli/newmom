package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 产前任务DTO
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PreJobQueryDto extends CommonQueryDto implements Serializable {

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
     * 产前计划主键
     */
    private String planId;


    /**
     * 任务单号
     */
    private String jobNo;


    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式主键集合
     */
    private List<String> modelIdList;


    /**
     * 款号
     */
    private String modelCode;

    /**
     * 款号-模糊匹配
     */
    private String likeModelCode;


    /**
     * 品类主键
     */
    private String styleClassifyId;


    /**
     * 品类-name
     */
    private String styleClassifyName;


    /**
     * 基础数据品牌-主键
     */
    private String brandId;


    /**
     * 品牌-name
     */
    private String brandName;


    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;


    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;


    /**
     * 流程编码
     */
    private String processCode;


    /**
     * 流程名称
     */
    private String processName;


    /**
     * 计划完成时间
     */
    private LocalDate planFinishDate;

    /**
     * 状态(0-待开始,1-进行中,2-已完成)
     */
    private Integer status;

    /**
     * 状态(0-待开始,1-进行中,2-已完成)
     */
    private Integer neStatus;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;

    /**
     * 需求日期
     */
    private LocalDate requiredDate;

    /**
     * 任务类型(0:封样|1:产前样)
     */
    private Integer taskType;

    /**
     * 急单状态(0:正常|1:急单)
     */
    private Boolean urgentOrderStatus;

    /**
     * 确认状态(0:未确认|1:已确认)
     */
    private Boolean confirmStatus;

    /**
     * 流水号
     */
    private Integer serialNumber;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
