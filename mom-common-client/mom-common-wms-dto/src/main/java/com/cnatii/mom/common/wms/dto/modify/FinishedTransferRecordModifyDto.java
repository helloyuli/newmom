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

/**
 * <p>
 * 成品仓调拨记录表DTO
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class FinishedTransferRecordModifyDto implements Serializable {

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
     * 装箱区主键
     */
    private String packingAreaId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 采购订单号
     */
    private String poNum;

    /**
     * 行号
     */
    private String rowNo;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 箱号
     */
    private Integer caseNo;

    /**
     * 原库区主键
     */
    private String originalAreaId;

    /**
     * 原库区名称
     */
    private String originalAreaName;

    /**
     * 调拨库区主键
     */
    private String transferAreaId;

    /**
     * 调拨库区名称
     */
    private String transferAreaName;

    /**
     * 调拨日期
     */
    private LocalDate transferDate;

    /**
     * 件数
     */
    private Integer quantity;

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
