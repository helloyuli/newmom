package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.ModelPriceStatisticsAddDto;
import com.cnatii.mom.common.report.dto.modify.ModelPriceStatisticsModifyDto;
import com.cnatii.mom.common.report.dto.query.ModelPriceStatisticsQueryDto;
import com.cnatii.mom.common.report.dto.view.ModelPriceStatisticsViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.ModelPriceStatisticsBiz;
import com.cnatii.mom.report.dao.ModelPriceStatisticsDao;
import com.cnatii.mom.report.entity.ModelPriceStatistics;
import com.cnatii.mom.report.mapper.ModelPriceStatisticsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 货号工价统计表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Service
public class ModelPriceStatisticsBizImpl extends ServiceImpl<ModelPriceStatisticsDao, ModelPriceStatistics> implements ModelPriceStatisticsBiz {

    private final ModelPriceStatisticsDao dao;

    @Autowired(required = false)
    public ModelPriceStatisticsBizImpl(ModelPriceStatisticsDao dao) {
        this.dao = dao;
    }


    /**
     * 新增货号工价统计表信息
     *
     * @param addModelPriceStatisticsDto 新增货号工价统计表信息
     * @return 新增货号工价统计表信息
     */
    @Override
    public Boolean add(ModelPriceStatisticsAddDto addModelPriceStatisticsDto) {
        ModelPriceStatistics info = ModelPriceStatisticsMapper.INSTANCE.addDto2Entity(addModelPriceStatisticsDto);
        if (addModelPriceStatisticsDto.getIsAutoFillSpecial() != null && addModelPriceStatisticsDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelPriceStatisticsDto.getIsAutoFill() != null && addModelPriceStatisticsDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMonth(StringUtils.defaultString(info.getMonth()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColorDetail(StringUtils.defaultString(info.getColorDetail()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增货号工价统计表信息
     *
     * @param addModelPriceStatisticsDtoList 批量新增货号工价统计表信息
     * @return 批量新增货号工价统计表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelPriceStatisticsAddDto> addModelPriceStatisticsDtoList) {
        List<ModelPriceStatistics> infoList = ModelPriceStatisticsMapper.INSTANCE.addDtoList2Entity(addModelPriceStatisticsDtoList);
        if (addModelPriceStatisticsDtoList.get(0).getIsAutoFill() != null && addModelPriceStatisticsDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelPriceStatisticsDtoList.get(0).getIsAutoFillSpecial() != null && addModelPriceStatisticsDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelPriceStatistics info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMonth(StringUtils.defaultString(info.getMonth()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColorDetail(StringUtils.defaultString(info.getColorDetail()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新货号工价统计表信息
     *
     * @param modifyModelPriceStatisticsDto 更新货号工价统计表信息
     * @return 更新货号工价统计表信息
     */
    @Override
    public Boolean update(ModelPriceStatisticsModifyDto modifyModelPriceStatisticsDto) {
        ModelPriceStatistics info = ModelPriceStatisticsMapper.INSTANCE.modifyDto2Entity(modifyModelPriceStatisticsDto);
        if (modifyModelPriceStatisticsDto.getIsAutoFillSpecial() != null && modifyModelPriceStatisticsDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelPriceStatisticsDto.getIsAutoFill() != null && modifyModelPriceStatisticsDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelPriceStatistics> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelPriceStatistics::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除货号工价统计表信息
     *
     * @param id 货号工价统计表Id
     * @return 删除货号工价统计表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelPriceStatistics> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelPriceStatistics::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询货号工价统计表 信息
     *
     * @param queryModelPriceStatisticsDto 查询货号工价统计表dto
     * @return 货号工价统计表 信息
     */
    @Override
    public ModelPriceStatistics queryByModel(ModelPriceStatisticsQueryDto queryModelPriceStatisticsDto) {
        QueryWrapper<ModelPriceStatistics> queryWrapper = buildQueryWrapper(queryModelPriceStatisticsDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据货号工价统计表ID查询货号工价统计表信息
     *
     * @param id 货号工价统计表ID
     * @return 根据货号工价统计表ID查询货号工价统计表信息
     */
    @Override
    public ModelPriceStatistics queryById(String id) {
        QueryWrapper<ModelPriceStatistics> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelPriceStatistics::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询货号工价统计表列表（不分页）
     *
     * @param queryModelPriceStatisticsDto 查询货号工价统计表dto
     * @return 货号工价统计表列表
     */
    @Override
    public List<ModelPriceStatistics> queryList(ModelPriceStatisticsQueryDto queryModelPriceStatisticsDto) {

        // 1、查询货号工价统计表列表信息
        return dao.selectList(buildQueryWrapper(queryModelPriceStatisticsDto));
    }


    /**
     * 分页查询货号工价统计表列表
     *
     * @param queryModelPriceStatisticsDto 查询货号工价统计表dto
     * @return 货号工价统计表列表
     */
    @Override
    public PageInfo<ModelPriceStatisticsViewDto> queryModelPriceStatisticsPage(ModelPriceStatisticsQueryDto queryModelPriceStatisticsDto) {
        if (queryModelPriceStatisticsDto.getIndex() != null && queryModelPriceStatisticsDto.getSize() != null) {
            PageHelper.startPage(queryModelPriceStatisticsDto.getIndex(), queryModelPriceStatisticsDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询货号工价统计表列表信息
        List<ModelPriceStatistics> infoList = dao.selectList(buildQueryWrapper(queryModelPriceStatisticsDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelPriceStatistics> srcPageInfo = new PageInfo<>(infoList);

        return ModelPriceStatisticsMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<ModelPriceStatistics> buildQueryWrapper(ModelPriceStatisticsQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
