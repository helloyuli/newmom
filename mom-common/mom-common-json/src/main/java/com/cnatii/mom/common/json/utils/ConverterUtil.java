package com.cnatii.mom.common.json.utils;

import java.util.List;
import java.util.stream.Collectors;

public class ConverterUtil {

    public static <T> List<T> convertList(List<?> sourceList, Class<T> clazz) {
        return sourceList.stream().map(source -> (T) JsonUtils.parseObject(JsonUtils.toJsonString(source), clazz)).collect(Collectors.toList());
    }

    public static <T> T convert(Object source, Class<T> target) {
        return JsonUtils.parseObject(JsonUtils.toJsonString(source), target);
    }

}
