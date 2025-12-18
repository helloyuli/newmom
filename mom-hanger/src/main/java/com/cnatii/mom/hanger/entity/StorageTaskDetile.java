package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 存储杆呼叫任务从表（任务衣架）
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class StorageTaskDetile extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 吊挂衣架表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
}
