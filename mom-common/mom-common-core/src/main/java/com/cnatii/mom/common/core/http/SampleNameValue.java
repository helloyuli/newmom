package com.cnatii.mom.common.core.http;

import com.cnatii.mom.common.core.exception.ServiceException;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.extern.slf4j.Slf4j;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * @author linyuan
 * @version 1.0.0
 */
@Data
@Accessors(chain = true)
@Builder
@Slf4j
public class SampleNameValue implements Serializable {

    private static final long serialVersionUID = 3589529731499864709L;

    private String name;

    private Integer value;

    /**
     * 透过枚举构建简单键值对
     *
     * @param source 自定义键值对枚举
     * @return 键值对
     */
    public static SampleNameValue build(Enum source) {
        try {
            Method getValue = source.getClass().getMethod("getValue");
            Method getName = source.getClass().getMethod("getName");
            String name = String.valueOf(getName.invoke(source));
            int value = (int) getValue.invoke(source);
            return SampleNameValue.builder().name(name).value(value).build();
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
            log.error(e.getMessage(), e);
            throw new ServiceException(e.getMessage());
        }
    }

}
