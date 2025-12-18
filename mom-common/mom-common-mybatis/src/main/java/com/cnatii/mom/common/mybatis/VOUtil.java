package com.cnatii.mom.common.mybatis;

import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.List;

/**
 * VO的公共操作类
 * 主要实现：
 * 1.新增时填充公共字段disabled、create信息、update信息
 * 2.修改时填充update信息
 */
@Slf4j
public class VOUtil {

    private VOUtil() {
    }

    /**
     * 会话中取得用户信息
     *
     * @return
     */
    public static LoginUser getLoginUser() {
        LoginUser loginUser;
        try {
            loginUser = LoginHelper.getLoginUser();
        } catch (Exception e) {
            log.warn("模型填充=> 用户未登录");
            loginUser = new LoginUser();
            loginUser.setUserId("unknown");
            loginUser.setUsername("unknown");
            loginUser.setNickname("unknown");
        }
        return loginUser;
    }
    /**
     * 填充公共字段信息
     *
     * @param vos
     * @param <T>
     * @return
     */
    public static final <T> List<T> fillCreateListSpecial(List<T> vos) {
        LoginUser loginUser = LoginHelper.getSystemUser();
        LocalDateTime now = LocalDateTime.now();
        String id = loginUser.getUserId();
        String name = loginUser.getNickname();
        for (T vo1 : vos) {
            if (vo1 instanceof BaseEntity vo) {
                vo.setCreateTime(now);
                vo.setCreateName(name);
                vo.setCreator(id);
                vo.setUpdater(id);
                vo.setUpdateName(name);
                vo.setUpdateTime(now);
                vo.setIsSkipAutoFill(true);
            }
        }
        return vos;
    }

    /**
     * 填充公用字段(无登录信息时使用)
     *
     * @param vos
     * @return
     */
    public static final <T> List<T> fillUpdateListSpecial(List<T> vos) {
        LocalDateTime now = LocalDateTime.now();
        LoginUser loginUser = LoginHelper.getSystemUser();
        String id = loginUser.getUserId();
        String name = loginUser.getNickname();
        for (T vo1 : vos) {
            if (vo1 instanceof BaseEntity vo) {
                vo.setUpdater(id);
                vo.setUpdateName(name);
                vo.setUpdateTime(now);
                vo.setIsSkipAutoFill(true);
            }
        }
        return vos;
    }

    /**
     * 填充公用字段(无登录信息时使用)
     *
     * @param vo
     * @return
     */
    public static final BaseEntity fillCreateSpecial(BaseEntity vo) {
        LoginUser loginUser = LoginHelper.getSystemUser();
        LocalDateTime now = LocalDateTime.now();
        vo.setCreateTime(now);
        vo.setCreateName(loginUser.getNickname());
        vo.setCreator(loginUser.getUserId());
        vo.setUpdater(loginUser.getUserId());
        vo.setUpdateName(loginUser.getNickname());
        vo.setUpdateTime(now);
        vo.setIsSkipAutoFill(true);
        return vo;
    }

    /**
     * 更新时填充公用字段(无登录信息时使用)
     *
     * @param vo
     * @return
     */
    public static final BaseEntity fillUpdateSpecial(BaseEntity vo) {
        LoginUser loginUser = LoginHelper.getSystemUser();
        LocalDateTime now = LocalDateTime.now();
        vo.setUpdater(loginUser.getUserId());
        vo.setUpdateName(loginUser.getNickname());
        vo.setUpdateTime(now);
        vo.setIsSkipAutoFill(true);

        return vo;
    }

    /**
     * 填充公共字段信息
     *
     * @param vo
     * @param loginUser
     * @return
     */
    public static final BaseEntity fillCreate(BaseEntity vo, LoginUser loginUser) {
        LocalDateTime now = LocalDateTime.now();
        vo.setCreateTime(now);
        vo.setCreateName(loginUser.getNickname());
        vo.setCreator(loginUser.getUserId());
        vo.setUpdater(loginUser.getUserId());
        vo.setUpdateName(loginUser.getNickname());
        vo.setUpdateTime(now);
        vo.setIsSkipAutoFill(true);
        return vo;
    }

    /**
     * 填充公共字段信息
     *
     * @param vo
     * @return
     */
    public static final BaseEntity fillCreate(BaseEntity vo) {
        return fillCreate(vo, getLoginUser());
    }

    /**
     * 填充公共字段信息
     *
     * @param vos
     * @param <T>
     * @return
     */
    public static final <T> List<T> fillCreateList(List<T> vos) {
        LoginUser loginUser = getLoginUser();
        LocalDateTime now = LocalDateTime.now();
        String id = loginUser.getUserId();
        String name = loginUser.getNickname();
        for (T vo1 : vos) {
            if (ObjectUtil.isNotNull(vo1)
                    && vo1 instanceof BaseEntity vo) {
                vo.setCreateTime(now);
                vo.setCreateName(name);
                vo.setCreator(id);
                vo.setUpdater(id);
                vo.setUpdateName(name);
                vo.setUpdateTime(now);
                vo.setIsSkipAutoFill(true);
            }

        }
        return vos;
    }

