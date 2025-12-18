package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketRegionAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketRegionModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketRegionQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketRegionViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.SupermarketRegionBiz;
import com.cnatii.mom.crop.dao.SupermarketRegionDao;
import com.cnatii.mom.crop.entity.SupermarketRegion;
import com.cnatii.mom.crop.mapper.SupermarketRegionMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁片超市区域 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@Service
public class SupermarketRegionBizImpl extends ServiceImpl<SupermarketRegionDao, SupermarketRegion> implements SupermarketRegionBiz {

    private final SupermarketRegionDao dao;

    @Autowired(required = false)
    public SupermarketRegionBizImpl(SupermarketRegionDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁片超市区域信息
     *
     * @param addCropSupermarketRegionDto 新增裁片超市区域信息
     * @return 新增裁片超市区域信息
     */
    @Override
    public Boolean add(CropSupermarketRegionAddDto addCropSupermarketRegionDto) {
        SupermarketRegion info = SupermarketRegionMapper.INSTANCE.addDto2Entity(addCropSupermarketRegionDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setRegName(StringUtils.defaultString(info.getRegName()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁片超市区域信息
     *
     * @param addCropSupermarketRegionDtoList 批量新增裁片超市区域信息
     * @return 批量新增裁片超市区域信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<CropSupermarketRegionAddDto> addCropSupermarketRegionDtoList) {
        List<SupermarketRegion> infoList = SupermarketRegionMapper.INSTANCE.addDtoList2Entity(addCropSupermarketRegionDtoList);

        int size = infoList.size();
        int count = 0;
        for (SupermarketRegion info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRegName(StringUtils.defaultString(info.getRegName()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新裁片超市区域信息
     *
     * @param modifyCropSupermarketRegionDto 更新裁片超市区域信息
     * @return 更新裁片超市区域信息
     */
    @Override
    public Boolean update(CropSupermarketRegionModifyDto modifyCropSupermarketRegionDto) {
        SupermarketRegion info = SupermarketRegionMapper.INSTANCE.modifyDto2Entity(modifyCropSupermarketRegionDto);

        UpdateWrapper<SupermarketRegion> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SupermarketRegion::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁片超市区域信息
     *
     * @param id 裁片超市区域Id
     * @return 删除裁片超市区域信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SupermarketRegion> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SupermarketRegion::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁片超市区域 信息
     *
     * @param queryCropSupermarketRegionDto 查询裁片超市区域dto
     * @return 裁片超市区域 信息
     */
    @Override
    public SupermarketRegion queryByModel(CropSupermarketRegionQueryDto queryCropSupermarketRegionDto) {
        QueryWrapper<SupermarketRegion> queryWrapper = buildQueryWrapper(queryCropSupermarketRegionDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁片超市区域ID查询裁片超市区域信息
     *
     * @param id 裁片超市区域ID
     * @return 根据裁片超市区域ID查询裁片超市区域信息
     */
    @Override
    public SupermarketRegion queryById(String id) {
        QueryWrapper<SupermarketRegion> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SupermarketRegion::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁片超市区域列表（不分页）
     *
     * @param queryCropSupermarketRegionDto 查询裁片超市区域dto
     * @return 裁片超市区域列表
     */
    @Override
    public List<SupermarketRegion> queryList(CropSupermarketRegionQueryDto queryCropSupermarketRegionDto) {

        // 1、查询裁片超市区域列表信息
        return dao.selectList(buildQueryWrapper(queryCropSupermarketRegionDto));
    }


    /**
     * 分页查询裁片超市区域列表
     *
     * @param queryCropSupermarketRegionDto 查询裁片超市区域dto
     * @return 裁片超市区域列表
     */
    @Override
    public PageInfo<CropSupermarketRegionViewDto> queryCropSupermarketRegionPage(CropSupermarketRegionQueryDto queryCropSupermarketRegionDto) {
        if (queryCropSupermarketRegionDto.getIndex() != null && queryCropSupermarketRegionDto.getSize() != null) {
            PageHelper.startPage(queryCropSupermarketRegionDto.getIndex(), queryCropSupermarketRegionDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁片超市区域列表信息
        List<SupermarketRegion> infoList = dao.selectList(buildQueryWrapper(queryCropSupermarketRegionDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SupermarketRegion> srcPageInfo = new PageInfo<>(infoList);

        return SupermarketRegionMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询裁片超市区域条件信息
     *
     * @param queryCropSupermarketRegionDto 查询裁片超市区域dto
     * @return 查询裁片超市区域条件
     */
    private QueryWrapper<SupermarketRegion> buildQueryWrapper(CropSupermarketRegionQueryDto queryCropSupermarketRegionDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryCropSupermarketRegionDto);
    }
}
