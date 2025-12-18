package com.cnatii.mom.auth.service.impl;

import cn.dev33.satoken.secure.BCrypt;
import cn.hutool.crypto.asymmetric.KeyType;
import cn.hutool.crypto.asymmetric.RSA;
import com.cnatii.mom.auth.AntaLoginUtil;
import com.cnatii.mom.auth.dto.AntaTokenResp;
import com.cnatii.mom.auth.properties.CaptchaProperties;
import com.cnatii.mom.auth.properties.IamConfigProperties;
import com.cnatii.mom.auth.service.IAuthStrategy;
import com.cnatii.mom.auth.service.SysLoginService;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.GetLoginUserDto;
import com.cnatii.mom.common.account.dto.view.AccountSysClientViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.domain.model.LoginBody;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.exception.CaptchaException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.AesUtil;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.ValidatorUtils;
import com.cnatii.mom.common.core.validate.auth.PasswordGroup;
import com.cnatii.mom.common.enums.account.UserTypeEnum;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import jakarta.annotation.Resource;
import jodd.util.Base64;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/**
 * 密码认证策略
 *
 * @author Michelle.Chung
 */
@Slf4j
@Service(IAuthStrategy.PASSWORD_TYPE + IAuthStrategy.BASE_NAME)
@RequiredArgsConstructor
public class PasswordAuthStrategy implements IAuthStrategy {

    private final CaptchaProperties captchaProperties;
    @Resource
    private SysLoginService sysLoginService;
    @Resource
    private AccountUserClient remoteUserService;
    @Resource
    private AntaLoginUtil loginUtil;
    @Resource
    private IamConfigProperties iamConfig;

    @Override
    public void validate(LoginBody loginBody) {
        ValidatorUtils.validate(loginBody, PasswordGroup.class);
    }

    @SneakyThrows
    @Override
    public LoginUser login(String clientId, LoginBody loginBody, AccountSysClientViewDto client) {
        if (!iamConfig.getLocalLogin()) {
            throw new ServiceException("请使用IAM登录");
        }
        //检验错误次数
        sysLoginService.checkLoginError(loginBody.getUsername());

        if (CommonStringUtils.isNotEmpty(loginBody.getPasswordUuid())) {
            try {
                loginBody.setPassword(AesUtil.decryptAes(loginBody.getPassword(), loginBody.getPasswordUuid()));
            } catch (UnsupportedEncodingException e) {
                log.error("密码解密失败", e);
                return null;
            }
        }
        String username = loginBody.getUsername();
        String password = loginBody.getPassword();
        String code = loginBody.getCode();
        int errorNumber = sysLoginService.getLoginErrorNum(username);

        // 验证码开关
        if (captchaProperties.getEnabled() && errorNumber >= 1) {
            validateCaptcha(code, username);
        }


        //判断是否域用户
        GetLoginUserDto build = GetLoginUserDto.builder()
                .workNo(loginBody.getUsername())
                .tenantId(loginBody.getTenantId())
                .build();
        LoginUser loginUser = remoteUserService.getLoginUser(build);
        if (loginUser != null) {
            //普工类型或者开启全员本地密码登录
            if (UserTypeEnum.NORMAL.getCode().toString().equals(loginUser.getUserType()) || iamConfig.getLocalPasswordLogin()) {
                if (!BCrypt.checkpw(password, loginUser.getPassword())) {
                    return null;
                }
            } else {
                //非普通账号都走域登录
                AntaTokenResp resp = loginUtil.getAntaTokenByPassword(loginBody.getUsername(), password);
                if (null == resp) {
                    throw new ServiceException("IAM登陆异常,请联系管理员!");
                }
                if (!resp.getSuccess()) {
                    log.warn("{}:用户中心登陆失败:{}", loginBody.getUsername(), resp.getMessage());
                    throw new ServiceException("域登陆失败:" + resp.getMessage());
                }
            }
        }
        return loginUser;
    }

    /**
     * 校验验证码
     *
     * @param code 验证码
     * @param uuid 唯一标识
     */
    private void validateCaptcha(String code, String uuid) {
        if (CommonStringUtils.isBlank(code)) {
            throw new CaptchaException();
        }
        String verifyKey = GlobalConstants.CAPTCHA_CODE_KEY + CommonStringUtils.defaultString(uuid, "");
        String captcha = RedisUtils.getCacheObject(verifyKey);
        RedisUtils.deleteObject(verifyKey);
        if (captcha == null) {
            throw new ServiceException("验证码失效");
        }
        if (!code.equalsIgnoreCase(captcha)) {
            throw new ServiceException("验证码错误");
        }
    }

}
