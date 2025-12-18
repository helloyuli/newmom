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
 * 工序派工工序表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-07-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisDispatchProcessQueryDto extends CommonQueryDto implements Serializable {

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
     * 派工主键
     */
    private String dispatchId;

    /**
     * 派工主键列表
     */
    private List<String> dispatchIdList;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 货号
     */
    private String articleNo;

    /**
     * 工段id
     */
    private String workshopId;


    /**
     * 工段编码
     */
    private String workshopCode;


    /**
     * 工段名称
     */
    private String workshopName;


    /**
     * 工序主键
     */
    private String processId;

    /**
     * 工序主键
     */
    private List<String> processIdList;


    /**
     * 工序编码
     */
    private String processCode;
    @QueryWrapperConfig(field = "process_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeProcessCode;


    /**
     * 工序名称
     */
    private String processName;

    @QueryWrapperConfig(field = "process_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeProcessName;


    /**
     * 顺序号
     */
    private Integer sortNum;

    /**
     * 产线类型(1-线内,2-线外)
     */
    private Byte lineType;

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
     * 停用标志(0-启用,1-停用)
     */
    private Boolean disableFlag;

}
