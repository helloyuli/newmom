package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ProcessFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowViewDto;
import com.cnatii.mom.hanger.biz.ProcessFlowBiz;
import com.cnatii.mom.hanger.dao.ProcessFlowDao;
import com.cnatii.mom.hanger.entity.ProcessFlow;
import com.cnatii.mom.hanger.mapper.ProcessFlowMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式信息-款式工序流 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-11-24
 */
@Service
public class ProcessFlowBizImpl extends ServiceImpl<ProcessFlowDao, ProcessFlow> implements ProcessFlowBiz {

    private final ProcessFlowDao dao;

    @Autowired(required = false)
    public ProcessFlowBizImpl(ProcessFlowDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式信息-款式工序流信息
     *
     * @param addProcessFlowDto 新增款式信息-款式工序流信息
     * @return 新增款式信息-款式工序流信息
     */
    @Override
    public Boolean add(ProcessFlowAddDto addProcessFlowDto) {
        ProcessFlow info = ProcessFlowMapper.INSTANCE.addDto2Entity(addProcessFlowDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setComponentId(StringUtils.defaultString(info.getComponentId()));
        info.setComponentCode(StringUtils.defaultString(info.getComponentCode()));
        info.setComponentName(StringUtils.defaultString(info.getComponentName()));
        info.setProcessId(StringUtils.defaultString(info.getProcessId()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setNextComponentProcessId(StringUtils.defaultString(info.getNextComponentProcessId()));
        info.setNextProcessId(StringUtils.defaultString(info.getNextProcessId()));
        info.setBeforeProcessIdStr(StringUtils.defaultString(info.getBeforeProcessIdStr()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式信息-款式工序流信息
     *
     * @param addProcessFlowDtoList 批量新增款式信息-款式工序流信息
     * @return 批量新增款式信息-款式工序流信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ProcessFlowAddDto> addProcessFlowDtoList) {
        List<ProcessFlow> infoList = ProcessFlowMapper.INSTANCE.addDtoList2Entity(addProcessFlowDtoList);

        int size = infoList.size();
        int count = 0;
        for (ProcessFlow info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setComponentId(StringUtils.defaultString(info.getComponentId()));
            info.setComponentCode(StringUtils.defaultString(info.getComponentCode()));
            info.setComponentName(StringUtils.defaultString(info.getComponentName()));
            info.setProcessId(StringUtils.defaultString(info.getProcessId()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setNextComponentProcessId(StringUtils.defaultString(info.getNextComponentProcessId()));
            info.setNextProcessId(StringUtils.defaultString(info.getNextProcessId()));
            info.setBeforeProcessIdStr(StringUtils.defaultString(info.getBeforeProcessIdStr()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新款式信息-款式工序流信息
     *
     * @param modifyProcessFlowDto 更新款式信息-款式工序流信息
     * @return 更新款式信息-款式工序流信息
     */
    @Override
    public Boolean update(ProcessFlowModifyDto modifyProcessFlowDto) {
        ProcessFlow info = ProcessFlowMapper.INSTANCE.modifyDto2Entity(modifyProcessFlowDto);

        UpdateWrapper<ProcessFlow> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProcessFlow::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式信息-款式工序流信息
     *
     * @param id 款式信息-款式工序流Id
     * @return 删除款式信息-款式工序流信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ProcessFlow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcessFlow::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式信息-款式工序流 信息
     *
     * @param queryProcessFlowDto 查询款式信息-款式工序流dto
     * @return 款式信息-款式工序流 信息
     */
    @Override
    public ProcessFlow queryByModel(ProcessFlowQueryDto queryProcessFlowDto) {
        QueryWrapper<ProcessFlow> queryWrapper = buildQueryWrapper(queryProcessFlowDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式信息-款式工序流ID查询款式信息-款式工序流信息
     *
     * @param id 款式信息-款式工序流ID
     * @return 根据款式信息-款式工序流ID查询款式信息-款式工序流信息
     */
    @Override
    public ProcessFlow queryById(String id) {
        QueryWrapper<ProcessFlow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcessFlow::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式信息-款式工序流列表（不分页）
     *
     * @param queryProcessFlowDto 查询款式信息-款式工序流dto
     * @return 款式信息-款式工序流列表
     */
    @Override
    public List<ProcessFlow> queryList(ProcessFlowQueryDto queryProcessFlowDto) {

        // 1、查询款式信息-款式工序流列表信息
        return dao.selectList(buildQueryWrapper(queryProcessFlowDto));
    }


    /**
     * 分页查询款式信息-款式工序流列表
     *
     * @param queryProcessFlowDto 查询款式信息-款式工序流dto
     * @return 款式信息-款式工序流列表
     */
    @Override
    public PageInfo<ProcessFlowViewDto> queryProcessFlowPage(ProcessFlowQueryDto queryProcessFlowDto) {
        if (queryProcessFlowDto.getIndex() != null && queryProcessFlowDto.getSize() != null) {
            PageHelper.startPage(queryProcessFlowDto.getIndex(), queryProcessFlowDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式信息-款式工序流列表信息
        List<ProcessFlow> infoList = dao.selectList(buildQueryWrapper(queryProcessFlowDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProcessFlow> srcPageInfo = new PageInfo<>(infoList);

        return ProcessFlowMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式信息-款式工序流条件信息
     *
     * @param queryProcessFlowDto 查询款式信息-款式工序流dto
     * @return 查询款式信息-款式工序流条件
     */
    private QueryWrapper<ProcessFlow> buildQueryWrapper(ProcessFlowQueryDto queryProcessFlowDto) {
        QueryWrapper<ProcessFlow> queryWrapper = new QueryWrapper<>();

        if (StrUtil.isNotBlank(queryProcessFlowDto.getId())) {
            queryWrapper.eq("id", queryProcessFlowDto.getId());
        }

        if (CollUtil.isNotEmpty(queryProcessFlowDto.getIdList())) {
            queryWrapper.in("id", queryProcessFlowDto.getIdList());
        }

        extracted(queryProcessFlowDto, queryWrapper);

        extracted1(queryProcessFlowDto, queryWrapper);

        extracted2(queryProcessFlowDto, queryWrapper);

        // 创建时间条件
        if (queryProcessFlowDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryProcessFlowDto.getStartCreateTime());
        }
        if (queryProcessFlowDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryProcessFlowDto.getEndCreateTime());
        }

        if (StrUtil.isBlank(queryProcessFlowDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
            queryWrapper.orderByDesc("id");        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryProcessFlowDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted2(ProcessFlowQueryDto queryProcessFlowDto, QueryWrapper<ProcessFlow> queryWrapper) {
        if (StrUtil.isNotBlank(queryProcessFlowDto.getNextProcessId())) {
            queryWrapper.like("next_process_id", queryProcessFlowDto.getNextProcessId());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqNextProcessId())) {
            queryWrapper.eq("next_process_id", queryProcessFlowDto.getEqNextProcessId());
        }


        if (StrUtil.isNotBlank(queryProcessFlowDto.getBeforeProcessIdStr())) {
            queryWrapper.like("before_process_id_str", queryProcessFlowDto.getBeforeProcessIdStr());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqBeforeProcessIdStr())) {
            queryWrapper.eq("before_process_id_str", queryProcessFlowDto.getEqBeforeProcessIdStr());
        }


        if (StrUtil.isNotBlank(queryProcessFlowDto.getCreator())) {
            queryWrapper.like("creator", queryProcessFlowDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqCreator())) {
            queryWrapper.eq("creator", queryProcessFlowDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryProcessFlowDto.getCreateName())) {
            queryWrapper.like("create_name", queryProcessFlowDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryProcessFlowDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryProcessFlowDto.getUpdater())) {
            queryWrapper.like("updater", queryProcessFlowDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryProcessFlowDto.getEqUpdater());
        }


        if (StrUtil.isNotBlank(queryProcessFlowDto.getUpdateName())) {
            queryWrapper.like("update_name", queryProcessFlowDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryProcessFlowDto.getEqUpdateName());
        }


        if (queryProcessFlowDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryProcessFlowDto.getUpdateTime());
        }


        if (queryProcessFlowDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryProcessFlowDto.getDelFlag());
        }
    }

    private void extracted1(ProcessFlowQueryDto queryProcessFlowDto, QueryWrapper<ProcessFlow> queryWrapper) {
        if (StrUtil.isNotBlank(queryProcessFlowDto.getProcessId())) {
            queryWrapper.like("process_id", queryProcessFlowDto.getProcessId());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqProcessId())) {
            queryWrapper.eq("process_id", queryProcessFlowDto.getEqProcessId());
        }
        if (CollUtil.isNotEmpty(queryProcessFlowDto.getProcessIdList())) {
            queryWrapper.in("process_id", queryProcessFlowDto.getProcessIdList());
        }


        if (StrUtil.isNotBlank(queryProcessFlowDto.getProcessName())) {
            queryWrapper.like("process_name", queryProcessFlowDto.getProcessName());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqProcessName())) {
            queryWrapper.eq("process_name", queryProcessFlowDto.getEqProcessName());
        }


        if (queryProcessFlowDto.getStandTime() != null) {
            queryWrapper.eq("stand_time", queryProcessFlowDto.getStandTime());
        }


        if (StrUtil.isNotBlank(queryProcessFlowDto.getWorkshopId())) {
            queryWrapper.like("workshop_id", queryProcessFlowDto.getWorkshopId());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqWorkshopId())) {
            queryWrapper.eq("workshop_id", queryProcessFlowDto.getEqWorkshopId());
        }


        if (StrUtil.isNotBlank(queryProcessFlowDto.getWorkshopName())) {
            queryWrapper.like("workshop_name", queryProcessFlowDto.getWorkshopName());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqWorkshopName())) {
            queryWrapper.eq("workshop_name", queryProcessFlowDto.getEqWorkshopName());
        }


        if (queryProcessFlowDto.getSortNum() != null) {
            queryWrapper.eq("sort_num", queryProcessFlowDto.getSortNum());
        }


        if (queryProcessFlowDto.getLineType() != null) {
            queryWrapper.eq("line_type", queryProcessFlowDto.getLineType());
        }


        if (StrUtil.isNotBlank(queryProcessFlowDto.getNextComponentProcessId())) {
            queryWrapper.like("next_component_process_id", queryProcessFlowDto.getNextComponentProcessId());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqNextComponentProcessId())) {
            queryWrapper.eq("next_component_process_id", queryProcessFlowDto.getEqNextComponentProcessId());
        }
    }

    private void extracted(ProcessFlowQueryDto queryProcessFlowDto, QueryWrapper<ProcessFlow> queryWrapper) {
        if (StrUtil.isNotBlank(queryProcessFlowDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryProcessFlowDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryProcessFlowDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryProcessFlowDto.getModelId())) {
            queryWrapper.like("model_id", queryProcessFlowDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqModelId())) {
            queryWrapper.eq("model_id", queryProcessFlowDto.getEqModelId());
        }


        if (StrUtil.isNotBlank(queryProcessFlowDto.getModelCode())) {
            queryWrapper.like("model_code", queryProcessFlowDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqModelCode())) {
            queryWrapper.eq("model_code", queryProcessFlowDto.getEqModelCode());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getArticleNo())) {
            queryWrapper.eq("article_no", queryProcessFlowDto.getArticleNo());
        }

        if (StrUtil.isNotBlank(queryProcessFlowDto.getComponentId())) {
            queryWrapper.like("component_id", queryProcessFlowDto.getComponentId());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqComponentId())) {
            queryWrapper.eq("component_id", queryProcessFlowDto.getEqComponentId());
        }


        if (StrUtil.isNotBlank(queryProcessFlowDto.getComponentCode())) {
            queryWrapper.like("component_code", queryProcessFlowDto.getComponentCode());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqComponentCode())) {
            queryWrapper.eq("component_code", queryProcessFlowDto.getEqComponentCode());
        }


        if (StrUtil.isNotBlank(queryProcessFlowDto.getComponentName())) {
            queryWrapper.like("component_name", queryProcessFlowDto.getComponentName());
        }
        if (StrUtil.isNotBlank(queryProcessFlowDto.getEqComponentName())) {
            queryWrapper.eq("component_name", queryProcessFlowDto.getEqComponentName());
        }
    }
}
