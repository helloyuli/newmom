package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.QualityCheckBadAddDto;
import com.cnatii.mom.common.hanger.dto.query.QualityCheckBadQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityCheckBadViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.QualityCheckBadBiz;
import com.cnatii.mom.hanger.dao.QualityCheckBadDao;
import com.cnatii.mom.hanger.entity.QualityCheckBad;
import com.cnatii.mom.hanger.mapper.QualityCheckBadMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-17
 */
@Service
public class QualityCheckBadBizImpl extends ServiceImpl<QualityCheckBadDao, QualityCheckBad> implements QualityCheckBadBiz {

    private final QualityCheckBadDao dao;

    @Autowired(required = false)
    public QualityCheckBadBizImpl(QualityCheckBadDao dao) {
        this.dao = dao;
    }


    /**
     * 新增信息
     *
     * @param addQualityCheckBadDto 新增信息
     * @return 新增信息
     */
    @Override
    public Boolean add(QualityCheckBadAddDto addQualityCheckBadDto) {
        QualityCheckBad info = QualityCheckBadMapper.INSTANCE.addDto2Entity(addQualityCheckBadDto);
        if (addQualityCheckBadDto.getIsAutoFillSpecial() != null && addQualityCheckBadDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setCheckId(StringUtils.defaultString(info.getCheckId()));
        info.setDefectId(StringUtils.defaultString(info.getDefectId()));
        info.setDefectName(StringUtils.defaultString(info.getDefectName()));
        info.setDefectCode(StringUtils.defaultString(info.getDefectCode()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setPartName(StringUtils.defaultString(info.getPartName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增信息
     *
     * @param addQualityCheckBadDtoList 批量新增信息
     * @return 批量新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<QualityCheckBadAddDto> addQualityCheckBadDtoList) {
        List<QualityCheckBad> infoList = QualityCheckBadMapper.INSTANCE.addDtoList2Entity(addQualityCheckBadDtoList);
        if (addQualityCheckBadDtoList.get(0).getIsAutoFillSpecial() != null && addQualityCheckBadDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (QualityCheckBad info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCheckId(StringUtils.defaultString(info.getCheckId()));
            info.setDefectId(StringUtils.defaultString(info.getDefectId()));
            info.setDefectName(StringUtils.defaultString(info.getDefectName()));
            info.setDefectCode(StringUtils.defaultString(info.getDefectCode()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setPartName(StringUtils.defaultString(info.getPartName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<QualityCheckBad> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QualityCheckBad::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询 信息
     *
     * @param queryQualityCheckBadDto 查询dto
     * @return 信息
     */
    @Override
    public QualityCheckBad queryByModel(QualityCheckBadQueryDto queryQualityCheckBadDto) {
        QueryWrapper<QualityCheckBad> queryWrapper = buildQueryWrapper(queryQualityCheckBadDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    @Override
    public QualityCheckBad queryById(String id) {
        QueryWrapper<QualityCheckBad> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QualityCheckBad::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryQualityCheckBadDto 查询dto
     * @return 列表
     */
    @Override
    public List<QualityCheckBad> queryList(QualityCheckBadQueryDto queryQualityCheckBadDto) {

        // 1、查询列表信息
        return dao.selectList(buildQueryWrapper(queryQualityCheckBadDto));
    }


    /**
     * 分页查询列表
     *
     * @param queryQualityCheckBadDto 查询dto
     * @return 列表
     */
    @Override
    public PageInfo<QualityCheckBadViewDto> queryQualityCheckBadPage(QualityCheckBadQueryDto queryQualityCheckBadDto) {
        if (queryQualityCheckBadDto.getIndex() != null && queryQualityCheckBadDto.getSize() != null) {
            PageHelper.startPage(queryQualityCheckBadDto.getIndex(), queryQualityCheckBadDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询列表信息
        List<QualityCheckBad> infoList = dao.selectList(buildQueryWrapper(queryQualityCheckBadDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<QualityCheckBad> srcPageInfo = new PageInfo<>(infoList);

        return QualityCheckBadMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryQualityCheckBadDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<QualityCheckBad> buildQueryWrapper(QualityCheckBadQueryDto queryQualityCheckBadDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryQualityCheckBadDto);
    }
}
