package com.cnatii.mom.common.hanger.dto.modify;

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
 * 存储杆呼叫任务从表（任务衣架）DTO
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class StorageTaskDetileModifyDto implements Serializable {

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
     * 吊挂衣架表主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 任务主表id
     */
    private String storageTaskId;

    /**
     * 衣架id
     */
    private String carrierId;

    /**
     * 衣架编号
     */
    private String carrierCode;

    /**
     * 当前产线
     */
    private String currentLineId;

    /**
     * 当前产线编号
     */
    private String currentLineCode;

    /**
     * 当前站位
     */
    private String currentStationId;

    /**
     * 当前站位编号
     */
    private String currentStationCode;

    /**
     * 站位进轨id
     */
    private String stationOrbitId;

    /**
     * 进轨编号
     */
    private String inOrbitCode;

    /**
     * 下一站
     */
    private String nextStationId;

    /**
     * 下一站编号
     */
    private String nextStationCode;

    /**
     * 下一站进轨id
     */
    private String nextOrbitId;

    /**
     * 下一站的进轨编号
     */
    private String nextOrbitCode;

    /**
     * 国家
     */
    private String countryName;


    /**
     * 国家编号
     */
    private String countryCode;


    /**
     * 款号
     */
    private String style;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String singleFlowMeasures;

    /**
     * 产线
     */
    private String lineName;

    /**
     * 排序队列值
     */
    private Long trainSort;

    /**
     * 完成状态
     */
    private Boolean finshStatus;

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

}
