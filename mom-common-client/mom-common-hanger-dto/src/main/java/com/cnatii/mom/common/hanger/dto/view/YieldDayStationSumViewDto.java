package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 员工产线级别日产量汇总表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-03-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YieldDayStationSumViewDto implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     * 站位ID
     */
    private String stationId;

    /**
     * 站位编号
     */
    private String stationCode;


    /**
     * 颜色
     */
    private String color;

    /**
     * 尺码
     */
    private String measures;


    /**
     * 工序编码
     */
    private String processLibCode;

    /**
     * 工序名
     */
    private String processLibName;

    /**
     * 当日产量
     */
    private Integer dayNum;

}
