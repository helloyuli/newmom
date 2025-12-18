package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.AssessedEfficiencyAddDto;
import com.cnatii.mom.common.report.dto.modify.AssessedEfficiencyModifyDto;
import com.cnatii.mom.common.report.dto.query.AssessedEfficiencyQueryDto;
import com.cnatii.mom.common.report.dto.view.AssessedEfficiencyViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.AssessedEfficiencyBiz;
import com.cnatii.mom.report.dao.AssessedEfficiencyDao;
import com.cnatii.mom.report.entity.AssessedEfficiency;
import com.cnatii.mom.report.mapper.AssessedEfficiencyMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 核定效率维护表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-08-22
 */
@Service
public class AssessedEfficiencyBizImpl extends ServiceImpl<AssessedEfficiencyDao, AssessedEfficiency> implements AssessedEfficiencyBiz {

    private final AssessedEfficiencyDao dao;

    @Autowired(required = false)
    public AssessedEfficiencyBizImpl(AssessedEfficiencyDao dao) {
        this.dao = dao;
    }


    /**
     * 新增吊挂返修处理统计表信息
     *
     * @param addAssessedEfficiencyDto 新增吊挂返修处理统计表信息
     * @return 新增吊挂返修处理统计表信息
     */
    @Override
    public Boolean add(AssessedEfficiencyAddDto addAssessedEfficiencyDto) {
        AssessedEfficiency info = AssessedEfficiencyMapper.INSTANCE.addDto2Entity(addAssessedEfficiencyDto);
        if (addAssessedEfficiencyDto.getIsAutoFillSpecial() != null && addAssessedEfficiencyDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addAssessedEfficiencyDto.getIsAutoFill() != null && addAssessedEfficiencyDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setQuarterCode(StringUtils.defaultString(info.getQuarterCode()));
        info.setQuarterName(StringUtils.defaultString(info.getQuarterName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增吊挂返修处理统计表信息
     *
     * @param addAssessedEfficiencyDtoList 批量新增吊挂返修处理统计表信息
     * @return 批量新增吊挂返修处理统计表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AssessedEfficiencyAddDto> addAssessedEfficiencyDtoList) {
        List<AssessedEfficiency> infoList = AssessedEfficiencyMapper.INSTANCE.addDtoList2Entity(addAssessedEfficiencyDtoList);
        if (addAssessedEfficiencyDtoList.get(0).getIsAutoFill() != null && addAssessedEfficiencyDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addAssessedEfficiencyDtoList.get(0).getIsAutoFillSpecial() != null && addAssessedEfficiencyDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (AssessedEfficiency info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setQuarterCode(StringUtils.defaultString(info.getQuarterCode()));
            info.setQuarterName(StringUtils.defaultString(info.getQuarterName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新吊挂返修处理统计表信息
     *
     * @param modifyAssessedEfficiencyDto 更新吊挂返修处理统计表信息
     * @return 更新吊挂返修处理统计表信息
     */
    @Override
    public Boolean update(AssessedEfficiencyModifyDto modifyAssessedEfficiencyDto) {
        AssessedEfficiency info = AssessedEfficiencyMapper.INSTANCE.modifyDto2Entity(modifyAssessedEfficiencyDto);
        if (modifyAssessedEfficiencyDto.getIsAutoFillSpecial() != null && modifyAssessedEfficiencyDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyAssessedEfficiencyDto.getIsAutoFill() != null && modifyAssessedEfficiencyDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<AssessedEfficiency> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(AssessedEfficiency::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除吊挂返修处理统计表信息
     *
     * @param id 吊挂返修处理统计表Id
     * @return 删除吊挂返修处理统计表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<AssessedEfficiency> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AssessedEfficiency::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂返修处理统计表 信息
     *
     * @param queryAssessedEfficiencyDto 查询吊挂返修处理统计表dto
     * @return 吊挂返修处理统计表 信息
     */
    @Override
    public AssessedEfficiency queryByModel(AssessedEfficiencyQueryDto queryAssessedEfficiencyDto) {
        QueryWrapper<AssessedEfficiency> queryWrapper = buildQueryWrapper(queryAssessedEfficiencyDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂返修处理统计表ID查询吊挂返修处理统计表信息
     *
     * @param id 吊挂返修处理统计表ID
     * @return 根据吊挂返修处理统计表ID查询吊挂返修处理统计表信息
     */
    @Override
    public AssessedEfficiency queryById(String id) {
        QueryWrapper<AssessedEfficiency> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AssessedEfficiency::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂返修处理统计表列表（不分页）
     *
     * @param queryAssessedEfficiencyDto 查询吊挂返修处理统计表dto
     * @return 吊挂返修处理统计表列表
     */
    @Override
    public List<AssessedEfficiency> queryList(AssessedEfficiencyQueryDto queryAssessedEfficiencyDto) {

        // 1、查询吊挂返修处理统计表列表信息
        return dao.selectList(buildQueryWrapper(queryAssessedEfficiencyDto));
    }


    /**
     * 分页查询吊挂返修处理统计表列表
     *
     * @param queryAssessedEfficiencyDto 查询吊挂返修处理统计表dto
     * @return 吊挂返修处理统计表列表
     */
    @Override
    public PageInfo<AssessedEfficiencyViewDto> queryAssessedEfficiencyPage(AssessedEfficiencyQueryDto queryAssessedEfficiencyDto) {
        if (queryAssessedEfficiencyDto.getIndex() != null && queryAssessedEfficiencyDto.getSize() != null) {
            PageHelper.startPage(queryAssessedEfficiencyDto.getIndex(), queryAssessedEfficiencyDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂返修处理统计表列表信息
        List<AssessedEfficiency> infoList = dao.selectList(buildQueryWrapper(queryAssessedEfficiencyDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<AssessedEfficiency> srcPageInfo = new PageInfo<>(infoList);

        return AssessedEfficiencyMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<AssessedEfficiency> buildQueryWrapper(AssessedEfficiencyQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
