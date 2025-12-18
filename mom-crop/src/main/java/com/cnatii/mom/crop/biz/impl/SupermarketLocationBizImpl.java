package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketLocationAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketLocationModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketLocationQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketLocationViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.SupermarketLocationBiz;
import com.cnatii.mom.crop.dao.SupermarketLocationDao;
import com.cnatii.mom.crop.entity.SupermarketLocation;
import com.cnatii.mom.crop.mapper.SupermarketLocationMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁片超市库位 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@Service
public class SupermarketLocationBizImpl extends ServiceImpl<SupermarketLocationDao, SupermarketLocation> implements SupermarketLocationBiz {

    private final SupermarketLocationDao dao;

    @Autowired(required = false)
    public SupermarketLocationBizImpl(SupermarketLocationDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁片超市库位信息
     *
     * @param addCropSupermarketLocationDto 新增裁片超市库位信息
     * @return 新增裁片超市库位信息
     */
    @Override
    public Boolean add(CropSupermarketLocationAddDto addCropSupermarketLocationDto) {
        SupermarketLocation info = SupermarketLocationMapper.INSTANCE.addDto2Entity(addCropSupermarketLocationDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setLocationName(StringUtils.defaultString(info.getLocationName()));
        info.setRegId(StringUtils.defaultString(info.getRegId()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁片超市库位信息
     *
     * @param addCropSupermarketLocationDtoList 批量新增裁片超市库位信息
     * @return 批量新增裁片超市库位信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<CropSupermarketLocationAddDto> addCropSupermarketLocationDtoList) {
        List<SupermarketLocation> infoList = SupermarketLocationMapper.INSTANCE.addDtoList2Entity(addCropSupermarketLocationDtoList);

        int size = infoList.size();
        int count = 0;
        for (SupermarketLocation info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLocationName(StringUtils.defaultString(info.getLocationName()));
            info.setRegId(StringUtils.defaultString(info.getRegId()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新裁片超市库位信息
     *
     * @param modifyCropSupermarketLocationDto 更新裁片超市库位信息
     * @return 更新裁片超市库位信息
     */
    @Override
    public Boolean update(CropSupermarketLocationModifyDto modifyCropSupermarketLocationDto) {
        SupermarketLocation info = SupermarketLocationMapper.INSTANCE.modifyDto2Entity(modifyCropSupermarketLocationDto);

        UpdateWrapper<SupermarketLocation> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SupermarketLocation::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁片超市库位信息
     *
     * @param id 裁片超市库位Id
     * @return 删除裁片超市库位信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SupermarketLocation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SupermarketLocation::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁片超市库位 信息
     *
     * @param queryCropSupermarketLocationDto 查询裁片超市库位dto
     * @return 裁片超市库位 信息
     */
    @Override
    public SupermarketLocation queryByModel(CropSupermarketLocationQueryDto queryCropSupermarketLocationDto) {
        QueryWrapper<SupermarketLocation> queryWrapper = buildQueryWrapper(queryCropSupermarketLocationDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁片超市库位ID查询裁片超市库位信息
     *
     * @param id 裁片超市库位ID
     * @return 根据裁片超市库位ID查询裁片超市库位信息
     */
    @Override
    public SupermarketLocation queryById(String id) {
        QueryWrapper<SupermarketLocation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SupermarketLocation::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁片超市库位列表（不分页）
     *
     * @param queryCropSupermarketLocationDto 查询裁片超市库位dto
     * @return 裁片超市库位列表
     */
    @Override
    public List<SupermarketLocation> queryList(CropSupermarketLocationQueryDto queryCropSupermarketLocationDto) {

        // 1、查询裁片超市库位列表信息
        return dao.selectList(buildQueryWrapper(queryCropSupermarketLocationDto));
    }


    /**
     * 分页查询裁片超市库位列表
     *
     * @param queryCropSupermarketLocationDto 查询裁片超市库位dto
     * @return 裁片超市库位列表
     */
    @Override
    public PageInfo<CropSupermarketLocationViewDto> queryCropSupermarketLocationPage(CropSupermarketLocationQueryDto queryCropSupermarketLocationDto) {
        if (queryCropSupermarketLocationDto.getIndex() != null && queryCropSupermarketLocationDto.getSize() != null) {
            PageHelper.startPage(queryCropSupermarketLocationDto.getIndex(), queryCropSupermarketLocationDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁片超市库位列表信息
        List<SupermarketLocation> infoList = dao.selectList(buildQueryWrapper(queryCropSupermarketLocationDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SupermarketLocation> srcPageInfo = new PageInfo<>(infoList);

        return SupermarketLocationMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询裁片超市库位条件信息
     *
     * @param queryCropSupermarketLocationDto 查询裁片超市库位dto
     * @return 查询裁片超市库位条件
     */
    private QueryWrapper<SupermarketLocation> buildQueryWrapper(CropSupermarketLocationQueryDto queryCropSupermarketLocationDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryCropSupermarketLocationDto);
    }
}
