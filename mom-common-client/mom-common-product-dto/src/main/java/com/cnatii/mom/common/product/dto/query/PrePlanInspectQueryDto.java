package com.cnatii.mom.common.product.dto.query;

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
 * 封样品检DTO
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
public class PrePlanInspectQueryDto extends CommonQueryDto implements Serializable {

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
     * 产前任务主键
     */
    private String preJobId;

    /**
     * 产前任务主键
     */
    private List<String> preJobIdList;



    /**
     * 产前计划主键集合
     */
    private List<String> planIdList;

    /**
     * 检验单号
     */
    private String inspectNo;


    /**
     * 款式主键
     */
    private String modelId;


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
     * 内检结果(0-待检测,1-合格,2-不合格)
     */
    private Byte internalInspecResult;

    /**
     * 内检日期
     */
    private LocalDateTime internalInspecDate;

    /**
     * 内检人
     */
    private String internalInspecPerson;


    /**
     * 内检人名称
     */
    private String internalInspecPersonName;


    /**
     * 内检备注
     */
    private String internalInspecMemo;


    /**
     * 外检结果(0-待检测,1-合格,2-不合格)
     */
    private Byte externalInspecResult;

    /**
     * 外检日期
     */
    private LocalDateTime externalInspecDate;

    /**
     * 外检人
     */
    private String externalInspecPerson;


    /**
     * 外检人名称
     */
    private String externalInspecPersonName;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
