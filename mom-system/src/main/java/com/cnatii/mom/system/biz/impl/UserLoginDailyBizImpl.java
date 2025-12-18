package com.cnatii.mom.system.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.system.dto.query.UserLoginDailyQueryDto;
import com.cnatii.mom.common.system.dto.view.UserLoginDailyViewDto;
import com.cnatii.mom.system.biz.UserLoginDailyBiz;
import com.cnatii.mom.system.dao.UserLoginDailyDao;
import com.cnatii.mom.system.entity.UserLoginDaily;
import com.cnatii.mom.system.entity.UserUsedDaily;
import com.cnatii.mom.system.mapper.UserLoginDailyMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-20
 */
@Service
public class UserLoginDailyBizImpl extends ServiceImpl<UserLoginDailyDao, UserLoginDaily> implements UserLoginDailyBiz {

    private final UserLoginDailyDao dao;

    @Autowired(required = false)
    public UserLoginDailyBizImpl(UserLoginDailyDao dao) {
        this.dao = dao;
    }


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<UserLoginDaily> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserLoginDaily::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询 信息
     *
     * @param queryUserLoginDailyDto 查询dto
     * @return 信息
     */
    @Override
    public UserLoginDaily queryByModel(UserLoginDailyQueryDto queryUserLoginDailyDto) {
        QueryWrapper<UserLoginDaily> queryWrapper = buildQueryWrapper(queryUserLoginDailyDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    @Override
    public UserLoginDaily queryById(String id) {
        QueryWrapper<UserLoginDaily> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserLoginDaily::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryUserLoginDailyDto 查询dto
     * @return 列表
     */
    @Override
    public List<UserLoginDaily> queryList(UserLoginDailyQueryDto queryUserLoginDailyDto) {

        // 1、查询列表信息
        return dao.selectList(buildQueryWrapper(queryUserLoginDailyDto));
    }


    /**
     * 分页查询列表
     *
     * @param queryUserLoginDailyDto 查询dto
     * @return 列表
     */
    @Override
    public PageInfo<UserLoginDailyViewDto> queryUserLoginDailyPage(UserLoginDailyQueryDto queryUserLoginDailyDto) {
        if (queryUserLoginDailyDto.getIndex() != null && queryUserLoginDailyDto.getSize() != null) {
            PageHelper.startPage(queryUserLoginDailyDto.getIndex(), queryUserLoginDailyDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询列表信息
        List<UserLoginDaily> infoList = dao.selectList(buildQueryWrapper(queryUserLoginDailyDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<UserLoginDaily> srcPageInfo = new PageInfo<>(infoList);

        return UserLoginDailyMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryUserLoginDailyDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<UserLoginDaily> buildQueryWrapper(UserLoginDailyQueryDto queryUserLoginDailyDto) {

        QueryWrapper<UserLoginDaily> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryUserLoginDailyDto);
        return queryWrapper;

    }
}
