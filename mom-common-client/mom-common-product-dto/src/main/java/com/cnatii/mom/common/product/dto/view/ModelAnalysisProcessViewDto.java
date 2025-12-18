package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式工序法分析工序表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisProcessViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 款式工序分析工序主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式工序分析表主键
     */
    private String analysisId;

    /**
     * 工序代码
     */
    private String processCode;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 工序描述
     */
    private String processDescribe;

    /**
     * 工序类别
     */
    private String categoryCode;

    /**
     * 工序类别名称
     */
    private String categoryName;

    /**
     * 工序类别编码+名称
     */
    private String categoryCodeName;

    /**
     * 工序等级
     */
    private String processLevel;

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
     * 款式类型
     */
    private String styleType;

    /**
     * 部件
     */
    private String component;

    /**
     * 工段
     */
    private String workshop;

    /**
     * 工段代码
     * */
    private String workshopNo;

    /**
     * 机种
     */
    private String machineType;

    /**
     * 难度系数
     */
    private BigDecimal difficultyLevel;

    /**
     * 宽放
     */
    private BigDecimal widthSite;

    /**
     * 分析时间
     */
    private Integer analysisTime;

    /**
     * 排流水时间:分析时间*0.7
     */
    private Integer drainageTime;

    /**
     * 标准时间
     */
    private Integer standTime;

    /**
     * 工价
     */
    private BigDecimal wages;

    /**
     * 倍率工价
     */
    private BigDecimal multipleWages;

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
     * 部件名称
     * */
    private String componentName;

    /**
     * 工段名称
     * */
    private String workshopName;

    /**
     * 机种名称
     * */
    private String machineTypeName;

    /**
     * 货号
     * */
    private String articleNo;

    /**
     * 图片列表
     * */
    private List<String> imageList;

    /**
     * 视频列表
     * */
    private List<String> videoList;

    /**
     * 临时工序库主键
     * */
    private String processId;

    /**
     * 工序等级名称
     * */
    private String processLevelName;


    /**
     * 排序序号
     */
    private Integer sortNumber;

    /**
     * 成本排序序号
     * */
    private Integer costSortNumber;

    /**
     * 款式工序分析审核状态(1-待审核,2-审核通过,3-审核失败)
     * */
    private Integer processStatus;

    /**
     * 款式工序分析审核状态中文
     * */
    private String processStatusName;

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
     * 同步类型(1-新增, 2-更新)
     * */
    private Integer syncType;

    /**
     * 同步类型名称
     * */
    private String syncTypeName;

    /**
     * 同步时间
     * */
    private LocalDateTime syncTime;

    /**
     * 停用标志(0-启用,1-停用)
     * */
    private Integer disableFlag;

    /**
     * 停用标志名称
     * */
    private String disableFlagName;

    /**
     * 前端所需动态显示颜色字段
     * */
    private Integer rowColorType;

    /**
     * 前端所需动态显示颜色字段
     * */
    private Integer rowBgColor;

    /**
     * 动态按钮展示字段
     * */
    private Integer btnsStatus;

    /**
     * 前端字体回显动态
     * */
    private Integer colTextType;

    /**
     * 排单时间
     * */
    private Integer leadTime;

    /**
     * 工序备注
     * */
    private String processMemo;

    /**
     * 版本号
     */
    private Integer versionNumber;
}
