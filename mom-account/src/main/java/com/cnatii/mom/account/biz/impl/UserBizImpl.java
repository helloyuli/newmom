package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.UserBiz;
import com.cnatii.mom.account.dao.UserDao;
import com.cnatii.mom.account.entity.User;
import com.cnatii.mom.account.mapper.UserMapper;
import com.cnatii.mom.common.account.dto.add.AccountUserAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountUserModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-09-10
 */
@Service
public class UserBizImpl extends ServiceImpl<UserDao, User> implements UserBiz {

    private final UserDao dao;

    @Autowired(required = false)
    public UserBizImpl(UserDao dao) {
        this.dao = dao;
    }


    /**
     * 新增用户表信息
     *
     * @param addAccountUserDto 新增用户表信息
     * @return 新增用户表信息
     */
    @Override
    public String add(AccountUserAddDto addAccountUserDto) {
        User info = UserMapper.INSTANCE.addDto2Entity(addAccountUserDto);

        info.setId(CommonStringUtils.defaultString(info.getId()));
        info.setWorkNo(CommonStringUtils.defaultString(info.getWorkNo()));
        info.setName(CommonStringUtils.defaultString(info.getName()));
        info.setPresentNum(CommonStringUtils.defaultString(info.getPresentNum()));
        info.setPassword(CommonStringUtils.defaultString(info.getPassword()));
        info.setDeptId(CommonStringUtils.defaultString(info.getDeptId()));
        info.setPostId(CommonStringUtils.defaultString(info.getPostId()));
        info.setInfoGather(this.buildInfoGather(info));
        info.setLastLoginTime(LocalDateTime.now());

        if (dao.insert(info) > 0) {
            return info.getId();
        }

        return null;
    }

    /**
     * 组装登录聚合信息
     *
     * @param info
     * @return
     */
    private String buildInfoGather(User info) {
        StringBuilder sb = new StringBuilder();
        sb.append(info.getWorkNo());
        sb.append(",");
        //sb.append(info.getPhone());
        if (CommonStringUtils.isNotEmpty(info.getEmail())) {
            sb.append(",");
            sb.append(info.getEmail());
        }
        return sb.toString();
    }

    /**
     * 批量新增用户表信息
     *
     * @param addAccountUserDtoList 批量新增用户表信息
     * @return 批量新增用户表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AccountUserAddDto> addAccountUserDtoList) {
        List<User> infoList = UserMapper.INSTANCE.addDtoList2Entity(addAccountUserDtoList);

        int size = infoList.size();
        int count = 0;
        for (User info : infoList) {
            info.setId(CommonStringUtils.defaultString(info.getId()));
            info.setWorkNo(CommonStringUtils.defaultString(info.getWorkNo()));
            info.setName(CommonStringUtils.defaultString(info.getName()));
            info.setPresentNum(CommonStringUtils.defaultString(info.getPresentNum()));
            info.setPassword(CommonStringUtils.defaultString(info.getPassword()));
            info.setDeptId(CommonStringUtils.defaultString(info.getDeptId()));
            info.setPostId(CommonStringUtils.defaultString(info.getPostId()));
            info.setInfoGather(this.buildInfoGather(info));
            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新用户表信息
     *
     * @param modifyAccountUserDto 更新用户表信息
     * @return 更新用户表信息
     */
    @Override
    public Boolean update(AccountUserModifyDto modifyAccountUserDto) {
        User info = UserMapper.INSTANCE.modifyDto2Entity(modifyAccountUserDto);
        info.setInfoGather(this.buildInfoGather(info));
        UpdateWrapper<User> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(User::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除用户表信息
     *
     * @param id 用户表Id
     * @return 删除用户表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(User::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询用户表 信息
     *
     * @param queryAccountUserDto 查询用户表dto
     * @return 用户表 信息
     */
    @Override
    public User queryByModel(AccountUserQueryDto queryAccountUserDto) {
        QueryWrapper<User> queryWrapper = buildQueryWrapper(queryAccountUserDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据用户表ID查询用户表信息
     *
     * @param id 用户表ID
     * @return 根据用户表ID查询用户表信息
     */
    @Override
    public User queryById(String id) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(User::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询用户表列表（不分页）
     *
     * @param queryAccountUserDto 查询用户表dto
     * @return 用户表列表
     */
    @Override
    public List<User> queryList(AccountUserQueryDto queryAccountUserDto) {

        // 1、查询用户表列表信息
        return dao.selectList(buildQueryWrapper(queryAccountUserDto));
    }

    @Override
    public List<User> queryDeleteList(AccountUserQueryDto queryDto) {
        QueryWrapper<User> userQueryWrapper = buildQueryWrapper(queryDto);
        userQueryWrapper.lambda().eq(User::getDelFlag, BooleanEnum.YES.getIntCode());
        return dao.queryDeleteList(userQueryWrapper);
    }

    /**
     * 分页查询用户表列表
     *
     * @param queryAccountUserDto 查询用户表dto
     * @return 用户表列表
     */
    @Override
    public PageInfo<AccountUserViewDto> queryAccountUserPage(AccountUserQueryDto queryAccountUserDto) {
        if (queryAccountUserDto.getIndex() != null && queryAccountUserDto.getSize() != null) {
            PageHelper.startPage(queryAccountUserDto.getIndex(), queryAccountUserDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询用户表列表信息
        List<User> infoList = dao.selectList(buildQueryWrapper(queryAccountUserDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<User> srcPageInfo = new PageInfo<>(infoList);

        return UserMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 通过菜单主键查询用户表列表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link AccountUserViewDto}>
     */
    @Override
    public PageInfo<AccountUserViewDto> queryUserPageByMenuId(AccountUserQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        List<User> users = dao.queryListByMenuId(queryDto.getMenuId());
        if (CollUtil.isEmpty(users)) {
            return null;
        }

        PageInfo<User> srcPageInfo = new PageInfo<>(users);

        return UserMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询用户表条件信息
     *
     * @param queryAccountUserDto 查询用户表dto
     * @return 查询用户表条件
     */
    private QueryWrapper<User> buildQueryWrapper(AccountUserQueryDto queryAccountUserDto) {
        QueryWrapper<User> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryAccountUserDto);
        if (queryAccountUserDto.getOrWorkNo() != null) {
            queryWrapper.or().eq("work_no", queryAccountUserDto.getOrWorkNo());
        }
        if (queryAccountUserDto.getCombinedQuery() != null) {
            queryWrapper.like("name", queryAccountUserDto.getCombinedQuery()).or().like("work_no", queryAccountUserDto.getCombinedQuery());
        }
        return queryWrapper;
    }

}
