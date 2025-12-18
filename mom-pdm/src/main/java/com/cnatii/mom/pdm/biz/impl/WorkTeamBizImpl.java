package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.WorkTeamAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WorkTeamModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WorkTeamViewDto;
import com.cnatii.mom.pdm.biz.WorkTeamBiz;
import com.cnatii.mom.pdm.dao.WorkTeamDao;
import com.cnatii.mom.pdm.entity.WorkTeam;
import com.cnatii.mom.pdm.mapper.WorkTeamMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 班组管理表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class WorkTeamBizImpl extends ServiceImpl<WorkTeamDao, WorkTeam> implements WorkTeamBiz {

    private final WorkTeamDao dao;

    @Autowired(required = false)
    public WorkTeamBizImpl(WorkTeamDao dao) {
        this.dao = dao;
    }


    /**
     * 新增班组管理表信息
     *
     * @param addWorkTeamDto 新增班组管理表信息
     * @return 新增班组管理表信息
     */
    @Override
    public Boolean add(WorkTeamAddDto addWorkTeamDto) {
        WorkTeam info = WorkTeamMapper.INSTANCE.addDto2Entity(addWorkTeamDto);
        if (addWorkTeamDto.getIsAutoFillSpecial() != null && addWorkTeamDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addWorkTeamDto.getIsAutoFill() != null && addWorkTeamDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setTeamNo(StringUtils.defaultString(info.getTeamNo()));
        info.setTeamName(StringUtils.defaultString(info.getTeamName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增班组管理表信息
     *
     * @param addWorkTeamDtoList 批量新增班组管理表信息
     * @return 批量新增班组管理表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WorkTeamAddDto> addWorkTeamDtoList) {
        List<WorkTeam> infoList = WorkTeamMapper.INSTANCE.addDtoList2Entity(addWorkTeamDtoList);
        if (addWorkTeamDtoList.get(0).getIsAutoFill() != null && addWorkTeamDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addWorkTeamDtoList.get(0).getIsAutoFillSpecial() != null && addWorkTeamDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (WorkTeam info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setTeamNo(StringUtils.defaultString(info.getTeamNo()));
            info.setTeamName(StringUtils.defaultString(info.getTeamName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新班组管理表信息
     *
     * @param modifyWorkTeamDto 更新班组管理表信息
     * @return 更新班组管理表信息
     */
    @Override
    public Boolean update(WorkTeamModifyDto modifyWorkTeamDto) {
        WorkTeam info = WorkTeamMapper.INSTANCE.modifyDto2Entity(modifyWorkTeamDto);
        if (modifyWorkTeamDto.getIsAutoFillSpecial() != null && modifyWorkTeamDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyWorkTeamDto.getIsAutoFill() != null && modifyWorkTeamDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<WorkTeam> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(WorkTeam::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除班组管理表信息
     *
     * @param id 班组管理表Id
     * @return 删除班组管理表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<WorkTeam> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WorkTeam::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询班组管理表 信息
     *
     * @param queryWorkTeamDto 查询班组管理表dto
     * @return 班组管理表 信息
     */
    @Override
    public WorkTeam queryByModel(WorkTeamQueryDto queryWorkTeamDto) {
        QueryWrapper<WorkTeam> queryWrapper = buildQueryWrapper(queryWorkTeamDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据班组管理表ID查询班组管理表信息
     *
     * @param id 班组管理表ID
     * @return 根据班组管理表ID查询班组管理表信息
     */
    @Override
    public WorkTeam queryById(String id) {
        QueryWrapper<WorkTeam> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WorkTeam::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询班组管理表列表（不分页）
     *
     * @param queryWorkTeamDto 查询班组管理表dto
     * @return 班组管理表列表
     */
    @Override
    public List<WorkTeam> queryList(WorkTeamQueryDto queryWorkTeamDto) {

        // 1、查询班组管理表列表信息
        return dao.selectList(buildQueryWrapper(queryWorkTeamDto));
    }


    /**
     * 分页查询班组管理表列表
     *
     * @param queryWorkTeamDto 查询班组管理表dto
     * @return 班组管理表列表
     */
    @Override
    public PageInfo<WorkTeamViewDto> queryWorkTeamPage(WorkTeamQueryDto queryWorkTeamDto) {
        if (queryWorkTeamDto.getIndex() != null && queryWorkTeamDto.getSize() != null) {
            PageHelper.startPage(queryWorkTeamDto.getIndex(), queryWorkTeamDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询班组管理表列表信息
        List<WorkTeam> infoList = dao.selectList(buildQueryWrapper(queryWorkTeamDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<WorkTeam> srcPageInfo = new PageInfo<>(infoList);

        return WorkTeamMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public int totoalCount() {

        return dao.totoalCount();
    }

    /**
     * 组装查询班组管理表条件信息
     *
     * @param queryWorkTeamDto 查询班组管理表dto
     * @return 查询班组管理表条件
     */
    private QueryWrapper<WorkTeam> buildQueryWrapper(WorkTeamQueryDto queryWorkTeamDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryWorkTeamDto);
    }
}
