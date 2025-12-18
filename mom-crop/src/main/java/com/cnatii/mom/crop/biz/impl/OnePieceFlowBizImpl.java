package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.OnePieceFlowAddDto;
import com.cnatii.mom.common.crop.dto.modify.OnePieceFlowModifyDto;
import com.cnatii.mom.common.crop.dto.query.OnePieceFlowQueryDto;
import com.cnatii.mom.common.crop.dto.view.OnePieceFlowViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.OnePieceFlowBiz;
import com.cnatii.mom.crop.dao.OnePieceFlowDao;
import com.cnatii.mom.crop.entity.OnePieceFlow;
import com.cnatii.mom.crop.mapper.OnePieceFlowMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 单件流 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-10-17
 */
@Service
public class OnePieceFlowBizImpl extends ServiceImpl<OnePieceFlowDao, OnePieceFlow> implements OnePieceFlowBiz {

    private final OnePieceFlowDao dao;

    @Autowired(required = false)
    public OnePieceFlowBizImpl(OnePieceFlowDao dao) {
        this.dao = dao;
    }


    /**
     * 新增单件流信息
     *
     * @param addOnePieceFlowDto 新增单件流信息
     * @return 新增单件流信息
     */
    @Override
    public Boolean add(OnePieceFlowAddDto addOnePieceFlowDto) {
        OnePieceFlow info = OnePieceFlowMapper.INSTANCE.addDto2Entity(addOnePieceFlowDto);

        info.setId(StringUtils.defaultString(info.getId()));

        info.setInstructFormPrintId(StringUtils.defaultString(info.getInstructFormPrintId()));
        info.setCode(StringUtils.defaultString(info.getCode()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增单件流信息
     *
     * @param addOnePieceFlowDtoList 批量新增单件流信息
     * @return 批量新增单件流信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<OnePieceFlowAddDto> addOnePieceFlowDtoList) {
        List<OnePieceFlow> infoList = OnePieceFlowMapper.INSTANCE.addDtoList2Entity(addOnePieceFlowDtoList);

        int size = infoList.size();
        int count = 0;
        for (OnePieceFlow info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));

            info.setInstructFormPrintId(StringUtils.defaultString(info.getInstructFormPrintId()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新单件流信息
     *
     * @param modifyOnePieceFlowDto 更新单件流信息
     * @return 更新单件流信息
     */
    @Override
    public Boolean update(OnePieceFlowModifyDto modifyOnePieceFlowDto) {
        OnePieceFlow info = OnePieceFlowMapper.INSTANCE.modifyDto2Entity(modifyOnePieceFlowDto);

        UpdateWrapper<OnePieceFlow> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(OnePieceFlow::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除单件流信息
     *
     * @param id 单件流Id
     * @return 删除单件流信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<OnePieceFlow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OnePieceFlow::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询单件流 信息
     *
     * @param queryOnePieceFlowDto 查询单件流dto
     * @return 单件流 信息
     */
    @Override
    public OnePieceFlow queryByModel(OnePieceFlowQueryDto queryOnePieceFlowDto) {
        QueryWrapper<OnePieceFlow> queryWrapper = buildQueryWrapper(queryOnePieceFlowDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据单件流ID查询单件流信息
     *
     * @param id 单件流ID
     * @return 根据单件流ID查询单件流信息
     */
    @Override
    public OnePieceFlow queryById(String id) {
        QueryWrapper<OnePieceFlow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OnePieceFlow::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询单件流列表（不分页）
     *
     * @param queryOnePieceFlowDto 查询单件流dto
     * @return 单件流列表
     */
    @Override
    public List<OnePieceFlow> queryList(OnePieceFlowQueryDto queryOnePieceFlowDto) {

        // 1、查询单件流列表信息
        return dao.selectList(buildQueryWrapper(queryOnePieceFlowDto));
    }


    /**
     * 分页查询单件流列表
     *
     * @param queryOnePieceFlowDto 查询单件流dto
     * @return 单件流列表
     */
    @Override
    public PageInfo<OnePieceFlowViewDto> queryOnePieceFlowPage(OnePieceFlowQueryDto queryOnePieceFlowDto) {
        if (queryOnePieceFlowDto.getIndex() != null && queryOnePieceFlowDto.getSize() != null) {
            PageHelper.startPage(queryOnePieceFlowDto.getIndex(), queryOnePieceFlowDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询单件流列表信息
        List<OnePieceFlow> infoList = dao.selectList(buildQueryWrapper(queryOnePieceFlowDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OnePieceFlow> srcPageInfo = new PageInfo<>(infoList);

        return OnePieceFlowMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询单件流条件信息
     *
     * @param queryOnePieceFlowDto 查询单件流dto
     * @return 查询单件流条件
     */
    private QueryWrapper<OnePieceFlow> buildQueryWrapper(OnePieceFlowQueryDto queryOnePieceFlowDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryOnePieceFlowDto);
    }
}
