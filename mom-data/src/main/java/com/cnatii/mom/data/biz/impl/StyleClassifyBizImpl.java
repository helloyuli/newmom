package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataStyleClassifyAddDto;
import com.cnatii.mom.common.data.dto.modify.DataStyleClassifyModifyDto;
import com.cnatii.mom.common.data.dto.query.DataStyleClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.StyleClassifyBiz;
import com.cnatii.mom.data.dao.StyleClassifyDao;
import com.cnatii.mom.data.entity.StyleClassify;
import com.cnatii.mom.data.mapper.StyleClassifyMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式分类 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class StyleClassifyBizImpl extends ServiceImpl<StyleClassifyDao, StyleClassify> implements StyleClassifyBiz {

    private final StyleClassifyDao dao;

    @Autowired(required = false)
    public StyleClassifyBizImpl(StyleClassifyDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式分类信息
     *
     * @param addStyleClassifyDto 新增款式分类信息
     * @return 新增款式分类信息
     */
    @Override
    public String add(DataStyleClassifyAddDto addStyleClassifyDto) {
        StyleClassify info = StyleClassifyMapper.INSTANCE.addDto2Entity(addStyleClassifyDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setParentId(StringUtils.defaultString(info.getParentId()));
        info.setWholeCode(StringUtils.defaultString(info.getWholeCode()));
        info.setSource(StringUtils.defaultString(info.getSource()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));


        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增款式分类信息
     *
     * @param addStyleClassifyDtoList 批量新增款式分类信息
     * @return 批量新增款式分类信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataStyleClassifyAddDto> addStyleClassifyDtoList) {
        List<StyleClassify> infoList = StyleClassifyMapper.INSTANCE.addDtoList2Entity(addStyleClassifyDtoList);

        int size = infoList.size();
        int count = 0;
        for (StyleClassify info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setParentId(StringUtils.defaultString(info.getParentId()));
            info.setWholeCode(StringUtils.defaultString(info.getWholeCode()));
            info.setSource(StringUtils.defaultString(info.getSource()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新款式分类信息
     *
     * @param modifyStyleClassifyDto 更新款式分类信息
     * @return 更新款式分类信息
     */
    @Override
    public Boolean update(DataStyleClassifyModifyDto modifyStyleClassifyDto) {
        StyleClassify info = StyleClassifyMapper.INSTANCE.modifyDto2Entity(modifyStyleClassifyDto);


        UpdateWrapper<StyleClassify> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(StyleClassify::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式分类信息
     *
     * @param id 款式分类Id
     * @return 删除款式分类信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<StyleClassify> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StyleClassify::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式分类 信息
     *
     * @param queryStyleClassifyDto 查询款式分类dto
     * @return 款式分类 信息
     */
    @Override
    public StyleClassify queryByModel(DataStyleClassifyQueryDto queryStyleClassifyDto) {
        QueryWrapper<StyleClassify> queryWrapper = buildQueryWrapper(queryStyleClassifyDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式分类ID查询款式分类信息
     *
     * @param id 款式分类ID
     * @return 根据款式分类ID查询款式分类信息
     */
    @Override
    public StyleClassify queryById(String id) {
        QueryWrapper<StyleClassify> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StyleClassify::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式分类列表（不分页）
     *
     * @param queryStyleClassifyDto 查询款式分类dto
     * @return 款式分类列表
     */
    @Override
    public List<StyleClassify> queryList(DataStyleClassifyQueryDto queryStyleClassifyDto) {

        // 1、查询款式分类列表信息
        return dao.selectList(buildQueryWrapper(queryStyleClassifyDto));
    }


    /**
     * 分页查询款式分类列表
     *
     * @param queryStyleClassifyDto 查询款式分类dto
     * @return 款式分类列表
     */
    @Override
    public PageInfo<DataStyleClassifyViewDto> queryStyleClassifyPage(DataStyleClassifyQueryDto queryStyleClassifyDto) {
        if (queryStyleClassifyDto.getIndex() != null && queryStyleClassifyDto.getSize() != null) {
            PageHelper.startPage(queryStyleClassifyDto.getIndex(), queryStyleClassifyDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式分类列表信息
        List<StyleClassify> infoList = dao.selectList(buildQueryWrapper(queryStyleClassifyDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<StyleClassify> srcPageInfo = new PageInfo<>(infoList);

        return StyleClassifyMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式分类条件信息
     *
     * @param queryStyleClassifyDto 查询款式分类dto
     * @return 查询款式分类条件
     */
    private QueryWrapper<StyleClassify> buildQueryWrapper(DataStyleClassifyQueryDto queryStyleClassifyDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryStyleClassifyDto);
    }
}
