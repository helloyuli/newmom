package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.QualityCheckSizeAddDto;
import com.cnatii.mom.common.hanger.dto.query.QualityCheckSizeQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityCheckSizeViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.QualityCheckSizeBiz;
import com.cnatii.mom.hanger.dao.QualityCheckSizeDao;
import com.cnatii.mom.hanger.entity.QualityCheckSize;
import com.cnatii.mom.hanger.mapper.QualityCheckSizeMapper;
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
public class QualityCheckSizeBizImpl extends ServiceImpl<QualityCheckSizeDao, QualityCheckSize> implements QualityCheckSizeBiz {

    private final QualityCheckSizeDao dao;

    @Autowired(required = false)
    public QualityCheckSizeBizImpl(QualityCheckSizeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增信息
     *
     * @param addQualityCheckSizeDto 新增信息
     * @return 新增信息
     */
    @Override
    public Boolean add(QualityCheckSizeAddDto addQualityCheckSizeDto) {
        QualityCheckSize info = QualityCheckSizeMapper.INSTANCE.addDto2Entity(addQualityCheckSizeDto);
        if (addQualityCheckSizeDto.getIsAutoFillSpecial() != null && addQualityCheckSizeDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setCheckId(StringUtils.defaultString(info.getCheckId()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setPartName(StringUtils.defaultString(info.getPartName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增信息
     *
     * @param addQualityCheckSizeDtoList 批量新增信息
     * @return 批量新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<QualityCheckSizeAddDto> addQualityCheckSizeDtoList) {
        List<QualityCheckSize> infoList = QualityCheckSizeMapper.INSTANCE.addDtoList2Entity(addQualityCheckSizeDtoList);
        if (addQualityCheckSizeDtoList.get(0).getIsAutoFillSpecial() != null && addQualityCheckSizeDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (QualityCheckSize info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCheckId(StringUtils.defaultString(info.getCheckId()));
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
        QueryWrapper<QualityCheckSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QualityCheckSize::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询 信息
     *
     * @param queryQualityCheckSizeDto 查询dto
     * @return 信息
     */
    @Override
    public QualityCheckSize queryByModel(QualityCheckSizeQueryDto queryQualityCheckSizeDto) {
        QueryWrapper<QualityCheckSize> queryWrapper = buildQueryWrapper(queryQualityCheckSizeDto);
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
    public QualityCheckSize queryById(String id) {
        QueryWrapper<QualityCheckSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QualityCheckSize::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryQualityCheckSizeDto 查询dto
     * @return 列表
     */
    @Override
    public List<QualityCheckSize> queryList(QualityCheckSizeQueryDto queryQualityCheckSizeDto) {

        // 1、查询列表信息
        return dao.selectList(buildQueryWrapper(queryQualityCheckSizeDto));
    }


    /**
     * 分页查询列表
     *
     * @param queryQualityCheckSizeDto 查询dto
     * @return 列表
     */
    @Override
    public PageInfo<QualityCheckSizeViewDto> queryQualityCheckSizePage(QualityCheckSizeQueryDto queryQualityCheckSizeDto) {
        if (queryQualityCheckSizeDto.getIndex() != null && queryQualityCheckSizeDto.getSize() != null) {
            PageHelper.startPage(queryQualityCheckSizeDto.getIndex(), queryQualityCheckSizeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询列表信息
        List<QualityCheckSize> infoList = dao.selectList(buildQueryWrapper(queryQualityCheckSizeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<QualityCheckSize> srcPageInfo = new PageInfo<>(infoList);

        return QualityCheckSizeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryQualityCheckSizeDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<QualityCheckSize> buildQueryWrapper(QualityCheckSizeQueryDto queryQualityCheckSizeDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryQualityCheckSizeDto);
    }
}
