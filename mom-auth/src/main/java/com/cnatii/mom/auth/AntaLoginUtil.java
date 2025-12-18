package com.cnatii.mom.auth;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson2.JSON;
import com.cnatii.mom.auth.domain.vo.AuthConfigVo;
import com.cnatii.mom.auth.dto.AntaTokenResp;
import com.cnatii.mom.auth.dto.AntaUserInfo;
import com.cnatii.mom.auth.dto.AntaUserInfoResp;
import com.cnatii.mom.auth.properties.IamConfigProperties;
import com.cnatii.mom.auth.vo.input.GetIamAddressParam;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.RsaUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * @className: AntaLoginUtil
 * @description: 登录工具
 * @author: laiweifeng
 * @date: 2022/8/29
 **/
@Component
@Slf4j
public class AntaLoginUtil {
    @Resource
    private IamConfigProperties iamConfig;

    /**
     *
     */
    public AuthConfigVo getAuthConfig(GetIamAddressParam param) {
        AuthConfigVo authConfigVo = new AuthConfigVo();
        authConfigVo.setLocalLogin(iamConfig.getLocalLogin());
        if (!authConfigVo.getLocalLogin()) {
            authConfigVo.setLoginUrl(getIamAddress(param));
        }
        return authConfigVo;
    }

    /**
     * 获取IAM地址
     */
    public String getIamAddress(GetIamAddressParam param) {
        StringBuilder sb = new StringBuilder();
        sb.append(iamConfig.getIamBaseUrl()).append("/oauth2.0/authorize");
        sb.append("?response_type=" + "code");
        sb.append("&client_id=").append(iamConfig.getClientId());
        switch (param.getClientType()) {
            //内网WEB
            case 10:
                appendRedirectUrl(param, sb, iamConfig.getRedirectUrlWebInternal());
                break;
            //外网WEB
            case 20:
                appendRedirectUrl(param, sb, iamConfig.getRedirectUrlWebExternal());
                break;
            //PAD
            case 11:
                sb.append("&loginWay=2");
                appendRedirectUrl(param, sb, iamConfig.getRedirectUrlPad());
                break;
            //PC
            case 12:
                appendRedirectUrl(param, sb, iamConfig.getRedirectUrlWinForm());
                break;
            //APP
            case 21:
                sb.append("&loginWay=2");
                appendRedirectUrl(param, sb, iamConfig.getRedirectUrlApp());
                break;
            default:
                throw new ServiceException("未知的IAM客户端:" + param.getClientType() + "，请联系管理员");
        }
        return sb.toString();
    }


    private void appendRedirectUrl(GetIamAddressParam param, StringBuilder sb, String url) {
        String newUrl;
        if (StringUtils.isBlank(param.getTenantId())) {
            newUrl = url;
        } else {
            if (url.contains("#")) {
                newUrl = url.replace("#", "?tenantId=" + param.getTenantId() + "#");
            } else {
                newUrl = url + "?tenantId=" + param.getTenantId();
            }
        }
        sb.append("&redirect_uri=").append(newUrl);
    }

    /**
     * 安踏IAM登陆获取token
     */
    public AntaTokenResp getAntaTokenByAuthCode(String code) {
        String tokenUrl = iamConfig.getIamBaseUrl() + "/oauth2.0/accessToken" +
                "?grant_type=authorization_code" +
                "&client_id=" + iamConfig.getClientId() +
                "&client_secret=" + iamConfig.getClientSecret() +
                "&code=" + code +
                "&redirect_uri=" + iamConfig.getRedirectUrlWebInternal();
        HttpResponse httpResponse = HttpRequest.get(tokenUrl).execute();
        return getAntaTokenResp(httpResponse);
    }

    private static AntaTokenResp getAntaTokenResp(HttpResponse httpResponse) {
        String jsonResp = httpResponse.body();
        AntaTokenResp antaTokenResp = JSON.parseObject(jsonResp, AntaTokenResp.class);
        if (antaTokenResp == null || antaTokenResp.getSuccess() == null) {
            log.warn("用户中心登录失败,请排查：{}", jsonResp);
            throw new ServiceException("用户中心登录失败");
        }
        if (!antaTokenResp.getSuccess()) {
            throw new ServiceException("用户中心登录失败：" + antaTokenResp.getMessage());
        }
        return antaTokenResp;
    }

    /**
     * 安踏IAM登陆获取token
     */
    public AntaTokenResp getAntaTokenByPassword(String username, String password) throws Exception {
        String passwordEnc = RsaUtil.encrypt(password, RsaUtil.getPublicKey(iamConfig.getPublicKey()));
        String tokenUrl = iamConfig.getIamBaseUrl() + "/oauth2.0/accessToken" +
                "?grant_type=password" +
                "&client_id=" + iamConfig.getClientId() +
                "&client_secret=" + iamConfig.getClientSecret() +
                "&username=" + username +
                "&password=" + URLEncoder.encode(passwordEnc, StandardCharsets.UTF_8);
        HttpResponse httpResponse = HttpRequest.get(tokenUrl).execute();
        return getAntaTokenResp(httpResponse);
    }

    /**
     * 获取用户信息
     */
    public AntaUserInfo getAntaUserInfo(String accessToken) {
        String sb = iamConfig.getIamBaseUrl() + "/oauth2.0/profile" +
                "?access_token=" + accessToken;
        String userJsonResp = HttpRequest.get(sb).execute().body();
        AntaUserInfoResp userInfoResp = JSON.parseObject(userJsonResp, AntaUserInfoResp.class);
        return userInfoResp.getAttributes();
    }

}
