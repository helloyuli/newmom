package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.QualityTestTypeAddDto;
import com.cnatii.mom.common.crop.dto.modify.QualityTestTypeModifyDto;
import com.cnatii.mom.common.crop.dto.query.QualityTestTypeQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestTypeViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.QualityTestTypeBiz;
import com.cnatii.mom.crop.dao.QualityTestTypeDao;
import com.cnatii.mom.crop.entity.QualityTestType;
import com.cnatii.mom.crop.mapper.QualityTestTypeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 质检分类 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@Service
public class QualityTestTypeBizImpl extends ServiceImpl<QualityTestTypeDao, QualityTestType> implements QualityTestTypeBiz {

    private final QualityTestTypeDao dao;

    @Autowired(required = false)
    public QualityTestTypeBizImpl(QualityTestTypeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增质检分类信息
     *
     * @param addQualityTestTypeDto 新增质检分类信息
     * @return 新增质检分类信息
     */
    @Override
    public Boolean add(QualityTestTypeAddDto addQualityTestTypeDto) {
        QualityTestType info = QualityTestTypeMapper.INSTANCE.addDto2Entity(addQualityTestTypeDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增质检分类信息
     *
     * @param addQualityTestTypeDtoList 批量新增质检分类信息
     * @return 批量新增质检分类信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<QualityTestTypeAddDto> addQualityTestTypeDtoList) {
        List<QualityTestType> infoList = QualityTestTypeMapper.INSTANCE.addDtoList2Entity(addQualityTestTypeDtoList);

        int size = infoList.size();
        int count = 0;
        for (QualityTestType info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新质检分类信息
     *
     * @param modifyQualityTestTypeDto 更新质检分类信息
     * @return 更新质检分类信息
     */
    @Override
    public Boolean update(QualityTestTypeModifyDto modifyQualityTestTypeDto) {
        QualityTestType info = QualityTestTypeMapper.INSTANCE.modifyDto2Entity(modifyQualityTestTypeDto);

        UpdateWrapper<QualityTestType> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(QualityTestType::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除质检分类信息
     *
     * @param id 质检分类Id
     * @return 删除质检分类信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<QualityTestType> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QualityTestType::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询质检分类 信息
     *
     * @param queryQualityTestTypeDto 查询质检分类dto
     * @return 质检分类 信息
     */
    @Override
    public QualityTestType queryByModel(QualityTestTypeQueryDto queryQualityTestTypeDto) {
        QueryWrapper<QualityTestType> queryWrapper = buildQueryWrapper(queryQualityTestTypeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据质检分类ID查询质检分类信息
     *
     * @param id 质检分类ID
     * @return 根据质检分类ID查询质检分类信息
     */
    @Override
    public QualityTestType queryById(String id) {
        QueryWrapper<QualityTestType> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QualityTestType::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询质检分类列表（不分页）
     *
     * @param queryQualityTestTypeDto 查询质检分类dto
     * @return 质检分类列表
     */
    @Override
    public List<QualityTestType> queryList(QualityTestTypeQueryDto queryQualityTestTypeDto) {

        // 1、查询质检分类列表信息
        return dao.selectList(buildQueryWrapper(queryQualityTestTypeDto));
    }


    /**
     * 分页查询质检分类列表
     *
     * @param queryQualityTestTypeDto 查询质检分类dto
     * @return 质检分类列表
     */
    @Override
    public PageInfo<QualityTestTypeViewDto> queryQualityTestTypePage(QualityTestTypeQueryDto queryQualityTestTypeDto) {
        if (queryQualityTestTypeDto.getIndex() != null && queryQualityTestTypeDto.getSize() != null) {
            PageHelper.startPage(queryQualityTestTypeDto.getIndex(), queryQualityTestTypeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询质检分类列表信息
        List<QualityTestType> infoList = dao.selectList(buildQueryWrapper(queryQualityTestTypeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<QualityTestType> srcPageInfo = new PageInfo<>(infoList);

        return QualityTestTypeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询质检分类条件信息
     *
     * @param queryQualityTestTypeDto 查询质检分类dto
     * @return 查询质检分类条件
     */
    private QueryWrapper<QualityTestType> buildQueryWrapper(QualityTestTypeQueryDto queryQualityTestTypeDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryQualityTestTypeDto);
    }
}
