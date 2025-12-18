package com.cnatii.mom.common.translation.core.impl;

import com.cnatii.mom.common.translation.annotation.TranslationType;
import com.cnatii.mom.common.translation.constant.TransConstant;
import com.cnatii.mom.common.translation.core.TranslationInterface;
import lombok.AllArgsConstructor;

/**
 * 字典翻译实现
 *
 * @author Lion Li
 */
@AllArgsConstructor
@TranslationType(type = TransConstant.DICT_TYPE_TO_LABEL)
public class DictTypeTranslationImpl implements TranslationInterface<String> {

    /*    private final DictService dictService;*/

    @Override
    public String translation(Object key, String other) {
/*        if (key instanceof String && StringUtils.isNotBlank(other)) {
            return dictService.getDictLabel(other, key.toString());
        }*/
        return null;
    }
}
