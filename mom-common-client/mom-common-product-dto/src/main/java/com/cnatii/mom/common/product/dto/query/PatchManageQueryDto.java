package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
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
 * 补片管理表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-09-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PatchManageQueryDto extends CommonQueryDto implements Serializable {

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
     * 补片管理id
     */
    private String id;

    /**
     * 补片管理id列表
     */
    private List<String> idList;


    /**
     * 款式id
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品名
     */
    private String styleClassifyName;


    /**
     * 班组id
     */
    private String lineId;


    /**
     * 申请人
     */
    private String applicant;


    /**
     * 补片日期
     */
    private LocalDate patchDate;

    /**
     * 工序id
     */
    private String modelAnalysisProcessId;


    /**
     * 补片类型有序拼接数值字段(1,2,3)
     */
    private String patchTypeValues;


    /**
     * 补片类型有序拼接code字段(1,2,3)
     */
    private String patchTypeCodes;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 款式id集合
     */
    private List<String> modelIdList;

    /**
     * 补片类型创建日期集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> createTimeList;
}
