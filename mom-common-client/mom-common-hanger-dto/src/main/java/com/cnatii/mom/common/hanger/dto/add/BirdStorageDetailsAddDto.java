package com.cnatii.mom.common.hanger.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 鸟勾存储站位库存明细(衣架级别)DTO
 * </p>
 *
 * @author lfh
 * @since 2024-03-28
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class BirdStorageDetailsAddDto implements Serializable {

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
     * 租户ID
     */
    private String tenantId;

    /**
     * 关联鸟勾存储站位库存id
     */
    private String birdStorageId;

    /**
     * 衣架id
     */
    private String carrierId;

    /**
     * 衣架编号
     */
    private String carrierCode;

    /**
     * 站位id
     */
    private String stationId;

    /**
     * 站位编号
     */
    private String stationCode;

    /**
     * 站位名称
     */
    private String stationName;

    /**
     * 产线id
     */
    private String lineId;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 产线编号
     */
    private String lineCode;

    /**
     * 款号
     */
    private String style;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 国家名称
     */
    private String countryName;

    /**
     * 国家编号
     */
    private String countryCode;

    /**
     * 排序队列值
     */
    private Long trainSort;

    /**
     * 鸟勾衣架在库状态(0:未出库1:已出库)
     */
    private Long bridStorageDetailsStatus;

    /**
     * 单件流id
     */
    private String singleFlowId;

    /**
     * 单件流编号
     */
    private String singleFlowCode;

    /**
     * 备注
     */
    private String remarks;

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
     * 是否已生成呼叫任务(0:未生成1:已生成)
     */
    private Integer bridStorageDetailsCreatTask;

}
