package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataUnitAddDto;
import com.cnatii.mom.common.data.dto.modify.DataUnitModifyDto;
import com.cnatii.mom.common.data.dto.query.DataUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.DataUnitViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.UnitBiz;
import com.cnatii.mom.data.dao.UnitDao;
import com.cnatii.mom.data.entity.Unit;
import com.cnatii.mom.data.mapper.UnitMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 计量单位 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class UnitBizImpl extends ServiceImpl<UnitDao, Unit> implements UnitBiz {

    private final UnitDao dao;

    @Autowired(required = false)
    public UnitBizImpl(UnitDao dao) {
        this.dao = dao;
    }


    /**
     * 新增计量单位信息
     *
     * @param addUnitDto 新增计量单位信息
     * @return 新增计量单位信息
     */
    @Override
    public String add(DataUnitAddDto addUnitDto) {
        Unit info = UnitMapper.INSTANCE.addDto2Entity(addUnitDto);

        info.setId(StringUtils.defaultString(info.getId()));
        
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setSource(StringUtils.defaultString(info.getSource()));
        info.setSymbol(StringUtils.defaultString(info.getSymbol()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0 ? info.getId() : null;
    }


    /**
     * 批量新增计量单位信息
     *
     * @param addUnitDtoList 批量新增计量单位信息
     * @return 批量新增计量单位信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataUnitAddDto> addUnitDtoList) {
        List<Unit> infoList = UnitMapper.INSTANCE.addDtoList2Entity(addUnitDtoList);

        int size = infoList.size();
        int count = 0;
        for (Unit info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setSource(StringUtils.defaultString(info.getSource()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新计量单位信息
     *
     * @param modifyUnitDto 更新计量单位信息
     * @return 更新计量单位信息
     */
    @Override
    public Boolean update(DataUnitModifyDto modifyUnitDto) {
        Unit info = UnitMapper.INSTANCE.modifyDto2Entity(modifyUnitDto);

        UpdateWrapper<Unit> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Unit::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除计量单位信息
     *
     * @param id 计量单位Id
     * @return 删除计量单位信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Unit> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Unit::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询计量单位 信息
     *
     * @param queryUnitDto 查询计量单位dto
     * @return 计量单位 信息
     */
    @Override
    public Unit queryByModel(DataUnitQueryDto queryUnitDto) {
        QueryWrapper<Unit> queryWrapper = buildQueryWrapper(queryUnitDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据计量单位ID查询计量单位信息
     *
     * @param id 计量单位ID
     * @return 根据计量单位ID查询计量单位信息
     */
    @Override
    public Unit queryById(String id) {
        QueryWrapper<Unit> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Unit::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询计量单位列表（不分页）
     *
     * @param queryUnitDto 查询计量单位dto
     * @return 计量单位列表
     */
    @Override
    public List<Unit> queryList(DataUnitQueryDto queryUnitDto) {

        // 1、查询计量单位列表信息
        return dao.selectList(buildQueryWrapper(queryUnitDto));
    }


    /**
     * 分页查询计量单位列表
     *
     * @param queryUnitDto 查询计量单位dto
     * @return 计量单位列表
     */
    @Override
    public PageInfo<DataUnitViewDto> queryUnitPage(DataUnitQueryDto queryUnitDto) {
        if (queryUnitDto.getIndex() != null && queryUnitDto.getSize() != null) {
            PageHelper.startPage(queryUnitDto.getIndex(), queryUnitDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询计量单位列表信息
        List<Unit> infoList = dao.selectList(buildQueryWrapper(queryUnitDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Unit> srcPageInfo = new PageInfo<>(infoList);

        return UnitMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询计量单位条件信息
     *
     * @param queryUnitDto 查询计量单位dto
     * @return 查询计量单位条件
     */
    private QueryWrapper<Unit> buildQueryWrapper(DataUnitQueryDto queryUnitDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryUnitDto);
    }
}
