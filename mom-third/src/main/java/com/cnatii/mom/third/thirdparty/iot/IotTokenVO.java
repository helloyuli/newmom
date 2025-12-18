package com.cnatii.mom.third.thirdparty.iot;

import lombok.Data;

import java.io.Serializable;

/**
 * The type Iot token vo.
 *
 * @className: IotTokenVO
 * @description: token
 * @author: 饶天福
 * @date: 2024 /05/31
 */
@Data
public class IotTokenVO implements Serializable {

	/**
	 * token
	 */
	private String accessToken;

	/**
	 * noPw
	 */
	private Boolean noPw;

}
