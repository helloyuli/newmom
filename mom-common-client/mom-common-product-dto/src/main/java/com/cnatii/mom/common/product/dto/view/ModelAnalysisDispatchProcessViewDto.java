package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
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
public class ModelAnalysisDispatchProcessViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 派工工序二维码
     */
    private String dispatchProcessCode;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 派工主键
     */
    private String dispatchId;

    /**
     * 派工主键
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
     * 工序编码
     */
    private String processCode;

    /**
     * 工序名称
     */
    private String processName;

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
     * 创建时间
     */
    private LocalDateTime createTime;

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
     * 款式分类名称
     */
    private String styleClassifyName;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 颜色
     */
    private String color;

    /**
     * 停用标志(0-启用,1-停用)
     */
    private Boolean disableFlag;

    /**
     * 停用标志(0-启用,1-停用)
     */
    private String disableFlagName;

    /**
     * 停用标志高亮展示
     */
    private Integer rowColorType;

    /**
     * 部件
     */
    private String component;

    /**
     * 部件名称
     * */
    private String componentName;


    /**
     * 工序派工管理用户
     */
    private List<ModelAnalysisDispatchProcessPersonViewDto> processPersonList;
}
