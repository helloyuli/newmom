package com.cnatii.mom.common.wms.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 面料领料单DTO
 * </p>
 *
 * @author fyname
 * @since 2023-10-23
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class FabricPickingQueryDto extends CommonQueryDto implements Serializable {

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
     * 面料领料单主键
     */
    private String id;

    /**
     * 面料领料单主键列表
     */
    private List<String> idList;

    /**
     * 租户id
     */
    private String tenantId;
    /**
    * 精准匹配
    */
    private String  eqTenantId;

    /**
     * 裁剪任务单主键
     */
    private String instructFormId;


    /**
     * 裁剪任务单主键
     */
    private List<String> instructFormIdList;
    /**
    * 精准匹配
    */
    private String  eqInstructFormId;

    /**
     * 领料单号
     */
    private String pickingNumber;
    /**
    * 精准匹配
    */
    private String  eqPickingNumber;

    /**
     * 出库类型: 1面料领料单
     */
    private Boolean outType;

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
     * 款号
     */
    private String modelCode;
    /**
    * 精准匹配
    */
    private String  eqModelCode;

    /**
     * 颜色
     */
    private String color;
    /**
    * 精准匹配
    */
    private String  eqColor;

    /**
     * 货号
     */
    private String articleNo;
    /**
    * 精准匹配
    */
    private String  eqArticleNo;

    /**
     * 布种
     */
    private String partCode;
    /**
    * 精准匹配
    */
    private String  eqPartCode;

    /**
     * 1 自动，0 手动
     */
    private Boolean orderFrom;

    /**
     * 裁剪计划主键
     */
    private String cropPlanId;
    private List<String> cropPlanIdList;
    /**
    * 精准匹配
    */
    private String  eqCropPlanId;

    /**
     * 裁剪单号
     */
    private String cropCode;
    /**
    * 精准匹配
    */
    private String  eqCropCode;

//    /**
//     * 裁次  裁剪任务单过来的 --->没有裁次的维度了
//     */
//    private Integer cropTimes;

    /**
     * 裁剪计划裁次表主键
     */
    private String cropPlanTimesId;

    /**
     * 裁剪流水id
     */
    private Integer flowingId;

    /**
     * 状态 1正在发货，0未发货，2已发货
     */
    private Boolean status;

    /**
     * 状态 1正在发货，0未发货，2已发货
     */
    private List<Integer> statusList;

    /**
     * 应用码
     */
    private BigDecimal appNumber;

    /**
     * 创建人
     */
    private String creator;
    /**
    * 精准匹配
    */
    private String  eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
    * 精准匹配
    */
    private String  eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
    * 精准匹配
    */
    private String  eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
    * 精准匹配
    */
    private String  eqUpdateName;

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
     * -->尺码/顺序号(5xl:1-50)
     */
    private String sizeOrderNum;

    /**
     * 批次编码
     */
    @QueryWrapperConfig(ignore = true)
    private String batchNo;

    /**
     * 领料单汇总主表主键
     */
    private String fabricPickingHeaderId;

    /**
     * 领料单汇总主表主键集合
     */
    private List<String> fabricPickingHeaderIdList;

    /**
     * 领料日期
     */
    private LocalDate pickingTime;

    /**
     * 裁剪任务号
     */
    private String cropTaskCode;

    /**
     * 阶段
     */
    private String stageDictionaryDetailCode;

}
