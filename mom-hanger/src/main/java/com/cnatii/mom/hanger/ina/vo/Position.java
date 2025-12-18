package com.cnatii.mom.hanger.ina.vo;

import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;


@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Position implements Serializable {

    /**
     * 工厂标识
     */
    private String site;

    /**
     * 产线编码
     */
    private String line_code;

    /**
     * 站位编码
     */
    private String station_code;

    /**
     * 进站编码
     */
    private String infeed_code;

    /**
     * 站位类型
     */
    private Integer type;

    /**
     * 是否进站许可
     */
    private Boolean permission_in;


    /**
     * 推杆指数
     */
    private Integer pushrod_index;

    /**
     * 轨道编码
     */
    private String track_code;
}
