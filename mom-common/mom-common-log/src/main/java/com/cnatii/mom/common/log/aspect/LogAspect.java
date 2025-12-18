package com.cnatii.mom.common.log.aspect;

import cn.hutool.core.lang.Dict;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.ServletUtils;
import com.cnatii.mom.common.core.utils.SpringUtils;
import com.cnatii.mom.common.enums.account.Client;
import com.cnatii.mom.common.enums.account.UserTypeEnum;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessStatus;
import com.cnatii.mom.common.log.enums.LogType;
import com.cnatii.mom.common.log.event.OperLogEvent;
import com.cnatii.mom.common.resource.dto.add.ThirdApiLogAddDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.http.HttpMethod;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.*;

/**
 * 操作日志记录处理
 *
 * @author Lion Li
 */
@Slf4j
@Aspect
@AutoConfiguration
public class LogAspect {

    /**
     * 排除敏感属性字段
     */
    public static final String[] EXCLUDE_PROPERTIES = {"password", "oldPassword", "newPassword", "confirmPassword"};
    private final Integer MAX_MESSAGE_LENGTH = 20000;

    /**
     * 处理完请求后执行
     *
     * @param joinPoint 切点
     */
    @AfterReturning(pointcut = "execution(* com.cnatii.mom.*.controller..*(..))", returning = "jsonResult")
    public void doAfterReturning(JoinPoint joinPoint, Object jsonResult) {
        // 获取方法签名
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        // 获取自定义注解
        Log controllerLog = method.getAnnotation(Log.class);
        handleLog(joinPoint, controllerLog, null, jsonResult);
    }

    /**
     * 拦截异常操作
     *
     * @param joinPoint 切点
     * @param e         异常
     */
    @AfterThrowing(value = "execution(* com.cnatii.mom.*.controller..*(..))", throwing = "e")
    public void doAfterThrowing(JoinPoint joinPoint, Exception e) {
        // 获取方法签名
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        // 获取自定义注解
        Log controllerLog = method.getAnnotation(Log.class);
        handleLog(joinPoint, controllerLog, e, null);
    }

    protected void handleLog(final JoinPoint joinPoint, Log controllerLog, final Exception e, Object jsonResult) {
        if (controllerLog == null || CommonStringUtils.equals(controllerLog.logType().getCode(), LogType.INNER.getCode())) {
            this.saveInnerLog(joinPoint, controllerLog, e, jsonResult);
        } else if (CommonStringUtils.equals(controllerLog.logType().getCode(), LogType.INA.getCode())) {
            this.saveThirdLog(joinPoint, controllerLog, e, jsonResult);
        }
    }

    private void saveThirdLog(final JoinPoint joinPoint, Log controllerLog, final Exception e, Object jsonResult) {
        ThirdApiLogAddDto addDto = this.buildThirdApiLog(joinPoint, controllerLog, e, jsonResult);
        SpringUtils.context().publishEvent(addDto);
    }

