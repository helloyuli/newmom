package com.cnatii.mom.gateway.filter;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.reactor.context.SaReactorSyncHolder;
import cn.dev33.satoken.reactor.filter.SaReactorFilter;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import com.cnatii.mom.common.core.constant.Constants;
import com.cnatii.mom.common.core.constant.HttpStatus;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.gateway.config.properties.IgnoreWhiteProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.server.reactive.ServerHttpRequest;


/**
 * [Sa-Token 权限认证] 拦截器
 *
 * @author Lion Li
 */
@Configuration
@Slf4j
public class AuthFilter {

    /**
     * 注册 Sa-Token 全局过滤器
     */
    @Bean
    public SaReactorFilter getSaReactorFilter(IgnoreWhiteProperties ignoreWhite) {
        return new SaReactorFilter()
                // 拦截地址
                .addInclude("/**")
                .setExcludeList(Constants.SWAGGER_GATEWAY)
                // 鉴权方法：每次访问进入
                .setAuth(obj -> {
                    // 登录校验 -- 拦截所有路由
                    SaRouter.match("/**")
                            .notMatch(ignoreWhite.getWhites())
                            .check(r -> {
                                // 检查是否登录 是否有token
                                StpUtil.checkLogin();

                                // 检查 header 与 param 里的 clientid 与 token 里的是否一致
                                ServerHttpRequest request = SaReactorSyncHolder.getContext().getRequest();
                                String headerCid = request.getHeaders().getFirst(LoginHelper.CLIENT_KEY);
                                String paramCid = request.getQueryParams().getFirst(LoginHelper.CLIENT_KEY);
                                String clientId = StpUtil.getExtra(LoginHelper.CLIENT_KEY).toString();
                                if (!CommonStringUtils.equalsAny(clientId, headerCid, paramCid)) {
                                    // token 无效
                                    throw NotLoginException.newInstance(StpUtil.getLoginType(),
                                            "-100", "客户端ID与Token不匹配",
                                            StpUtil.getTokenValue());
                                }
                                //对请求接口鉴权
//                                if (LoginHelper.getDeviceType().equals(DeviceType.PC.getDevice())) {
//                                    LoginUser loginUser = LoginHelper.getLoginUser();
//                                    if (loginUser != null) {
//                                        List<String> roleUrlList = null;
//                                        if (CollUtil.isNotEmpty(loginUser.getUrlList())) {
//                                            roleUrlList = loginUser.getUrlList().stream().filter(i -> request.getURI().getPath().contains(i)).toList();
//                                        }
//                                        //待加入权限开关
//                                        if (CollUtil.isEmpty(roleUrlList)) {
//                                            throw new RuntimeException("访问接口异常");
//                                        }
//                                    }else {
//                                        throw new RuntimeException("访问接口异常");
//                                    }
//                                }
                                // 有效率影响 用于临时测试
                                // if (log.isDebugEnabled()) {
                                //      log.warn("剩余有效时间: {}", StpUtil.getTokenTimeout());
                                //      log.warn("临时有效时间: {}", StpUtil.getTokenActivityTimeout());
                                // }
                            });
                }).setError(e -> {
                    if (e instanceof NotLoginException) {
                        // token 失效的错误信息太常,截取后面的token 不要
                        String error = e.getMessage();
                        try {
                            error = e.getMessage().split("：")[0];
                        } catch (Exception ex) {
                            error = e.getMessage();
                        }
                        return SaResult.error(error).setCode(HttpStatus.UNAUTHORIZED);
                    }
                    return SaResult.error("认证失败，无法访问系统资源").setCode(HttpStatus.UNAUTHORIZED);
                });
    }
}
