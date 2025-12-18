package com.cnatii.mom.common.log.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @className: ThridApiLogEntity
 * @description: 第三方接口日志
 * @author: zhuangwj
 * @date: 2021/11/11
 **/
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
public class ThirdApiLogEntity extends HttpRequestBaseEntity {

	public ThirdApiLogEntity(String type) {
		this.setType(type);
	}

	/**
	 * id
	 */
	private Long id;

	/**
	 * 服务标识
	 */
	private String serverName;

	/**
	 * 请求地址
	 */
	private String url;

	/**
	 * 方法名
	 */
	private String method;

	/**
	 * 日志级别
	 */
	private String level;

	/**
	 * 日志消息
	 */
	private String message;

	/**
	 * 日志时间
	 */
	private String logTime;
}
