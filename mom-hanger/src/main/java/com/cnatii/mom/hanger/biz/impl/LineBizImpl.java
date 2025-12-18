package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.HangerLineAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerLineModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.hanger.biz.LineBiz;
import com.cnatii.mom.hanger.dao.LineDao;
import com.cnatii.mom.hanger.entity.Line;
import com.cnatii.mom.hanger.mapper.LineMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 吊挂产线管理 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Service
public class LineBizImpl extends ServiceImpl<LineDao, Line> implements LineBiz {

    private final LineDao dao;

    @Autowired(required = false)
    public LineBizImpl(LineDao dao) {
        this.dao = dao;
    }


    /**
     * 新增吊挂产线管理信息
     *
     * @param addLineDto 新增吊挂产线管理信息
     * @return 新增吊挂产线管理信息
     */
    @Override
    public Boolean add(HangerLineAddDto addLineDto) {
        Line info = LineMapper.INSTANCE.addDto2Entity(addLineDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setLineCode(StringUtils.defaultString(info.getLineCode()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));
        info.setSectionChiefId(StringUtils.defaultString(info.getSectionChiefId()));
        info.setSectionChiefName(StringUtils.defaultString(info.getSectionChiefName()));
        info.setSectionCiId(StringUtils.defaultString(info.getSectionCiId()));
        info.setSectionCiName(StringUtils.defaultString(info.getSectionCiName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增吊挂产线管理信息
     *
     * @param addLineDtoList 批量新增吊挂产线管理信息
     * @return 批量新增吊挂产线管理信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<HangerLineAddDto> addLineDtoList) {
        List<Line> infoList = LineMapper.INSTANCE.addDtoList2Entity(addLineDtoList);

        int size = infoList.size();
        int count = 0;
        for (Line info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLineCode(StringUtils.defaultString(info.getLineCode()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));
            info.setSectionChiefId(StringUtils.defaultString(info.getSectionChiefId()));
            info.setSectionChiefName(StringUtils.defaultString(info.getSectionChiefName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新吊挂产线管理信息
     *
     * @param modifyLineDto 更新吊挂产线管理信息
     * @return 更新吊挂产线管理信息
     */
    @Override
    public Boolean update(HangerLineModifyDto modifyLineDto) {
        Line info = LineMapper.INSTANCE.modifyDto2Entity(modifyLineDto);

        UpdateWrapper<Line> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Line::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除吊挂产线管理信息
     *
     * @param id 吊挂产线管理Id
     * @return 删除吊挂产线管理信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Line> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Line::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂产线管理 信息
     *
     * @param queryLineDto 查询吊挂产线管理dto
     * @return 吊挂产线管理 信息
     */
    @Override
    public Line queryByModel(HangerLineQueryDto queryLineDto) {
        QueryWrapper<Line> queryWrapper = buildQueryWrapper(queryLineDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂产线管理ID查询吊挂产线管理信息
     *
     * @param id 吊挂产线管理ID
     * @return 根据吊挂产线管理ID查询吊挂产线管理信息
     */
    @Override
    public Line queryById(String id) {
        QueryWrapper<Line> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Line::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂产线管理列表（不分页）
     *
     * @param queryLineDto 查询吊挂产线管理dto
     * @return 吊挂产线管理列表
     */
    @Override
    public List<Line> queryList(HangerLineQueryDto queryLineDto) {

        // 1、查询吊挂产线管理列表信息
        return dao.selectList(buildQueryWrapper(queryLineDto));
    }


    /**
     * 分页查询吊挂产线管理列表
     *
     * @param queryLineDto 查询吊挂产线管理dto
     * @return 吊挂产线管理列表
     */
    @Override
    public PageInfo<HangerLineViewDto> queryLinePage(HangerLineQueryDto queryLineDto) {
        if (queryLineDto.getIndex() != null && queryLineDto.getSize() != null) {
            PageHelper.startPage(queryLineDto.getIndex(), queryLineDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂产线管理列表信息
        List<Line> infoList = dao.selectList(buildQueryWrapper(queryLineDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Line> srcPageInfo = new PageInfo<>(infoList);

        return LineMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询吊挂产线管理条件信息
     *
     * @param queryLineDto 查询吊挂产线管理dto
     * @return 查询吊挂产线管理条件
     */
    private QueryWrapper<Line> buildQueryWrapper(HangerLineQueryDto queryLineDto) {
        QueryWrapper<Line> queryWrapper = new QueryWrapper<>();

        extracted(queryLineDto, queryWrapper);

        if (CollUtil.isNotEmpty(queryLineDto.getLikeDeptNameList())) {
            for (int i = 0; i < queryLineDto.getLikeDeptNameList().size(); i++) {
                if (i == queryLineDto.getLikeDeptNameList().size() - 1){
                    queryWrapper.like("dept_name", queryLineDto.getLikeDeptNameList().get(i));
                }else {
                    queryWrapper.like("dept_name", queryLineDto.getLikeDeptNameList().get(i)).or();
                }
            }
        }

        extracted1(queryLineDto, queryWrapper);

        extracted2(queryLineDto, queryWrapper);

        if (StrUtil.isBlank(queryLineDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
            queryWrapper.orderByDesc("id");        }else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryLineDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }
        return queryWrapper;
    }

    private void extracted2(HangerLineQueryDto queryLineDto, QueryWrapper<Line> queryWrapper) {
        if (StrUtil.isNotBlank(queryLineDto.getCreateName())) {
            queryWrapper.like("create_name", queryLineDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryLineDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryLineDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryLineDto.getUpdater())) {
            queryWrapper.like("updater", queryLineDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryLineDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryLineDto.getEqUpdater());
        }


        if (StrUtil.isNotBlank(queryLineDto.getUpdateName())) {
            queryWrapper.like("update_name", queryLineDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryLineDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryLineDto.getEqUpdateName());
        }


        if (queryLineDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryLineDto.getUpdateTime());
        }


        if (queryLineDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryLineDto.getDelFlag());
        }

        // 创建时间条件
        if (queryLineDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryLineDto.getStartCreateTime());
        }
        if (queryLineDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryLineDto.getEndCreateTime());
        }
    }

    private void extracted1(HangerLineQueryDto queryLineDto, QueryWrapper<Line> queryWrapper) {
        if (StrUtil.isNotBlank(queryLineDto.getDeptId())) {
            queryWrapper.like("dept_id", queryLineDto.getDeptId());
        }
        if (StrUtil.isNotBlank(queryLineDto.getEqDeptId())) {
            queryWrapper.eq("dept_id", queryLineDto.getEqDeptId());
        }

        if (queryLineDto.getLineStatus() != null) {
            queryWrapper.eq("line_status", queryLineDto.getLineStatus());
        }

        if (queryLineDto.getSortNum() != null) {
            queryWrapper.eq("sort_num", queryLineDto.getSortNum());
        }
        if (StrUtil.isNotBlank(queryLineDto.getDepartmentCode())) {
            queryWrapper.like("department_code", queryLineDto.getDepartmentCode());
        }
        if (CollUtil.isNotEmpty(queryLineDto.getDepartmentCodeList())) {
            queryWrapper.in("department_code", queryLineDto.getDepartmentCodeList());
        }

        if (queryLineDto.getDisplayFlag()!= null) {
            queryWrapper.eq("display_flag", queryLineDto.getDisplayFlag());
        }

        if (StrUtil.isNotBlank(queryLineDto.getRemarks())) {
            queryWrapper.like("remarks", queryLineDto.getRemarks());
        }
        if (StrUtil.isNotBlank(queryLineDto.getEqRemarks())) {
            queryWrapper.eq("remarks", queryLineDto.getEqRemarks());
        }

        if (StrUtil.isNotBlank(queryLineDto.getCreator())) {
            queryWrapper.like("creator", queryLineDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryLineDto.getEqCreator())) {
            queryWrapper.eq("creator", queryLineDto.getEqCreator());
        }
    }

    private void extracted(HangerLineQueryDto queryLineDto, QueryWrapper<Line> queryWrapper) {
        if (StrUtil.isNotBlank(queryLineDto.getId())) {
            queryWrapper.eq("id", queryLineDto.getId());
        }

        if (CollUtil.isNotEmpty(queryLineDto.getIdList())) {
            queryWrapper.in("id", queryLineDto.getIdList());
        }


        if (StrUtil.isNotBlank(queryLineDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryLineDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryLineDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryLineDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryLineDto.getLineCode())) {
            queryWrapper.like("line_code", queryLineDto.getLineCode());
        }
        if (StrUtil.isNotBlank(queryLineDto.getEqLineCode())) {
            queryWrapper.eq("line_code", queryLineDto.getEqLineCode());
        }


        if (StrUtil.isNotBlank(queryLineDto.getLineName())) {
            queryWrapper.like("line_name", queryLineDto.getLineName());
        }
        if (StrUtil.isNotBlank(queryLineDto.getEqLineName())) {
            queryWrapper.eq("line_name", queryLineDto.getEqLineName());
        }
        if (CollUtil.isNotEmpty(queryLineDto.getLineNameList())) {
            queryWrapper.in("line_name", queryLineDto.getLineNameList());
        }

        if (queryLineDto.getLineStatus() != null) {
            queryWrapper.eq("line_status", queryLineDto.getLineStatus());
        }
    }
}
