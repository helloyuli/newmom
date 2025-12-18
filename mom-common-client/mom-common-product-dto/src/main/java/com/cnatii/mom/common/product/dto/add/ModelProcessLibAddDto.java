package com.cnatii.mom.common.product.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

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
public class ModelProcessLibAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    private String modelCode;

    /**
     * 款式基础信息颜色主键
     */
    private String modelColourGroupId;

    /**
     * 色域信息
     */
    private String colourDetails;

    /**
     * 部件主键
     */
    private String componentId;

    /**
     * 部件代码
     */
    private String componentCode;

    /**
     * 部件名称
     */
    private String componentName;

    /**
     * 工序库主键
     */
    private String processLibId;

    /**
     * 工序代码
     */
    private String processCode;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 工段
     */
    private String workshopId;
    /**
     * 工段
     */
    private String workshopCode;
    /**
     * 工段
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
     * 流水时间--> 分析时间*0.7 小数点两位
     */
    private BigDecimal flowingWaterTime;

    /**
     * 工价
     */
    private BigDecimal wages;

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
     * 工序顺序号
     */
    private Integer sortNum;

    /**
     * 产线类型
     */
    private Integer lineType;

    /**
     * 下道工序主键
     */
    private String nextProcessId;

    /**
     * 上道工序主键字符串
     */
    private String beforeProcessIdStr;

    /**
     * 下道工序所属部件
     */
    private String nextComponentProcessId;

    /**
     * 标准时间
     */
    private Integer standTime;

    /**
     * 排流水时间:分析时间*0.7
     */
    private Integer drainageTime;

    /**
     * 难度系数
     */
    private BigDecimal difficultyLevel;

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
     * 工序等级名称
     * */
    private String processLevelName;

    /**
     * 款式工序分析工序主键
     */
    private String modelAnalysisProcessId;

    /**
     * 阶段(1:工序分析;2:工序编排;3:工价创建;)
     */
    private Byte stage;

    /**
     * 排序序号
     */
    private Integer sortNumber;

    /**
     * 宽放
     * */
    private BigDecimal timeAllowance;

    /**
     * 订单系数
     * */
    private BigDecimal orderCoefficient;


    /**
     * 异常时间
     * */
    private Integer abnormalTime;

    /**
     * 测定时间
     * */
    private Integer measureTime;

    /**
     * 测定件资
     * */
    private BigDecimal measurePrice;

    /**
     * 异常单价
     * */
    private BigDecimal abnormalPrice;

    /**
     * 秒标准工价
     * */
    private BigDecimal secondStandPrice;
}
