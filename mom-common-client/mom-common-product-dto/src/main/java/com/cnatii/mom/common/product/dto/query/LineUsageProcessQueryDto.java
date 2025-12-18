package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 线用量工序表DTO
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class LineUsageProcessQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键ID
     */
    private String id;

    /**
     * 主键ID列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 线用量主表ID
     */
    private String lineUsageId;

    /**
     * 线用量主表ID列表
     */
    private List<String> lineUsageIdList;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式编码
     */
    private String modelCode;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 工序名称
     */
    private String likeProcessName;

    /**
     * 车种ID
     */
    private String deviceTypeId;

    /**
     * 车种名称
     */
    private String deviceTypeName;

    /**
     * 工段
     */
    private String workshop;

    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 部件编码
     */
    private String component;

    /**
     * 部件名称
     */
    private String componentName;

    /**
     * 线迹代码
     */
    private String stitchType;

    /**
     * 车缝长度
     */
    private BigDecimal stitchLength;

    /**
     * 总长
     */
    private BigDecimal totalLength;

    /**
     * 原总长
     */
    private BigDecimal originalLength;

    /**
     * 创建人主键
     */
    private String creator;

    /**
     * 创建人姓名
     */
    private String createName;

    /**
     * 修改人主键
     */
    private String updater;

    /**
     * 修改人姓名
     */
    private String updateName;

    /**
     * 修改时间
     */
    private String updateTime;

    /**
     * 删除标识：0-未删除 1-已删除
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private String startCreateTime;

    /**
     * 创建时间止
     */
    private String endCreateTime;

}
