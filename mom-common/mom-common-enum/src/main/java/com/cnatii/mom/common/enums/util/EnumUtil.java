package com.cnatii.mom.common.enums.util;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.enums.result.EnumModel;
import com.cnatii.mom.common.enums.result.EnumParam;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 枚举工具类
 *
 * @author WangY
 * @date 2023/09/06
 */
@Slf4j
public class EnumUtil {

    private static final String DEFAULT_PACKAGE = "com.cnatii.mom.common.enums";

    /**
     * 根据枚举类名称获取枚举类
     *
     * @param enumParam 枚举类名称
     * @return java.util.List<com.cnatii.mom.common.enums.result.EnumModel>
     * @author WangY
     * @date 2023/09/06
     */
    public static List<EnumModel> getByName(EnumParam enumParam) {
        if (enumParam == null) {
            return new ArrayList<>();
        }

        String packageName = DEFAULT_PACKAGE + "." + enumParam.getModel() + "." + enumParam.getShortName();
        List<EnumModel> enumModels = new ArrayList<>();
        String methodName = "values";

        try {
            Class<?> cls = Class.forName(packageName);
            Method method = cls.getMethod(methodName);
            EnumMessage[] list = (EnumMessage[]) method.invoke(null, null);
            for (EnumMessage enumMessage : list) {
                EnumModel enumModel = new EnumModel();
                enumModel.setCode(String.valueOf(enumMessage.getValue()));
                enumModel.setName(String.valueOf(enumMessage.getName()));
                if (CollUtil.isNotEmpty(enumParam.getCodeList())) {
                    if (enumParam.getCodeList().contains(enumModel.getCode())) {
                        enumModels.add(enumModel);
                    }
                }else {
                    enumModels.add(enumModel);
                }
            }
        } catch (Exception e) {
            log.error("获取枚举信息失败,{}", packageName, e);
        }
        return enumModels;
    }

    /**
     * 根据枚举类名称获取枚举类
     *
     * @param enumParams 枚举类名称
     * @return java.util.Map<java.lang.String, java.util.List < com.cnatii.mom.common.enums.result.EnumModel>>
     * @author WangY
     * @date 2023/09/06
     */
    public static Map<String, List<EnumModel>> getListByName(List<EnumParam> enumParams) {
        if (CollUtil.isEmpty(enumParams)) {
            return new HashMap<>();
        }

        Map<String, List<EnumModel>> enumListModelMap = new HashMap<>();
        for (EnumParam enumParam : enumParams) {
            List<EnumModel> modelList = getByName(enumParam);
            if (!CollUtil.isEmpty(modelList)) {
                enumListModelMap.put(enumParam.getShortName(), modelList);
            }
        }
        return enumListModelMap;
    }
}
