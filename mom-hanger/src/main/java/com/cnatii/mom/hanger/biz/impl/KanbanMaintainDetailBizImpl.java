package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainDetailAddDto;
import com.cnatii.mom.common.hanger.dto.modify.KanbanMaintainDetailModifyDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainDetailQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainDetailViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.hanger.biz.KanbanMaintainDetailBiz;
import com.cnatii.mom.hanger.dao.KanbanMaintainDetailDao;
import com.cnatii.mom.hanger.entity.KanbanMaintainDetail;
import com.cnatii.mom.hanger.mapper.KanbanMaintainDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 看板数据维护明细 服务实现类
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@Service
public class KanbanMaintainDetailBizImpl extends ServiceImpl<KanbanMaintainDetailDao, KanbanMaintainDetail> implements KanbanMaintainDetailBiz {

    private final KanbanMaintainDetailDao dao;

    @Autowired(required = false)
    public KanbanMaintainDetailBizImpl(KanbanMaintainDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增看板数据维护明细信息
     *
     * @param addKanbanMaintainDetailDto 新增看板数据维护明细信息
     * @return 新增看板数据维护明细信息
     */
    @Override
    public Boolean add(KanbanMaintainDetailAddDto addKanbanMaintainDetailDto) {
        KanbanMaintainDetail info = KanbanMaintainDetailMapper.INSTANCE.addDto2Entity(addKanbanMaintainDetailDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增看板数据维护明细信息
     *
     * @param addKanbanMaintainDetailDtoList 批量新增看板数据维护明细信息
     * @return 批量新增看板数据维护明细信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<KanbanMaintainDetailAddDto> addKanbanMaintainDetailDtoList) {
        List<KanbanMaintainDetail> infoList = KanbanMaintainDetailMapper.INSTANCE.addDtoList2Entity(addKanbanMaintainDetailDtoList);

        int size = infoList.size();
        int count = 0;
        for (KanbanMaintainDetail info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setTenantId(TenantEnum.CHANGTING.getCode());
            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新看板数据维护明细信息
     *
     * @param modifyKanbanMaintainDetailDto 更新看板数据维护明细信息
     * @return 更新看板数据维护明细信息
     */
    @Override
    public Boolean update(KanbanMaintainDetailModifyDto modifyKanbanMaintainDetailDto) {
        KanbanMaintainDetail info = KanbanMaintainDetailMapper.INSTANCE.modifyDto2Entity(modifyKanbanMaintainDetailDto);

        UpdateWrapper<KanbanMaintainDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(KanbanMaintainDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除看板数据维护明细信息
     *
     * @param id 看板数据维护明细Id
     * @return 删除看板数据维护明细信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<KanbanMaintainDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(KanbanMaintainDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询看板数据维护明细 信息
     *
     * @param queryKanbanMaintainDetailDto 查询看板数据维护明细dto
     * @return 看板数据维护明细 信息
     */
    @Override
    public KanbanMaintainDetail queryByModel(KanbanMaintainDetailQueryDto queryKanbanMaintainDetailDto) {
        QueryWrapper<KanbanMaintainDetail> queryWrapper = buildQueryWrapper(queryKanbanMaintainDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据看板数据维护明细ID查询看板数据维护明细信息
     *
     * @param id 看板数据维护明细ID
     * @return 根据看板数据维护明细ID查询看板数据维护明细信息
     */
    @Override
    public KanbanMaintainDetail queryById(String id) {
        QueryWrapper<KanbanMaintainDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(KanbanMaintainDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询看板数据维护明细列表（不分页）
     *
     * @param queryKanbanMaintainDetailDto 查询看板数据维护明细dto
     * @return 看板数据维护明细列表
     */
    @Override
    public List<KanbanMaintainDetail> queryList(KanbanMaintainDetailQueryDto queryKanbanMaintainDetailDto) {

        // 1、查询看板数据维护明细列表信息
        return dao.selectList(buildQueryWrapper(queryKanbanMaintainDetailDto));
    }

    @Override
    public List<KanbanMaintainDetail> queryDateMaxKanbanMaintainDetail(KanbanMaintainDetailQueryDto queryDto) {
        return dao.queryDateMaxKanbanMaintainDetail(queryDto);
    }


    /**
     * 分页查询看板数据维护明细列表
     *
     * @param queryKanbanMaintainDetailDto 查询看板数据维护明细dto
     * @return 看板数据维护明细列表
     */
    @Override
    public PageInfo<KanbanMaintainDetailViewDto> queryKanbanMaintainDetailPage(KanbanMaintainDetailQueryDto queryKanbanMaintainDetailDto) {
        if (queryKanbanMaintainDetailDto.getIndex() != null && queryKanbanMaintainDetailDto.getSize() != null) {
            PageHelper.startPage(queryKanbanMaintainDetailDto.getIndex(), queryKanbanMaintainDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询看板数据维护明细列表信息
        List<KanbanMaintainDetail> infoList = dao.selectList(buildQueryWrapper(queryKanbanMaintainDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<KanbanMaintainDetail> srcPageInfo = new PageInfo<>(infoList);

        return KanbanMaintainDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 按天查询目标数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link KanbanMaintainDetail }>
     */
    @Override
    public List<KanbanMaintainDetail> queryTargetNumByDay(KanbanMaintainDetailQueryDto queryDto) {
        QueryWrapper<KanbanMaintainDetail> queryWrapper = new QueryWrapper<KanbanMaintainDetail>();
        queryWrapper.select(" maintain_date , sum(daily_target_quantity) as daily_target_quantity ");
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            queryWrapper.in("line_id", queryDto.getLineIdList());
        }
        if (queryDto.getStartMaintainDate() != null) {
            queryWrapper.ge("maintain_date", queryDto.getStartMaintainDate());
        }
        if (queryDto.getEndMaintainDate() != null) {
            queryWrapper.le("maintain_date", queryDto.getEndMaintainDate());
        }
        queryWrapper.groupBy(" maintain_date ");
        return dao.selectList(queryWrapper);
    }

    /**
     * 组装查询看板数据维护明细条件信息
     *
     * @param queryKanbanMaintainDetailDto 查询看板数据维护明细dto
     * @return 查询看板数据维护明细条件
     */
    private QueryWrapper<KanbanMaintainDetail> buildQueryWrapper(KanbanMaintainDetailQueryDto queryKanbanMaintainDetailDto) {
        QueryWrapper<KanbanMaintainDetail> queryWrapper = QueryWrapperUtil.buildQueryWrapperNoSort(queryKanbanMaintainDetailDto);

        //查询指定字段
        if (CollUtil.isNotEmpty(queryKanbanMaintainDetailDto.getSelectColumns())) {
            queryWrapper.select(queryKanbanMaintainDetailDto.getSelectColumns());
        }

        // 创建时间条件
        if (queryKanbanMaintainDetailDto.getStartMaintainDate() != null) {
            queryWrapper.ge("maintain_date", queryKanbanMaintainDetailDto.getStartMaintainDate());
        }
        if (queryKanbanMaintainDetailDto.getEndMaintainDate() != null) {
            queryWrapper.le("maintain_date", queryKanbanMaintainDetailDto.getEndMaintainDate());
        }

        if (StrUtil.isBlank(queryKanbanMaintainDetailDto.getSortColumn())) {
            queryWrapper.orderByDesc("maintain_date");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryKanbanMaintainDetailDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        //分组
        if (CollUtil.isNotEmpty(queryKanbanMaintainDetailDto.getGroupByColumns())) {
            queryWrapper.groupBy(queryKanbanMaintainDetailDto.getGroupByColumns());
        }

        return queryWrapper;
    }
}