    private void saveInnerLog(final JoinPoint joinPoint, Log controllerLog, final Exception e, Object jsonResult) {
        try {
            // *========数据库日志=========*//
            OperLogEvent operLog = new OperLogEvent();
            operLog.setStatus(BusinessStatus.SUCCESS.ordinal());
            // 请求的地址
            String ip = ServletUtils.getClientIP();
            operLog.setOperIp(ip);
//            operLog.setOperLocation(AddressUtils.getRealAddressByIP(ip));
            operLog.setOperUrl(CommonStringUtils.substring(Objects.requireNonNull(ServletUtils.getRequest()).getRequestURI(), 0, 255));
            //请求地址的客户端
            operLog.setClientId(ServletUtils.getRequest().getHeader("clientid"));
            operLog.setClientName(Client.getNameByCode(operLog.getClientId()));

            LoginUser user;
            try {
                user = LoginHelper.getLoginUser();
                if (user == null) {
                    return;
                }
            } catch (Exception ex) {
                return;
            }
            // 放入操作用户
            operLog.setTenantId(user.getTenantId());
            operLog.setUserType(user.getUserType());
            operLog.setUserTypeName(UserTypeEnum.getNameByCode(Integer.valueOf(user.getUserType())));
            operLog.setOperId(user.getUserId());
            operLog.setUsername(user.getUsername());
            operLog.setOperName(user.getNickname());
            operLog.setWorkNoName(user.getUsername() + user.getNickname());
            operLog.setUserClientType(user.getUserClientType());
            if (e != null) {
                operLog.setStatus(BusinessStatus.FAIL.ordinal());
                if (e.getMessage().length() > MAX_MESSAGE_LENGTH) {
                    operLog.setErrorMsg(CommonStringUtils.substring(e.getMessage(), 0, MAX_MESSAGE_LENGTH));
                } else {
                    operLog.setErrorMsg(e.getMessage());
                }
            }
            // 设置方法名称
            String className = joinPoint.getTarget().getClass().getName();
            String methodName = joinPoint.getSignature().getName();
            operLog.setMethod(className + "." + methodName + "()");
            // 设置请求方式
            operLog.setRequestMethod(ServletUtils.getRequest().getMethod());
            //处理设置注解上的参数
            Result result = getParamResult(joinPoint);
            // 设置标题
            operLog.setTitle(result.name());
            operLog.setFunctionPath("/" + StrUtil.join("/", result.pathList()));
            operLog.setModuleName(result.modelName());
            if (controllerLog != null) {
                getControllerMethodDescription(joinPoint, controllerLog, operLog, jsonResult);
            } else {
                // 保存request，参数和值
                setRequestValue(joinPoint, operLog);
                // 保存response，参数和值
                if (ObjectUtil.isNotNull(jsonResult)) {
                    String message = JsonUtils.toJsonString(jsonResult);
                    if (message.length() > MAX_MESSAGE_LENGTH) {
                        operLog.setJsonResult(CommonStringUtils.substring(message, 0, MAX_MESSAGE_LENGTH));
                    } else {
                        operLog.setJsonResult(message);
                    }
                }
            }
            // 发布事件保存数据库
            SpringUtils.context().publishEvent(operLog);
        } catch (Exception exception) {
            log.error("saveInnerLog error", e);
        }
    }

    private static Result getParamResult(JoinPoint joinPoint) {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        List<String> pathList = new ArrayList<>();
        String name = "";
        String modelName = "";
        if (attributes != null) {
            // 获取方法签名
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            Method method = signature.getMethod();
            // 获取方法所在的类
            Class<?> targetClass = method.getDeclaringClass();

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
            // 获取 @Tag 注解
            Tag tag = targetClass.getAnnotation(Tag.class);
            if (tag != null) {
                name = tag.name() + "-";
            }
            Operation operation = method.getAnnotation(Operation.class);
            if (operation != null) {
                name = name + operation.summary();
            }
        }
        return new Result(pathList, name, modelName);
    }

    private record Result(List<String> pathList, String name, String modelName) {
    }


    private ThirdApiLogAddDto buildThirdApiLog(final JoinPoint joinPoint, Log controllerLog, final Exception e, Object jsonResult) {
        HttpServletRequest request = ServletUtils.getRequest();
        Map<String, String> headers = ServletUtils.getHeaders(request);
        ThirdApiLogAddDto addDto = new ThirdApiLogAddDto();
        addDto.setThirdSupply("MES");
        addDto.setRequestMethod(request.getMethod());
        addDto.setRequestUrl(request.getRequestURI());
        addDto.setRequestIp(ServletUtils.getClientIP(request));
        addDto.setHeaderParams(JsonUtils.toJsonString(headers));
        String params = this.getRequestParams(joinPoint, request.getMethod(), controllerLog.excludeParamNames());
        addDto.setQueryParams(params);
        addDto.setResultParams(JsonUtils.toJsonString(jsonResult));
        addDto.setStatus(0);
        addDto.setErrorMsg("");
        if (e != null) {
            addDto.setStatus(1);
            if (e.getMessage().length() > MAX_MESSAGE_LENGTH) {
                addDto.setErrorMsg(CommonStringUtils.substring(e.getMessage(), 0, MAX_MESSAGE_LENGTH));
            } else {
                addDto.setErrorMsg(e.getMessage());
            }
        }
        addDto.setCreateTime(LocalDateTime.now());
        addDto.setRequestSource(controllerLog.logType().getCode());
        addDto.setSeq(UUID.randomUUID().toString());
        Map<String, Object> paramsMap = JsonUtils.parseObject(params, Map.class);
        if (MapUtil.isNotEmpty(paramsMap) && paramsMap.containsKey("seq")) {
            Object seq = paramsMap.get("seq");
            if (Objects.nonNull(seq)) {
                addDto.setSeq(seq.toString());
            }
        }
        return addDto;
    }

