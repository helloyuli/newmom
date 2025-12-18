package com.cnatii.mom.common.log.util;

import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * @className: Slf4jLogger
 * @description: log
 * @author: zhuangwj
 * @date: 2021/12/6
 **/
@Slf4j
public class Slf4jLogger implements MesLogger {

	@Override
	public void infoLog(String key, Object sourceObj) {
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.append("-----Log Start-----");
		stringBuilder.append("/n");
		stringBuilder.append("Index Name:");
		stringBuilder.append(key);
		stringBuilder.append("/n");
		stringBuilder.append(JSON.toJSONString(sourceObj));
		stringBuilder.append("/n");
		stringBuilder.append("/n");
		stringBuilder.append("-----Log end-----");
		log.info(stringBuilder.toString());
	}

	@Override
	public void infoBatchLog(String key, List<?> list) {
		infoLog(key, list);
	}

}
