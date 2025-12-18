package com.cnatii.mom.hanger.ina.vo;

import java.util.List;

import lombok.Data;

/**
 * 禁用站位更改目的站站位信息
 * @author zhang.yu
 */
@Data
public class DisableStationChangeParam {
	
	private String stationid;
	
	private List<String> oprnsortnumlist;

}
