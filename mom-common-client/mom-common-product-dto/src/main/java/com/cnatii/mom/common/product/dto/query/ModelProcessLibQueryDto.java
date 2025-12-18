package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式信息-工序表DTO
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelProcessLibQueryDto extends CommonQueryDto implements Serializable {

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
     * 排序序号
     */
    private Integer sortNumber;

    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 款式基础信息主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款式基础信息主键
     */
    private String modelCode;

    /**
     * 款式基础信息颜色主键
     */
    private String modelColourGroupId;
    /**
     * 精准匹配
     */
    private String eqModelColourGroupId;

    /**
     * 色域信息
     */
    private String colourDetails;
    /**
     * 精准匹配
     */
    private String eqColourDetails;

    /**
     * 部件主键
     */
    private String componentId;
    /**
     * 精准匹配
     */
    private String eqComponentId;

    /**
     * 部件主键列表
     */
    private List<String> componentIdList;

    /**
     * 部件代码
     */
    private String componentCode;
    /**
     * 精准匹配
     */
    private String eqComponentCode;

    /**
     * 部件名称
     */
    private String componentName;

    /**
     * 工序库主键
     */
    private String processLibId;
    /**
     * 精准匹配
     */
    private String eqProcessLibId;

    private List<String> processLibIdList;

    /**
     * 工序代码
     */
    private String processCode;
    /**
     * 精准匹配
     */
    private String eqProcessCode;

    /**
     * 工序名称
     */
    private String processName;
    /**
     * 精准匹配
     */
    private String eqProcessName;

    /**
     * 工段ID
     */
    private String workshopId;
    /**
     * 工段代码
     */
    private String workshopCode;
    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 宽放
     */
    private BigDecimal widthSite;

    /**
     * 分析时间
     */
    private Integer analysisTime;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 款式基础信息主键
     */
    private List<String> modelIdList;

    /**
     * 机种名称
     */
    private String machineTypeName;

    /**
     * 机种
     */
    private String machineType;

    /**
     * 款式类型
     */
    private String styleType;

    /**
     * 针梭织代码
     */
    private String knittingCode;

    /**
     * 针梭织名称
     */
    private String knittingName;

    /**
     * 针布代码
     */
    private String clothingTypeCode;

    /**
     * 针布名称
     */
    private String clothingTypeName;

    /**
     * 工序等级
     */
    private String processLevel;

    /**
     * 款式工序分析工序主键
     */
    private String modelAnalysisProcessId;

    /**
     * 阶段(1:工序分析;2:工序编排;3:工价创建;)
     */
    private Byte stage;

    /**
     * 货号
     */
    @QueryWrapperConfig(ignore = true)
    private String articleNo;
}
