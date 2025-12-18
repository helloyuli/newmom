package com.cnatii.mom.common.role.aspect;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.domain.model.LoginUserRole;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.utils.ServletUtils;
import com.cnatii.mom.common.enums.account.Client;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.role.annotation.InterfaceRole;
import com.cnatii.mom.common.role.properties.InterfaceRoleProperties;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * 接口权限处理器
 *
 * @author WangY
 * @date 2024/11/28
 */
@Slf4j
@Aspect
@AutoConfiguration
public class InterfaceRoleAspectNacos {


    @Resource
    private InterfaceRoleProperties interfaceRoleProperties;


    /**
     * 处理完请求后执行
     *
     * @param joinPoint 切点
     */
    @Before(value = "execution(* com.cnatii.mom.*.controller..*(..))")
    public void doBefore(JoinPoint joinPoint) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        Class<?> targetClass = method.getDeclaringClass();
        InterfaceRole interfaceRole = targetClass.getAnnotation(InterfaceRole.class);
        if (interfaceRole != null) {
            if (interfaceRole.isSkip()) {
                return;
            }
        }
        //判断是内部接口不做处理
        String requestUri = Objects.requireNonNull(ServletUtils.getRequest()).getRequestURI();
        if (requestUri.contains(GlobalConstants.REMOTE_ROUTE)
                || requestUri.contains(GlobalConstants.INNER_API_ROUTE)) {
            return;
        }
        //客户端
        String clientId = Objects.requireNonNull(ServletUtils.getRequest()).getHeader("clientid");
        String clientName = Client.getNameByCode(clientId);
        //获取模块名称 + 接口名称
        ModelInterfaceResult modelInterfaceResult = getModelInterfaceResult(joinPoint);
        //没有开关不做处理
        Boolean interfaceRoleSwitch = interfaceRoleProperties.getInterfaceRoleSwitch();
        //需要开关模块
        List<String> modelNameList = interfaceRoleProperties.getModelNameList();
        //需要开关的角色
        List<String> skipRoleNameList = interfaceRoleProperties.getSkipRoleNameList();
        //开关客户端
        List<String> clientNameList = interfaceRoleProperties.getClientNameList();
        //接口权限列表
        List<String> skipInterfaceList = interfaceRoleProperties.getSkipInterfaceList();
        //用户工号
        List<String> userNoList = interfaceRoleProperties.getUserNoList();

        //不需要拦截校验的接口，没有直接返回，防止白名单接口被拦截了
        if (CollUtil.isEmpty(skipInterfaceList)) {
            return;
        }

