package com.cnatii.mom.common.wms.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * WMS松布管理DTO
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RelaxClothQueryDto extends CommonQueryDto implements Serializable {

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
     * 松布管理id
     */
    private String id;

    /**
     * 松布管理id列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 出库单ID
     */
    private String outReceiptId;

    /**
     * 出库单ID集合
     */
    private List<String> outReceiptIdList;

    /**
     * 领料单明细主键
     */
    private String fabricPickingDetailId;

    /**
     * 松布单号
     */
    private String relaxClothCode;
    /**
     * 精准匹配
     */
    private String eqRelaxClothCode;

    /**
     * 关联裁剪计划单号
     */
    private String cropCode;
    /**
     * 精准匹配
     */
    private String eqCropCode;

    /**
     * 款号
     */
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 品名
     */
    private String styleClassifyName;
    /**
     * 精准匹配
     */
    private String eqStyleClassifyName;

    /**
     * 颜色
     */
    private String color;
    /**
     * 精准匹配
     */
    private String eqColor;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 物料编号
     */
    private String materialCode;
    /**
     * 精准匹配
     */
    private String eqMaterialCode;

    /**
     * 物料名称
     */
    private String materialName;
    /**
     * 精准匹配
     */
    private String eqMaterialName;

    /**
     * 单位
     */
    private String unit;
    /**
     * 精准匹配
     */
    private String eqUnit;

    /**
     * 松布天数
     */
    private Integer relaxClothDays;

    /**
     * 备注
     */
    private String remarks;
    /**
     * 精准匹配
     */
    private String eqRemarks;

    /**
     * 松布状态(0:未松布 1:已松布 2:未完成)
     */
    @QueryWrapperConfig(ignore = true)
    private Integer relaxClothResultStatus;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 应用码数
     */
    private BigDecimal appNumber;


    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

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
     * 时间查询区间集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> relaxClothStartTimeList;

    /**
     * 领料日期
     */
    private LocalDate pickingTime;

    /**
     * 松布日期
     */
    private LocalDateTime relaxClothTime;

    /**
     *  是否完成(0:未完成 1:已完成 2:松布中）
     */
    @QueryWrapperConfig(ignore = true)
    private Integer completedStatus;

    /**
     * 发货详情id
     */
    private String shippingOrderDetailsId;

    /**
     * 松布未完成原因
     */
    private String reason;

    /**
     * 松布主表id
     */
    private String relaxClothId;

}
