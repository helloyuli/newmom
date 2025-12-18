package com.cnatii.mom.common.third.dto.dingtalk;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @className: DingTalkRobotMessage
 * @description: 机器人消息
 * @author: laiweifeng
 * @date: 2024/3/19
 **/
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class DingTalkRobotMessage {

	/**
	 * @description: 机器人密码
	 */
	private String secret;

	/**
	 * @description: 机器人token
	 */
	private String token;

	/**
	 * @description: 消息内容
	 */
	private String content;

	/**
	 * @description: 消息标题
	 */
	private String title;

	/**
	 * @description: 消息链接
	 */
	private String url;

	/**
	 * @description: 消息图片
	 */
	private String picUrl;

	/**
	 * @description: @用户列表
	 */
	private List<String> userList;

}
