package com.cnatii.mom.common.mybatis.handler;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpStatus;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;

import java.time.LocalDateTime;

/**
 * MP注入处理器
 *
 * @author Lion Li
 */
@Slf4j
public class InjectionMetaObjectHandler implements MetaObjectHandler {

    @Override
    public void insertFill(MetaObject metaObject) {
        try {
            if (ObjectUtil.isNotNull(metaObject)
                    && metaObject.getOriginalObject() instanceof BaseEntity baseEntity) {
                if (baseEntity.getIsSkipAutoFill() != null && baseEntity.getIsSkipAutoFill()) {
                    return;
                }
                if (CommonStringUtils.isEmpty(baseEntity.getCreator())) {
                    LocalDateTime current = ObjectUtil.isNotNull(baseEntity.getCreateTime())
                            ? baseEntity.getCreateTime() : LocalDateTime.now();
                    baseEntity.setCreateTime(current);
                    baseEntity.setUpdateTime(current);
                    LoginUser loginUser = LoginHelper.getLoginUserOrSysTem();
                    String userId = CommonStringUtils.isNotEmpty(baseEntity.getCreator()) ? baseEntity.getCreator() : loginUser.getUserId();
                    String name = CommonStringUtils.isNotEmpty(baseEntity.getCreateName()) ? baseEntity.getCreateName() : loginUser.getNickname();
                    // 当前已登录 且 创建人为空 则填充
                    baseEntity.setCreator(userId);
                    baseEntity.setCreateName(name);
                    // 当前已登录 且 更新人为空 则填充
                    baseEntity.setUpdater(userId);
                    baseEntity.setUpdateName(name);
                }
            }
        } catch (Exception e) {
            throw new ServiceException("自动注入异常 => " + e.getMessage(), HttpStatus.HTTP_UNAUTHORIZED);
        }
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        try {
            if (ObjectUtil.isNotNull(metaObject)
                    && metaObject.getOriginalObject() instanceof BaseEntity baseEntity) {
                if (baseEntity.getIsSkipAutoFill() != null && baseEntity.getIsSkipAutoFill()) {
                    return;
                }
                // 更新时间填充(不管为不为空)
                baseEntity.setUpdateTime(LocalDateTime.now());
                LoginUser loginUser = LoginHelper.getLoginUserOrSysTem();
                // 当前已登录 更新人填充(不管为不为空)
                if (ObjectUtil.isNotNull(loginUser)) {
                    baseEntity.setUpdater(loginUser.getUserId());
                    baseEntity.setUpdateName(loginUser.getNickname());
                }
            }
        } catch (Exception e) {
            throw new ServiceException("自动注入异常 => " + e.getMessage(), HttpStatus.HTTP_UNAUTHORIZED);
        }
    }

}
