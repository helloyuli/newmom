package com.cnatii.mom.system.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.system.dto.add.SystemAppWhiteAddDto;
import com.cnatii.mom.common.system.dto.modify.SystemAppWhiteModifyDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemAppWhiteViewDto;
import com.cnatii.mom.system.biz.AppWhiteBiz;
import com.cnatii.mom.system.dao.AppWhiteDao;
import com.cnatii.mom.system.entity.AppWhite;
import com.cnatii.mom.system.mapper.AppWhiteMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 应用接口白名单 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-09-20
 */
@Service
public class AppWhiteBizImpl extends ServiceImpl<AppWhiteDao, AppWhite> implements AppWhiteBiz {

    private final AppWhiteDao dao;

    @Autowired(required = false)
    public AppWhiteBizImpl(AppWhiteDao dao) {
        this.dao = dao;
    }


    /**
     * 新增应用接口白名单信息
     *
     * @param addAppWhiteDto 新增应用接口白名单信息
     * @return 新增应用接口白名单信息
     */
    @Override
    public Boolean add(SystemAppWhiteAddDto addAppWhiteDto) {
        AppWhite info = AppWhiteMapper.INSTANCE.addDto2Entity(addAppWhiteDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setAuthorizeId(StringUtils.defaultString(info.getAuthorizeId()));
        info.setInterName(StringUtils.defaultString(info.getInterName()));
        info.setInterUrl(StringUtils.defaultString(info.getInterUrl()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增应用接口白名单信息
     *
     * @param addAppWhiteDtoList 批量新增应用接口白名单信息
     * @return 批量新增应用接口白名单信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SystemAppWhiteAddDto> addAppWhiteDtoList) {
        List<AppWhite> infoList = AppWhiteMapper.INSTANCE.addDtoList2Entity(addAppWhiteDtoList);

        int infoSize = infoList.size();
        int count = 0;
        for (AppWhite info : infoList) {
            // 存在则更新,否则新增
            if (StrUtil.isNotBlank(info.getId())){
                UpdateWrapper<AppWhite> updateWrapper = new UpdateWrapper<>();
                updateWrapper.lambda().eq(AppWhite::getId, info.getId());

                count += dao.update(info, updateWrapper);
            }else {
                info.setId(StringUtils.defaultString(info.getId()));
                info.setAuthorizeId(StringUtils.defaultString(info.getAuthorizeId()));
                info.setInterName(StringUtils.defaultString(info.getInterName()));
                info.setInterUrl(StringUtils.defaultString(info.getInterUrl()));

                count += dao.insert(info);
            }
        }

        return infoSize == count;
    }


    /**
     * 更新应用接口白名单信息
     *
     * @param modifyAppWhiteDto 更新应用接口白名单信息
     * @return 更新应用接口白名单信息
     */
    @Override
    public Boolean update(SystemAppWhiteModifyDto modifyAppWhiteDto) {
        AppWhite info = AppWhiteMapper.INSTANCE.modifyDto2Entity(modifyAppWhiteDto);

        UpdateWrapper<AppWhite> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(AppWhite::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除应用接口白名单信息
     *
     * @param id 应用接口白名单Id
     * @return 删除应用接口白名单信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<AppWhite> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AppWhite::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询应用接口白名单 信息
     *
     * @param queryAppWhiteDto 查询应用接口白名单dto
     * @return 应用接口白名单 信息
     */
    @Override
    public AppWhite queryByModel(SystemAppWhiteQueryDto queryAppWhiteDto) {
        QueryWrapper<AppWhite> queryWrapper = buildQueryWrapper(queryAppWhiteDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据应用接口白名单ID查询应用接口白名单信息
     *
     * @param id 应用接口白名单ID
     * @return 根据应用接口白名单ID查询应用接口白名单信息
     */
    @Override
    public AppWhite queryById(String id) {
        QueryWrapper<AppWhite> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AppWhite::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询应用接口白名单列表（不分页）
     *
     * @param queryAppWhiteDto 查询应用接口白名单dto
     * @return 应用接口白名单列表
     */
    @Override
    public List<AppWhite> queryList(SystemAppWhiteQueryDto queryAppWhiteDto) {

        // 1、查询应用接口白名单列表信息
        return dao.selectList(buildQueryWrapper(queryAppWhiteDto));
    }


    /**
     * 分页查询应用接口白名单列表
     *
     * @param queryAppWhiteDto 查询应用接口白名单dto
     * @return 应用接口白名单列表
     */
    @Override
    public PageInfo<SystemAppWhiteViewDto> queryAppWhitePage(SystemAppWhiteQueryDto queryAppWhiteDto) {
        if (queryAppWhiteDto.getIndex() != null && queryAppWhiteDto.getSize() != null) {
            PageHelper.startPage(queryAppWhiteDto.getIndex(), queryAppWhiteDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询应用接口白名单列表信息
        List<AppWhite> infoList = dao.selectList(buildQueryWrapper(queryAppWhiteDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<AppWhite> srcPageInfo = new PageInfo<>(infoList);

        return AppWhiteMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<AppWhite> buildQueryWrapper(SystemAppWhiteQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
