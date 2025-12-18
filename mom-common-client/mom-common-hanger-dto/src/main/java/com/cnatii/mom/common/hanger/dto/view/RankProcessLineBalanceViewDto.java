package com.cnatii.mom.common.hanger.dto.view;

import lombok.Data;

/**
 * 工序线平衡列表对象
 *
 * @author WangY
 * @date 2023/11/30
 */
@Data
public class RankProcessLineBalanceViewDto {

    /**
     * 加工设备名称
     * */
    private String deviceName;

    /**
     * 站位号
     * */
    private String stationCode;

    /**
     * 员工姓名
     * */
    private String stationUserName;

    /**
     * 进站比例
     * */
    private String entryRatio;

    /**
     * 工序名称
     * */
    private String processName;

    /**
     * 当日数量
     * */
    private Integer currentNum;

    /**
     * 当日合计
     * */
    private Integer currentSum;

}
