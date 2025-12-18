package com.cnatii.mom.common.log.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.apache.commons.lang3.StringUtils;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.LocalDateTime;

/**
 * @className: HttpRequestEntity
 * @description: 请求基础类
 * @author: zhuangwj
 * @date: 2021/12/7
 **/
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
public class HttpRequestBaseEntity extends DocumentBase {

	public HttpRequestBaseEntity() {
		requestTime = LocalDateTime.now();
	}

	/**
	 * 响应时长
	 */
	private long duration;

	/**
	 * 响应长度
	 */
	private Integer responseMessageLength;

	/**
	 * 请求数据
	 */
	private String requestMessage;

	/**
	 * 请求时间
	 */
	private LocalDateTime requestTime;

	/**
	 * 响应数据
	 */
	private String responseMessage;

	/**
	 * 响应时间
	 */
	private LocalDateTime responseTime;

	private long responseMessageByteLength;

	public void afterHandle() {
		countDuration();
	}

	private void countDuration() {
		if (StringUtils.isNotBlank(getResponseMessage())) {
			setResponseMessageLength(getResponseMessage().length());
			setResponseMessageByteLength(getResponseMessage().getBytes(StandardCharsets.UTF_8).length);
		}
		if (getRequestTime() != null) {
			if (getResponseTime() == null) {
				setResponseTime(LocalDateTime.now());
			}
			Duration between = Duration.between(getRequestTime(), getResponseTime());
			setDuration(between.toMillis());
		}
	}

}
