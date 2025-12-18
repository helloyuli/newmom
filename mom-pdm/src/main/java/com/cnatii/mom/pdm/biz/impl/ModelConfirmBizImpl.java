package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelConfirmAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelConfirmModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelConfirmQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelConfirmViewDto;
import com.cnatii.mom.pdm.biz.ModelConfirmBiz;
import com.cnatii.mom.pdm.dao.ModelConfirmDao;
import com.cnatii.mom.pdm.entity.ModelConfirm;
import com.cnatii.mom.pdm.mapper.ModelConfirmMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式确认状态 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-27
 */
@Service
public class ModelConfirmBizImpl extends ServiceImpl<ModelConfirmDao, ModelConfirm> implements ModelConfirmBiz {

    private final ModelConfirmDao dao;

    @Autowired(required = false)
    public ModelConfirmBizImpl(ModelConfirmDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式确认状态信息
     *
     * @param addModelConfirmDto 新增款式确认状态信息
     * @return 新增款式确认状态信息
     */
    @Override
    public Boolean add(ModelConfirmAddDto addModelConfirmDto) {
        ModelConfirm info = ModelConfirmMapper.INSTANCE.addDto2Entity(addModelConfirmDto);
        if (addModelConfirmDto.getIsAutoFillSpecial() != null && addModelConfirmDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelConfirmDto.getIsAutoFill() != null && addModelConfirmDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式确认状态信息
     *
     * @param addModelConfirmDtoList 批量新增款式确认状态信息
     * @return 批量新增款式确认状态信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelConfirmAddDto> addModelConfirmDtoList) {
        List<ModelConfirm> infoList = ModelConfirmMapper.INSTANCE.addDtoList2Entity(addModelConfirmDtoList);
        if (addModelConfirmDtoList.get(0).getIsAutoFill() != null && addModelConfirmDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelConfirmDtoList.get(0).getIsAutoFillSpecial() != null && addModelConfirmDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelConfirm info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式确认状态信息
     *
     * @param modifyModelConfirmDto 更新款式确认状态信息
     * @return 更新款式确认状态信息
     */
    @Override
    public Boolean update(ModelConfirmModifyDto modifyModelConfirmDto) {
        ModelConfirm info = ModelConfirmMapper.INSTANCE.modifyDto2Entity(modifyModelConfirmDto);
        if (modifyModelConfirmDto.getIsAutoFillSpecial() != null && modifyModelConfirmDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelConfirmDto.getIsAutoFill() != null && modifyModelConfirmDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelConfirm> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelConfirm::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式确认状态信息
     *
     * @param id 款式确认状态Id
     * @return 删除款式确认状态信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelConfirm> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelConfirm::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式确认状态 信息
     *
     * @param queryModelConfirmDto 查询款式确认状态dto
     * @return 款式确认状态 信息
     */
    @Override
    public ModelConfirm queryByModel(ModelConfirmQueryDto queryModelConfirmDto) {
        QueryWrapper<ModelConfirm> queryWrapper = buildQueryWrapper(queryModelConfirmDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式确认状态ID查询款式确认状态信息
     *
     * @param id 款式确认状态ID
     * @return 根据款式确认状态ID查询款式确认状态信息
     */
    @Override
    public ModelConfirm queryById(String id) {
        QueryWrapper<ModelConfirm> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelConfirm::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式确认状态列表（不分页）
     *
     * @param queryModelConfirmDto 查询款式确认状态dto
     * @return 款式确认状态列表
     */
    @Override
    public List<ModelConfirm> queryList(ModelConfirmQueryDto queryModelConfirmDto) {

        // 1、查询款式确认状态列表信息
        return dao.selectList(buildQueryWrapper(queryModelConfirmDto));
    }


    /**
     * 分页查询款式确认状态列表
     *
     * @param queryModelConfirmDto 查询款式确认状态dto
     * @return 款式确认状态列表
     */
    @Override
    public PageInfo<ModelConfirmViewDto> queryModelConfirmPage(ModelConfirmQueryDto queryModelConfirmDto) {
        if (queryModelConfirmDto.getIndex() != null && queryModelConfirmDto.getSize() != null) {
            PageHelper.startPage(queryModelConfirmDto.getIndex(), queryModelConfirmDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式确认状态列表信息
        List<ModelConfirm> infoList = dao.selectList(buildQueryWrapper(queryModelConfirmDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelConfirm> srcPageInfo = new PageInfo<>(infoList);

        return ModelConfirmMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式确认状态条件信息
     *
     * @param queryModelConfirmDto 查询款式确认状态dto
     * @return 查询款式确认状态条件
     */
    private QueryWrapper<ModelConfirm> buildQueryWrapper(ModelConfirmQueryDto queryModelConfirmDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryModelConfirmDto);
    }
}
