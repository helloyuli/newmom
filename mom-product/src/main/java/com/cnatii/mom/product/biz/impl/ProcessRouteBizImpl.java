package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.query.DevelopCalendarQueryDto;
import com.cnatii.mom.common.product.dto.add.ProcessRouteAddDto;
import com.cnatii.mom.common.product.dto.modify.ProcessRouteModifyDto;
import com.cnatii.mom.common.product.dto.query.ProcessRouteQueryDto;
import com.cnatii.mom.common.product.dto.view.ProcessRouteViewDto;
import com.cnatii.mom.product.biz.ProcessRouteBiz;
import com.cnatii.mom.product.dao.ProcessRouteDao;
import com.cnatii.mom.product.entity.ProcessRoute;
import com.cnatii.mom.product.mapper.ProcessRouteMapper;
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
 * 工艺路线表 服务实现类
 * </p>
 *
 * @author dsj
 * @since 2025-06-11
 */
@Service
public class ProcessRouteBizImpl extends ServiceImpl<ProcessRouteDao, ProcessRoute> implements ProcessRouteBiz {

    private final ProcessRouteDao dao;

    @Autowired(required = false)
    public ProcessRouteBizImpl(ProcessRouteDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工艺路线表信息
     *
     * @param addProcessRouteDto 新增工艺路线表信息
     * @return 新增工艺路线表信息
     */
    @Override
    public Boolean add(ProcessRouteAddDto addProcessRouteDto) {
        ProcessRoute info = ProcessRouteMapper.INSTANCE.addDto2Entity(addProcessRouteDto);
        if (addProcessRouteDto.getIsAutoFillSpecial() != null && addProcessRouteDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addProcessRouteDto.getIsAutoFill() != null && addProcessRouteDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setFactoryCode(StringUtils.defaultString(info.getFactoryCode()));
        info.setProcesses(StringUtils.defaultString(info.getProcesses()));
        info.setControlCode(StringUtils.defaultString(info.getControlCode()));
        info.setWorkCenter(StringUtils.defaultString(info.getWorkCenter()));
        info.setStandardText(StringUtils.defaultString(info.getStandardText()));
        info.setUnitMin(StringUtils.defaultString(info.getUnitMin()));
        info.setUnitPiece(StringUtils.defaultString(info.getUnitPiece()));
        info.setCostUnit(StringUtils.defaultString(info.getCostUnit()));
        info.setEvaluateTimeUnit(StringUtils.defaultString(info.getEvaluateTimeUnit()));
        info.setMaterialsOut(StringUtils.defaultString(info.getMaterialsOut()));
        info.setCostElementsOut(StringUtils.defaultString(info.getCostElementsOut()));
        info.setSimpleName(StringUtils.defaultString(info.getSimpleName()));
        info.setSuppliersOut(StringUtils.defaultString(info.getSuppliersOut()));
        info.setCreator(StringUtils.defaultString(info.getCreator()));
        info.setCreateName(StringUtils.defaultString(info.getCreateName()));
        info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工艺路线表信息
     *
     * @param addProcessRouteDtoList 批量新增工艺路线表信息
     * @return 批量新增工艺路线表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ProcessRouteAddDto> addProcessRouteDtoList) {
        List<ProcessRoute> infoList = ProcessRouteMapper.INSTANCE.addDtoList2Entity(addProcessRouteDtoList);
        if (addProcessRouteDtoList.get(0).getIsAutoFill() != null && addProcessRouteDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addProcessRouteDtoList.get(0).getIsAutoFillSpecial() != null && addProcessRouteDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ProcessRoute info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setFactoryCode(StringUtils.defaultString(info.getFactoryCode()));
            info.setProcesses(StringUtils.defaultString(info.getProcesses()));
            info.setControlCode(StringUtils.defaultString(info.getControlCode()));
            info.setWorkCenter(StringUtils.defaultString(info.getWorkCenter()));
            info.setStandardText(StringUtils.defaultString(info.getStandardText()));
            info.setUnitMin(StringUtils.defaultString(info.getUnitMin()));
            info.setUnitPiece(StringUtils.defaultString(info.getUnitPiece()));
            info.setCostUnit(StringUtils.defaultString(info.getCostUnit()));
            info.setEvaluateTimeUnit(StringUtils.defaultString(info.getEvaluateTimeUnit()));
            info.setMaterialsOut(StringUtils.defaultString(info.getMaterialsOut()));
            info.setCostElementsOut(StringUtils.defaultString(info.getCostElementsOut()));
            info.setSimpleName(StringUtils.defaultString(info.getSimpleName()));
            info.setSuppliersOut(StringUtils.defaultString(info.getSuppliersOut()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新工艺路线表信息
     *
     * @param modifyProcessRouteDto 更新工艺路线表信息
     * @return 更新工艺路线表信息
     */
    @Override
    public Boolean update(ProcessRouteModifyDto modifyProcessRouteDto) {
        ProcessRoute info = ProcessRouteMapper.INSTANCE.modifyDto2Entity(modifyProcessRouteDto);
        if (modifyProcessRouteDto.getIsAutoFillSpecial() != null && modifyProcessRouteDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyProcessRouteDto.getIsAutoFill() != null && modifyProcessRouteDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ProcessRoute> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProcessRoute::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工艺路线表信息
     *
     * @param id 工艺路线表Id
     * @return 删除工艺路线表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ProcessRoute> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcessRoute::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工艺路线表 信息
     *
     * @param queryProcessRouteDto 查询工艺路线表dto
     * @return 工艺路线表 信息
     */
    @Override
    public ProcessRoute queryByModel(ProcessRouteQueryDto queryProcessRouteDto) {
        QueryWrapper<ProcessRoute> queryWrapper = buildQueryWrapper(queryProcessRouteDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工艺路线表ID查询工艺路线表信息
     *
     * @param id 工艺路线表ID
     * @return 根据工艺路线表ID查询工艺路线表信息
     */
    @Override
    public ProcessRoute queryById(String id) {
        QueryWrapper<ProcessRoute> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcessRoute::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工艺路线表列表（不分页）
     *
     * @param queryProcessRouteDto 查询工艺路线表dto
     * @return 工艺路线表列表
     */
    @Override
    public List<ProcessRoute> queryList(ProcessRouteQueryDto queryProcessRouteDto) {

        // 1、查询工艺路线表列表信息
        return dao.selectList(buildQueryWrapper(queryProcessRouteDto));
    }


    /**
     * 分页查询工艺路线表列表
     *
     * @param queryProcessRouteDto 查询工艺路线表dto
     * @return 工艺路线表列表
     */
    @Override
    public PageInfo<ProcessRouteViewDto> queryProcessRoutePage(ProcessRouteQueryDto queryProcessRouteDto) {
        if (queryProcessRouteDto.getIndex() != null && queryProcessRouteDto.getSize() != null) {
            PageHelper.startPage(queryProcessRouteDto.getIndex(), queryProcessRouteDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工艺路线表列表信息
        List<ProcessRoute> infoList = dao.selectList(buildQueryWrapper(queryProcessRouteDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProcessRoute> srcPageInfo = new PageInfo<>(infoList);

        return ProcessRouteMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工艺查询路线条件信息
     *
     * @param queryProcessRouteDto 查询开发日历dto
     * @return 查询开发日历条件
     */
    private QueryWrapper<ProcessRoute> buildQueryWrapper(ProcessRouteQueryDto queryProcessRouteDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryProcessRouteDto);
    }
}
