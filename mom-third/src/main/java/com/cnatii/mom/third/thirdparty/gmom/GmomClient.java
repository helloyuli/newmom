package com.cnatii.mom.third.thirdparty.gmom;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.cnatii.mom.common.account.dto.gmom.MenuSyncPostDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 同步客户端（封装HTTP调用）
 * </p>
 *
 * @author zhuangwj
 * @date 2025/12/03
 */
@Slf4j
@Component
public class GmomClient {

    /**
     * 调用接口
     *
     * @param targetUrl 目标环境URL
     * @param appId     应用ID
     * @param appSecret 应用密钥
     * @param postDto   同步请求DTO
     * @return 同步结果
     */
    public <T> RestResult<T> post(String targetUrl, String appId, String appSecret, MenuSyncPostDto postDto) {
        if (StrUtil.isBlank(targetUrl)) {
            throw new ServiceException("目标环境URL不能为空");
        }
        if (StrUtil.isBlank(appId)) {
            throw new ServiceException("appId不能为空");
        }
        if (StrUtil.isBlank(appSecret)) {
            throw new ServiceException("appSecret不能为空");
        }
        if (postDto == null) {
            throw new ServiceException("请求参数不能为空");
        }

        try {
            // 1. 生成时间戳和签名
            String timestamp = String.valueOf(System.currentTimeMillis());
            String apiSign = SecureUtil.md5(appId + appSecret + timestamp);

            // 2. 构建请求体
            String jsonBody = JsonUtils.toJsonString(postDto);

            // 3. 发送HTTP请求
            log.info("调用菜单同步接口，URL：{}，appId：{}", targetUrl, appId);
            HttpResponse response = HttpRequest.post(targetUrl)
                    .header("Content-Type", "application/json")
                    .header("appId", appId)
                    .header("timestamp", timestamp)
                    .header("apiSign", apiSign)
                    .body(jsonBody)
                    .timeout(60000)
                    .execute();

            if (response.isOk()) {
                String responseBody = response.body();
                log.info("菜单同步接口响应：{}", responseBody);

                // 4. 解析响应
                RestResult<T> result = JsonUtils.parseObject(responseBody,
                        new com.fasterxml.jackson.core.type.TypeReference<>() {
                        });

                if (result != null && result.getCode() == 0) {
                    return result;
                } else {
                    throw new ServiceException("调用菜单同步接口失败：" + (result != null ? result.getMsg() : responseBody));
                }
            } else {
                throw new ServiceException("调用菜单同步接口失败，HTTP状态码：" + response.getStatus());
            }
        } catch (Exception e) {
            log.error("调用菜单同步接口失败：{}", e.getMessage(), e);
            if (e instanceof ServiceException) {
                throw e;
            }
            throw new ServiceException("调用菜单同步接口失败：" + e.getMessage());
        }
    }
}

