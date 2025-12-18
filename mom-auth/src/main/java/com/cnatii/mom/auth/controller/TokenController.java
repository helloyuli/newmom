package com.cnatii.mom.auth.controller;

import com.cnatii.mom.auth.AntaLoginUtil;
import com.cnatii.mom.auth.domain.vo.AuthConfigVo;
import com.cnatii.mom.auth.domain.vo.LoginTenantVo;
import com.cnatii.mom.auth.domain.vo.LoginVo;
import com.cnatii.mom.auth.domain.vo.TenantListVo;
import com.cnatii.mom.auth.service.ILoginService;
import com.cnatii.mom.auth.service.SysLoginService;
import com.cnatii.mom.auth.vo.input.GetIamAddressParam;
import com.cnatii.mom.auth.vo.input.LoginSwitchTenantParam;
import com.cnatii.mom.common.account.client.AccountTenantClient;
import com.cnatii.mom.common.account.dto.view.AccountTenantViewDto;
import com.cnatii.mom.common.core.domain.model.LoginBody;
import com.cnatii.mom.common.core.domain.model.MqLoginBody;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.tenant.helper.TenantHelper;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * token 控制
 *
 * @author Lion Li
 */
@Slf4j
@Validated
@RequiredArgsConstructor
@RestController
public class TokenController {

    private final SysLoginService sysLoginService;
    private final AccountTenantClient remoteTenantService;
    private final ILoginService loginService;
    @Resource
    private AntaLoginUtil loginUtil;

    // 环境变量，区分长汀和集团环境
    @Value("${spring.profiles.active}")
    private String env;

    /**
     * 获取IAM地址
     *
     * @param param
     * @return
     */
    @PostMapping("getIamAddress")
    public RestResult<String> getIamAddress(@Validated @RequestBody GetIamAddressParam param) {
        return RestResult.success(loginUtil.getIamAddress(param));
    }

    /**
     * 登录页面获取登录配置
     *
     * @return 租户列表
     */
    @PostMapping("getAuthConfig")
    public RestResult<AuthConfigVo> getAuthConfig(@Validated @RequestBody GetIamAddressParam param) {
        return RestResult.success(loginUtil.getAuthConfig(param));
    }

    /**
     * 登录
     */
    @PostMapping("login/switchTenant")
    public RestResult<LoginVo> loginSwitchTenant(@Validated @RequestBody LoginSwitchTenantParam param) {
        return RestResult.success(loginService.loginSwitchTenant(param));
    }

    /**
     * 登录方法
     */
    @PostMapping("login")
    public RestResult<LoginVo> login(@Validated @RequestBody LoginBody loginBody) {
        return RestResult.success(loginService.login(loginBody));
    }

    @PostMapping("login/mq")
    public RestResult<LoginVo> loginMq(@Validated @RequestBody MqLoginBody body) {
        if (Objects.equals("ctprod", env)) {
            return RestResult.success(loginService.login(body));
        }
        return RestResult.fail("不支持的环境");
    }

    /**
     * 登出方法
     */
    @PostMapping("logout")
    public RestResult<String> logout() {
        return RestResult.success(sysLoginService.logout());
    }

    /**
     * 登录页面租户下拉框
     *
     * @return 租户列表
     */
    @GetMapping("/tenant/list")
    public RestResult<LoginTenantVo> tenantList() {
        List<AccountTenantViewDto> tenantList = remoteTenantService.queryList();
        List<TenantListVo> voList = tenantList.stream().map(i -> {
            TenantListVo vo = new TenantListVo();
            vo.setTenantId(i.getId());
            vo.setTenantName(i.getTenantName());
            return vo;
        }).collect(Collectors.toList());
        // 返回对象
        LoginTenantVo vo = new LoginTenantVo();
        vo.setVoList(voList);
        vo.setTenantEnabled(TenantHelper.isEnable());
        return RestResult.success(vo);
    }

}
