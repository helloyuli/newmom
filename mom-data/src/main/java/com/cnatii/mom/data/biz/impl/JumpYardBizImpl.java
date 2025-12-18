package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.JumpYardAddDto;
import com.cnatii.mom.common.data.dto.modify.JumpYardModifyDto;
import com.cnatii.mom.common.data.dto.query.DataJumpYardQueryDto;
import com.cnatii.mom.common.data.dto.view.DataJumpYardViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.data.biz.JumpYardBiz;
import com.cnatii.mom.data.dao.JumpYardDao;
import com.cnatii.mom.data.entity.JumpYard;
import com.cnatii.mom.data.mapper.JumpYardMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 跳码配置主表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@Service
public class JumpYardBizImpl extends ServiceImpl<JumpYardDao, JumpYard> implements JumpYardBiz {

    private final JumpYardDao dao;

    @Autowired(required = false)
    public JumpYardBizImpl(JumpYardDao dao) {
        this.dao = dao;
    }


    /**
     * 新增跳码配置主表信息
     *
     * @param addJumpYardDto 新增跳码配置主表信息
     * @return 新增跳码配置主表信息
     */
    @Override
    public Boolean add(JumpYardAddDto addJumpYardDto) {
        JumpYard info = JumpYardMapper.INSTANCE.addDto2Entity(addJumpYardDto);
        if (addJumpYardDto.getIsAutoFillSpecial() != null && addJumpYardDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setSexDictionaryDetailName(StringUtils.defaultString(info.getSexDictionaryDetailName()));
        info.setSexDictionaryDetailCode(StringUtils.defaultString(info.getSexDictionaryDetailCode()));
        info.setUdClothingDictionaryDetailName(StringUtils.defaultString(info.getUdClothingDictionaryDetailName()));
        info.setUdClothingDictionaryDetailCode(StringUtils.defaultString(info.getUdClothingDictionaryDetailCode()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增跳码配置主表信息
     *
     * @param addJumpYardDtoList 批量新增跳码配置主表信息
     * @return 批量新增跳码配置主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<JumpYardAddDto> addJumpYardDtoList) {
        List<JumpYard> infoList = JumpYardMapper.INSTANCE.addDtoList2Entity(addJumpYardDtoList);
        if (addJumpYardDtoList.get(0).getIsAutoFillSpecial() != null && addJumpYardDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (JumpYard info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setSexDictionaryDetailName(StringUtils.defaultString(info.getSexDictionaryDetailName()));
            info.setSexDictionaryDetailCode(StringUtils.defaultString(info.getSexDictionaryDetailCode()));
            info.setUdClothingDictionaryDetailName(StringUtils.defaultString(info.getUdClothingDictionaryDetailName()));
            info.setUdClothingDictionaryDetailCode(StringUtils.defaultString(info.getUdClothingDictionaryDetailCode()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新跳码配置主表信息
     *
     * @param modifyJumpYardDto 更新跳码配置主表信息
     * @return 更新跳码配置主表信息
     */
    @Override
    public Boolean update(JumpYardModifyDto modifyJumpYardDto) {
        JumpYard info = JumpYardMapper.INSTANCE.modifyDto2Entity(modifyJumpYardDto);
        if (modifyJumpYardDto.getIsAutoFillSpecial() != null && modifyJumpYardDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<JumpYard> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(JumpYard::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除跳码配置主表信息
     *
     * @param id 跳码配置主表Id
     * @return 删除跳码配置主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<JumpYard> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(JumpYard::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询跳码配置主表 信息
     *
     * @param queryJumpYardDto 查询跳码配置主表dto
     * @return 跳码配置主表 信息
     */
    @Override
    public JumpYard queryByModel(DataJumpYardQueryDto queryJumpYardDto) {
        QueryWrapper<JumpYard> queryWrapper = buildQueryWrapper(queryJumpYardDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据跳码配置主表ID查询跳码配置主表信息
     *
     * @param id 跳码配置主表ID
     * @return 根据跳码配置主表ID查询跳码配置主表信息
     */
    @Override
    public JumpYard queryById(String id) {
        QueryWrapper<JumpYard> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(JumpYard::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询跳码配置主表列表（不分页）
     *
     * @param queryJumpYardDto 查询跳码配置主表dto
     * @return 跳码配置主表列表
     */
    @Override
    public List<JumpYard> queryList(DataJumpYardQueryDto queryJumpYardDto) {

        // 1、查询跳码配置主表列表信息
        return dao.selectList(buildQueryWrapper(queryJumpYardDto));
    }


    /**
     * 分页查询跳码配置主表列表
     *
     * @param queryJumpYardDto 查询跳码配置主表dto
     * @return 跳码配置主表列表
     */
    @Override
    public PageInfo<DataJumpYardViewDto> queryJumpYardPage(DataJumpYardQueryDto queryJumpYardDto) {
        if (queryJumpYardDto.getIndex() != null && queryJumpYardDto.getSize() != null) {
            PageHelper.startPage(queryJumpYardDto.getIndex(), queryJumpYardDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询跳码配置主表列表信息
        List<JumpYard> infoList = dao.selectList(buildQueryWrapper(queryJumpYardDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<JumpYard> srcPageInfo = new PageInfo<>(infoList);

        return JumpYardMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询跳码配置主表条件信息
     *
     * @param queryJumpYardDto 查询跳码配置主表dto
     * @return 查询跳码配置主表条件
     */
    private QueryWrapper<JumpYard> buildQueryWrapper(DataJumpYardQueryDto queryJumpYardDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryJumpYardDto);
    }
}