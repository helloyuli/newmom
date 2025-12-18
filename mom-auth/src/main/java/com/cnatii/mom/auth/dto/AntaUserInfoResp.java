package com.cnatii.mom.auth.dto;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

@Data
public class AntaUserInfoResp {

	private String service;

	private AntaUserInfo attributes;

	private String id;

	@JSONField(name = "client_id")
	private String clientId;

}
