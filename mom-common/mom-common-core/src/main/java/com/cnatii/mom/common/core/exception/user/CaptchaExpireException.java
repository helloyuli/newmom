package com.cnatii.mom.common.core.exception.user;

import com.cnatii.mom.common.core.exception.base.BaseException;

import java.io.Serial;

/**
 * 验证码失效异常类
 *
 * @author ruoyi
 */
public class CaptchaExpireException extends BaseException {

    @Serial
    private static final long serialVersionUID = 1L;

    public CaptchaExpireException() {
        super("user.jcaptcha.expire");
    }
}
