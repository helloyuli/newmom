package com.cnatii.mom.lower.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.lower.dto.query.LowerCodeInterfaceQueryDto;
import com.cnatii.mom.lower.biz.LowerCodeInterfaceBiz;
import com.cnatii.mom.lower.entity.CodeInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 低码模块中公共逻辑抽取类
 *
 * @author WangY
 * @date 2023/09/01
 */
@Component
public class LowerCodeCommonLogic {

    private final LowerCodeInterfaceBiz interfaceBiz;

    @Autowired
    public LowerCodeCommonLogic(LowerCodeInterfaceBiz interfaceBiz) {
        this.interfaceBiz = interfaceBiz;
    }


    public Map<String, CodeInterface> getInterfaceMap(List<String> idList) {
        Map<String, CodeInterface> interfaceMap = null;
        if (CollUtil.isNotEmpty(idList)) {
            List<CodeInterface> interfaceList = interfaceBiz.queryList(LowerCodeInterfaceQueryDto.builder().idList(idList).build());
            if (CollUtil.isNotEmpty(interfaceList)) {
                interfaceMap = interfaceList.stream().collect(Collectors.toMap(CodeInterface::getId, Function.identity()));
            }
        }
        return interfaceMap;
    }
}
