package com.cnatii.mom.hanger.ina.vo;

import lombok.Data;

import java.io.Serializable;

@Data
public class Quality implements Serializable {

    /**
     *  工序序号
     */
    private Integer operation_index;

    /**
     * 质检原因编号
     */
    private String quality_reason_code;

}
