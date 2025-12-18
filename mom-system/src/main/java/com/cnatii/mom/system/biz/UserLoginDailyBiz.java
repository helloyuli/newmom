package com.cnatii.mom.system.biz;

import com.cnatii.mom.system.entity.UserLoginDaily;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.system.dto.query.UserLoginDailyQueryDto;
import com.cnatii.mom.common.system.dto.view.UserLoginDailyViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-20
 */
public interface UserLoginDailyBiz extends IService<UserLoginDaily> {

       
    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    Boolean delete(String id);


    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    UserLoginDaily queryById(String id);


    /**
     * 根据条件查询 信息
     *
     * @param queryUserLoginDailyDto 查询dto
     * @return 信息
     */
    UserLoginDaily queryByModel(UserLoginDailyQueryDto queryUserLoginDailyDto);


    /**
     * 查询列表（不分页）
     *
     * @param queryUserLoginDailyDto 查询dto
     * @return 列表
     */
    List<UserLoginDaily> queryList(UserLoginDailyQueryDto queryUserLoginDailyDto);


    /**
     * 分页查询列表
     *
     * @param queryUserLoginDailyDto 查询dto
     * @return 列表
     */
    PageInfo<UserLoginDailyViewDto> queryUserLoginDailyPage(UserLoginDailyQueryDto queryUserLoginDailyDto);

}
