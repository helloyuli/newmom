package com.cnatii.mom.common.report.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 验片单价维护表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PriceMaintainModifyDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;
    /**
    * 是否跳过自动填充数据（更新人，更新时间等）
    */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 月份
     */
    private String month;

    /**
     * 类型
     */
    private String type;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 款式
     */
    private String styleClassifyName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailCode;

    /**
     * 订单总数量
     */
    private Long orderSumNum;

    /**
     * 验裁片数
     */
    private Integer numberOfInspectedPieces;

    /**
     * 验印绣花数
     */
    private Integer numberOfInspectedPrintsAndEmbroideries;

    /**
     * 验片总数
     */
    private Integer totalNumberOfInspectedPieces;

    /**
     * 验片单价
     */
    private BigDecimal unitPriceOfInspectedPieces;

    /**
     * 备注
     */
    private String memo;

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

}
