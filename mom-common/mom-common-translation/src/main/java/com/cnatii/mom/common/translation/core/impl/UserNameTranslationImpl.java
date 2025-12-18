package com.cnatii.mom.common.translation.core.impl;

import com.cnatii.mom.common.translation.annotation.TranslationType;
import com.cnatii.mom.common.translation.constant.TransConstant;
import com.cnatii.mom.common.translation.core.TranslationInterface;
import lombok.AllArgsConstructor;

/**
 * 用户名翻译实现
 *
 * @author Lion Li
 */
@AllArgsConstructor
@TranslationType(type = TransConstant.USER_ID_TO_NAME)
public class UserNameTranslationImpl implements TranslationInterface<String> {

/*    @DubboReference
    private RemoteUserService remoteUserService;*/

    @Override
    public String translation(Object key, String other) {
        /*return remoteUserService.selectUserNameById((Long) key);*/
        return "success";
    }
}
