package com.cnatii.mom.system.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.system.dto.add.SystemAppAuthorizeAddDto;
import com.cnatii.mom.common.system.dto.modify.SystemAppAuthorizeModifyDto;
import com.cnatii.mom.common.system.dto.query.SystemAppAuthorizeQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemAppAuthorizeViewDto;
import com.cnatii.mom.system.biz.AppAuthorizeBiz;
import com.cnatii.mom.system.dao.AppAuthorizeDao;
import com.cnatii.mom.system.entity.AppAuthorize;
import com.cnatii.mom.system.mapper.AppAuthorizeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 应用授权 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-09-17
 */
@Service
public class AppAuthorizeBizImpl extends ServiceImpl<AppAuthorizeDao, AppAuthorize> implements AppAuthorizeBiz {

    private final AppAuthorizeDao dao;

    @Autowired(required = false)
    public AppAuthorizeBizImpl(AppAuthorizeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增应用授权信息
     *
     * @param addAppAuthorizeDto 新增应用授权信息
     * @return 新增应用授权信息
     */
    @Override
    public Boolean add(SystemAppAuthorizeAddDto addAppAuthorizeDto) {
        AppAuthorize info = AppAuthorizeMapper.INSTANCE.addDto2Entity(addAppAuthorizeDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setAppSoftware(StringUtils.defaultString(info.getAppSoftware()));
        info.setAppId(StringUtils.defaultString(info.getAppId()));
        info.setAppKey(StringUtils.defaultString(info.getAppKey()));
        info.setSecretKey(StringUtils.defaultString(info.getSecretKey()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增应用授权信息
     *
     * @param addAppAuthorizeDtoList 批量新增应用授权信息
     * @return 批量新增应用授权信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SystemAppAuthorizeAddDto> addAppAuthorizeDtoList) {
        List<AppAuthorize> infoList = AppAuthorizeMapper.INSTANCE.addDtoList2Entity(addAppAuthorizeDtoList);

        int size = infoList.size();
        int count = 0;
        for (AppAuthorize info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setAppSoftware(StringUtils.defaultString(info.getAppSoftware()));
            info.setAppId(StringUtils.defaultString(info.getAppId()));
            info.setAppKey(StringUtils.defaultString(info.getAppKey()));
            info.setSecretKey(StringUtils.defaultString(info.getSecretKey()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新应用授权信息
     *
     * @param modifyAppAuthorizeDto 更新应用授权信息
     * @return 更新应用授权信息
     */
    @Override
    public Boolean update(SystemAppAuthorizeModifyDto modifyAppAuthorizeDto) {
        AppAuthorize info = AppAuthorizeMapper.INSTANCE.modifyDto2Entity(modifyAppAuthorizeDto);
        UpdateWrapper<AppAuthorize> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(AppAuthorize::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除应用授权信息
     *
     * @param id 应用授权Id
     * @return 删除应用授权信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<AppAuthorize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AppAuthorize::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询应用授权 信息
     *
     * @param queryAppAuthorizeDto 查询应用授权dto
     * @return 应用授权 信息
     */
    @Override
    public AppAuthorize queryByModel(SystemAppAuthorizeQueryDto queryAppAuthorizeDto) {
        QueryWrapper<AppAuthorize> queryWrapper = buildQueryWrapper(queryAppAuthorizeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据应用授权ID查询应用授权信息
     *
     * @param id 应用授权ID
     * @return 根据应用授权ID查询应用授权信息
     */
    @Override
    public AppAuthorize queryById(String id) {
        QueryWrapper<AppAuthorize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AppAuthorize::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询应用授权列表（不分页）
     *
     * @param queryAppAuthorizeDto 查询应用授权dto
     * @return 应用授权列表
     */
    @Override
    public List<AppAuthorize> queryList(SystemAppAuthorizeQueryDto queryAppAuthorizeDto) {

        // 1、查询应用授权列表信息
        return dao.selectList(buildQueryWrapper(queryAppAuthorizeDto));
    }


    /**
     * 分页查询应用授权列表
     *
     * @param queryAppAuthorizeDto 查询应用授权dto
     * @return 应用授权列表
     */
    @Override
    public PageInfo<SystemAppAuthorizeViewDto> queryAppAuthorizePage(SystemAppAuthorizeQueryDto queryAppAuthorizeDto) {
        if (queryAppAuthorizeDto.getIndex() != null && queryAppAuthorizeDto.getSize() != null) {
            PageHelper.startPage(queryAppAuthorizeDto.getIndex(), queryAppAuthorizeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询应用授权列表信息
        List<AppAuthorize> infoList = dao.selectList(buildQueryWrapper(queryAppAuthorizeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<AppAuthorize> srcPageInfo = new PageInfo<>(infoList);

        return AppAuthorizeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<AppAuthorize> buildQueryWrapper(SystemAppAuthorizeQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
