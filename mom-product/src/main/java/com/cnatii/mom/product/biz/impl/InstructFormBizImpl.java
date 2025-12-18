package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.InstructFormAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructFormModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructFormQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormViewDto;
import com.cnatii.mom.product.biz.InstructFormBiz;
import com.cnatii.mom.product.dao.InstructFormDao;
import com.cnatii.mom.product.entity.InstructForm;
import com.cnatii.mom.product.mapper.InstructFormMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工作指令单表 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class InstructFormBizImpl extends ServiceImpl<InstructFormDao, InstructForm> implements InstructFormBiz {

    private final InstructFormDao dao;

    @Autowired(required = false)
    public InstructFormBizImpl(InstructFormDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工作指令单表信息
     *
     * @param addInstructFormDto 新增工作指令单表信息
     * @return 新增工作指令单表信息
     */
    @Override
    public String add(InstructFormAddDto addInstructFormDto) {
        InstructForm info = InstructFormMapper.INSTANCE.addDto2Entity(addInstructFormDto);

        info.setId(StringUtils.defaultString(info.getId()));

        info.setStyleId(StringUtils.defaultString(info.getStyleId()));
        info.setClothSeed(StringUtils.defaultString(info.getClothSeed()));
        info.setInstructFormCode(StringUtils.defaultString(info.getInstructFormCode()));
        dao.insert(info);
        return info.getId();
    }


    /**
     * 批量新增工作指令单表信息
     *
     * @param addInstructFormDtoList 批量新增工作指令单表信息
     * @return 批量新增工作指令单表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructFormAddDto> addInstructFormDtoList) {
        List<InstructForm> infoList = InstructFormMapper.INSTANCE.addDtoList2Entity(addInstructFormDtoList);
        LocalDateTime now = LocalDateTime.now();

        int size = infoList.size();
        int count = 0;
        for (InstructForm info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));

            info.setStyleId(StringUtils.defaultString(info.getStyleId()));
            info.setClothSeed(StringUtils.defaultString(info.getClothSeed()));
            info.setInstructFormCode(StringUtils.defaultString(info.getInstructFormCode()));
            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新工作指令单表信息
     *
     * @param modifyInstructFormDto 更新工作指令单表信息
     * @return 更新工作指令单表信息
     */
    @Override
    public Boolean update(InstructFormModifyDto modifyInstructFormDto) {
        InstructForm info = InstructFormMapper.INSTANCE.modifyDto2Entity(modifyInstructFormDto);


        UpdateWrapper<InstructForm> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructForm::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }

    @Override
    public Boolean updateStatus(InstructFormModifyDto modifyInstructFormDto) {
        InstructForm info = InstructForm.builder().id(modifyInstructFormDto.getId()).status(modifyInstructFormDto.getStatus()).build();
        UpdateWrapper<InstructForm> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructForm::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工作指令单表信息
     *
     * @param id 工作指令单表Id
     * @return 删除工作指令单表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructForm> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructForm::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工作指令单表 信息
     *
     * @param queryInstructFormDto 查询工作指令单表dto
     * @return 工作指令单表 信息
     */
    @Override
    public InstructForm queryByModel(InstructFormQueryDto queryInstructFormDto) {
        QueryWrapper<InstructForm> queryWrapper = buildQueryWrapper(queryInstructFormDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工作指令单表ID查询工作指令单表信息
     *
     * @param id 工作指令单表ID
     * @return 根据工作指令单表ID查询工作指令单表信息
     */
    @Override
    public InstructForm queryById(String id) {
        QueryWrapper<InstructForm> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructForm::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工作指令单表列表（不分页）
     *
     * @param queryInstructFormDto 查询工作指令单表dto
     * @return 工作指令单表列表
     */
    @Override
    public List<InstructForm> queryList(InstructFormQueryDto queryInstructFormDto) {

        // 1、查询工作指令单表列表信息
        return dao.selectList(buildQueryWrapper(queryInstructFormDto));
    }

    @Override
    public List<InstructForm> queryInstructForm(InstructFormQueryDto queryInstructFormDto) {
        List<InstructForm> infoList = dao.selectList(buildQueryWrapper(queryInstructFormDto));
        return infoList;
    }


    /**
     * 分页查询工作指令单表列表
     *
     * @param queryInstructFormDto 查询工作指令单表dto
     * @return 工作指令单表列表
     */
    @Override
    public PageInfo<InstructFormViewDto> queryInstructFormPage(InstructFormQueryDto queryInstructFormDto) {
        if (queryInstructFormDto.getIndex() != null && queryInstructFormDto.getSize() != null) {
            PageHelper.startPage(queryInstructFormDto.getIndex(), queryInstructFormDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工作指令单表列表信息
        List<InstructForm> infoList = dao.selectList(buildQueryWrapper(queryInstructFormDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }


        PageInfo<InstructForm> srcPageInfo = new PageInfo<>(infoList);

        return InstructFormMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工作指令单表条件信息
     *
     * @param queryInstructFormDto 查询工作指令单表dto
     * @return 查询工作指令单表条件
     */
    private QueryWrapper<InstructForm> buildQueryWrapper(InstructFormQueryDto queryInstructFormDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryInstructFormDto);
    }
}
