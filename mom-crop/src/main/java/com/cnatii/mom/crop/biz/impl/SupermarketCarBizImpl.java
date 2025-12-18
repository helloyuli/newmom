package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketCarAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketCarModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketCarQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketCarViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.SupermarketCarBiz;
import com.cnatii.mom.crop.dao.SupermarketCarDao;
import com.cnatii.mom.crop.entity.SupermarketCar;
import com.cnatii.mom.crop.mapper.SupermarketCarMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁片车管理 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@Service
public class SupermarketCarBizImpl extends ServiceImpl<SupermarketCarDao, SupermarketCar> implements SupermarketCarBiz {

    private final SupermarketCarDao dao;

    @Autowired(required = false)
    public SupermarketCarBizImpl(SupermarketCarDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁片车管理信息
     *
     * @param addCropSupermarketCarDto 新增裁片车管理信息
     * @return 新增裁片车管理信息
     */
    @Override
    public Boolean add(CropSupermarketCarAddDto addCropSupermarketCarDto) {
        SupermarketCar info = SupermarketCarMapper.INSTANCE.addDto2Entity(addCropSupermarketCarDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setCarCode(StringUtils.defaultString(info.getCarCode()));
        info.setCarType(StringUtils.defaultString(info.getCarType()));
        info.setLocationId(StringUtils.defaultString(info.getLocationId()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁片车管理信息
     *
     * @param addCropSupermarketCarDtoList 批量新增裁片车管理信息
     * @return 批量新增裁片车管理信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<CropSupermarketCarAddDto> addCropSupermarketCarDtoList) {
        List<SupermarketCar> infoList = SupermarketCarMapper.INSTANCE.addDtoList2Entity(addCropSupermarketCarDtoList);

        int size = infoList.size();
        int count = 0;
        for (SupermarketCar info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCarCode(StringUtils.defaultString(info.getCarCode()));
            info.setCarType(StringUtils.defaultString(info.getCarType()));
            info.setLocationId(StringUtils.defaultString(info.getLocationId()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));

            count += dao.insert(info);
        }

        return size == count;
    }


    /**
     * 更新裁片车管理信息
     *
     * @param modifyCropSupermarketCarDto 更新裁片车管理信息
     * @return 更新裁片车管理信息
     */
    @Override
    public Boolean update(CropSupermarketCarModifyDto modifyCropSupermarketCarDto) {
        SupermarketCar info = SupermarketCarMapper.INSTANCE.modifyDto2Entity(modifyCropSupermarketCarDto);

        UpdateWrapper<SupermarketCar> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SupermarketCar::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁片车管理信息
     *
     * @param id 裁片车管理Id
     * @return 删除裁片车管理信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SupermarketCar> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SupermarketCar::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁片车管理 信息
     *
     * @param queryCropSupermarketCarDto 查询裁片车管理dto
     * @return 裁片车管理 信息
     */
    @Override
    public SupermarketCar queryByModel(CropSupermarketCarQueryDto queryCropSupermarketCarDto) {
        QueryWrapper<SupermarketCar> queryWrapper = buildQueryWrapper(queryCropSupermarketCarDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁片车管理ID查询裁片车管理信息
     *
     * @param id 裁片车管理ID
     * @return 根据裁片车管理ID查询裁片车管理信息
     */
    @Override
    public SupermarketCar queryById(String id) {
        QueryWrapper<SupermarketCar> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SupermarketCar::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁片车管理列表（不分页）
     *
     * @param queryCropSupermarketCarDto 查询裁片车管理dto
     * @return 裁片车管理列表
     */
    @Override
    public List<SupermarketCar> queryList(CropSupermarketCarQueryDto queryCropSupermarketCarDto) {

        // 1、查询裁片车管理列表信息
        return dao.selectList(buildQueryWrapper(queryCropSupermarketCarDto));
    }


    /**
     * 分页查询裁片车管理列表
     *
     * @param queryCropSupermarketCarDto 查询裁片车管理dto
     * @return 裁片车管理列表
     */
    @Override
    public PageInfo<CropSupermarketCarViewDto> queryCropSupermarketCarPage(CropSupermarketCarQueryDto queryCropSupermarketCarDto) {
        if (queryCropSupermarketCarDto.getIndex() != null && queryCropSupermarketCarDto.getSize() != null) {
            PageHelper.startPage(queryCropSupermarketCarDto.getIndex(), queryCropSupermarketCarDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁片车管理列表信息
        List<SupermarketCar> infoList = dao.selectList(buildQueryWrapper(queryCropSupermarketCarDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SupermarketCar> srcPageInfo = new PageInfo<>(infoList);

        return SupermarketCarMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询裁片车管理条件信息
     *
     * @param queryCropSupermarketCarDto 查询裁片车管理dto
     * @return 查询裁片车管理条件
     */
    private QueryWrapper<SupermarketCar> buildQueryWrapper(CropSupermarketCarQueryDto queryCropSupermarketCarDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryCropSupermarketCarDto);
    }
}
