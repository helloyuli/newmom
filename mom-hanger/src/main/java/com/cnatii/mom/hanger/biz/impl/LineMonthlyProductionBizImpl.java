package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.hanger.dto.add.LineMonthlyProductionAddDto;
import com.cnatii.mom.common.hanger.dto.modify.LineMonthlyProductionModifyDto;
import com.cnatii.mom.common.hanger.dto.query.LineMonthlyProductionQueryDto;
import com.cnatii.mom.common.hanger.dto.view.LineMonthlyProductionViewDto;
import com.cnatii.mom.hanger.biz.LineMonthlyProductionBiz;
import com.cnatii.mom.hanger.dao.LineMonthlyProductionDao;
import com.cnatii.mom.hanger.entity.LineMonthlyProduction;
import com.cnatii.mom.hanger.mapper.LineMonthlyProductionMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 吊挂产线月计划产值表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-03-20
 */
@Service
public class LineMonthlyProductionBizImpl extends ServiceImpl<LineMonthlyProductionDao, LineMonthlyProduction> implements LineMonthlyProductionBiz {

    private final LineMonthlyProductionDao dao;

    @Autowired(required = false)
    public LineMonthlyProductionBizImpl(LineMonthlyProductionDao dao) {
        this.dao = dao;
    }


    /**
     * 新增吊挂产线月计划产值表信息
     *
     * @param addLineMonthlyProductionDto 新增吊挂产线月计划产值表信息
     * @return 新增吊挂产线月计划产值表信息
     */
    @Override
    public Boolean add(LineMonthlyProductionAddDto addLineMonthlyProductionDto) {
        LineMonthlyProduction info = LineMonthlyProductionMapper.INSTANCE.addDto2Entity(addLineMonthlyProductionDto);
        if (addLineMonthlyProductionDto.getIsAutoFillSpecial() != null && addLineMonthlyProductionDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addLineMonthlyProductionDto.getIsAutoFill() != null && addLineMonthlyProductionDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增吊挂产线月计划产值表信息
     *
     * @param addLineMonthlyProductionDtoList 批量新增吊挂产线月计划产值表信息
     * @return 批量新增吊挂产线月计划产值表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<LineMonthlyProductionAddDto> addLineMonthlyProductionDtoList) {
        List<LineMonthlyProduction> infoList = LineMonthlyProductionMapper.INSTANCE.addDtoList2Entity(addLineMonthlyProductionDtoList);
        if (addLineMonthlyProductionDtoList.get(0).getIsAutoFill() != null && addLineMonthlyProductionDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addLineMonthlyProductionDtoList.get(0).getIsAutoFillSpecial() != null && addLineMonthlyProductionDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (LineMonthlyProduction info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新吊挂产线月计划产值表信息
     *
     * @param modifyLineMonthlyProductionDto 更新吊挂产线月计划产值表信息
     * @return 更新吊挂产线月计划产值表信息
     */
    @Override
    public Boolean update(LineMonthlyProductionModifyDto modifyLineMonthlyProductionDto) {
        LineMonthlyProduction info = LineMonthlyProductionMapper.INSTANCE.modifyDto2Entity(modifyLineMonthlyProductionDto);
        if (modifyLineMonthlyProductionDto.getIsAutoFillSpecial() != null && modifyLineMonthlyProductionDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyLineMonthlyProductionDto.getIsAutoFill() != null && modifyLineMonthlyProductionDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<LineMonthlyProduction> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(LineMonthlyProduction::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除吊挂产线月计划产值表信息
     *
     * @param id 吊挂产线月计划产值表Id
     * @return 删除吊挂产线月计划产值表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<LineMonthlyProduction> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LineMonthlyProduction::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂产线月计划产值表 信息
     *
     * @param queryLineMonthlyProductionDto 查询吊挂产线月计划产值表dto
     * @return 吊挂产线月计划产值表 信息
     */
    @Override
    public LineMonthlyProduction queryByModel(LineMonthlyProductionQueryDto queryLineMonthlyProductionDto) {
        QueryWrapper<LineMonthlyProduction> queryWrapper = buildQueryWrapper(queryLineMonthlyProductionDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂产线月计划产值表ID查询吊挂产线月计划产值表信息
     *
     * @param id 吊挂产线月计划产值表ID
     * @return 根据吊挂产线月计划产值表ID查询吊挂产线月计划产值表信息
     */
    @Override
    public LineMonthlyProduction queryById(String id) {
        QueryWrapper<LineMonthlyProduction> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LineMonthlyProduction::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂产线月计划产值表列表（不分页）
     *
     * @param queryLineMonthlyProductionDto 查询吊挂产线月计划产值表dto
     * @return 吊挂产线月计划产值表列表
     */
    @Override
    public List<LineMonthlyProduction> queryList(LineMonthlyProductionQueryDto queryLineMonthlyProductionDto) {

        // 1、查询吊挂产线月计划产值表列表信息
        return dao.selectList(buildQueryWrapper(queryLineMonthlyProductionDto));
    }


    /**
     * 分页查询吊挂产线月计划产值表列表
     *
     * @param queryLineMonthlyProductionDto 查询吊挂产线月计划产值表dto
     * @return 吊挂产线月计划产值表列表
     */
    @Override
    public PageInfo<LineMonthlyProductionViewDto> queryLineMonthlyProductionPage(LineMonthlyProductionQueryDto queryLineMonthlyProductionDto) {
        if (queryLineMonthlyProductionDto.getIndex() != null && queryLineMonthlyProductionDto.getSize() != null) {
            PageHelper.startPage(queryLineMonthlyProductionDto.getIndex(), queryLineMonthlyProductionDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂产线月计划产值表列表信息
        List<LineMonthlyProduction> infoList = dao.selectList(buildQueryWrapper(queryLineMonthlyProductionDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<LineMonthlyProduction> srcPageInfo = new PageInfo<>(infoList);

        return LineMonthlyProductionMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询吊挂产线月计划产值表条件信息
     *
     * @param queryLineMonthlyProductionDto 查询吊挂产线月计划产值表dto
     * @return 查询吊挂产线月计划产值表条件
     */
    private QueryWrapper<LineMonthlyProduction> buildQueryWrapper(LineMonthlyProductionQueryDto queryLineMonthlyProductionDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryLineMonthlyProductionDto);
    }
}
