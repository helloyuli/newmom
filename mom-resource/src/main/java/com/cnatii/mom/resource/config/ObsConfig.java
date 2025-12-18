package com.cnatii.mom.resource.config;

import lombok.Data;

/**
 * The type Obs config.
 *
 * @className: ObsConfig
 * @description: OBS配置
 * @author: laiweifeng
 * @date: 2022 /5/31
 */
@Data
public class ObsConfig {

	private String ak;

	private String sk;

	private String endPoint;

	private String bucketName;

	private String env;

	private String clientPath;

}
