package com.cnatii.mom.common.hanger.dto.view;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 排位图-工序 返回对象
 *
 * @author WangY
 * @date 2023/11/29
 */
@Data
public class RankImageProcessViewDto {

    /**
     * 工序主键
     */
    private String processId;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 工序编码
     */
    private String processCode;


    /**
     * 工序顺序号
     */
    private Integer sortNum;

    /**
     * 设备主键
     */
    private String stationDeviceId;

    /**
     * 设备名称
     */
    private String stationDeviceName;

    /**
     * 站位号
     */
    private String stationCode;

    /**
     * 站位人员主键
     */
    private String stationUserId;

    /**
     * 站位人员名称
     */
    private String stationUserName;

    /**
     * 进站比例
     */
    private String entryRatio;

    /**
     * 当日数量
     */
    private Integer currentNum;

    /**
     * 当日合计
     */
    private Integer currentSum;

    /**
     * 站位状态
     */
    private String stationStatusName;

    /**
     * 软满载数
     */
    private String maxVolume;

    /**
     * 衣架数
     */
    private String currentVolume;
}