        //白名单接口放开鉴权
        // /auth/getIamAddress/*
        // /third/api/**
        boolean anyMatch = skipInterfaceList.stream().anyMatch(i -> {
            if (i.contains("*")) {
                i = i.replace("/**", "").replace("/*", "");
            }
            return i.equals(modelInterfaceResult.interfaceUrl()) || modelInterfaceResult.interfaceUrl.contains(i);
        });
        if (anyMatch) {
            return;
        }
        String userId = "";
        try {
            LoginHelper.getUserId();
        } catch (Exception e) {
            log.error("获取用户信息异常，可能未登录，接口权限不做处理，接口:{}", modelInterfaceResult.interfaceUrl());
            return;
        }
        //不做拦截校验，直接去除
        LoginUserRole loginUser = RedisUtils.getCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.ACCOUNT_USER_ROLE + userId);
        if (checkInterfaceRole(loginUser, interfaceRoleSwitch, clientNameList, clientName, modelNameList, modelInterfaceResult, skipRoleNameList, userNoList)) {
            return;
        }


        //reids不存在这个接口，不做权限处理
        if (!RedisUtils.isExistsObject(RedisConstant.ACCOUNT_USER_BUTTON_INTERFACEURL + modelInterfaceResult.interfaceUrl())) {
            return;
        }

        //接口权限(校验所有的接口权限是否包含)
        List<String> roleUrlList = null;
        if (CollUtil.isNotEmpty(loginUser.getUrlList())) {
            roleUrlList = loginUser.getUrlList().stream().filter(i -> i.equals(modelInterfaceResult.interfaceUrl())).toList();
        }

        if (CollUtil.isEmpty(roleUrlList)) {
            log.error("菜单维护了对应的接口,当前操作无权限,用户:{},接口:{}", loginUser.getUserWorkNo(), modelInterfaceResult.interfaceUrl());
            throw new CheckedException("当前操作无权限，请联系管理员");
        }/*else if (loginUser.getMenuRoleSwitch() == 0  && CollUtil.isEmpty(loginUser.getOpenMenuUrlList())) {

            log.error("当前操作无权限,用户:" + loginUser.getUserWorkNo() + ",接口:" + modelInterfaceResult.interfaceUrl());
            throw new CheckedException("当前用户未配置菜单，请联系管理员");
        }else if (CollUtil.isNotEmpty(loginUser.getOpenMenuUrlList()) && CollUtil.isEmpty(openMenuUrlList)){

            log.error("当前操作无权限,用户:" + loginUser.getUserWorkNo() + ",接口:" + modelInterfaceResult.interfaceUrl());
            throw new CheckedException("当前用户未配置当前菜单接口，请联系管理员");
        }*/

    }

    /**
     * 检查接口权限
     *
     * @param loginUser
     * @param interfaceRoleSwitch
     * @param clientNameList
     * @param clientName
     * @param modelNameList
     * @param modelInterfaceResult
     * @param skipRoleNameList
     * @return
     */
    private static boolean checkInterfaceRole(LoginUserRole loginUser, Boolean interfaceRoleSwitch, List<String> clientNameList, String clientName, List<String> modelNameList, ModelInterfaceResult modelInterfaceResult, List<String> skipRoleNameList, List<String> userNoList) {
        //这里按理进不来，因为LoginHelper.getLoginUser(); 这个方法已经做了判断，如果为空，直接抛出异常了
        if (loginUser == null) {
            return true;
        }

        //校验用户工段(这里的username是工号，名称是nickname) 指定用户必须要要检查权限 优先级: 1
        if (CollUtil.isNotEmpty(userNoList) && userNoList.contains(loginUser.getUserWorkNo())) {
            return false;
        }

        //校验角色打开菜单权限  优先级: 2
//        if (loginUser.getMenuRoleSwitch() == null || loginUser.getMenuRoleSwitch() == 0) {
//            //不需要鉴权，没有打开鉴权的菜单
//            return true;
//        }

        if (loginUser.getMenuRoleSwitch() == 2) {
            throw new CheckedException("当前用户未配置角色，请联系管理员");
        }

        if (loginUser.getMenuRoleSwitch() == 3) {
            throw new CheckedException("当前用户未配置角色菜单，请联系管理员");
        }

        //没有开关不做处理 优先级: 3
        if (interfaceRoleSwitch == null || !interfaceRoleSwitch) {
            return true;
        }

        //要校验客户端 (配置为空不做校验，只校验指定客户端) 优先级: 4
        if (CollUtil.isEmpty(clientNameList) || !clientNameList.contains(clientName)) {
            return true;
        }

        //不需要校验的模块 (配置为空不做校验，只校验指定模块) 优先级: 5
        if (CollUtil.isEmpty(modelNameList) || !modelNameList.contains(modelInterfaceResult.modelName)) {
            return true;
        }
        //注： interfaceRoleSwitch、clientNameList、modelNameList 开关、客户端、模块都应该是必须存在的配置
        //对应角色直接不需要鉴权（对应角色跳过）  优先级: 6
        if (CollUtil.isNotEmpty(skipRoleNameList) && loginUser.getRoleNames().stream().anyMatch(skipRoleNameList::contains)) {
            return true;
        }


        return false;
    }


    /**
     * 获取接口信息和模块信息
     *
     * @param joinPoint
     * @return
     */
    private static ModelInterfaceResult getModelInterfaceResult(JoinPoint joinPoint) {
        // 获取方法签名
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();

        //模块
        // 获取方法所在的类
        Class<?> targetClass = method.getDeclaringClass();


        String modelName = "";
        List<String> pathList = new ArrayList<>();
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            String key = request.getRequestURI();
            modelName = request.getHeader("Module-Name");
            if (StrUtil.isBlank(modelName)) {
                modelName = targetClass.getName().split("\\.")[3];
            }
            pathList.add(modelName);
            if (StrUtil.isNotBlank(key)) {
                if (HttpMethod.DELETE.name().equals(attributes.getRequest().getMethod()) ||
                        HttpMethod.GET.name().equals(attributes.getRequest().getMethod())) {
                    RequestMapping requestMapping = targetClass.getAnnotation(RequestMapping.class);
                    if (requestMapping != null) {
                        pathList.addAll(Arrays.stream(requestMapping.value()[0].split("/")).filter(StrUtil::isNotBlank).toList());
                    }

                    if (HttpMethod.DELETE.name().equals(attributes.getRequest().getMethod())) {
                        DeleteMapping deleteMapping = method.getAnnotation(DeleteMapping.class);
                        pathList.addAll(Arrays.stream(deleteMapping.value()[0].split("/")).filter(StrUtil::isNotBlank).toList());
                    } else if (HttpMethod.GET.name().equals(attributes.getRequest().getMethod())) {
                        GetMapping getMapping = method.getAnnotation(GetMapping.class);
                        pathList.addAll(Arrays.stream(getMapping.value()[0].split("/")).filter(StrUtil::isNotBlank).toList());
                    }
                    List<String> list = pathList.stream().filter(s -> s.contains("{")).toList();
                    pathList.removeAll(list);
                } else {
                    String[] split = key.split("/");
                    List<String> list = new ArrayList<>(Arrays.stream(split).filter(StrUtil::isNotBlank).toList());
                    pathList.addAll(list);
                }
            }
        }
        //校验权限接口
        String interfaceUrl = "/" + StrUtil.join("/", pathList);
        return new ModelInterfaceResult(modelName, interfaceUrl);
    }

    private record ModelInterfaceResult(String modelName, String interfaceUrl) {

    }


//    @Before(value = "@annotation(interfaceRole)")
//    public void doBefore(JoinPoint joinPoint, InterfaceRole interfaceRole){
//        if (DeviceTypeEnum.PC.getDevice().equals(LoginHelper.getDeviceType()) &&
//                interfaceRole != null && StrUtil.isNotBlank(interfaceRole.roleTag()) &&
//                Boolean.TRUE.equals(interfaceRoleSwitch)) {
//            LoginUser loginUser = LoginHelper.getLoginUser();
//            if (loginUser != null) {
//                List<String> roleUrlList = null;
//                if (CollUtil.isNotEmpty(loginUser.getUrlList())) {
//                   roleUrlList = loginUser.getUrlList().stream().filter(i-> i.equals(interfaceRole.roleTag())).toList();
//                }
//                if (CollUtil.isEmpty(roleUrlList)) {
//                    throw new CheckedException("当前操作无权限");
//                }
//            }
//        }
//    }
}
