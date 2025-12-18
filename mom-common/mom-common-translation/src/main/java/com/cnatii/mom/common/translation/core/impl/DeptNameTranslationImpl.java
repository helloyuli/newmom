package com.cnatii.mom.common.translation.core.impl;

import com.cnatii.mom.common.translation.annotation.TranslationType;
import com.cnatii.mom.common.translation.constant.TransConstant;
import com.cnatii.mom.common.translation.core.TranslationInterface;
import lombok.AllArgsConstructor;

/**
 * 部门翻译实现
 *
 * @author Lion Li
 */
@AllArgsConstructor
@TranslationType(type = TransConstant.DEPT_ID_TO_NAME)
public class DeptNameTranslationImpl implements TranslationInterface<String> {

/*    @DubboReference
    private RemoteDeptService remoteDeptService;*/

    @Override
    public String translation(Object key, String other) {
        return "success";
        /*return remoteDeptService.selectDeptNameByIds(key.toString());*/
    }
}
