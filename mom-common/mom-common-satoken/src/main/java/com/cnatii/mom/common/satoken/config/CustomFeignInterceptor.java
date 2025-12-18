package com.cnatii.mom.common.satoken.config;

import cn.dev33.satoken.same.SaSameUtil;
import cn.dev33.satoken.stp.StpUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.List;


/**
 * @author Coke
 */
@AutoConfiguration
@Slf4j
public class CustomFeignInterceptor implements RequestInterceptor {

    /**
     * 不需要添加Same-Token的URL
     */
    private static final List<String> FILTER_URL_LIST = List.of("/opr/save", "/login/save");

    @Override
    public void apply(RequestTemplate requestTemplate) {
        String url = requestTemplate.path();
        if (!FILTER_URL_LIST.contains(url)) {
            // 为 Feign 的 RCP调用 添加请求头Same-Token
            requestTemplate.header(SaSameUtil.SAME_TOKEN, SaSameUtil.getToken());
            // 如果希望被调用方有会话状态，此处就还需要将 satoken 添加到请求头中
            try {
                // 请求单个微服务的时候报错处理
                String abc = "Bearer " + StpUtil.getTokenValue();
                requestTemplate.header(StpUtil.getTokenName(), abc);
            } catch (Exception ignored) {
               
            }

            try {
                // 获取当前 HTTP 请求
                ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
                if (attributes != null) {
                    HttpServletRequest currentRequest = attributes.getRequest();
                    // 从当前请求中获取 自定义的租户ID头部信息，并添加到 Feign 请求头中
                    String customHeader = currentRequest.getHeader(GlobalConstants.JOB_TENANT_ID);
                    if (customHeader != null) {
                        requestTemplate.header(GlobalConstants.JOB_TENANT_ID, customHeader);
                    }
                }
            } catch (Exception ignored) {

            }

        }
    }
}

