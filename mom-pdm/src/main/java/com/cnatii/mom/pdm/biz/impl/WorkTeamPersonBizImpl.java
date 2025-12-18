package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.WorkTeamPersonAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WorkTeamPersonModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamPersonQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WorkTeamPersonViewDto;
import com.cnatii.mom.pdm.biz.WorkTeamPersonBiz;
import com.cnatii.mom.pdm.dao.WorkTeamPersonDao;
import com.cnatii.mom.pdm.entity.WorkTeamPerson;
import com.cnatii.mom.pdm.mapper.WorkTeamPersonMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 班组人员表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class WorkTeamPersonBizImpl extends ServiceImpl<WorkTeamPersonDao, WorkTeamPerson> implements WorkTeamPersonBiz {

    private final WorkTeamPersonDao dao;

    @Autowired(required = false)
    public WorkTeamPersonBizImpl(WorkTeamPersonDao dao) {
        this.dao = dao;
    }


    /**
     * 新增班组人员表信息
     *
     * @param addWorkTeamPersonDto 新增班组人员表信息
     * @return 新增班组人员表信息
     */
    @Override
    public Boolean add(WorkTeamPersonAddDto addWorkTeamPersonDto) {
        WorkTeamPerson info = WorkTeamPersonMapper.INSTANCE.addDto2Entity(addWorkTeamPersonDto);
        if (addWorkTeamPersonDto.getIsAutoFillSpecial() != null && addWorkTeamPersonDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addWorkTeamPersonDto.getIsAutoFill() != null && addWorkTeamPersonDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setWorkTeamId(StringUtils.defaultString(info.getWorkTeamId()));
        info.setPersonId(StringUtils.defaultString(info.getPersonId()));
        info.setPersonName(StringUtils.defaultString(info.getPersonName()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增班组人员表信息
     *
     * @param addWorkTeamPersonDtoList 批量新增班组人员表信息
     * @return 批量新增班组人员表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WorkTeamPersonAddDto> addWorkTeamPersonDtoList) {
        List<WorkTeamPerson> infoList = WorkTeamPersonMapper.INSTANCE.addDtoList2Entity(addWorkTeamPersonDtoList);
        if (addWorkTeamPersonDtoList.get(0).getIsAutoFill() != null && addWorkTeamPersonDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addWorkTeamPersonDtoList.get(0).getIsAutoFillSpecial() != null && addWorkTeamPersonDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (WorkTeamPerson info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWorkTeamId(StringUtils.defaultString(info.getWorkTeamId()));
            info.setPersonId(StringUtils.defaultString(info.getPersonId()));
            info.setPersonName(StringUtils.defaultString(info.getPersonName()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新班组人员表信息
     *
     * @param modifyWorkTeamPersonDto 更新班组人员表信息
     * @return 更新班组人员表信息
     */
    @Override
    public Boolean update(WorkTeamPersonModifyDto modifyWorkTeamPersonDto) {
        WorkTeamPerson info = WorkTeamPersonMapper.INSTANCE.modifyDto2Entity(modifyWorkTeamPersonDto);
        if (modifyWorkTeamPersonDto.getIsAutoFillSpecial() != null && modifyWorkTeamPersonDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyWorkTeamPersonDto.getIsAutoFill() != null && modifyWorkTeamPersonDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<WorkTeamPerson> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(WorkTeamPerson::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除班组人员表信息
     *
     * @param id 班组人员表Id
     * @return 删除班组人员表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<WorkTeamPerson> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WorkTeamPerson::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询班组人员表 信息
     *
     * @param queryWorkTeamPersonDto 查询班组人员表dto
     * @return 班组人员表 信息
     */
    @Override
    public WorkTeamPerson queryByModel(WorkTeamPersonQueryDto queryWorkTeamPersonDto) {
        QueryWrapper<WorkTeamPerson> queryWrapper = buildQueryWrapper(queryWorkTeamPersonDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据班组人员表ID查询班组人员表信息
     *
     * @param id 班组人员表ID
     * @return 根据班组人员表ID查询班组人员表信息
     */
    @Override
    public WorkTeamPerson queryById(String id) {
        QueryWrapper<WorkTeamPerson> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WorkTeamPerson::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询班组人员表列表（不分页）
     *
     * @param queryWorkTeamPersonDto 查询班组人员表dto
     * @return 班组人员表列表
     */
    @Override
    public List<WorkTeamPerson> queryList(WorkTeamPersonQueryDto queryWorkTeamPersonDto) {

        // 1、查询班组人员表列表信息
        return dao.selectList(buildQueryWrapper(queryWorkTeamPersonDto));
    }


    /**
     * 分页查询班组人员表列表
     *
     * @param queryWorkTeamPersonDto 查询班组人员表dto
     * @return 班组人员表列表
     */
    @Override
    public PageInfo<WorkTeamPersonViewDto> queryWorkTeamPersonPage(WorkTeamPersonQueryDto queryWorkTeamPersonDto) {
        if (queryWorkTeamPersonDto.getIndex() != null && queryWorkTeamPersonDto.getSize() != null) {
            PageHelper.startPage(queryWorkTeamPersonDto.getIndex(), queryWorkTeamPersonDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询班组人员表列表信息
        List<WorkTeamPerson> infoList = dao.selectList(buildQueryWrapper(queryWorkTeamPersonDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<WorkTeamPerson> srcPageInfo = new PageInfo<>(infoList);

        return WorkTeamPersonMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 分页查询班组人员表列表
     *
     * @param queryWorkTeamPersonDto 筛选条件
     * @return 分页结果
     */
    @Override
    public PageInfo<WorkTeamPersonViewDto> queryCorrelationPage(WorkTeamPersonQueryDto queryWorkTeamPersonDto) {
        if (queryWorkTeamPersonDto.getIndex() != null && queryWorkTeamPersonDto.getSize() != null) {
            PageHelper.startPage(queryWorkTeamPersonDto.getIndex(), queryWorkTeamPersonDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }



        // 1、查询班组人员表列表信息
        List<WorkTeamPerson> infoList = dao.queryCorrelationPage(queryWorkTeamPersonDto);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<WorkTeamPerson> srcPageInfo = new PageInfo<>(infoList);

        return WorkTeamPersonMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询班组人员表条件信息
     *
     * @param queryWorkTeamPersonDto 查询班组人员表dto
     * @return 查询班组人员表条件
     */
    private QueryWrapper<WorkTeamPerson> buildQueryWrapper(WorkTeamPersonQueryDto queryWorkTeamPersonDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryWorkTeamPersonDto);
    }
}
