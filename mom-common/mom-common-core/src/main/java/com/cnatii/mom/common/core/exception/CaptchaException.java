package com.cnatii.mom.common.core.exception;

import com.cnatii.mom.common.core.exception.base.BaseException;

import java.io.Serial;

/**
 * 验证码错误异常类
 *
 * @author Lion Li
 */
public class CaptchaException extends BaseException {
    @Serial
    private static final long serialVersionUID = 1L;

    public CaptchaException() {
        super("user.jcaptcha.error");
    }

    public CaptchaException(String msg) {
        super(msg);
    }
}
