package com.cnatii.mom.common.system.client.config;

import com.cnatii.mom.common.core.constant.HttpStatus;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import feign.Response;
import feign.codec.ErrorDecoder;
import lombok.extern.slf4j.Slf4j;

import java.net.URLDecoder;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;

/**
 * feign异常处理
 *
 * @author Coke
 */
@Slf4j
public class CustomErrorDecoder implements ErrorDecoder {
    private final ErrorDecoder defaultErrorDecoder = new Default();

    @Override
    public Exception decode(String methodKey, Response response) {
        // 获取Feign返回的原始异常信息
        int status = response.status();
        String feignErrorMessage = Optional.ofNullable(defaultErrorDecoder.decode(methodKey, response))
                .map(Throwable::getMessage)
                .orElse("未知错误");
        // 将 status == FeignHttpStatus.OKD_ERROR 的 Response 转化
        if (HttpStatus.FEIGN_ERROR == status) {
            Map<String, Collection<String>> headers = response.headers();
            String msg = headers.get("msg").iterator().next();
//            String code = headers.get("code").iterator().next();
//            String data = headers.get("data").iterator().next();
            if (CommonStringUtils.isNotBlank(methodKey)) {
                try {
                    feignErrorMessage = URLDecoder.decode(msg, "utf-8");
                } catch (Exception ignored) {
                }
            }
        }
        log.info("feignError: {}", feignErrorMessage);
        // 构造包含信息的异常对象并抛出
        return new ServiceException(feignErrorMessage);
    }
}