    /**
     * 获取注解中对方法的描述信息 用于Controller层注解
     *
     * @param log     日志
     * @param operLog 操作日志
     */
    public void getControllerMethodDescription(JoinPoint joinPoint, Log log, OperLogEvent operLog,
                                               Object jsonResult) {
        // 是否需要保存request，参数和值
        if (log.isSaveRequestData()) {
            // 获取参数的信息，传入到数据库中。
            setRequestValue(joinPoint, operLog, log.excludeParamNames());
        }
        // 是否需要保存response，参数和值
        if (log.isSaveResponseData() && ObjectUtil.isNotNull(jsonResult)) {
            String message = JsonUtils.toJsonString(jsonResult);
            if (message.length() > MAX_MESSAGE_LENGTH) {
                operLog.setJsonResult(CommonStringUtils.substring(message, 0, MAX_MESSAGE_LENGTH));
            } else {
                operLog.setJsonResult(message);
            }
        }
    }

    private String getRequestParams(JoinPoint joinPoint, String requestMethod, String[] excludeParamNames) {
        String params;
        Map<String, String> paramsMap = ServletUtils.getParamMap(ServletUtils.getRequest());
        if (MapUtil.isEmpty(paramsMap)
                && HttpMethod.PUT.name().equals(requestMethod) || HttpMethod.POST.name().equals(requestMethod)) {
            params = argsArrayToString(joinPoint.getArgs(), excludeParamNames);
        } else {
            MapUtil.removeAny(paramsMap, EXCLUDE_PROPERTIES);
            MapUtil.removeAny(paramsMap, excludeParamNames);
            params = JsonUtils.toJsonString(paramsMap);
        }
        return params;
    }

    /**
     * 获取请求的参数，放到log中
     *
     * @param operLog 操作日志
     */
    private void setRequestValue(JoinPoint joinPoint, OperLogEvent operLog) {
        Map<String, String> paramsMap = ServletUtils.getParamMap(ServletUtils.getRequest());
        String requestMethod = operLog.getRequestMethod();
        if (MapUtil.isEmpty(paramsMap)
                && HttpMethod.PUT.name().equals(requestMethod) || HttpMethod.POST.name().equals(requestMethod)) {
            String params = argsArrayToString(joinPoint.getArgs());
            if (params.length() > MAX_MESSAGE_LENGTH) {
                operLog.setOperParam(CommonStringUtils.substring(params, 0, MAX_MESSAGE_LENGTH));
            } else {
                operLog.setOperParam(params);
            }
        } else {
            MapUtil.removeAny(paramsMap, EXCLUDE_PROPERTIES);
            String message = JsonUtils.toJsonString(paramsMap);
            if (message.length() > MAX_MESSAGE_LENGTH) {
                operLog.setOperParam(CommonStringUtils.substring(message, 0, MAX_MESSAGE_LENGTH));
            } else {
                operLog.setOperParam(message);
            }
        }
    }

