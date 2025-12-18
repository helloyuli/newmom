package com.cnatii.mom.hanger.ina.vo;

import lombok.Data;

import java.io.Serializable;

@Data
public class Receive implements Serializable {

    /**
     * 工序序号
     */
    private Integer operation_index;

    /**
     * 工序名称
     */
    private String operation_name;

    /**
     * 工序编号
     */
    private String operation_code;

    /**
     * 责任人姓名
     */
    private String receive_name;

    /**
     * 责任人编号
     */
    private String receive_code;

    /**
     * 责任站
     */
    private String receive_station_code;

}
