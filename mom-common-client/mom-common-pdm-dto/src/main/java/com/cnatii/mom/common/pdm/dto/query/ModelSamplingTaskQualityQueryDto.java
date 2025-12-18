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
 * 打样管理样衣质检返工表DTO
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
public class ModelSamplingTaskQualityQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式编码模糊查询
     */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeModelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 色域信息
     */
    private String colourDetails;


    /**
     * 打样任务id
     */
    private String sampleingTaskId;


    /**
     * 部位
     */
    private String partName;


    /**
     * 部位编码
     */
    private String partCode;


    /**
     * 其他部位
     */
    private String otherPartName;


    /**
     * 疵点
     */
    private String defectName;


    /**
     * 疵点编码
     */
    private String defectCode;


    /**
     * 其他疵点
     */
    private String otherDefectName;


    /**
     * 备注
     */
    private String memo;


    /**
     * 质检返工时间
     */
    private LocalDate qualityTime;

    /**
     * 创建人
     */
    private String creator;


    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建人名称模糊查询
     */
    @QueryWrapperConfig(field = "create_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeCreateName;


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
     * 季度-字典表详情-code
     */
    @QueryWrapperConfig(ignore = true)
    private String quarterDictionaryDetailCode;

    /**
     * 品类主键
     */
    @QueryWrapperConfig(ignore = true)
    private String styleClassifyName;

    /**
     * 基础数据品牌-主键
     */
    @QueryWrapperConfig(ignore = true)
    private String brandId;


    /**
     * 阶段-字典表详情-code
     */
    @QueryWrapperConfig(ignore = true)
    private String stageDictionaryDetailCode;


    /**
     * 套装标识单个
     */
    private String suit;

}