    /**
     * 获取请求的参数，放到log中
     *
     * @param operLog 操作日志
     */
    private void setRequestValue(JoinPoint joinPoint, OperLogEvent operLog, String[] excludeParamNames) {
        Map<String, String> paramsMap = ServletUtils.getParamMap(ServletUtils.getRequest());
        String requestMethod = operLog.getRequestMethod();
        if (MapUtil.isEmpty(paramsMap)
                && HttpMethod.PUT.name().equals(requestMethod) || HttpMethod.POST.name().equals(requestMethod)) {
            String params = argsArrayToString(joinPoint.getArgs(), excludeParamNames);
            if (params.length() > MAX_MESSAGE_LENGTH) {
                operLog.setOperParam(CommonStringUtils.substring(params, 0, MAX_MESSAGE_LENGTH));
            } else {
                operLog.setOperParam(params);
            }
        } else {
            MapUtil.removeAny(paramsMap, EXCLUDE_PROPERTIES);
            MapUtil.removeAny(paramsMap, excludeParamNames);
            String message = JsonUtils.toJsonString(paramsMap);
            if (message.length() > MAX_MESSAGE_LENGTH) {
                operLog.setOperParam(CommonStringUtils.substring(message, 0, MAX_MESSAGE_LENGTH));
            } else {
                operLog.setOperParam(message);
            }
        }
    }

    /**
     * 参数拼装
     */
    private String argsArrayToString(Object[] paramsArray, String[] excludeParamNames) {
        StringBuilder params = new StringBuilder();
        if (paramsArray != null) {
            for (Object o : paramsArray) {
                if (ObjectUtil.isNotNull(o) && !isFilterObject(o)) {
                    try {
                        String str = JsonUtils.toJsonString(o);
                        Dict dict = JsonUtils.parseMap(str);
                        if (MapUtil.isNotEmpty(dict)) {
                            MapUtil.removeAny(dict, EXCLUDE_PROPERTIES);
                            MapUtil.removeAny(dict, excludeParamNames);
                            str = JsonUtils.toJsonString(dict);
                        }
                        params.append(str).append(" ");
                    } catch (Exception e) {
                        log.error("", e);
                    }
                }
            }
        }
        return params.toString().trim();
    }

    /**
     * 参数拼装
     */
    private String argsArrayToString(Object[] paramsArray) {
        StringBuilder params = new StringBuilder();
        if (paramsArray != null) {
            for (Object o : paramsArray) {
                if (ObjectUtil.isNotNull(o) && !isFilterObject(o)) {
                    try {
                        String str = JsonUtils.toJsonString(o);
                        Dict dict = JsonUtils.parseMap(str);
                        if (MapUtil.isNotEmpty(dict)) {
                            MapUtil.removeAny(dict, EXCLUDE_PROPERTIES);
                            str = JsonUtils.toJsonString(dict);
                        }
                        params.append(str).append(" ");
                    } catch (Exception e) {
                        log.error("", e);
                    }
                }
            }
        }
        return params.toString().trim();
    }

    /**
     * 判断是否需要过滤的对象。
     *
     * @param o 对象信息。
     * @return 如果是需要过滤的对象，则返回true；否则返回false。
     */
    @SuppressWarnings("rawtypes")
    public boolean isFilterObject(final Object o) {
        Class<?> clazz = o.getClass();
        if (clazz.isArray()) {
            return clazz.getComponentType().isAssignableFrom(MultipartFile.class);
        } else if (Collection.class.isAssignableFrom(clazz)) {
            Collection collection = (Collection) o;
            for (Object value : collection) {
                if (value instanceof MultipartFile) {
                    return true;
                }
            }
        } else if (Map.class.isAssignableFrom(clazz)) {
            Map map = (Map) o;
            for (Object value : map.entrySet()) {
                Map.Entry entry = (Map.Entry) value;
                if (entry.getValue() instanceof MultipartFile) {
                    return true;
                }
            }
        }
        return o instanceof MultipartFile || o instanceof HttpServletRequest || o instanceof HttpServletResponse
                || o instanceof BindingResult;
    }
}
