package com.cnatii.mom.hanger.ina.vo;

import java.io.Serializable;
import lombok.Data;

/**
 * 后道鸟勾衣架载具感应
 * @author zhang.yu
 */
@Data
public class InaIronBhookParam implements Serializable{
	
    /**
     * 消息标识符
     */
    private String seq;
    
    /**
     * 线号
     */
    private String line_code;
    
    /**
     * 载具号
     */
    private String carrier_code;
    
    /**
     * 站位号
     */
    private String station_code;
    
    /**
     * 工厂
     */
    private String site_code;
    
    /**
     * 进站时间
     */
    private String happen_time;

}
