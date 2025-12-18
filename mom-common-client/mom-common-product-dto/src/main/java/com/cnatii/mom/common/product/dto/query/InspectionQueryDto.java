package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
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
 * 巡检管理主表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InspectionQueryDto extends CommonQueryDto implements Serializable {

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
     * 巡检管理主键
     */
    private String id;

    /**
     * 巡检管理主键列表
     */
    private List<String> idList;


    /**
     * 巡检单号
     */
    private String inspectionNumber;


    /**
     * 班组id
     */
    private String lineId;


    /**
     * 检验类型(数据来源:数据字典)
     */
    private String inspectionTypeCode;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 检验尺码
     */
    private String sizeName;


    /**
     * 结果裁定
     */
    private String resultRuling;


    /**
     * 检验结果
     */
    private String inspectionResults;


    /**
     * 改善建议
     */
    private String recommendation;


    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 时间集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> createTimeList;

    /**
     * 品名
     */
    @QueryWrapperConfig(ignore = true)
    private String styleClassifyName;

    /**
     * 款式id集合
     */
    private List<String> modelIdList;

}
