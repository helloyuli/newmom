package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.QualityCheckAddDto;
import com.cnatii.mom.common.hanger.dto.modify.QualityCheckModifyDto;
import com.cnatii.mom.common.hanger.dto.query.QualityCheckQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityCheckViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.QualityCheckBiz;
import com.cnatii.mom.hanger.dao.QualityCheckDao;
import com.cnatii.mom.hanger.entity.QualityCheck;
import com.cnatii.mom.hanger.mapper.QualityCheckMapper;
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
public class QualityCheckBizImpl extends ServiceImpl<QualityCheckDao, QualityCheck> implements QualityCheckBiz {

    private final QualityCheckDao dao;

    @Autowired(required = false)
    public QualityCheckBizImpl(QualityCheckDao dao) {
        this.dao = dao;
    }


    /**
     * 新增信息
     *
     * @param addQualityCheckDto 新增信息
     * @return 新增信息
     */
    @Override
    public QualityCheck add(QualityCheckAddDto addQualityCheckDto) {
        QualityCheck info = QualityCheckMapper.INSTANCE.addDto2Entity(addQualityCheckDto);
        if (addQualityCheckDto.getIsAutoFillSpecial() != null && addQualityCheckDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setBillNo(StringUtils.defaultString(info.getBillNo()));
        info.setWorkShopId(StringUtils.defaultString(info.getWorkShopId()));
        info.setWorkShopName(StringUtils.defaultString(info.getWorkShopName()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));
        dao.insert(info);
        return info;
    }


    /**
     * 批量新增信息
     *
     * @param addQualityCheckDtoList 批量新增信息
     * @return 批量新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<QualityCheckAddDto> addQualityCheckDtoList) {
        List<QualityCheck> infoList = QualityCheckMapper.INSTANCE.addDtoList2Entity(addQualityCheckDtoList);
        if (addQualityCheckDtoList.get(0).getIsAutoFillSpecial() != null && addQualityCheckDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (QualityCheck info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setBillNo(StringUtils.defaultString(info.getBillNo()));
            info.setWorkShopId(StringUtils.defaultString(info.getWorkShopId()));
            info.setWorkShopName(StringUtils.defaultString(info.getWorkShopName()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新信息
     *
     * @param modifyQualityCheckDto 更新信息
     * @return 更新信息
     */
    @Override
    public Boolean update(QualityCheckModifyDto modifyQualityCheckDto) {
        QualityCheck info = QualityCheckMapper.INSTANCE.modifyDto2Entity(modifyQualityCheckDto);
        if (modifyQualityCheckDto.getIsAutoFillSpecial() != null && modifyQualityCheckDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyQualityCheckDto.getIsAutoFill() != null && modifyQualityCheckDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<QualityCheck> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(QualityCheck::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<QualityCheck> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QualityCheck::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询 信息
     *
     * @param queryQualityCheckDto 查询dto
     * @return 信息
     */
    @Override
    public QualityCheck queryByModel(QualityCheckQueryDto queryQualityCheckDto) {
        QueryWrapper<QualityCheck> queryWrapper = buildQueryWrapper(queryQualityCheckDto);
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
    public QualityCheck queryById(String id) {
        QueryWrapper<QualityCheck> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QualityCheck::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryQualityCheckDto 查询dto
     * @return 列表
     */
    @Override
    public List<QualityCheck> queryList(QualityCheckQueryDto queryQualityCheckDto) {

        // 1、查询列表信息
        return dao.selectList(buildQueryWrapper(queryQualityCheckDto));
    }


    /**
     * 分页查询列表
     *
     * @param queryQualityCheckDto 查询dto
     * @return 列表
     */
    @Override
    public PageInfo<QualityCheckViewDto> queryQualityCheckPage(QualityCheckQueryDto queryQualityCheckDto) {
        if (queryQualityCheckDto.getIndex() != null && queryQualityCheckDto.getSize() != null) {
            PageHelper.startPage(queryQualityCheckDto.getIndex(), queryQualityCheckDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询列表信息
        List<QualityCheck> infoList = dao.selectList(buildQueryWrapper(queryQualityCheckDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<QualityCheck> srcPageInfo = new PageInfo<>(infoList);

        return QualityCheckMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryQualityCheckDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<QualityCheck> buildQueryWrapper(QualityCheckQueryDto queryQualityCheckDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryQualityCheckDto);
    }
}
