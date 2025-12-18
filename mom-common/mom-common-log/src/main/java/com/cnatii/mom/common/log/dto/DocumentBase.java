package com.cnatii.mom.common.log.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @className: Docement
 * @description: ES 基类
 * @author: zhuangwj
 * @date: 2021/11/10
 **/

@Data
public class DocumentBase implements Serializable {

	public DocumentBase() {
		this.createTime = LocalDateTime.now();
	}

	private static final long serialVersionUID = -5272845142004244633L;

	/**
	 * 类型
	 */
	private String type;

	private LocalDateTime createTime;

}
