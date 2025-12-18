package com.cnatii.mom.hanger.ina.vo;

import java.io.Serializable;
import lombok.Data;

/**
 * 设备属性更新请求参数
 * @author zhang.yu
 */
@Data
public class DeviceAttributeParam implements Serializable {
	/**
	 * 序列号
	 */
	private String seq;

	/**
	 * 设备key
	 */
	private String ddi_key;

	/**
	 * 设备编号（可能是站，也可能是进轨）
	 */
	private String ddi_code;

	/**
	 * 设备英文名 ddta_englishname: "HardwareFull"
	 */
	private String ddta_english_name;

	/**
	 * 属性值attribute: "True"  ||  "False"
	 */
	private String attribute;

	/**
	 * 签名
	 */
	private String client_sign;

	/**
	 * 站点
	 */
	private String site;

}
