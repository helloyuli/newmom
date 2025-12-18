package com.cnatii.mom.common.crop.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 配套交接尺码配套明细DTO
 * </p>
 *
 * @author hcy
 * @since 2025-08-20
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MatingDeliverMeasuresDetailModifyDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 交接表主键
     */
    private String matingDeliverId;

    /**
     * 交接单号
     */
    private String matingDeliverCode;

    /**
     * 交接尺码主键
     */
    private String matingDeliverMeasuresId;

    /**
     * 顺序号
     */
    private Integer nextId;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 尺码排序
     */
    private String measuresSort;

    /**
     * 款式裁片主键
     */
    private String modelPartId;

    /**
     * 裁片布种
     */
    private String modelPartCode;

    /**
     * 裁片名称
     */
    private String modelPartName;

    /**
     * 裁片车id
     */
    private String carId;

    /**
     * 裁片车
     */
    private String carCode;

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
