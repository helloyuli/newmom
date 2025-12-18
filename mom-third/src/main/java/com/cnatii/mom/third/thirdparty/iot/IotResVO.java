package com.cnatii.mom.third.thirdparty.iot;

import lombok.Data;

/**
 * The type Iot res vo.
 *
 * @param <T> the type parameter
 * @className: IotResVO
 * @description: 请求返回内容
 * @author: 饶天福
 * @date: 2024 /05/31
 */
@Data
public class IotResVO<T> {

	/**
	 * 状态编码
	 */
	private Integer code;

	/**
	 * 消息
	 */
	private String msg;

	/**
	 * 内容
	 */
	private T data;

}
