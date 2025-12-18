package com.cnatii.mom.common.data.dto.add;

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
 * 工序库DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataProcessLibAddDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 主键
     */
    private String id;

    /**
     * 工序代码
     */
    private String processCode;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 工序类别编码
     */
    private String categoryCode;

    /**
     * 工序类别名称
     */
    private String categoryName;

    /**
     * 机种
     */
    private String machineType;

    /**
     * code
     */
    private String machineTypeCode;

    /**
     * 机种名
     */
    private String machineName;

    /**
     * 工段
     */
    private String workshop;

    /**
     * 工段代码
     * */
    private String workshopNo;

    /**
     * code
     */
    private String workshopCode;

    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 针梭织代码
     */
    private String knittingCode;

    /**
     * code
     */
    private String knCode;

    /**
     * 针梭织名称
     */
    private String knittingName;

    /**
     * 针布代码
     */
    private String clothingTypeCode;

    /**
     * code
     */
    private String ctCode;

    /**
     * 针布名称
     */
    private String clothingTypeName;

    /**
     * 排流水时间:分析时间*0.7
     */
    private Integer drainageTime;

    /**
     * 分析时间
     */
    private Integer analysisTime;

    /**
     * 款式类型
     */
    private String styleType;

    private String styleTypeCode;

    /**
     * 款式类型名
     */
    private String styleName;

    /**
     * 部件
     */
    private String component;

    private String componentCode;

    /**
     * 部件名
     */
    private String componentName;

    /**
     * 宽放
     */
    private BigDecimal widthSite;

    /**
     * 工序等级
     */
    private String processLevel;

    /**
     * 难度系数
     */
    private BigDecimal difficultyLevel;

    /**
     * 标准时间
     */
    private Integer standTime;

    /**
     * 工价
     */
    private BigDecimal wages;

    /**
     * 梭织代码+款式品类代码+部件代码+针步类别代码
     */
    private String code;

    /**
     * 初始值0001
     */
    private Long number;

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
     * 图片列表
     */
    private List<String> imageList;

    /**
     * 视频列表
     */
    private List<String> videoList;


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

    /**
     * 品类主键
     * */
    private String styleClassifyId;
}
