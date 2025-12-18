package com.cnatii.mom.third.thirdparty.tahanger;

import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpResponse;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.HttpApiUtil;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.enums.third.ThirdApiCode;
import com.cnatii.mom.common.enums.third.ThirdAppId;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.dto.ThirdApiLogEntity;
import com.cnatii.mom.common.log.service.EsThirdApiLogService;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.third.biz.ThirdSystemIntegratorBiz;
import com.cnatii.mom.third.entity.ThirdSystemIntegrator;
import com.cnatii.mom.third.thirdparty.ApiFlagConstant;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * @className: TaHangerClient
 * @description: 同安吊挂对接
 * @author: csy
 * @date: 2025/12/08
 **/
@Component
@Slf4j
public class TaHangerClient {
    @Resource
    private EsThirdApiLogService esThirdApiLogService;
    @Resource
    private ThirdSystemIntegratorBiz integratorBiz;

    /**
     * 圣瑞斯登录接口
     */
    private static final String SUNRISE_AUTH_LOGIN = "/api/Auth/Login";

    /**
     * 圣瑞斯token鉴权接口
     */
    private static final String SUNRISE_AUTH_VALIDATE = "/api/Auth/ValidateToken";


    /**
     * 调用圣瑞斯接口post请求（支持泛型，避免多次序列化）
     *
     * @param url           调用方法链接url
     * @param paramMap      调用方法请求参数
     * @param typeReference 目标类型引用
     * @param <T>           返回类型
     * @return 指定类型的响应数据
     */
    public <T> T postBody(ThirdApiCode thirdApiCode, String url,
                          Map<String, Object> paramMap, TypeReference<T> typeReference) {
        ThirdSystemIntegrator systemIntegrator = integratorBiz.queryByAppId(ThirdAppId.SUNRISE, TenantEnum.TONGAN.getCode());
        if (systemIntegrator == null) {
            throw new ServiceException("圣瑞斯吊挂应用信息未配置");
        }
        String methodName = thirdApiCode.getCode();
        String serviceName = thirdApiCode.getValue();
        log.info("请求圣瑞斯methodName:{}, serviceName:{}, url:{},  paramMap:{}",
                methodName, serviceName, url, paramMap);

        // 1.封装三方调用保存日志
        ThirdApiLogEntity thirdApiLogEntity = new ThirdApiLogEntity(ApiFlagConstant.TA_SUNRISE_HANGER_FLAG)
                .setUrl(url)
                .setServerName(serviceName)
                .setMethod(methodName);

        try {
            Map<String, String> headerMap = new HashMap<>();
            headerMap.put("Content-Type", "application/json");
            headerMap.put("Accept", "application/json");
            if (!SUNRISE_AUTH_LOGIN.equals(url)) {
                headerMap.put("Authorization", getSunriseToken(systemIntegrator));
            }
            // 2.请求查询信息
            HttpResponse httpResponse = HttpApiUtil.postBody(systemIntegrator.getAppHost() + url, JsonUtils.toJsonString(paramMap), headerMap);
            String body = httpResponse.body();
            // 3.失败请求结果逻辑处理
            if (!httpResponse.isOk()) {
                log.error("请求圣瑞斯失败methodName:{}, serviceName:{}, url:{}, result:{}",
                        methodName, serviceName, url, body);
                throw new ServiceException("请求圣瑞斯失败, 请联系管理员");
            }

            // 4.成功请求结果逻辑处理（根据泛型类型直接反序列化）
            log.info("请求圣瑞斯成功methodName:{}, serviceName:{},url:{},result:{}",
                    methodName, serviceName, url, body);

            // 构造 SunriseResult<T> 的类型引用，直接根据泛型类型反序列化
            SunriseResult<T> result = getSunriseResult(typeReference, body);

            // 判断成功：Success为true 或 Code为200
            if (!Objects.isNull(result)
                    && (Boolean.TRUE.equals(result.getSuccess()) || "200".equals(result.getCode()) || "1".equals(result.getCode()))) {
                return result.getData();
            } else {
                thirdApiLogEntity.setResponseMessage(body);
                thirdApiLogEntity.setRequestTime(LocalDateTime.now());
                esThirdApiLogService.errorLog(thirdApiLogEntity);
                throw new ServiceException("请求圣瑞斯失败: " + result);
            }
        } catch (Exception e) {
            if (e instanceof ServiceException) {
                throw new ServiceException(e.getMessage());
            }
            log.error("请求圣瑞斯失败: {}", e.getMessage());
            thirdApiLogEntity.setMessage(e.getMessage());
            esThirdApiLogService.errorLog(thirdApiLogEntity);
            throw new ServiceException(e.getMessage());
        }
    }

