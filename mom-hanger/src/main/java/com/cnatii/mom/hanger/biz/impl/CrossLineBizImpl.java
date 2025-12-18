package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.HangerCrossLineAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerCrossLineModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerCrossLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerCrossLineViewDto;
import com.cnatii.mom.hanger.biz.CrossLineBiz;
import com.cnatii.mom.hanger.dao.CrossLineDao;
import com.cnatii.mom.hanger.entity.CrossLine;
import com.cnatii.mom.hanger.mapper.CrossLineMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 吊挂跨线配置 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Service
public class CrossLineBizImpl extends ServiceImpl<CrossLineDao, CrossLine> implements CrossLineBiz {

    private final CrossLineDao dao;

    @Autowired(required = false)
    public CrossLineBizImpl(CrossLineDao dao) {
        this.dao = dao;
    }


    /**
     * 新增吊挂跨线配置信息
     *
     * @param addCrossLineDto 新增吊挂跨线配置信息
     * @return 新增吊挂跨线配置信息
     */
    @Override
    public Boolean add(HangerCrossLineAddDto addCrossLineDto) {
        CrossLine info = CrossLineMapper.INSTANCE.addDto2Entity(addCrossLineDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setPreLineId(StringUtils.defaultString(info.getPreLineId()));
        info.setBackLineId(StringUtils.defaultString(info.getBackLineId()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增吊挂跨线配置信息
     *
     * @param addCrossLineDtoList 批量新增吊挂跨线配置信息
     * @return 批量新增吊挂跨线配置信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<HangerCrossLineAddDto> addCrossLineDtoList) {
        List<CrossLine> infoList = CrossLineMapper.INSTANCE.addDtoList2Entity(addCrossLineDtoList);

        int size = infoList.size();
        int count = 0;
        for (CrossLine info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPreLineId(StringUtils.defaultString(info.getPreLineId()));
            info.setBackLineId(StringUtils.defaultString(info.getBackLineId()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新吊挂跨线配置信息
     *
     * @param modifyCrossLineDto 更新吊挂跨线配置信息
     * @return 更新吊挂跨线配置信息
     */
    @Override
    public Boolean update(HangerCrossLineModifyDto modifyCrossLineDto) {
        CrossLine info = CrossLineMapper.INSTANCE.modifyDto2Entity(modifyCrossLineDto);

        UpdateWrapper<CrossLine> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CrossLine::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除吊挂跨线配置信息
     *
     * @param id 吊挂跨线配置Id
     * @return 删除吊挂跨线配置信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<CrossLine> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CrossLine::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂跨线配置 信息
     *
     * @param queryCrossLineDto 查询吊挂跨线配置dto
     * @return 吊挂跨线配置 信息
     */
    @Override
    public CrossLine queryByModel(HangerCrossLineQueryDto queryCrossLineDto) {
        QueryWrapper<CrossLine> queryWrapper = buildQueryWrapper(queryCrossLineDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂跨线配置ID查询吊挂跨线配置信息
     *
     * @param id 吊挂跨线配置ID
     * @return 根据吊挂跨线配置ID查询吊挂跨线配置信息
     */
    @Override
    public CrossLine queryById(String id) {
        QueryWrapper<CrossLine> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CrossLine::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂跨线配置列表（不分页）
     *
     * @param queryCrossLineDto 查询吊挂跨线配置dto
     * @return 吊挂跨线配置列表
     */
    @Override
    public List<CrossLine> queryList(HangerCrossLineQueryDto queryCrossLineDto) {

        // 1、查询吊挂跨线配置列表信息
        return dao.selectList(buildQueryWrapper(queryCrossLineDto));
    }


    /**
     * 分页查询吊挂跨线配置列表
     *
     * @param queryCrossLineDto 查询吊挂跨线配置dto
     * @return 吊挂跨线配置列表
     */
    @Override
    public PageInfo<HangerCrossLineViewDto> queryCrossLinePage(HangerCrossLineQueryDto queryCrossLineDto) {
        if (queryCrossLineDto.getIndex() != null && queryCrossLineDto.getSize() != null) {
            PageHelper.startPage(queryCrossLineDto.getIndex(), queryCrossLineDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂跨线配置列表信息
        List<CrossLine> infoList = dao.selectList(buildQueryWrapper(queryCrossLineDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CrossLine> srcPageInfo = new PageInfo<>(infoList);

        return CrossLineMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询吊挂跨线配置条件信息
     *
     * @param queryCrossLineDto 查询吊挂跨线配置dto
     * @return 查询吊挂跨线配置条件
     */
    private QueryWrapper<CrossLine> buildQueryWrapper(HangerCrossLineQueryDto queryCrossLineDto) {
        QueryWrapper<CrossLine> queryWrapper = new QueryWrapper<>();

        // 复杂条件抽离
        buildQueryWrapperComplex(queryCrossLineDto, queryWrapper);

        if (StrUtil.isNotBlank(queryCrossLineDto.getCreateName())) {
            queryWrapper.like("create_name", queryCrossLineDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryCrossLineDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryCrossLineDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryCrossLineDto.getUpdater())) {
            queryWrapper.like("updater", queryCrossLineDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryCrossLineDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryCrossLineDto.getEqUpdater());
        }


        if (StrUtil.isNotBlank(queryCrossLineDto.getUpdateName())) {
            queryWrapper.like("update_name", queryCrossLineDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryCrossLineDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryCrossLineDto.getEqUpdateName());
        }


        if (queryCrossLineDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryCrossLineDto.getUpdateTime());
        }


        if (queryCrossLineDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryCrossLineDto.getDelFlag());
        }

        // 创建时间条件
        if (queryCrossLineDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryCrossLineDto.getStartCreateTime());
        }
        if (queryCrossLineDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryCrossLineDto.getEndCreateTime());
        }

        if (StrUtil.isBlank(queryCrossLineDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
            queryWrapper.orderByDesc("id");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryCrossLineDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    /**
     * 组装查询条件信息
     *
     * @param queryCrossLineDto 查询吊挂跨线配置dto
     */
    private void buildQueryWrapperComplex(HangerCrossLineQueryDto queryCrossLineDto, QueryWrapper<CrossLine> queryWrapper) {
        if (StrUtil.isNotBlank(queryCrossLineDto.getId())) {
            queryWrapper.eq("id", queryCrossLineDto.getId());
        }
        if (CollUtil.isNotEmpty(queryCrossLineDto.getIdList())) {
            queryWrapper.in("id", queryCrossLineDto.getIdList());
        }

        if (StrUtil.isNotBlank(queryCrossLineDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryCrossLineDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryCrossLineDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryCrossLineDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryCrossLineDto.getPreLineId())) {
            queryWrapper.like("pre_line_id", queryCrossLineDto.getPreLineId());
        }
        if (StrUtil.isNotBlank(queryCrossLineDto.getEqPreLineId())) {
            queryWrapper.eq("pre_line_id", queryCrossLineDto.getEqPreLineId());
        }


        if (StrUtil.isNotBlank(queryCrossLineDto.getBackLineId())) {
            queryWrapper.like("back_line_id", queryCrossLineDto.getBackLineId());
        }
        if (StrUtil.isNotBlank(queryCrossLineDto.getEqBackLineId())) {
            queryWrapper.eq("back_line_id", queryCrossLineDto.getEqBackLineId());
        }


        if (queryCrossLineDto.getCrossStatus() != null) {
            queryWrapper.eq("cross_status", queryCrossLineDto.getCrossStatus());
        }


        if (StrUtil.isNotBlank(queryCrossLineDto.getRemarks())) {
            queryWrapper.like("remarks", queryCrossLineDto.getRemarks());
        }
        if (StrUtil.isNotBlank(queryCrossLineDto.getEqRemarks())) {
            queryWrapper.eq("remarks", queryCrossLineDto.getEqRemarks());
        }


        if (StrUtil.isNotBlank(queryCrossLineDto.getCreator())) {
            queryWrapper.like("creator", queryCrossLineDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryCrossLineDto.getEqCreator())) {
            queryWrapper.eq("creator", queryCrossLineDto.getEqCreator());
        }
    }
}
