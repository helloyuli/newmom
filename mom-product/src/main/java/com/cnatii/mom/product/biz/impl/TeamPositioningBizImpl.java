package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.TeamPositioningAddDto;
import com.cnatii.mom.common.product.dto.modify.TeamPositioningModifyDto;
import com.cnatii.mom.common.product.dto.query.TeamPositioningQueryDto;
import com.cnatii.mom.common.product.dto.view.TeamPositioningViewDto;
import com.cnatii.mom.product.biz.TeamPositioningBiz;
import com.cnatii.mom.product.dao.TeamPositioningDao;
import com.cnatii.mom.product.entity.TeamPositioning;
import com.cnatii.mom.product.mapper.TeamPositioningMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 班组定位 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Service
public class TeamPositioningBizImpl extends ServiceImpl<TeamPositioningDao, TeamPositioning> implements TeamPositioningBiz {

    private final TeamPositioningDao dao;

    @Autowired(required = false)
    public TeamPositioningBizImpl(TeamPositioningDao dao) {
        this.dao = dao;
    }


    /**
     * 新增班组定位信息
     *
     * @param addTeamPositioningDto 新增班组定位信息
     * @return 新增班组定位信息
     */
    @Override
    public Boolean add(TeamPositioningAddDto addTeamPositioningDto) {
        TeamPositioning info = TeamPositioningMapper.INSTANCE.addDto2Entity(addTeamPositioningDto);
        if (addTeamPositioningDto.getIsAutoFillSpecial() != null && addTeamPositioningDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addTeamPositioningDto.getIsAutoFill() != null && addTeamPositioningDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setDataStyleClassifyId(StringUtils.defaultString(info.getDataStyleClassifyId()));
        info.setUdClothingDictionaryDetailCode(StringUtils.defaultString(info.getUdClothingDictionaryDetailCode()));
        info.setKnitWovenDictionaryDetailCode(StringUtils.defaultString(info.getKnitWovenDictionaryDetailCode()));
        info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增班组定位信息
     *
     * @param addTeamPositioningDtoList 批量新增班组定位信息
     * @return 批量新增班组定位信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<TeamPositioningAddDto> addTeamPositioningDtoList) {
        List<TeamPositioning> infoList = TeamPositioningMapper.INSTANCE.addDtoList2Entity(addTeamPositioningDtoList);
        if (addTeamPositioningDtoList.get(0).getIsAutoFill() != null && addTeamPositioningDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (TeamPositioning info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setDataStyleClassifyId(StringUtils.defaultString(info.getDataStyleClassifyId()));
            info.setUdClothingDictionaryDetailCode(StringUtils.defaultString(info.getUdClothingDictionaryDetailCode()));
            info.setKnitWovenDictionaryDetailCode(StringUtils.defaultString(info.getKnitWovenDictionaryDetailCode()));
            info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新班组定位信息
     *
     * @param modifyTeamPositioningDto 更新班组定位信息
     * @return 更新班组定位信息
     */
    @Override
    public Boolean update(TeamPositioningModifyDto modifyTeamPositioningDto) {
        TeamPositioning info = TeamPositioningMapper.INSTANCE.modifyDto2Entity(modifyTeamPositioningDto);
        if (modifyTeamPositioningDto.getIsAutoFillSpecial() != null && modifyTeamPositioningDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyTeamPositioningDto.getIsAutoFill() != null && modifyTeamPositioningDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<TeamPositioning> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(TeamPositioning::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除班组定位信息
     *
     * @param id 班组定位Id
     * @return 删除班组定位信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<TeamPositioning> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TeamPositioning::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询班组定位 信息
     *
     * @param queryTeamPositioningDto 查询班组定位dto
     * @return 班组定位 信息
     */
    @Override
    public TeamPositioning queryByModel(TeamPositioningQueryDto queryTeamPositioningDto) {
        QueryWrapper<TeamPositioning> queryWrapper = buildQueryWrapper(queryTeamPositioningDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据班组定位ID查询班组定位信息
     *
     * @param id 班组定位ID
     * @return 根据班组定位ID查询班组定位信息
     */
    @Override
    public TeamPositioning queryById(String id) {
        QueryWrapper<TeamPositioning> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TeamPositioning::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询班组定位列表（不分页）
     *
     * @param queryTeamPositioningDto 查询班组定位dto
     * @return 班组定位列表
     */
    @Override
    public List<TeamPositioning> queryList(TeamPositioningQueryDto queryTeamPositioningDto) {

        // 1、查询班组定位列表信息
        return dao.selectList(buildQueryWrapper(queryTeamPositioningDto));
    }


    /**
     * 分页查询班组定位列表
     *
     * @param queryTeamPositioningDto 查询班组定位dto
     * @return 班组定位列表
     */
    @Override
    public PageInfo<TeamPositioningViewDto> queryTeamPositioningPage(TeamPositioningQueryDto queryTeamPositioningDto) {
        if (queryTeamPositioningDto.getIndex() != null && queryTeamPositioningDto.getSize() != null) {
            PageHelper.startPage(queryTeamPositioningDto.getIndex(), queryTeamPositioningDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询班组定位列表信息
        List<TeamPositioning> infoList = dao.selectList(buildQueryWrapper(queryTeamPositioningDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<TeamPositioning> srcPageInfo = new PageInfo<>(infoList);

        return TeamPositioningMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<TeamPositioning> queryByWrapper(QueryWrapper<TeamPositioning> dateQueryWrapper) {

        return dao.selectList(dateQueryWrapper);
    }


    /**
     * 组装查询班组定位条件信息
     *
     * @param queryTeamPositioningDto 查询班组定位dto
     * @return 查询班组定位条件
     */
    private QueryWrapper<TeamPositioning> buildQueryWrapper(TeamPositioningQueryDto queryTeamPositioningDto) {
        QueryWrapper<TeamPositioning> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryTeamPositioningDto);

        if (StrUtil.isNotBlank(queryTeamPositioningDto.getOrDataStyleClassifyId())) {
            queryWrapper.or().eq("data_style_classify_id", queryTeamPositioningDto.getOrDataStyleClassifyId());
        }

        if (StrUtil.isNotBlank(queryTeamPositioningDto.getOrBrandId())) {
            queryWrapper.or().eq("brand_id", queryTeamPositioningDto.getOrBrandId());
        }
        return queryWrapper;
    }
}
