package com.cnatii.mom.common.log.constant;

/**
 * @className: LogConstant
 * @description: 常量配置
 * @author: zhuangwj
 * @date: 2021/11/24
 **/
public class LogConstant {

	private LogConstant() {
	}

	/**
	 * 日志级别 INFO
	 */
	public static final String LEVEL_INFO = "INFO";

	/**
	 * 日志级别 ERROR
	 */
	public static final String LEVEL_ERROR = "ERROR";

	/**
	 * 网关名称
	 */

	public static final String GATEWAY_LOG_INDEX = "_gateway_log";

	/**
	 * 操作日志
	 */
	public static final String HISTORY_LOG = "_history_log";

	/**
	 * 第三方接口日志
	 */
	public static final String THIRD_API_LOG_INDEX = "_third_api_log";
	/**
	 * 吊挂日志
	 */
	public static final String HANGER_API_LOG_INDEX = "_hanger_api_log";

	/**
	 * 业务日志
	 */
	public static final String BUSINESS_LOG_INDEX = "_business_log";
	/**
	 * 登录日志
	 */
	public static final String LOGGIN_LOG_INDEX = "_login_log";

}
