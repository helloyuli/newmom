package com.cnatii.mom.common.product.dto.view;

import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchProcessAddDto;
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
 * 工序派工货号表DTO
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
public class ModelAnalysisDispatchViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 派工二维码
     */
    private String dispatchCode;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 工序分析主键
     */
    private String analysisId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品牌主键
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 季度编码
     */
    private String quarterCode;

    /**
     * 季度名称
     */
    private String quarterName;

    /**
     * 阶段编码
     */
    private String stageCode;

    /**
     * 阶段名称
     */
    private String stageName;

    /**
     * 款式分类主键
     */
    private String styleClassifyId;

    /**
     * 款式分类名称
     */
    private String styleClassifyName;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 状态(0-未派工,1-已派工,2-已完成)
     */
    private Integer status;

    /**
     * 状态name
     */
    private String statusName;

    /**
     * 派工类型(0:配套|1:车缝)
     */
    private Boolean dispatchType;

    /**
     * 部门主键
     */
    private String deptId;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 开始生产日期
     */
    private LocalDateTime productStartDate;

    /**
     * 结束生产日期
     */
    private LocalDateTime productEndDate;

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
     * 按钮状态
     */
    private Integer btnsStatus;


    /**
     * 版本号
     */
    private Integer versionNumber;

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
     * 生产货号
     */
    private String produceArticleNo;

    /**
     * 工序列表
     */
    private List<ModelAnalysisDispatchProcessViewDto> processList;
}
