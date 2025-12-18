package com.cnatii.mom.common.log.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * @className: EsData
 * @description: 类描述
 * @author: zhuangwj
 * @date: 2021/11/11
 **/

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EsData {

	/**
	 * 返回数据集合 map类型
	 */
	private Map<String, Object> sourceAsMap;

	/**
	 * 返回数据集合 json字符串
	 */
	private String sourceAsString;

	/**
	 * 所在索引
	 */
	private String index;

	/**
	 * 评分
	 */
	private Float score;

	/**
	 * 索引id
	 */
	private String indexId;

}
