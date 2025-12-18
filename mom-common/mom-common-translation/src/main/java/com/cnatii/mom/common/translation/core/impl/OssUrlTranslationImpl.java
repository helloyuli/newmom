package com.cnatii.mom.common.translation.core.impl;

import com.cnatii.mom.common.translation.annotation.TranslationType;
import com.cnatii.mom.common.translation.constant.TransConstant;
import com.cnatii.mom.common.translation.core.TranslationInterface;
import lombok.AllArgsConstructor;

/**
 * OSS翻译实现
 *
 * @author Lion Li
 */
@AllArgsConstructor
@TranslationType(type = TransConstant.OSS_ID_TO_URL)
public class OssUrlTranslationImpl implements TranslationInterface<String> {

/*    @DubboReference
    private RemoteFileService ossService;*/

    @Override
    public String translation(Object key, String other) {
        /*return ossService.selectUrlByIds(key.toString());*/
        return "success";
    }
}
