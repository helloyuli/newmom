package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.HangerWorktionAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerWorktionModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerWorktionQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerWorktionViewDto;
import com.cnatii.mom.hanger.biz.WorktionBiz;
import com.cnatii.mom.hanger.dao.WorktionDao;
import com.cnatii.mom.hanger.entity.Worktion;
import com.cnatii.mom.hanger.mapper.WorktionMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 吊挂工位管理 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-11-21
 */
@Service
public class WorktionBizImpl extends ServiceImpl<WorktionDao, Worktion> implements WorktionBiz {

    private final WorktionDao dao;

    @Autowired(required = false)
    public WorktionBizImpl(WorktionDao dao) {
        this.dao = dao;
    }


    /**
     * 新增吊挂工位管理信息
     *
     * @param addWorktionDto 新增吊挂工位管理信息
     * @return 新增吊挂工位管理信息
     */
    @Override
    public Boolean add(HangerWorktionAddDto addWorktionDto) {
        Worktion info = WorktionMapper.INSTANCE.addDto2Entity(addWorktionDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setWorktionCode(StringUtils.defaultString(info.getWorktionCode()));
        info.setWorktionName(StringUtils.defaultString(info.getWorktionName()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));
        info.setDeptCode(StringUtils.defaultString(info.getDeptCode()));
        info.setLoginUserId(StringUtils.defaultString(info.getLoginUserId()));
        info.setLoginUserName(StringUtils.defaultString(info.getLoginUserName()));
        info.setLoginUserNo(StringUtils.defaultString(info.getLoginUserNo()));
        info.setDeviceTypeId(StringUtils.defaultString(info.getDeviceTypeId()));
        info.setDeviceTypeCode(StringUtils.defaultString(info.getDeviceTypeCode()));
        info.setDeviceTypeName(StringUtils.defaultString(info.getDeviceTypeName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增吊挂工位管理信息
     *
     * @param addWorktionDtoList 批量新增吊挂工位管理信息
     * @return 批量新增吊挂工位管理信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<HangerWorktionAddDto> addWorktionDtoList) {
        List<Worktion> infoList = WorktionMapper.INSTANCE.addDtoList2Entity(addWorktionDtoList);

        int size = infoList.size();
        int count = 0;
        for (Worktion info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWorktionCode(StringUtils.defaultString(info.getWorktionCode()));
            info.setWorktionName(StringUtils.defaultString(info.getWorktionName()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));
            info.setDeptCode(StringUtils.defaultString(info.getDeptCode()));
            info.setLoginUserId(StringUtils.defaultString(info.getLoginUserId()));
            info.setLoginUserName(StringUtils.defaultString(info.getLoginUserName()));
            info.setLoginUserNo(StringUtils.defaultString(info.getLoginUserNo()));
            info.setDeviceTypeId(StringUtils.defaultString(info.getDeviceTypeId()));
            info.setDeviceTypeCode(StringUtils.defaultString(info.getDeviceTypeCode()));
            info.setDeviceTypeName(StringUtils.defaultString(info.getDeviceTypeName()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新吊挂工位管理信息
     *
     * @param modifyWorktionDto 更新吊挂工位管理信息
     * @return 更新吊挂工位管理信息
     */
    @Override
    public Boolean update(HangerWorktionModifyDto modifyWorktionDto) {
        Worktion info = WorktionMapper.INSTANCE.modifyDto2Entity(modifyWorktionDto);

        UpdateWrapper<Worktion> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Worktion::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除吊挂工位管理信息
     *
     * @param id 吊挂工位管理Id
     * @return 删除吊挂工位管理信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Worktion> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Worktion::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询吊挂工位管理 信息
     *
     * @param queryWorktionDto 查询吊挂工位管理dto
     * @return 吊挂工位管理 信息
     */
    @Override
    public Worktion queryByModel(HangerWorktionQueryDto queryWorktionDto) {
        QueryWrapper<Worktion> queryWrapper = buildQueryWrapper(queryWorktionDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据吊挂工位管理ID查询吊挂工位管理信息
     *
     * @param id 吊挂工位管理ID
     * @return 根据吊挂工位管理ID查询吊挂工位管理信息
     */
    @Override
    public Worktion queryById(String id) {
        QueryWrapper<Worktion> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Worktion::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询吊挂工位管理列表（不分页）
     *
     * @param queryWorktionDto 查询吊挂工位管理dto
     * @return 吊挂工位管理列表
     */
    @Override
    public List<Worktion> queryList(HangerWorktionQueryDto queryWorktionDto) {

        // 1、查询吊挂工位管理列表信息
        return dao.selectList(buildQueryWrapper(queryWorktionDto));
    }


    /**
     * 分页查询吊挂工位管理列表
     *
     * @param queryWorktionDto 查询吊挂工位管理dto
     * @return 吊挂工位管理列表
     */
    @Override
    public PageInfo<HangerWorktionViewDto> queryWorktionPage(HangerWorktionQueryDto queryWorktionDto) {
        if (queryWorktionDto.getIndex() != null && queryWorktionDto.getSize() != null) {
            PageHelper.startPage(queryWorktionDto.getIndex(), queryWorktionDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询吊挂工位管理列表信息
        List<Worktion> infoList = dao.selectList(buildQueryWrapper(queryWorktionDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Worktion> srcPageInfo = new PageInfo<>(infoList);

        return WorktionMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询吊挂工位管理条件信息
     *
     * @param queryWorktionDto 查询吊挂工位管理dto
     * @return 查询吊挂工位管理条件
     */
    private QueryWrapper<Worktion> buildQueryWrapper(HangerWorktionQueryDto queryWorktionDto) {
        QueryWrapper<Worktion> queryWrapper = new QueryWrapper<>();

        if (StrUtil.isNotBlank(queryWorktionDto.getId())) {
            queryWrapper.eq("id", queryWorktionDto.getId());
        }

        if (CollUtil.isNotEmpty(queryWorktionDto.getIdList())) {
            queryWrapper.in("id", queryWorktionDto.getIdList());
        }

        extracted(queryWorktionDto, queryWrapper);

        extracted1(queryWorktionDto, queryWrapper);

        extracted2(queryWorktionDto, queryWrapper);

        if (StrUtil.isBlank(queryWorktionDto.getSortColumn())) {
            queryWrapper.orderByDesc("create_time");
            queryWrapper.orderByDesc("id");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryWorktionDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted2(HangerWorktionQueryDto queryWorktionDto, QueryWrapper<Worktion> queryWrapper) {
        if (StrUtil.isNotBlank(queryWorktionDto.getCreator())) {
            queryWrapper.like("creator", queryWorktionDto.getCreator());
        }
        if (StrUtil.isNotBlank(queryWorktionDto.getEqCreator())) {
            queryWrapper.eq("creator", queryWorktionDto.getEqCreator());
        }


        if (StrUtil.isNotBlank(queryWorktionDto.getCreateName())) {
            queryWrapper.like("create_name", queryWorktionDto.getCreateName());
        }
        if (StrUtil.isNotBlank(queryWorktionDto.getEqCreateName())) {
            queryWrapper.eq("create_name", queryWorktionDto.getEqCreateName());
        }


        if (StrUtil.isNotBlank(queryWorktionDto.getUpdater())) {
            queryWrapper.like("updater", queryWorktionDto.getUpdater());
        }
        if (StrUtil.isNotBlank(queryWorktionDto.getEqUpdater())) {
            queryWrapper.eq("updater", queryWorktionDto.getEqUpdater());
        }


        if (StrUtil.isNotBlank(queryWorktionDto.getUpdateName())) {
            queryWrapper.like("update_name", queryWorktionDto.getUpdateName());
        }
        if (StrUtil.isNotBlank(queryWorktionDto.getEqUpdateName())) {
            queryWrapper.eq("update_name", queryWorktionDto.getEqUpdateName());
        }


        if (queryWorktionDto.getUpdateTime() != null) {
            queryWrapper.eq("update_time", queryWorktionDto.getUpdateTime());
        }


        if (queryWorktionDto.getDelFlag() != null) {
            queryWrapper.eq("del_flag", queryWorktionDto.getDelFlag());
        }

        // 创建时间条件
        if (queryWorktionDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryWorktionDto.getStartCreateTime());
        }
        if (queryWorktionDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryWorktionDto.getEndCreateTime());
        }
    }

    private void extracted1(HangerWorktionQueryDto queryWorktionDto, QueryWrapper<Worktion> queryWrapper) {
        if (StrUtil.isNotBlank(queryWorktionDto.getLoginUserId())) {
            queryWrapper.like("login_user_id", queryWorktionDto.getLoginUserId());
        }
        if (StrUtil.isNotBlank(queryWorktionDto.getEqLoginUserId())) {
            queryWrapper.eq("login_user_id", queryWorktionDto.getEqLoginUserId());
        }


        if (StrUtil.isNotBlank(queryWorktionDto.getLoginUserName())) {
            queryWrapper.like("login_user_name", queryWorktionDto.getLoginUserName());
        }
        if (StrUtil.isNotBlank(queryWorktionDto.getEqLoginUserName())) {
            queryWrapper.eq("login_user_name", queryWorktionDto.getEqLoginUserName());
        }


        if (StrUtil.isNotBlank(queryWorktionDto.getLoginUserNo())) {
            queryWrapper.like("login_user_no", queryWorktionDto.getLoginUserNo());
        }
        if (StrUtil.isNotBlank(queryWorktionDto.getEqLoginUserNo())) {
            queryWrapper.eq("login_user_no", queryWorktionDto.getEqLoginUserNo());
        }


        if (StrUtil.isNotBlank(queryWorktionDto.getDeviceTypeId())) {
            queryWrapper.like("device_type_id", queryWorktionDto.getDeviceTypeId());
        }
        if (StrUtil.isNotBlank(queryWorktionDto.getEqDeviceTypeId())) {
            queryWrapper.eq("device_type_id", queryWorktionDto.getEqDeviceTypeId());
        }


        if (StrUtil.isNotBlank(queryWorktionDto.getDeviceTypeCode())) {
            queryWrapper.like("device_type_code", queryWorktionDto.getDeviceTypeCode());
        }
        if (StrUtil.isNotBlank(queryWorktionDto.getEqDeviceTypeCode())) {
            queryWrapper.eq("device_type_code", queryWorktionDto.getEqDeviceTypeCode());
        }


        if (StrUtil.isNotBlank(queryWorktionDto.getDeviceTypeName())) {
            queryWrapper.like("device_type_name", queryWorktionDto.getDeviceTypeName());
        }
        if (StrUtil.isNotBlank(queryWorktionDto.getEqDeviceTypeName())) {
            queryWrapper.eq("device_type_name", queryWorktionDto.getEqDeviceTypeName());
        }
    }

    private void extracted(HangerWorktionQueryDto queryWorktionDto, QueryWrapper<Worktion> queryWrapper) {
        if (StrUtil.isNotBlank(queryWorktionDto.getTenantId())) {
            queryWrapper.eq("tenant_id", queryWorktionDto.getTenantId());
        }
        if (StrUtil.isNotBlank(queryWorktionDto.getEqTenantId())) {
            queryWrapper.eq("tenant_id", queryWorktionDto.getEqTenantId());
        }


        if (StrUtil.isNotBlank(queryWorktionDto.getWorktionCode())) {
            queryWrapper.like("worktion_code", queryWorktionDto.getWorktionCode());
        }
        if (StrUtil.isNotBlank(queryWorktionDto.getEqWorktionCode())) {
            queryWrapper.eq("worktion_code", queryWorktionDto.getEqWorktionCode());
        }


        if (StrUtil.isNotBlank(queryWorktionDto.getWorktionName())) {
            queryWrapper.like("worktion_name", queryWorktionDto.getWorktionName());
        }
        if (StrUtil.isNotBlank(queryWorktionDto.getEqWorktionName())) {
            queryWrapper.eq("worktion_name", queryWorktionDto.getEqWorktionName());
        }


        if (queryWorktionDto.getWorktionStatus() != null) {
            queryWrapper.eq("worktion_status", queryWorktionDto.getWorktionStatus());
        }


        if (StrUtil.isNotBlank(queryWorktionDto.getDeptId())) {
            queryWrapper.like("dept_id", queryWorktionDto.getDeptId());
        }
        if (StrUtil.isNotBlank(queryWorktionDto.getEqDeptId())) {
            queryWrapper.eq("dept_id", queryWorktionDto.getEqDeptId());
        }


        if (StrUtil.isNotBlank(queryWorktionDto.getDeptName())) {
            queryWrapper.like("dept_name", queryWorktionDto.getDeptName());
        }
        if (StrUtil.isNotBlank(queryWorktionDto.getEqDeptName())) {
            queryWrapper.eq("dept_name", queryWorktionDto.getEqDeptName());
        }


        if (StrUtil.isNotBlank(queryWorktionDto.getDeptCode())) {
            queryWrapper.like("dept_code", queryWorktionDto.getDeptCode());
        }
        if (StrUtil.isNotBlank(queryWorktionDto.getEqDeptCode())) {
            queryWrapper.eq("dept_code", queryWorktionDto.getEqDeptCode());
        }
    }
}
