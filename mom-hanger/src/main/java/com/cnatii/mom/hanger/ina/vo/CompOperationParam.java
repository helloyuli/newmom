package com.cnatii.mom.hanger.ina.vo;

import lombok.Data;

/**
 * 后道鸟勾衣架载具完工补偿入参
 * @author zhang.yu
 */
@Data
public class CompOperationParam {
	
    /**
     * 消息标识符
     */
    private String seq;
    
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
     * 载具号
     */
    private String carrier_code;
    
    /**
     * 工序编码
     */
    private String operation_code;

}
