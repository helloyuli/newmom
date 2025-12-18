package com.cnatii.mom.system.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.system.dto.add.AppVersionReplaceAddDto;
import com.cnatii.mom.common.system.dto.modify.AppVersionReplaceModifyDto;
import com.cnatii.mom.common.system.dto.query.AppVersionReplaceQueryDto;
import com.cnatii.mom.common.system.dto.view.AppVersionReplaceViewDto;
import com.cnatii.mom.system.biz.AppVersionReplaceBiz;
import com.cnatii.mom.system.dao.AppVersionReplaceDao;
import com.cnatii.mom.system.entity.AppVersionReplace;
import com.cnatii.mom.system.mapper.AppVersionReplaceMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 应用版本更新表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-10-25
 */
@Service
public class AppVersionReplaceBizImpl extends ServiceImpl<AppVersionReplaceDao, AppVersionReplace> implements AppVersionReplaceBiz {

    private final AppVersionReplaceDao dao;

    @Autowired(required = false)
    public AppVersionReplaceBizImpl(AppVersionReplaceDao dao) {
        this.dao = dao;
    }


    /**
     * 新增应用版本更新表信息
     *
     * @param addAppVersionReplaceDto 新增应用版本更新表信息
     * @return 新增应用版本更新表信息
     */
    @Override
    public Boolean add(AppVersionReplaceAddDto addAppVersionReplaceDto) {
        AppVersionReplace info = AppVersionReplaceMapper.INSTANCE.addDto2Entity(addAppVersionReplaceDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setClient(StringUtils.defaultString(info.getClient()));
        info.setVersion(StringUtils.defaultString(info.getVersion()));
        info.setDescription(StringUtils.defaultString(info.getDescription()));
        info.setDownloadUrl(StringUtils.defaultString(info.getDownloadUrl()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增应用版本更新表信息
     *
     * @param addAppVersionReplaceDtoList 批量新增应用版本更新表信息
     * @return 批量新增应用版本更新表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AppVersionReplaceAddDto> addAppVersionReplaceDtoList) {
        List<AppVersionReplace> infoList = AppVersionReplaceMapper.INSTANCE.addDtoList2Entity(addAppVersionReplaceDtoList);

        int size = infoList.size();
        int count = 0;
        for (AppVersionReplace info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setClient(StringUtils.defaultString(info.getClient()));
            info.setVersion(StringUtils.defaultString(info.getVersion()));
            info.setDescription(StringUtils.defaultString(info.getDescription()));
            info.setDownloadUrl(StringUtils.defaultString(info.getDownloadUrl()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新应用版本更新表信息
     *
     * @param modifyAppVersionReplaceDto 更新应用版本更新表信息
     * @return 更新应用版本更新表信息
     */
    @Override
    public Boolean update(AppVersionReplaceModifyDto modifyAppVersionReplaceDto) {
        AppVersionReplace info = AppVersionReplaceMapper.INSTANCE.modifyDto2Entity(modifyAppVersionReplaceDto);

        UpdateWrapper<AppVersionReplace> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(AppVersionReplace::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除应用版本更新表信息
     *
     * @param id 应用版本更新表Id
     * @return 删除应用版本更新表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<AppVersionReplace> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AppVersionReplace::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询应用版本更新表 信息
     *
     * @param queryAppVersionReplaceDto 查询应用版本更新表dto
     * @return 应用版本更新表 信息
     */
    @Override
    public AppVersionReplace queryByModel(AppVersionReplaceQueryDto queryAppVersionReplaceDto) {
        QueryWrapper<AppVersionReplace> queryWrapper = buildQueryWrapper(queryAppVersionReplaceDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据应用版本更新表ID查询应用版本更新表信息
     *
     * @param id 应用版本更新表ID
     * @return 根据应用版本更新表ID查询应用版本更新表信息
     */
    @Override
    public AppVersionReplace queryById(String id) {
        QueryWrapper<AppVersionReplace> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AppVersionReplace::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询应用版本更新表列表（不分页）
     *
     * @param queryAppVersionReplaceDto 查询应用版本更新表dto
     * @return 应用版本更新表列表
     */
    @Override
    public List<AppVersionReplace> queryList(AppVersionReplaceQueryDto queryAppVersionReplaceDto) {

        // 1、查询应用版本更新表列表信息
        return dao.selectList(buildQueryWrapper(queryAppVersionReplaceDto));
    }


    /**
     * 分页查询应用版本更新表列表
     *
     * @param queryAppVersionReplaceDto 查询应用版本更新表dto
     * @return 应用版本更新表列表
     */
    @Override
    public PageInfo<AppVersionReplaceViewDto> queryAppVersionReplacePage(AppVersionReplaceQueryDto queryAppVersionReplaceDto) {
        if (queryAppVersionReplaceDto.getIndex() != null && queryAppVersionReplaceDto.getSize() != null) {
            PageHelper.startPage(queryAppVersionReplaceDto.getIndex(), queryAppVersionReplaceDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询应用版本更新表列表信息
        List<AppVersionReplace> infoList = dao.selectList(buildQueryWrapper(queryAppVersionReplaceDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<AppVersionReplace> srcPageInfo = new PageInfo<>(infoList);

        return AppVersionReplaceMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询应用版本更新表条件信息
     *
     * @param queryAppVersionReplaceDto 查询应用版本更新表dto
     * @return 查询应用版本更新表条件
     */
    private QueryWrapper<AppVersionReplace> buildQueryWrapper(AppVersionReplaceQueryDto queryAppVersionReplaceDto) {
        QueryWrapper<AppVersionReplace> queryWrapper = new QueryWrapper<>();
        if (StrUtil.isNotBlank(queryAppVersionReplaceDto.getClient())) {
            queryWrapper.eq("client", queryAppVersionReplaceDto.getClient());
        }
        if (StrUtil.isNotBlank(queryAppVersionReplaceDto.getClientId())) {
            queryWrapper.eq("client_id", queryAppVersionReplaceDto.getClientId());
        }
        if (queryAppVersionReplaceDto.getUpdateSwitch() != null) {
            queryWrapper.eq("update_switch", queryAppVersionReplaceDto.getUpdateSwitch());
        }
        queryWrapper.orderByDesc("id");

        return queryWrapper;
    }
}
