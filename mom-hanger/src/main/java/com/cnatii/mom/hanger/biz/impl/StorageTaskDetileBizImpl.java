package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.StorageTaskDetileAddDto;
import com.cnatii.mom.common.hanger.dto.modify.StorageTaskDetileModifyDto;
import com.cnatii.mom.common.hanger.dto.query.StorageTaskDetileQueryDto;
import com.cnatii.mom.common.hanger.dto.view.StorageTaskDetileViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.StorageTaskDetileBiz;
import com.cnatii.mom.hanger.dao.StorageTaskDetileDao;
import com.cnatii.mom.hanger.entity.StorageTaskDetile;
import com.cnatii.mom.hanger.mapper.StorageTaskDetileMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 存储杆呼叫任务从表（任务衣架） 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@Service
public class StorageTaskDetileBizImpl extends ServiceImpl<StorageTaskDetileDao, StorageTaskDetile> implements StorageTaskDetileBiz {

    private final StorageTaskDetileDao dao;

    @Autowired(required = false)
    public StorageTaskDetileBizImpl(StorageTaskDetileDao dao) {
        this.dao = dao;
    }


    /**
     * 新增存储杆呼叫任务从表（任务衣架）信息
     *
     * @param addStorageTaskDetileDto 新增存储杆呼叫任务从表（任务衣架）信息
     * @return 新增存储杆呼叫任务从表（任务衣架）信息
     */
    @Override
    public Boolean add(StorageTaskDetileAddDto addStorageTaskDetileDto) {
        StorageTaskDetile info = StorageTaskDetileMapper.INSTANCE.addDto2Entity(addStorageTaskDetileDto);
        if (addStorageTaskDetileDto.getIsAutoFillSpecial() != null && addStorageTaskDetileDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addStorageTaskDetileDto.getIsAutoFill() != null && addStorageTaskDetileDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setStorageTaskId(StringUtils.defaultString(info.getStorageTaskId()));
        info.setCarrierId(StringUtils.defaultString(info.getCarrierId()));
        info.setCarrierCode(StringUtils.defaultString(info.getCarrierCode()));
        info.setCurrentLineId(StringUtils.defaultString(info.getCurrentLineId()));
        info.setCurrentLineCode(StringUtils.defaultString(info.getCurrentLineCode()));
        info.setCurrentStationId(StringUtils.defaultString(info.getCurrentStationId()));
        info.setCurrentStationCode(StringUtils.defaultString(info.getCurrentStationCode()));
        info.setStationOrbitId(StringUtils.defaultString(info.getStationOrbitId()));
        info.setInOrbitCode(StringUtils.defaultString(info.getInOrbitCode()));
        info.setNextStationId(StringUtils.defaultString(info.getNextStationId()));
        info.setNextStationCode(StringUtils.defaultString(info.getNextStationCode()));
        info.setNextOrbitId(StringUtils.defaultString(info.getNextOrbitId()));
        info.setNextOrbitCode(StringUtils.defaultString(info.getNextOrbitCode()));
        info.setCountryName(StringUtils.defaultString(info.getCountryName()));
        info.setStyle(StringUtils.defaultString(info.getStyle()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setSingleFlowMeasures(StringUtils.defaultString(info.getSingleFlowMeasures()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        return dao.insert(info) > 0;
    }


    /**
     * 批量新增存储杆呼叫任务从表（任务衣架）信息
     *
     * @param addStorageTaskDetileDtoList 批量新增存储杆呼叫任务从表（任务衣架）信息
     * @return 批量新增存储杆呼叫任务从表（任务衣架）信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<StorageTaskDetileAddDto> addStorageTaskDetileDtoList) {
        List<StorageTaskDetile> infoList = StorageTaskDetileMapper.INSTANCE.addDtoList2Entity(addStorageTaskDetileDtoList);
        for (StorageTaskDetile info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setStorageTaskId(StringUtils.defaultString(info.getStorageTaskId()));
            info.setCarrierId(StringUtils.defaultString(info.getCarrierId()));
            info.setCarrierCode(StringUtils.defaultString(info.getCarrierCode()));
            info.setCurrentLineId(StringUtils.defaultString(info.getCurrentLineId()));
            info.setCurrentLineCode(StringUtils.defaultString(info.getCurrentLineCode()));
            info.setCurrentStationId(StringUtils.defaultString(info.getCurrentStationId()));
            info.setCurrentStationCode(StringUtils.defaultString(info.getCurrentStationCode()));
            info.setStationOrbitId(StringUtils.defaultString(info.getStationOrbitId()));
            info.setInOrbitCode(StringUtils.defaultString(info.getInOrbitCode()));
            info.setNextStationId(StringUtils.defaultString(info.getNextStationId()));
            info.setNextStationCode(StringUtils.defaultString(info.getNextStationCode()));
            info.setNextOrbitId(StringUtils.defaultString(info.getNextOrbitId()));
            info.setNextOrbitCode(StringUtils.defaultString(info.getNextOrbitCode()));
            info.setCountryName(StringUtils.defaultString(info.getCountryName()));
            info.setStyle(StringUtils.defaultString(info.getStyle()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setSingleFlowMeasures(StringUtils.defaultString(info.getSingleFlowMeasures()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
        }
        VOUtil.fillCreateList(infoList);
        return this.saveBatch(infoList);
    }


    /**
     * 更新存储杆呼叫任务从表（任务衣架）信息
     *
     * @param modifyStorageTaskDetileDto 更新存储杆呼叫任务从表（任务衣架）信息
     * @return 更新存储杆呼叫任务从表（任务衣架）信息
     */
    @Override
    public Boolean update(StorageTaskDetileModifyDto modifyStorageTaskDetileDto) {
        StorageTaskDetile info = StorageTaskDetileMapper.INSTANCE.modifyDto2Entity(modifyStorageTaskDetileDto);
        if (modifyStorageTaskDetileDto.getIsAutoFillSpecial() != null && modifyStorageTaskDetileDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyStorageTaskDetileDto.getIsAutoFill() != null && modifyStorageTaskDetileDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<StorageTaskDetile> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(StorageTaskDetile::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除存储杆呼叫任务从表（任务衣架）信息
     *
     * @param id 存储杆呼叫任务从表（任务衣架）Id
     * @return 删除存储杆呼叫任务从表（任务衣架）信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<StorageTaskDetile> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StorageTaskDetile::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询存储杆呼叫任务从表（任务衣架） 信息
     *
     * @param queryStorageTaskDetileDto 查询存储杆呼叫任务从表（任务衣架）dto
     * @return 存储杆呼叫任务从表（任务衣架） 信息
     */
    @Override
    public StorageTaskDetile queryByModel(StorageTaskDetileQueryDto queryStorageTaskDetileDto) {
        QueryWrapper<StorageTaskDetile> queryWrapper = buildQueryWrapper(queryStorageTaskDetileDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据存储杆呼叫任务从表（任务衣架）ID查询存储杆呼叫任务从表（任务衣架）信息
     *
     * @param id 存储杆呼叫任务从表（任务衣架）ID
     * @return 根据存储杆呼叫任务从表（任务衣架）ID查询存储杆呼叫任务从表（任务衣架）信息
     */
    @Override
    public StorageTaskDetile queryById(String id) {
        QueryWrapper<StorageTaskDetile> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StorageTaskDetile::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询存储杆呼叫任务从表（任务衣架）列表（不分页）
     *
     * @param queryStorageTaskDetileDto 查询存储杆呼叫任务从表（任务衣架）dto
     * @return 存储杆呼叫任务从表（任务衣架）列表
     */
    @Override
    public List<StorageTaskDetile> queryList(StorageTaskDetileQueryDto queryStorageTaskDetileDto) {

        // 1、查询存储杆呼叫任务从表（任务衣架）列表信息
        return dao.selectList(buildQueryWrapper(queryStorageTaskDetileDto));
    }


    /**
     * 分页查询存储杆呼叫任务从表（任务衣架）列表
     *
     * @param queryStorageTaskDetileDto 查询存储杆呼叫任务从表（任务衣架）dto
     * @return 存储杆呼叫任务从表（任务衣架）列表
     */
    @Override
    public PageInfo<StorageTaskDetileViewDto> queryStorageTaskDetilePage(StorageTaskDetileQueryDto queryStorageTaskDetileDto) {
        if (queryStorageTaskDetileDto.getIndex() != null && queryStorageTaskDetileDto.getSize() != null) {
            PageHelper.startPage(queryStorageTaskDetileDto.getIndex(), queryStorageTaskDetileDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询存储杆呼叫任务从表（任务衣架）列表信息
        List<StorageTaskDetile> infoList = dao.selectList(buildQueryWrapper(queryStorageTaskDetileDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<StorageTaskDetile> srcPageInfo = new PageInfo<>(infoList);

        return StorageTaskDetileMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询存储杆呼叫任务从表（任务衣架）条件信息
     *
     * @param queryStorageTaskDetileDto 查询存储杆呼叫任务从表（任务衣架）dto
     * @return 查询存储杆呼叫任务从表（任务衣架）条件
     */
    private QueryWrapper<StorageTaskDetile> buildQueryWrapper(StorageTaskDetileQueryDto queryStorageTaskDetileDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryStorageTaskDetileDto);
    }
}
