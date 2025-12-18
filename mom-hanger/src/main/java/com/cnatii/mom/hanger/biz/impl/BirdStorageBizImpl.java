package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.BirdStorageAddDto;
import com.cnatii.mom.common.hanger.dto.modify.BirdStorageModifyDto;
import com.cnatii.mom.common.hanger.dto.query.BirdStorageQueryDto;
import com.cnatii.mom.common.hanger.dto.view.BirdStorageViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.BirdStorageBiz;
import com.cnatii.mom.hanger.dao.BirdStorageDao;
import com.cnatii.mom.hanger.entity.BirdStorage;
import com.cnatii.mom.hanger.mapper.BirdStorageMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 鸟勾存储站位库存 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-03-27
 */
@Service
public class BirdStorageBizImpl extends ServiceImpl<BirdStorageDao, BirdStorage> implements BirdStorageBiz {

    private final BirdStorageDao dao;

    @Autowired(required = false)
    public BirdStorageBizImpl(BirdStorageDao dao) {
        this.dao = dao;
    }


    /**
     * 新增鸟勾存储站位库存信息
     *
     * @param addBirdStorageDto 新增鸟勾存储站位库存信息
     * @return 新增鸟勾存储站位库存信息
     */
    @Override
    public String add(BirdStorageAddDto addBirdStorageDto) {
        BirdStorage info = BirdStorageMapper.INSTANCE.addDto2Entity(addBirdStorageDto);
        if (addBirdStorageDto.getIsAutoFillSpecial() != null && addBirdStorageDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addBirdStorageDto.getIsAutoFill() != null && addBirdStorageDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setStationCode(StringUtils.defaultString(info.getStationCode()));
        info.setStationName(StringUtils.defaultString(info.getStationName()));
        info.setStationId(StringUtils.defaultString(info.getStationId()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setStyle(StringUtils.defaultString(info.getStyle()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setCountryName(StringUtils.defaultString(info.getCountryName()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增鸟勾存储站位库存信息
     *
     * @param addBirdStorageDtoList 批量新增鸟勾存储站位库存信息
     * @return 批量新增鸟勾存储站位库存信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<BirdStorageAddDto> addBirdStorageDtoList) {
        List<BirdStorage> infoList = BirdStorageMapper.INSTANCE.addDtoList2Entity(addBirdStorageDtoList);
        if (addBirdStorageDtoList.get(0).getIsAutoFill() != null && addBirdStorageDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (BirdStorage info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setStationCode(StringUtils.defaultString(info.getStationCode()));
            info.setStationName(StringUtils.defaultString(info.getStationName()));
            info.setStationId(StringUtils.defaultString(info.getStationId()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setStyle(StringUtils.defaultString(info.getStyle()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setCountryName(StringUtils.defaultString(info.getCountryName()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新鸟勾存储站位库存信息
     *
     * @param modifyBirdStorageDto 更新鸟勾存储站位库存信息
     * @return 更新鸟勾存储站位库存信息
     */
    @Override
    public Boolean update(BirdStorageModifyDto modifyBirdStorageDto) {
        BirdStorage info = BirdStorageMapper.INSTANCE.modifyDto2Entity(modifyBirdStorageDto);
        if (modifyBirdStorageDto.getIsAutoFillSpecial() != null && modifyBirdStorageDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyBirdStorageDto.getIsAutoFill() != null && modifyBirdStorageDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<BirdStorage> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(BirdStorage::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除鸟勾存储站位库存信息
     *
     * @param id 鸟勾存储站位库存Id
     * @return 删除鸟勾存储站位库存信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<BirdStorage> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BirdStorage::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询鸟勾存储站位库存 信息
     *
     * @param queryBirdStorageDto 查询鸟勾存储站位库存dto
     * @return 鸟勾存储站位库存 信息
     */
    @Override
    public BirdStorage queryByModel(BirdStorageQueryDto queryBirdStorageDto) {
        QueryWrapper<BirdStorage> queryWrapper = buildQueryWrapper(queryBirdStorageDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据鸟勾存储站位库存ID查询鸟勾存储站位库存信息
     *
     * @param id 鸟勾存储站位库存ID
     * @return 根据鸟勾存储站位库存ID查询鸟勾存储站位库存信息
     */
    @Override
    public BirdStorage queryById(String id) {
        QueryWrapper<BirdStorage> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BirdStorage::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询鸟勾存储站位库存列表（不分页）
     *
     * @param queryBirdStorageDto 查询鸟勾存储站位库存dto
     * @return 鸟勾存储站位库存列表
     */
    @Override
    public List<BirdStorage> queryList(BirdStorageQueryDto queryBirdStorageDto) {

        // 1、查询鸟勾存储站位库存列表信息
        return dao.selectList(buildQueryWrapper(queryBirdStorageDto));
    }


    /**
     * 分页查询鸟勾存储站位库存列表
     *
     * @param queryBirdStorageDto 查询鸟勾存储站位库存dto
     * @return 鸟勾存储站位库存列表
     */
    @Override
    public PageInfo<BirdStorageViewDto> queryBirdStoragePage(BirdStorageQueryDto queryBirdStorageDto) {
        if (queryBirdStorageDto.getIndex() != null && queryBirdStorageDto.getSize() != null) {
            PageHelper.startPage(queryBirdStorageDto.getIndex(), queryBirdStorageDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询鸟勾存储站位库存列表信息
        List<BirdStorage> infoList = dao.selectList(buildQueryWrapper(queryBirdStorageDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<BirdStorage> srcPageInfo = new PageInfo<>(infoList);

        return BirdStorageMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询鸟勾存储站位库存条件信息
     *
     * @param queryBirdStorageDto 查询鸟勾存储站位库存dto
     * @return 查询鸟勾存储站位库存条件
     */
    private QueryWrapper<BirdStorage> buildQueryWrapper(BirdStorageQueryDto queryBirdStorageDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryBirdStorageDto);
    }
}
