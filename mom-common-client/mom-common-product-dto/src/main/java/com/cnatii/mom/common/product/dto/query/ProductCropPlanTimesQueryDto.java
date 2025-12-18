package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 裁剪计划裁次表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProductCropPlanTimesQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 裁剪计划详情表主键
     */
    private String id;

    /**
     * 裁剪计划详情表主键列表
     */
    private List<String> idList;

    /**
     * 裁剪计划主键
     */
    private String cropPlanId;

    /**
     * 裁剪计划主键列表
     * */
    private List<String> cropPlanIdList;

    /**
    * 精准匹配
    */
    private String  eqCropPlanId;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 款式主键
     */
    private List<String> modelIdList;
    /**
    * 精准匹配
    */
    private String  eqModelId;

    /**
     * 货号
     */
    private String articleNo;
    /**
    * 精准匹配
    */
    private String  eqArticleNo;

    /**
     * 部位代码
     */
    private String partCode;
    /**
     * 不等于布种
     */
    private String nePartCode;
    /**
     * 布种备注
     */
    private String partCodeMemo;
    /**
    * 精准匹配
    */
    private String  eqPartCode;

    /**
     * 部位代码列表
     * */
    private List<String> partCodeList;


    /**
     * 工作指令单主键
     * */
    private String instructFormId;

    /**
     * 工作指令单床次
     * */
    @QueryWrapperConfig(ignore = true)
    private Integer instructFormBedNum;

    /**
     * 唛架批次主键
     * */
    private String markerBatchId;

    /**
     * 唛架批次
     * */
    private String markerBatchName;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 是否为主身面料(1-是,0-否)
     */
    private Boolean mainFlag;

    /**
     * 裁剪指令单号
     */
    private String cropInstructFormCode;
    /**
    * 精准匹配
    */
    private String  eqCropInstructFormCode;

    /**
     * 裁剪指令单顺序号
     */
    private String cropInstructFormSort;
    /**
    * 精准匹配
    */
    private String  eqCropInstructFormSort;

    /**
     * 唛架床次
     */
    private Integer markerBedNum;

    /**
     * 唛架长度
     * */
    private BigDecimal markerLength;

    /**
     * 本次层数
     */
    private Integer currentStorey;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 裁剪单号
     * */
    private String cropCode;


    /**
     * 停止使用状态使用状态  0-否   1-是
     */
    private Boolean  stopUseStatus;


    /**
     * 查询字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> selectColumns;

    /**
     * 分组字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> groupByColumns;
    /**
     * 排序状态
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean sortStatus;

}
