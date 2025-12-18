package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.dto.query.DataMaterialClassifyQueryDto;
import com.cnatii.mom.data.biz.MaterialClassifyBiz;
import com.cnatii.mom.data.entity.MaterialClassify;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 公共逻辑
 *
 * @author WangY
 * @date 2023/10/27
 */
@Component
public class CommonLogic {

    private final MaterialClassifyBiz materialClassifyBiz;

    @Autowired
    public CommonLogic(MaterialClassifyBiz materialClassifyBiz) {
        this.materialClassifyBiz = materialClassifyBiz;
    }

    public Map<String, MaterialClassify> getClassifyMap(List<String> classifyIdList) {
        Map<String, MaterialClassify> classifyMap = null;
        if (CollUtil.isNotEmpty(classifyIdList)) {
            List<MaterialClassify> materialClassifyList = materialClassifyBiz.queryList(DataMaterialClassifyQueryDto.builder().idList(classifyIdList).build());
            if (CollUtil.isNotEmpty(materialClassifyList)) {
                classifyMap = materialClassifyList.stream().collect(Collectors.toMap(MaterialClassify::getId, Function.identity()));
            }
        }
        return classifyMap;
    }
}
