package com.cnatii.mom.hanger.ina.service;

import java.util.List;
import java.util.Map;

import com.cnatii.mom.hanger.ina.vo.CompOperationParam;
import com.cnatii.mom.hanger.ina.vo.DeviceAttributeParam;
import com.cnatii.mom.hanger.ina.vo.HangerLocation;
import com.cnatii.mom.hanger.ina.vo.HangerQuery;
import com.cnatii.mom.hanger.ina.vo.HangerStorageLocation;
import com.cnatii.mom.hanger.ina.vo.InaCarrierParam;

/**
 * @author zhangyu
 */
public interface InaStorageService {
	
	void carrierIn(InaCarrierParam param);
	
	Map<String, Object> carrierOut(InaCarrierParam param);
	
	HangerStorageLocation carrierRelocation(InaCarrierParam param);
	
	void deviceAttribute(DeviceAttributeParam param);
	
	List<HangerQuery> carrierQuery(InaCarrierParam param);
	
	HangerQuery carrierQuerySingle(String carrierCode);
	
	HangerStorageLocation compOperation(CompOperationParam param);

}
