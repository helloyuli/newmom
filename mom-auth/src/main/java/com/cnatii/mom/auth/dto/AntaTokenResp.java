package com.cnatii.mom.auth.dto;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.io.Serializable;

@Data
public class AntaTokenResp implements Serializable {

	@JSONField(name = "access_token")
	private String accessToken;

	@JSONField(name = "refresh_token")
	private String refreshToken;

	private Boolean success;

	private String scope;

	@JSONField(name = "token_type")
	private String tokenType;

	private String message;

	@JSONField(name = "expires_in")
	private Long expiresIn;

}
