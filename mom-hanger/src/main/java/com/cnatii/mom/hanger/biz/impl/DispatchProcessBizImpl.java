package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.DispatchProcessAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchProcessModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchProcessViewDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.DispatchProcessBiz;
import com.cnatii.mom.hanger.dao.DispatchProcessDao;
import com.cnatii.mom.hanger.entity.DispatchProcess;
import com.cnatii.mom.hanger.mapper.DispatchProcessMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 派工工序表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Service
public class DispatchProcessBizImpl extends ServiceImpl<DispatchProcessDao, DispatchProcess> implements DispatchProcessBiz {

    private final DispatchProcessDao dao;

    @Autowired(required = false)
    public DispatchProcessBizImpl(DispatchProcessDao dao) {
        this.dao = dao;
    }


    /**
     * 新增派工工序表信息
     *
     * @param addDispatchProcessDto 新增派工工序表信息
     * @return 新增派工工序表信息
     */
    @Override
    public Boolean add(DispatchProcessAddDto addDispatchProcessDto) {
        DispatchProcess info = DispatchProcessMapper.INSTANCE.addDto2Entity(addDispatchProcessDto);
        if (addDispatchProcessDto.getIsAutoFillSpecial() != null && addDispatchProcessDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addDispatchProcessDto.getIsAutoFill() != null && addDispatchProcessDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setDispatchId(StringUtils.defaultString(info.getDispatchId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setProcessId(StringUtils.defaultString(info.getProcessId()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增派工工序表信息
     *
     * @param addDispatchProcessDtoList 批量新增派工工序表信息
     * @return 批量新增派工工序表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DispatchProcessAddDto> addDispatchProcessDtoList) {
        List<DispatchProcess> infoList = DispatchProcessMapper.INSTANCE.addDtoList2Entity(addDispatchProcessDtoList);
        if (addDispatchProcessDtoList.get(0).getIsAutoFill() != null && addDispatchProcessDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addDispatchProcessDtoList.get(0).getIsAutoFillSpecial() != null && addDispatchProcessDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (DispatchProcess info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDispatchId(StringUtils.defaultString(info.getDispatchId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setProcessId(StringUtils.defaultString(info.getProcessId()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新派工工序表信息
     *
     * @param modifyDispatchProcessDto 更新派工工序表信息
     * @return 更新派工工序表信息
     */
    @Override
    public Boolean update(DispatchProcessModifyDto modifyDispatchProcessDto) {
        DispatchProcess info = DispatchProcessMapper.INSTANCE.modifyDto2Entity(modifyDispatchProcessDto);
        if (modifyDispatchProcessDto.getIsAutoFillSpecial() != null && modifyDispatchProcessDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyDispatchProcessDto.getIsAutoFill() != null && modifyDispatchProcessDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<DispatchProcess> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DispatchProcess::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除派工工序表信息
     *
     * @param id 派工工序表Id
     * @return 删除派工工序表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DispatchProcess> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DispatchProcess::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询派工工序表 信息
     *
     * @param queryDispatchProcessDto 查询派工工序表dto
     * @return 派工工序表 信息
     */
    @Override
    public DispatchProcess queryByModel(DispatchProcessQueryDto queryDispatchProcessDto) {
        QueryWrapper<DispatchProcess> queryWrapper = buildQueryWrapper(queryDispatchProcessDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据派工工序表ID查询派工工序表信息
     *
     * @param id 派工工序表ID
     * @return 根据派工工序表ID查询派工工序表信息
     */
    @Override
    public DispatchProcess queryById(String id) {
        QueryWrapper<DispatchProcess> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DispatchProcess::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询派工工序表列表（不分页）
     *
     * @param queryDispatchProcessDto 查询派工工序表dto
     * @return 派工工序表列表
     */
    @Override
    public List<DispatchProcess> queryList(DispatchProcessQueryDto queryDispatchProcessDto) {

        // 1、查询派工工序表列表信息
        return dao.selectList(buildQueryWrapper(queryDispatchProcessDto));
    }


    /**
     * 分页查询派工工序表列表
     *
     * @param queryDispatchProcessDto 查询派工工序表dto
     * @return 派工工序表列表
     */
    @Override
    public PageInfo<DispatchProcessViewDto> queryDispatchProcessPage(DispatchProcessQueryDto queryDispatchProcessDto) {
        if (queryDispatchProcessDto.getIndex() != null && queryDispatchProcessDto.getSize() != null) {
            PageHelper.startPage(queryDispatchProcessDto.getIndex(), queryDispatchProcessDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询派工工序表列表信息
        List<DispatchProcess> infoList = dao.selectList(buildQueryWrapper(queryDispatchProcessDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DispatchProcess> srcPageInfo = new PageInfo<>(infoList);

        return DispatchProcessMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询派工工序表条件信息
     *
     * @param queryDispatchProcessDto 查询派工工序表dto
     * @return 查询派工工序表条件
     */
    private QueryWrapper<DispatchProcess> buildQueryWrapper(DispatchProcessQueryDto queryDispatchProcessDto) {
        QueryWrapper<DispatchProcess> queryWrapper = new QueryWrapper<>();

        if (CollUtil.isNotEmpty(queryDispatchProcessDto.getIdList())) {
            queryWrapper.in("id", queryDispatchProcessDto.getIdList());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryDispatchProcessDto.getTenantId());
        }

        extracted(queryDispatchProcessDto, queryWrapper);

        extracted1(queryDispatchProcessDto, queryWrapper);

        if (StrUtil.isBlank(queryDispatchProcessDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryDispatchProcessDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted1(DispatchProcessQueryDto queryDispatchProcessDto, QueryWrapper<DispatchProcess> queryWrapper) {
        if (StrUtil.isNotBlank(queryDispatchProcessDto.getCreateName())) {
            queryWrapper.eq("create_name", queryDispatchProcessDto.getCreateName());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessDto.getUpdater())) {
            queryWrapper.eq("updater", queryDispatchProcessDto.getUpdater());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessDto.getUpdateName())) {
            queryWrapper.eq("update_name", queryDispatchProcessDto.getUpdateName());
        }


        if (queryDispatchProcessDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryDispatchProcessDto.getUpdateTime());
        }


        if (queryDispatchProcessDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryDispatchProcessDto.getDelFlag());
        }

        // 创建时间条件
        if (queryDispatchProcessDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryDispatchProcessDto.getStartCreateTime());
        }
        if (queryDispatchProcessDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryDispatchProcessDto.getEndCreateTime());
        }
    }

    private void extracted(DispatchProcessQueryDto queryDispatchProcessDto, QueryWrapper<DispatchProcess> queryWrapper) {
        if (StrUtil.isNotBlank(queryDispatchProcessDto.getDispatchId())) {
            queryWrapper.eq("dispatch_id", queryDispatchProcessDto.getDispatchId());
        }
        if (CollUtil.isNotEmpty(queryDispatchProcessDto.getDispatchIdList())) {
            queryWrapper.in("dispatch_id", queryDispatchProcessDto.getDispatchIdList());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessDto.getModelId())) {
            queryWrapper.eq("model_id", queryDispatchProcessDto.getModelId());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessDto.getModelCode())) {
            queryWrapper.eq("model_code", queryDispatchProcessDto.getModelCode());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessDto.getArticleNo())) {
            queryWrapper.eq("article_no", queryDispatchProcessDto.getArticleNo());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessDto.getWorkshopCode())) {
            queryWrapper.eq("workshop_code", queryDispatchProcessDto.getWorkshopCode());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessDto.getWorkshopName())) {
            queryWrapper.eq("workshop_name", queryDispatchProcessDto.getWorkshopName());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessDto.getProcessId())) {
            queryWrapper.eq("process_id", queryDispatchProcessDto.getProcessId());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessDto.getProcessCode())) {
            queryWrapper.eq("process_code", queryDispatchProcessDto.getProcessCode());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessDto.getProcessName())) {
            queryWrapper.eq("process_name", queryDispatchProcessDto.getProcessName());
        }


        if (queryDispatchProcessDto.getSortNum() != null) {
            queryWrapper.eq("sort_num", queryDispatchProcessDto.getSortNum());
        }


        if (queryDispatchProcessDto.getReportNum() != null) {
            queryWrapper.eq("report_num", queryDispatchProcessDto.getReportNum());
        }


        if (StrUtil.isNotBlank(queryDispatchProcessDto.getCreator())) {
            queryWrapper.eq("creator", queryDispatchProcessDto.getCreator());
        }
    }
}
