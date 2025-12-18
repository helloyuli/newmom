package com.cnatii.mom.hanger.ina.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 衣拿载具请求参数
 * @author liyang
 */
@Data
public class InaCarrierParam implements Serializable {

    /**
     * 消息标识符
     */
    private String seq;

    /**
     * 载具号
     */
    private String carrier_code;

    /**
     * 工厂
     */
    private String site;

    /**
     * 线号
     */
    private String line_code;

    /**
     * 站位号
     */
    private String station_code;

    /**
     * 接收站位编号
     */
    private String receive_station_code;

    /**
     * 站位进轨号
     */
    private String infeed_code;

    /**
     * 是否允许进站
     */
    private Boolean permission_in;

    /**
     * 进站时间
     */
    private String happen_time;

    /**
     * 旧载具号
     */
    private String old_carrier_code;

    /**
     * 新载具号
     */
    private String new_carrier_code;

    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 质检信息
     */
    private List<Quality> qualities;

    /**
     * 最小包id
     */
    private String minPackageId;
}
