package com.cnatii.mom.common.wms.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
public class RelaxClothModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 松布管理id
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 出库单ID
     */
    private String outReceiptId;

    /**
     * 领料单明细主键
     */
    private String fabricPickingDetailId;

    /**
     * 松布单号
     */
    private String relaxClothCode;

    /**
     * 关联裁剪计划单号
     */
    private String cropCode;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 颜色
     */
    private String color;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 单位
     */
    private String unit;

    /**
     * 松布天数
     */
    private Integer relaxClothDays;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 备注集合
     */
    private List<String> remarkList;

    /**
     * 松布状态(0:未松布 1:已松布 2:未完成)
     */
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
     * 松布明细列表
     */
    private List<RelaxClothDetailModifyDto> relaxClothDetailPutVos;

    /**
     * 领料日期
     */
    private LocalDate pickingTime;

    /**
     * 松布日期
     */
    private LocalDateTime relaxClothTime;

    /**
     * 松布未完成原因
     */
    private String reason;

}
