package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.EmployeeAwardPenaltyAddDto;
import com.cnatii.mom.common.report.dto.modify.EmployeeAwardPenaltyModifyDto;
import com.cnatii.mom.common.report.dto.query.EmployeeAwardPenaltyQueryDto;
import com.cnatii.mom.common.report.dto.view.EmployeeAwardPenaltyViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.EmployeeAwardPenaltyBiz;
import com.cnatii.mom.report.dao.EmployeeAwardPenaltyDao;
import com.cnatii.mom.report.entity.EmployeeAwardPenalty;
import com.cnatii.mom.report.mapper.EmployeeAwardPenaltyMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 员工奖罚表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Service
public class EmployeeAwardPenaltyBizImpl extends ServiceImpl<EmployeeAwardPenaltyDao, EmployeeAwardPenalty> implements EmployeeAwardPenaltyBiz {

    private final EmployeeAwardPenaltyDao dao;

    @Autowired(required = false)
    public EmployeeAwardPenaltyBizImpl(EmployeeAwardPenaltyDao dao) {
        this.dao = dao;
    }


    /**
     * 新增员工奖罚表信息
     *
     * @param addEmployeeAwardPenaltyDto 新增员工奖罚表信息
     * @return 新增员工奖罚表信息
     */
    @Override
    public Boolean add(EmployeeAwardPenaltyAddDto addEmployeeAwardPenaltyDto) {
        EmployeeAwardPenalty info = EmployeeAwardPenaltyMapper.INSTANCE.addDto2Entity(addEmployeeAwardPenaltyDto);
        if (addEmployeeAwardPenaltyDto.getIsAutoFillSpecial() != null && addEmployeeAwardPenaltyDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addEmployeeAwardPenaltyDto.getIsAutoFill() != null && addEmployeeAwardPenaltyDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setDepartmentFullName(StringUtils.defaultString(info.getDepartmentFullName()));
        info.setAccountabilityImplementation(StringUtils.defaultString(info.getAccountabilityImplementation()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增员工奖罚表信息
     *
     * @param addEmployeeAwardPenaltyDtoList 批量新增员工奖罚表信息
     * @return 批量新增员工奖罚表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<EmployeeAwardPenaltyAddDto> addEmployeeAwardPenaltyDtoList) {
        List<EmployeeAwardPenalty> infoList = EmployeeAwardPenaltyMapper.INSTANCE.addDtoList2Entity(addEmployeeAwardPenaltyDtoList);
        if (addEmployeeAwardPenaltyDtoList.get(0).getIsAutoFill() != null && addEmployeeAwardPenaltyDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addEmployeeAwardPenaltyDtoList.get(0).getIsAutoFillSpecial() != null && addEmployeeAwardPenaltyDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (EmployeeAwardPenalty info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setDepartmentFullName(StringUtils.defaultString(info.getDepartmentFullName()));
            info.setAccountabilityImplementation(StringUtils.defaultString(info.getAccountabilityImplementation()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新员工奖罚表信息
     *
     * @param modifyEmployeeAwardPenaltyDto 更新员工奖罚表信息
     * @return 更新员工奖罚表信息
     */
    @Override
    public Boolean update(EmployeeAwardPenaltyModifyDto modifyEmployeeAwardPenaltyDto) {
        EmployeeAwardPenalty info = EmployeeAwardPenaltyMapper.INSTANCE.modifyDto2Entity(modifyEmployeeAwardPenaltyDto);
        if (modifyEmployeeAwardPenaltyDto.getIsAutoFillSpecial() != null && modifyEmployeeAwardPenaltyDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyEmployeeAwardPenaltyDto.getIsAutoFill() != null && modifyEmployeeAwardPenaltyDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<EmployeeAwardPenalty> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(EmployeeAwardPenalty::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除员工奖罚表信息
     *
     * @param id 员工奖罚表Id
     * @return 删除员工奖罚表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<EmployeeAwardPenalty> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(EmployeeAwardPenalty::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询员工奖罚表 信息
     *
     * @param queryEmployeeAwardPenaltyDto 查询员工奖罚表dto
     * @return 员工奖罚表 信息
     */
    @Override
    public EmployeeAwardPenalty queryByModel(EmployeeAwardPenaltyQueryDto queryEmployeeAwardPenaltyDto) {
        QueryWrapper<EmployeeAwardPenalty> queryWrapper = buildQueryWrapper(queryEmployeeAwardPenaltyDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据员工奖罚表ID查询员工奖罚表信息
     *
     * @param id 员工奖罚表ID
     * @return 根据员工奖罚表ID查询员工奖罚表信息
     */
    @Override
    public EmployeeAwardPenalty queryById(String id) {
        QueryWrapper<EmployeeAwardPenalty> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(EmployeeAwardPenalty::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询员工奖罚表列表（不分页）
     *
     * @param queryEmployeeAwardPenaltyDto 查询员工奖罚表dto
     * @return 员工奖罚表列表
     */
    @Override
    public List<EmployeeAwardPenalty> queryList(EmployeeAwardPenaltyQueryDto queryEmployeeAwardPenaltyDto) {

        // 1、查询员工奖罚表列表信息
        return dao.selectList(buildQueryWrapper(queryEmployeeAwardPenaltyDto));
    }


    /**
     * 分页查询员工奖罚表列表
     *
     * @param queryEmployeeAwardPenaltyDto 查询员工奖罚表dto
     * @return 员工奖罚表列表
     */
    @Override
    public PageInfo<EmployeeAwardPenaltyViewDto> queryEmployeeAwardPenaltyPage(EmployeeAwardPenaltyQueryDto queryEmployeeAwardPenaltyDto) {
        if (queryEmployeeAwardPenaltyDto.getIndex() != null && queryEmployeeAwardPenaltyDto.getSize() != null) {
            PageHelper.startPage(queryEmployeeAwardPenaltyDto.getIndex(), queryEmployeeAwardPenaltyDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询员工奖罚表列表信息
        List<EmployeeAwardPenalty> infoList = dao.selectList(buildQueryWrapper(queryEmployeeAwardPenaltyDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<EmployeeAwardPenalty> srcPageInfo = new PageInfo<>(infoList);

        return EmployeeAwardPenaltyMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<EmployeeAwardPenalty> buildQueryWrapper(EmployeeAwardPenaltyQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
