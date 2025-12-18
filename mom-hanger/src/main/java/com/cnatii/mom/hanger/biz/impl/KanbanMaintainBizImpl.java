package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainAddDto;
import com.cnatii.mom.common.hanger.dto.modify.KanbanMaintainModifyDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.hanger.biz.KanbanMaintainBiz;
import com.cnatii.mom.hanger.dao.KanbanMaintainDao;
import com.cnatii.mom.hanger.entity.KanbanMaintain;
import com.cnatii.mom.hanger.mapper.KanbanMaintainMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 看板数据维护 服务实现类
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@Service
public class KanbanMaintainBizImpl extends ServiceImpl<KanbanMaintainDao, KanbanMaintain> implements KanbanMaintainBiz {

    private final KanbanMaintainDao dao;

    @Autowired(required = false)
    public KanbanMaintainBizImpl(KanbanMaintainDao dao) {
        this.dao = dao;
    }

    /**
     * 新增看板数据维护信息
     *
     * @param addKanbanMaintainDto 新增看板数据维护信息
     * @return 新增看板数据维护信息
     */
    @Override
    public Boolean add(KanbanMaintainAddDto addKanbanMaintainDto) {
        KanbanMaintain info = KanbanMaintainMapper.INSTANCE.addDto2Entity(addKanbanMaintainDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setId(StringUtils.defaultString(info.getId()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增看板数据维护信息
     *
     * @param addKanbanMaintainDtoList 批量新增看板数据维护信息
     * @return 批量新增看板数据维护信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<KanbanMaintainAddDto> addKanbanMaintainDtoList) {
        List<KanbanMaintain> infoList = KanbanMaintainMapper.INSTANCE.addDtoList2Entity(addKanbanMaintainDtoList);

        int size = infoList.size();
        int count = 0;
        for (KanbanMaintain info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setTenantId(TenantEnum.CHANGTING.getCode());
            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新看板数据维护信息
     *
     * @param modifyKanbanMaintainDto 更新看板数据维护信息
     * @return 更新看板数据维护信息
     */
    @Override
    public Boolean update(KanbanMaintainModifyDto modifyKanbanMaintainDto) {
        KanbanMaintain info = KanbanMaintainMapper.INSTANCE.modifyDto2Entity(modifyKanbanMaintainDto);

        UpdateWrapper<KanbanMaintain> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(KanbanMaintain::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除看板数据维护信息
     *
     * @param id 看板数据维护Id
     * @return 删除看板数据维护信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<KanbanMaintain> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(KanbanMaintain::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询看板数据维护 信息
     *
     * @param queryKanbanMaintainDto 查询看板数据维护dto
     * @return 看板数据维护 信息
     */
    @Override
    public KanbanMaintain queryByModel(KanbanMaintainQueryDto queryKanbanMaintainDto) {
        QueryWrapper<KanbanMaintain> queryWrapper = buildQueryWrapper(queryKanbanMaintainDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据看板数据维护ID查询看板数据维护信息
     *
     * @param id 看板数据维护ID
     * @return 根据看板数据维护ID查询看板数据维护信息
     */
    @Override
    public KanbanMaintain queryById(String id) {
        QueryWrapper<KanbanMaintain> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(KanbanMaintain::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询看板数据维护列表（不分页）
     *
     * @param queryKanbanMaintainDto 查询看板数据维护dto
     * @return 看板数据维护列表
     */
    @Override
    public List<KanbanMaintain> queryList(KanbanMaintainQueryDto queryKanbanMaintainDto) {

        // 1、查询看板数据维护列表信息
        return dao.selectList(buildQueryWrapper(queryKanbanMaintainDto));
    }


    /**
     * 分页查询看板数据维护列表
     *
     * @param queryKanbanMaintainDto 查询看板数据维护dto
     * @return 看板数据维护列表
     */
    @Override
    public PageInfo<KanbanMaintainViewDto> queryKanbanMaintainPage(KanbanMaintainQueryDto queryKanbanMaintainDto) {
        if (queryKanbanMaintainDto.getIndex() != null && queryKanbanMaintainDto.getSize() != null) {
            PageHelper.startPage(queryKanbanMaintainDto.getIndex(), queryKanbanMaintainDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        // 1、查询看板数据维护列表信息
        List<KanbanMaintain> infoList = dao.selectList(buildQueryWrapper(queryKanbanMaintainDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<KanbanMaintain> srcPageInfo = new PageInfo<>(infoList);

        return KanbanMaintainMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询看板数据维护条件信息
     *
     * @param queryKanbanMaintainDto 查询看板数据维护dto
     * @return 查询看板数据维护条件
     */
    private QueryWrapper<KanbanMaintain> buildQueryWrapper(KanbanMaintainQueryDto queryKanbanMaintainDto) {
        QueryWrapper<KanbanMaintain> queryWrapper = QueryWrapperUtil.buildQueryWrapperNoSort(queryKanbanMaintainDto);

        //查询指定字段
        if (CollUtil.isNotEmpty(queryKanbanMaintainDto.getSelectColumns())) {
            queryWrapper.select(queryKanbanMaintainDto.getSelectColumns());
        }

        if (StrUtil.isBlank(queryKanbanMaintainDto.getSortColumn())) {
            queryWrapper.orderByDesc("maintain_date");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryKanbanMaintainDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        //分组
        if (CollUtil.isNotEmpty(queryKanbanMaintainDto.getGroupByColumns())) {
            queryWrapper.groupBy(queryKanbanMaintainDto.getGroupByColumns());
        }

        return queryWrapper;
    }
}