    /**
     * 根据泛型类型获取响应数据（直接反序列化为目标类型，避免多次序列化）
     *
     * @param typeReference 目标类型引用
     * @param <T>           返回类型
     * @return 指定类型的响应数据
     */
    public <T> T validateToken(String token, ThirdSystemIntegrator systemIntegrator, TypeReference<T> typeReference) {
        if (systemIntegrator == null) {
            throw new ServiceException("圣瑞斯吊挂应用信息未配置");
        }
        Map<String, String> headerMap = new HashMap<>();
        headerMap.put("Content-Type", "application/json");
        headerMap.put("Accept", "application/json");
        headerMap.put("Authorization", token);

        try {
            // 2.请求查询信息
            HttpResponse httpResponse = HttpApiUtil.postBody(systemIntegrator.getAppHost() + SUNRISE_AUTH_VALIDATE, null, headerMap);
            String body = httpResponse.body();
            // 3.失败请求结果逻辑处理
            if (!httpResponse.isOk()) {
                return null;
            }
            SunriseResult<T> result = getSunriseResult(typeReference, body);
            // 判断成功：Success为true 或 Code为200
            if (!Objects.isNull(result)
                    && (Boolean.TRUE.equals(result.getSuccess()) || "200".equals(result.getCode()) || "1".equals(result.getCode()))) {
                return result.getData();
            } else {
                return null;
            }
        } catch (Exception e) {
            return null;
        }
    }


    private String getSunriseToken(ThirdSystemIntegrator systemIntegrator) {
        // 2.获取缓存redis中的token
        String token = RedisUtils.getCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.SUNRISE_TOKEN);

        // 3.如果缓存中没有token或者token已失效,则重新获取
        if (StrUtil.isBlank(token)) {
            return getExpireOrNotLoginToken(systemIntegrator);
        }
        // 4.如果缓存中存在则进行token是否已失效验签
        Boolean isExpire = checkTokenIsExpire(token, systemIntegrator);
        if (isExpire) {
            return token;
        }

        // 5.缓存中token已失效,重新获取
        return getExpireOrNotLoginToken(systemIntegrator);
    }

    /**
     * 检查token是否已失效验签
     *
     * @param token token
     * @return Boolean
     */
    private Boolean checkTokenIsExpire(String token, ThirdSystemIntegrator systemIntegrator) {

        // 2.调用获取token接口
        SunriseValidateTokenResult object = validateToken(token, systemIntegrator, new TypeReference<>() {
        });
        if (object == null || StringUtils.isBlank(object.getLastActivity())) {
            log.error("同安圣瑞斯吊挂验签token失败");
            return Boolean.FALSE;
        }

        return Boolean.TRUE;
    }

    /**
     * token失效或者未登录时重新获取
     *
     * @param systemIntegrator 应用信息配置
     * @return token
     */
    private String getExpireOrNotLoginToken(ThirdSystemIntegrator systemIntegrator) {
        // 2.组装接口调用参数
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("EmpID", systemIntegrator.getAppKey());
        paramMap.put("Password", systemIntegrator.getAppSecret());

        // 3.调用获取token接口（直接根据泛型转换，避免多次序列化）
        SunriseTokenResult tokenData = postBody(ThirdApiCode.TAHANGERGETTOKEN, SUNRISE_AUTH_LOGIN, paramMap,
                new TypeReference<>() {
                });
        if (tokenData == null || StringUtils.isBlank(tokenData.getToken())) {
            throw new ServiceException("获取同安圣瑞斯吊挂token失败");
        }
        String token = "Bearer " + tokenData.getToken();
        // 5.把获取的token保存到缓存redis中(1个小时)
        RedisUtils.setCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.SUNRISE_TOKEN, token, Duration.ofHours(1));
        return token;
    }

    private static <T> SunriseResult<T> getSunriseResult(TypeReference<T> typeReference, String body) throws JsonProcessingException {
        ObjectMapper caseInsensitiveMapper = JsonUtils.getObjectMapper().copy();
        caseInsensitiveMapper.configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
        TypeFactory typeFactory = caseInsensitiveMapper.getTypeFactory();
        JavaType dataType = typeFactory.constructType(typeReference.getType());
        JavaType sunriseResultType = typeFactory.constructParametricType(SunriseResult.class, dataType);
        return caseInsensitiveMapper.readValue(body, sunriseResultType);
    }


}
