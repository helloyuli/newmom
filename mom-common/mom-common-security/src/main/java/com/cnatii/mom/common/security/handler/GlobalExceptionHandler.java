package com.cnatii.mom.common.security.handler;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.exception.NotPermissionException;
import cn.dev33.satoken.exception.NotRoleException;
import cn.dev33.satoken.exception.SameTokenInvalidException;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpStatus;
import com.cnatii.mom.common.core.exception.*;
import com.cnatii.mom.common.core.exception.base.BaseException;
import com.cnatii.mom.common.core.exception.user.CaptchaExpireException;
import com.cnatii.mom.common.core.exception.user.UserPasswordNotMatchException;
import com.cnatii.mom.common.core.http.InaResult;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.StreamUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.validation.BindException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.net.URLEncoder;
import java.util.Objects;

/**
 * 全局异常处理器
 *
 * @author Lion Li
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @Value("${local.showErrorMessage:false}")
    private Boolean showErrorMessage;

    /**
     * 参数检查异常
     */
    @ExceptionHandler(CheckedException.class)
    public RestResult<Void> handleCheckedException(CheckedException e, HttpServletRequest request, HttpServletResponse response) {
        if (CommonStringUtils.contains(request.getRequestURI(), "/remote/")) {
            this.handleFeignCatchException(response, new FeignCatchException(e.getMessage(), com.cnatii.mom.common.core.constant.HttpStatus.FEIGN_ERROR));
            return null;
        }
        return RestResult.fail(e.getMessage());
    }

    /**
     * 权限码异常
     */
    @ExceptionHandler(NotPermissionException.class)
    public RestResult<Void> handleNotPermissionException(NotPermissionException e, HttpServletRequest request, HttpServletResponse response) {
        String requestURI = request.getRequestURI();
        String message = "没有访问权限，请联系管理员授权";
        if (CommonStringUtils.contains(request.getRequestURI(), "/remote/")) {
            this.handleFeignCatchException(response, new FeignCatchException(message, com.cnatii.mom.common.core.constant.HttpStatus.FEIGN_ERROR));
            return null;
        }
        log.info("请求地址'{}',权限码校验失败'{}'", requestURI, e.getMessage());
        return RestResult.fail(String.valueOf(HttpStatus.HTTP_FORBIDDEN), message);
    }

    /**
     * 角色权限异常
     */
    @ExceptionHandler(NotRoleException.class)
    public RestResult<Void> handleNotRoleException(NotRoleException e, HttpServletRequest request, HttpServletResponse response) {
        String requestURI = request.getRequestURI();
        String message = "没有访问权限，请联系管理员授权";
        if (CommonStringUtils.contains(request.getRequestURI(), "/remote/")) {
            this.handleFeignCatchException(response, new FeignCatchException(message, com.cnatii.mom.common.core.constant.HttpStatus.FEIGN_ERROR));
            return null;
        }
        log.warn("请求地址'{}',角色权限校验失败'{}'", requestURI, e.getMessage());
        return RestResult.fail(String.valueOf(HttpStatus.HTTP_FORBIDDEN), message);
    }

    /**
     * 认证失败
     */
    @ExceptionHandler(NotLoginException.class)
    public RestResult<Void> handleNotLoginException(NotLoginException e, HttpServletRequest request, HttpServletResponse response) {
        String requestURI = request.getRequestURI();
        String message = "认证失败，无法访问系统资源";
        if (CommonStringUtils.contains(request.getRequestURI(), "/remote/")) {
            this.handleFeignCatchException(response, new FeignCatchException(message, com.cnatii.mom.common.core.constant.HttpStatus.FEIGN_ERROR));
            return null;
        }
        log.info("请求地址'{}',认证失败'{}',无法访问系统资源", requestURI, e.getMessage());
        return RestResult.fail(String.valueOf(HttpStatus.HTTP_UNAUTHORIZED), message);
    }

    /**
     * 无效认证
     */
    @ExceptionHandler(SameTokenInvalidException.class)
    public RestResult<Void> handleSameTokenInvalidException(SameTokenInvalidException e, HttpServletRequest request, HttpServletResponse response) {
        String requestURI = request.getRequestURI();
        String message = "认证失败，无法访问系统资源";
        if (CommonStringUtils.contains(request.getRequestURI(), "/remote/")) {
            this.handleFeignCatchException(response, new FeignCatchException(message, com.cnatii.mom.common.core.constant.HttpStatus.FEIGN_ERROR));
            return null;
        }
        log.info("请求地址'{}',内网认证失败'{}',无法访问系统资源", requestURI, e.getMessage());
        return RestResult.fail(String.valueOf(HttpStatus.HTTP_UNAUTHORIZED), message);
    }

    /**
     * 请求方式不支持
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public RestResult<Void> handleHttpRequestMethodNotSupported(HttpRequestMethodNotSupportedException e,
                                                                HttpServletRequest request, HttpServletResponse response) {
        String requestURI = request.getRequestURI();
        if (CommonStringUtils.contains(request.getRequestURI(), "/remote/")) {
            this.handleFeignCatchException(response, new FeignCatchException(e.getMessage(), com.cnatii.mom.common.core.constant.HttpStatus.FEIGN_ERROR));
            return null;
        }
        log.error("HttpRequestMethodNotSupportedException:请求地址'{}',不支持'{}'请求", requestURI, e.getMethod());
        return RestResult.fail(e.getMessage());
    }

    /**
     * 业务异常
     */
    @ExceptionHandler(ServiceException.class)
    public RestResult<Void> handleServiceException(ServiceException e, HttpServletRequest request, HttpServletResponse response) {
        if (CommonStringUtils.contains(request.getRequestURI(), "/remote/")) {
            this.handleFeignCatchException(response, new FeignCatchException(e.getMessage(), e.getCode()));
            return null;
        }
        log.info(e.getMessage());
        Integer code = e.getCode();
        return ObjectUtil.isNotNull(code) ? RestResult.fail(code.toString(), e.getMessage()) : RestResult.fail(e.getMessage());
    }

    /**
     * 衣拿错误异常
     */
    @ExceptionHandler(InaException.class)
    public InaResult<Void> handleInaException(InaException e, HttpServletRequest request, HttpServletResponse response) {
        if (CommonStringUtils.contains(request.getRequestURI(), "/remote/")) {
            this.handleFeignCatchException(response, new FeignCatchException(e.getMessage(), e.getCode()));
            return null;
        }
        log.info(e.getMessage());
        Integer code = e.getCode();
        return ObjectUtil.isNotNull(code) ? InaResult.fail(code, null, e.getMessage()) : InaResult.fail(null, e.getMessage());
    }

    @ExceptionHandler(FeignCatchException.class)
    public void handleFeignCatchException(HttpServletResponse response, FeignCatchException e) {
        response.setStatus(com.cnatii.mom.common.core.constant.HttpStatus.FEIGN_ERROR);
        if (!Objects.isNull(e.getCode())) {
            response.addHeader("code", e.getCode().toString());
        }

        // post请求头中的数据如果有中文必须进行编码，接收端要进行编码，例如：URLDecoder.decode(msg,"uft-8")
        String msg = "";
        String data = "";
        try {
            if (CommonStringUtils.isNotBlank(e.getMessage())) {
                msg = URLEncoder.encode(e.getMessage(), "utf-8");
            }
        } catch (Exception ignored) {

        }
        response.addHeader("msg", msg);
        response.addHeader("data", data);
    }

    @ExceptionHandler(CaptchaException.class)
    public RestResult<Void> handleCaptchaException(CaptchaException e, HttpServletRequest request) {
        log.info(e.getMessage());
        return RestResult.fail("needCaptcha", e.getMessage());
    }

    @ExceptionHandler(CaptchaExpireException.class)
    public RestResult<Void> handleCaptchaExpireException(CaptchaExpireException e, HttpServletRequest request) {
        log.info(e.getMessage());
        return RestResult.fail("needCaptcha", e.getMessage());
    }

    /**
     * 密码错误
     */
    @ExceptionHandler(UserPasswordNotMatchException.class)
    public RestResult<Void> handleUserPasswordNotMatchException(UserPasswordNotMatchException e, HttpServletRequest request) {
        log.info(e.getMessage());
        return RestResult.fail("needCaptcha", e.getMessage());
    }

    /**
     * 业务异常
     */
    @ExceptionHandler(BaseException.class)
    public RestResult<Void> handleBaseException(BaseException e, HttpServletRequest request) {
        log.info(e.getMessage());
        return RestResult.fail(e.getMessage());
    }

    /**
     * 请求路径中缺少必需的路径变量
     */
    @ExceptionHandler(MissingPathVariableException.class)
    public RestResult<Void> handleMissingPathVariableException(MissingPathVariableException e, HttpServletRequest request) {
        String requestURI = request.getRequestURI();
        log.info("请求路径中缺少必需的路径变量'{}',发生系统异常.", requestURI);
        return RestResult.fail(String.format("请求路径中缺少必需的路径变量[%s]", e.getVariableName()));
    }

    /**
     * 请求参数类型不匹配
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public RestResult<Void> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e, HttpServletRequest request, HttpServletResponse response) {
        String requestURI = request.getRequestURI();
        String message = String.format("请求参数类型不匹配，参数[%s]要求类型为：'%s'，但输入值为：'%s'", e.getName(), e.getRequiredType().getName(), e.getValue());
        if (CommonStringUtils.contains(request.getRequestURI(), "/remote/")) {
            this.handleFeignCatchException(response, new FeignCatchException(message, com.cnatii.mom.common.core.constant.HttpStatus.FEIGN_ERROR));
            return null;
        }
        log.info("请求参数类型不匹配'{}',发生系统异常.", requestURI);
        return RestResult.fail(message);
    }

    /**
     * 自定义验证异常
     */
    @ExceptionHandler(BindException.class)
    public RestResult<Void> handleBindException(BindException e, HttpServletRequest request, HttpServletResponse response) {
        String message = StreamUtils.join(e.getAllErrors(), DefaultMessageSourceResolvable::getDefaultMessage, ", ");
        if (CommonStringUtils.contains(request.getRequestURI(), "/remote/")) {
            this.handleFeignCatchException(response, new FeignCatchException(message, com.cnatii.mom.common.core.constant.HttpStatus.FEIGN_ERROR));
            return null;
        }
        log.error("BindException:{}", e.getMessage());
        return RestResult.fail(message);
    }

    /**
     * 自定义验证异常
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public RestResult<Void> constraintViolationException(ConstraintViolationException e, HttpServletRequest request, HttpServletResponse response) {
        log.info(e.getMessage());
        String message = StreamUtils.join(e.getConstraintViolations(), ConstraintViolation::getMessage, ", ");
        if (CommonStringUtils.contains(request.getRequestURI(), "/remote/")) {
            this.handleFeignCatchException(response, new FeignCatchException(message, com.cnatii.mom.common.core.constant.HttpStatus.FEIGN_ERROR));
            return null;
        }
        return RestResult.fail(message);
    }

    /**
     * 自定义验证异常
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public RestResult<Void> handleMethodArgumentNotValidException(MethodArgumentNotValidException e, HttpServletRequest request, HttpServletResponse response) {
        log.info(e.getMessage());
        String message = e.getBindingResult().getFieldError().getDefaultMessage();
        if (CommonStringUtils.contains(request.getRequestURI(), "/remote/")) {
            this.handleFeignCatchException(response, new FeignCatchException(message, com.cnatii.mom.common.core.constant.HttpStatus.FEIGN_ERROR));
            return null;
        }
        return RestResult.fail(message);
    }


    /**
     * 拦截未知的运行时异常
     */
    @ExceptionHandler(RuntimeException.class)
    public RestResult<Void> handleRuntimeException(RuntimeException e, HttpServletRequest request, HttpServletResponse response) {
        String requestURI = request.getRequestURI();
        if (CommonStringUtils.contains(request.getRequestURI(), "/remote/")) {
            this.handleFeignCatchException(response, new FeignCatchException(e.getMessage(), com.cnatii.mom.common.core.constant.HttpStatus.FEIGN_ERROR));
            return null;
        }
        log.error("RuntimeException:请求地址'{}',发生未知异常.", requestURI, e);
        if (Boolean.FALSE.equals(showErrorMessage)) {
            return RestResult.fail("后端服务异常，请稍后再试或联系管理员处理。");
        } else {
            return RestResult.fail("后端服务异常:" + e.getMessage());
        }
    }

    /**
     * 系统异常
     */
    @ExceptionHandler(Exception.class)
    public RestResult<Void> handleException(Exception e, HttpServletRequest request, HttpServletResponse response) {
        if (CommonStringUtils.contains(request.getRequestURI(), "/remote/")) {
            this.handleFeignCatchException(response, new FeignCatchException(e.getMessage(), com.cnatii.mom.common.core.constant.HttpStatus.FEIGN_ERROR));
            return null;
        }
        String requestURI = request.getRequestURI();
        log.error("Exception:请求地址'{}',发生系统异常.", requestURI, e);
        if (Boolean.FALSE.equals(showErrorMessage)) {
            return RestResult.fail("后端服务异常，请稍后再试或联系管理员处理。");
        } else {
            return RestResult.fail("后端服务异常:" + e.getMessage());
        }
    }

}
