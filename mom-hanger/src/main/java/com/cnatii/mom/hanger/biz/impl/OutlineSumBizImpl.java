package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.OutlineSumAddDto;
import com.cnatii.mom.common.hanger.dto.modify.OutlineSumModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OutlineSumQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OutlineSumViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.OutlineSumBiz;
import com.cnatii.mom.hanger.dao.OutlineSumDao;
import com.cnatii.mom.hanger.entity.OutlineSum;
import com.cnatii.mom.hanger.mapper.OutlineSumMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 线外报工统计表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@Service
public class OutlineSumBizImpl extends ServiceImpl<OutlineSumDao, OutlineSum> implements OutlineSumBiz {

    private final OutlineSumDao dao;

    @Autowired(required = false)
    public OutlineSumBizImpl(OutlineSumDao dao) {
        this.dao = dao;
    }


    /**
     * 新增线外报工统计表信息
     *
     * @param addOutlineSumDto 新增线外报工统计表信息
     * @return 新增线外报工统计表信息
     */
    @Override
    public Boolean add(OutlineSumAddDto addOutlineSumDto) {
        OutlineSum info = OutlineSumMapper.INSTANCE.addDto2Entity(addOutlineSumDto);
        if (addOutlineSumDto.getIsAutoFillSpecial() != null && addOutlineSumDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addOutlineSumDto.getIsAutoFill() != null && addOutlineSumDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setProcessId(StringUtils.defaultString(info.getProcessId()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setReportDeptId(StringUtils.defaultString(info.getReportDeptId()));
        info.setReportDeptName(StringUtils.defaultString(info.getReportDeptName()));
        info.setReportPersonId(StringUtils.defaultString(info.getReportPersonId()));
        info.setReportPersonWorkNo(StringUtils.defaultString(info.getReportPersonWorkNo()));
        info.setReportPersonName(StringUtils.defaultString(info.getReportPersonName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增线外报工统计表信息
     *
     * @param addOutlineSumDtoList 批量新增线外报工统计表信息
     * @return 批量新增线外报工统计表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<OutlineSumAddDto> addOutlineSumDtoList) {
        List<OutlineSum> infoList = OutlineSumMapper.INSTANCE.addDtoList2Entity(addOutlineSumDtoList);
        if (addOutlineSumDtoList.get(0).getIsAutoFill() != null && addOutlineSumDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addOutlineSumDtoList.get(0).getIsAutoFillSpecial() != null && addOutlineSumDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (OutlineSum info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setProcessId(StringUtils.defaultString(info.getProcessId()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setReportDeptId(StringUtils.defaultString(info.getReportDeptId()));
            info.setReportDeptName(StringUtils.defaultString(info.getReportDeptName()));
            info.setReportPersonId(StringUtils.defaultString(info.getReportPersonId()));
            info.setReportPersonWorkNo(StringUtils.defaultString(info.getReportPersonWorkNo()));
            info.setReportPersonName(StringUtils.defaultString(info.getReportPersonName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新线外报工统计表信息
     *
     * @param modifyOutlineSumDto 更新线外报工统计表信息
     * @return 更新线外报工统计表信息
     */
    @Override
    public Boolean update(OutlineSumModifyDto modifyOutlineSumDto) {
        OutlineSum info = OutlineSumMapper.INSTANCE.modifyDto2Entity(modifyOutlineSumDto);
        if (modifyOutlineSumDto.getIsAutoFillSpecial() != null && modifyOutlineSumDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyOutlineSumDto.getIsAutoFill() != null && modifyOutlineSumDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<OutlineSum> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(OutlineSum::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除线外报工统计表信息
     *
     * @param id 线外报工统计表Id
     * @return 删除线外报工统计表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<OutlineSum> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OutlineSum::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询线外报工统计表 信息
     *
     * @param queryOutlineSumDto 查询线外报工统计表dto
     * @return 线外报工统计表 信息
     */
    @Override
    public OutlineSum queryByModel(OutlineSumQueryDto queryOutlineSumDto) {
        QueryWrapper<OutlineSum> queryWrapper = buildQueryWrapper(queryOutlineSumDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据线外报工统计表ID查询线外报工统计表信息
     *
     * @param id 线外报工统计表ID
     * @return 根据线外报工统计表ID查询线外报工统计表信息
     */
    @Override
    public OutlineSum queryById(String id) {
        QueryWrapper<OutlineSum> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OutlineSum::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询线外报工统计表列表（不分页）
     *
     * @param queryOutlineSumDto 查询线外报工统计表dto
     * @return 线外报工统计表列表
     */
    @Override
    public List<OutlineSum> queryList(OutlineSumQueryDto queryOutlineSumDto) {

        // 1、查询线外报工统计表列表信息
        return dao.selectList(buildQueryWrapper(queryOutlineSumDto));
    }


    /**
     * 分页查询线外报工统计表列表
     *
     * @param queryOutlineSumDto 查询线外报工统计表dto
     * @return 线外报工统计表列表
     */
    @Override
    public PageInfo<OutlineSumViewDto> queryOutlineSumPage(OutlineSumQueryDto queryOutlineSumDto) {
        if (queryOutlineSumDto.getIndex() != null && queryOutlineSumDto.getSize() != null) {
            PageHelper.startPage(queryOutlineSumDto.getIndex(), queryOutlineSumDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询线外报工统计表列表信息
        List<OutlineSum> infoList = dao.selectList(buildQueryWrapper(queryOutlineSumDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OutlineSum> srcPageInfo = new PageInfo<>(infoList);

        return OutlineSumMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 根据工序汇总报工数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OutlineSum }>
     */
    @Override
    public List<OutlineSum> querySumByProcess(OutlineSumQueryDto queryDto) {
        QueryWrapper<OutlineSum> queryWrapper = buildQueryNoSortWrapper(queryDto);
        queryWrapper.select("model_id, model_code, article_no, report_date, report_person_id, process_code,report_dept_id, sum(report_num) as report_num");
        queryWrapper.groupBy("model_id, model_code, article_no, report_date, report_person_id, process_code,report_dept_id");
        return dao.selectList(queryWrapper);
    }

    /**
     * 构架查询(无排序版本)
     *
     * @param queryOutlineSumDto 查询大纲总和dto
     * @return {@link QueryWrapper }<{@link OutlineSum }>
     */
    private QueryWrapper<OutlineSum> buildQueryNoSortWrapper(OutlineSumQueryDto queryOutlineSumDto) {
        return QueryWrapperUtil.buildQueryWrapperNoSort(queryOutlineSumDto);
    }

    /**
     * 组装查询线外报工统计表条件信息
     *
     * @param queryOutlineSumDto 查询线外报工统计表dto
     * @return 查询线外报工统计表条件
     */
    private QueryWrapper<OutlineSum> buildQueryWrapper(OutlineSumQueryDto queryOutlineSumDto) {
        QueryWrapper<OutlineSum> queryWrapper = buildQueryNoSortWrapper(queryOutlineSumDto);
        if (StrUtil.isBlank(queryOutlineSumDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryOutlineSumDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }
        return queryWrapper;
    }
}
