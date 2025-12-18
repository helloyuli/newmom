package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.SwitchBiz;
import com.cnatii.mom.account.dao.SwitchDao;
import com.cnatii.mom.account.entity.Switch;
import com.cnatii.mom.account.mapper.SwitchMapper;
import com.cnatii.mom.common.account.dto.add.SwitchAddDto;
import com.cnatii.mom.common.account.dto.modify.SwitchModifyDto;
import com.cnatii.mom.common.account.dto.query.SwitchQueryDto;
import com.cnatii.mom.common.account.dto.view.SwitchViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 功能开关表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-03-12
 */
@Service
public class SwitchBizImpl extends ServiceImpl<SwitchDao, Switch> implements SwitchBiz {

    private final SwitchDao dao;

    @Autowired(required = false)
    public SwitchBizImpl(SwitchDao dao) {
        this.dao = dao;
    }


    /**
     * 新增功能开关表信息
     *
     * @param addSwitchDto 新增功能开关表信息
     * @return 新增功能开关表信息
     */
    @Override
    public Boolean add(SwitchAddDto addSwitchDto) {
        Switch info = SwitchMapper.INSTANCE.addDto2Entity(addSwitchDto);
        if (addSwitchDto.getIsAutoFillSpecial() != null && addSwitchDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSwitchDto.getIsAutoFill() != null && addSwitchDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setSwitchCode(StringUtils.defaultString(info.getSwitchCode()));
        info.setSwitchName(StringUtils.defaultString(info.getSwitchName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增功能开关表信息
     *
     * @param addSwitchDtoList 批量新增功能开关表信息
     * @return 批量新增功能开关表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SwitchAddDto> addSwitchDtoList) {
        List<Switch> infoList = SwitchMapper.INSTANCE.addDtoList2Entity(addSwitchDtoList);
        if (addSwitchDtoList.get(0).getIsAutoFill() != null && addSwitchDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSwitchDtoList.get(0).getIsAutoFillSpecial() != null && addSwitchDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (Switch info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSwitchCode(StringUtils.defaultString(info.getSwitchCode()));
            info.setSwitchName(StringUtils.defaultString(info.getSwitchName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新功能开关表信息
     *
     * @param modifySwitchDto 更新功能开关表信息
     * @return 更新功能开关表信息
     */
    @Override
    public Boolean update(SwitchModifyDto modifySwitchDto) {
        Switch info = SwitchMapper.INSTANCE.modifyDto2Entity(modifySwitchDto);
        if (modifySwitchDto.getIsAutoFillSpecial() != null && modifySwitchDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySwitchDto.getIsAutoFill() != null && modifySwitchDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<Switch> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Switch::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除功能开关表信息
     *
     * @param id 功能开关表Id
     * @return 删除功能开关表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Switch> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Switch::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询功能开关表 信息
     *
     * @param querySwitchDto 查询功能开关表dto
     * @return 功能开关表 信息
     */
    @Override
    public Switch queryByModel(SwitchQueryDto querySwitchDto) {
        QueryWrapper<Switch> queryWrapper = buildQueryWrapper(querySwitchDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据功能开关表ID查询功能开关表信息
     *
     * @param id 功能开关表ID
     * @return 根据功能开关表ID查询功能开关表信息
     */
    @Override
    public Switch queryById(String id) {
        QueryWrapper<Switch> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Switch::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询功能开关表列表（不分页）
     *
     * @param querySwitchDto 查询功能开关表dto
     * @return 功能开关表列表
     */
    @Override
    public List<Switch> queryList(SwitchQueryDto querySwitchDto) {

        // 1、查询功能开关表列表信息
        return dao.selectList(buildQueryWrapper(querySwitchDto));
    }


    /**
     * 分页查询功能开关表列表
     *
     * @param querySwitchDto 查询功能开关表dto
     * @return 功能开关表列表
     */
    @Override
    public PageInfo<SwitchViewDto> querySwitchPage(SwitchQueryDto querySwitchDto) {
        if (querySwitchDto.getIndex() != null && querySwitchDto.getSize() != null) {
            PageHelper.startPage(querySwitchDto.getIndex(), querySwitchDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询功能开关表列表信息
        List<Switch> infoList = dao.selectList(buildQueryWrapper(querySwitchDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Switch> srcPageInfo = new PageInfo<>(infoList);

        return SwitchMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询功能开关表条件信息
     *
     * @param querySwitchDto 查询功能开关表dto
     * @return 查询功能开关表条件
     */
    private QueryWrapper<Switch> buildQueryWrapper(SwitchQueryDto querySwitchDto) {
        return QueryWrapperUtil.buildQueryWrapper(querySwitchDto);
    }
}
