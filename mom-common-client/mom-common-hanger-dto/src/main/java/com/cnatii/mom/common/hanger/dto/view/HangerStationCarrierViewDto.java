package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 出库方案展示吊挂衣架信息DTO
 * </p>
 *
 * @author lfh
 * @since 2023-11-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class HangerStationCarrierViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private String id;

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
     * 衣架数量
     */
    private Integer carrierNum;

    /**
     * 款号
     */
    private String style;

    /**
     * 品名
     */
    private String styleName;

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
    private String sizeNo;


    /**
     * 组别id
     */
    private String lineId;

    /**
     * 组别名称
     */
    private String lineName;


    /**
     * 国家
     */
    private String countryName;

    /**
     * 组别名称
     */
    private String singleFlowLineName;

    /**
     * 衣架信息
     */
    private List<HangerCarrierViewDto> carrierList;

}