    /**
     * 填充公共字段信息
     *
     * @param vo
     * @return
     */
    public static final BaseEntity fillUpdate(BaseEntity vo) {
        LoginUser loginUser = getLoginUser();
        LocalDateTime now = LocalDateTime.now();
        vo.setUpdater(loginUser.getUserId());
        vo.setUpdateName(loginUser.getNickname());
        vo.setUpdateTime(now);
        vo.setIsSkipAutoFill(true);
        return vo;
    }

    /**
     * 更新时批量填充公用字段
     *
     * @param vos
     * @param <T>
     * @return
     */
    public static final <T> List<T> fillUpdateList(List<T> vos) {
        LoginUser loginUser = getLoginUser();
        fillUpdateList(vos, loginUser);
        return vos;
    }

    /**
     * 更新时批量填充公用字段
     *
     * @param vos
     * @param <T>
     * @return
     */
    public static final <T> List<T> fillUpdateList(List<T> vos, LoginUser loginUser) {
        LocalDateTime now = LocalDateTime.now();
        String id = loginUser.getUserId();
        String name = loginUser.getNickname();
        for (T vo1 : vos) {
            if (vo1 instanceof BaseEntity vo) {
                vo.setUpdater(id);
                vo.setUpdateName(name);
                vo.setUpdateTime(now);
                vo.setIsSkipAutoFill(true);
            }
        }
        return vos;
    }

    /**
     * 删除时填充公用字段
     *
     * @param vo
     * @return
     */
    public static final BaseEntity fillDelete(BaseEntity vo) {
        LoginUser loginUser = getLoginUser();
        LocalDateTime now = LocalDateTime.now();
        vo.setUpdater(loginUser.getUserId());
        vo.setUpdateName(loginUser.getNickname());
        vo.setUpdateTime(now);
        vo.setIsSkipAutoFill(true);
        return vo;
    }

    /**
     * 删除时批量填充公用字段
     *
     * @param vos
     * @return
     */
    public static final <T> List<T> fillDeleteList(List<T> vos) {
        LoginUser loginUser = getLoginUser();
        LocalDateTime now = LocalDateTime.now();
        String id = loginUser.getUserId();
        String name = loginUser.getNickname();
        for (T vo1 : vos) {
            if (vo1 instanceof BaseEntity vo) {
                vo.setUpdater(id);
                vo.setUpdateName(name);
                vo.setUpdateTime(now);
                vo.setIsSkipAutoFill(true);
            }
        }
        return vos;
    }

//    /**
//     * 更新时填充公用字段
//     *
//     * @param updateWrapper
//     * @param <T>
//     * @return
//     */
//    public static final <T extends BaseEntity> LambdaUpdateWrapper<T> fillUpdateWrapper(LambdaUpdateWrapper<T> updateWrapper) {
//        LoginUser loginUser = getLoginUser();
//        updateWrapper.set(T::getUpdateName, loginUser.getNickname())
//                .set(T::getUpdateTime, LocalDateTime.now())
//                .set(T::getUpdater, loginUser.getUserId());
//        return updateWrapper;
//    }


    /**
     * 复制对象属性（对象类型必须相同）
     *
     * @param orig       资源对象
     * @param dest       目标对象
     * @param clazz      源对象类
     * @param ignoreNull 是否忽略空（true:忽略，false：不忽略）
     * @return
     */
    public static <T> T copyProperties(T orig, T dest, Class<?> clazz, boolean ignoreNull) {
        if (orig == null || dest == null) {
            return null;
        }
        if (!clazz.isAssignableFrom(orig.getClass())) {
            return null;
        }
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            try {
                field.setAccessible(true);
                Object value = field.get(orig);
                if (!java.lang.reflect.Modifier.isFinal(field.getModifiers()) && !(ignoreNull && value == null)) {
                    field.set(dest, value);
                }
                field.setAccessible(false);
            } catch (Exception e) {
                //
            }
        }

        if (clazz.getSuperclass() == Object.class) {
            return dest;
        }

        return copyProperties(orig, dest, clazz.getSuperclass(), ignoreNull);
    }

    /**
     * 复制对象属性（对象类型必须相同）
     *
     * @param orig       资源对象
     * @param dest       目标对象
     * @param ignoreNull 是否忽略空（true:忽略，false：不忽略）
     */
    public static <T> T copyProperties(T orig, T dest, boolean ignoreNull) {
        if (orig == null || dest == null) {
            return null;
        }
        return copyProperties(orig, dest, orig.getClass(), ignoreNull);
    }

    /**
     * 复制对象
     *
     * @param src 资源对象
     * @return 新对象
     */
    @SuppressWarnings("unchecked")
    public static <T> T clone(T src) {
        if (src == null) {
            return null;
        }
        T newObject = null;
        try {
            newObject = (T) src.getClass().newInstance();
        } catch (Exception e) {
            log.error("", e);
        }

        return copyProperties(src, newObject, false);
    }
}
