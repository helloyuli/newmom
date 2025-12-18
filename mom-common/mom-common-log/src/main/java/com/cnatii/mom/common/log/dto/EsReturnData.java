package com.cnatii.mom.common.log.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @className: EsReturnData
 * @description: ES 返回封装实体
 * @author: zhuangwj
 * @date: 2021/11/11
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class EsReturnData implements Serializable {

	/**
	 * 返回数据数量
	 */
	private Long num;

	/**
	 * 当前数据最大分数
	 */
	private Float maxScore;

	/**
	 * 当前数据最大分数
	 */
	private transient List<EsData> esDataList = new ArrayList<>();

}