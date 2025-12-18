package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.AgencyMonthWagesAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencyMonthWagesModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencyMonthWagesQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyMonthWagesViewDto;
import com.cnatii.mom.pdm.biz.AgencyMonthWagesBiz;
import com.cnatii.mom.pdm.dao.AgencyMonthWagesDao;
import com.cnatii.mom.pdm.entity.AgencyMonthWages;
import com.cnatii.mom.pdm.mapper.AgencyMonthWagesMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 研发机构月工资表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@Service
public class AgencyMonthWagesBizImpl extends ServiceImpl<AgencyMonthWagesDao, AgencyMonthWages> implements AgencyMonthWagesBiz {

    private final AgencyMonthWagesDao dao;

    @Autowired(required = false)
    public AgencyMonthWagesBizImpl(AgencyMonthWagesDao dao) {
        this.dao = dao;
    }


    /**
     * 新增研发机构月工资表信息
     *
     * @param addAgencyMonthWagesDto 新增研发机构月工资表信息
     * @return 新增研发机构月工资表信息
     */
    @Override
    public Boolean add(AgencyMonthWagesAddDto addAgencyMonthWagesDto) {
        AgencyMonthWages info = AgencyMonthWagesMapper.INSTANCE.addDto2Entity(addAgencyMonthWagesDto);
        if (addAgencyMonthWagesDto.getIsAutoFillSpecial() != null && addAgencyMonthWagesDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setUserName(StringUtils.defaultString(info.getUserName()));
        info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));
        info.setAgencyCode(StringUtils.defaultString(info.getAgencyCode()));
        info.setAgencyName(StringUtils.defaultString(info.getAgencyName()));
        info.setMonth(StringUtils.defaultString(info.getMonth()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增研发机构月工资表信息
     *
     * @param addAgencyMonthWagesDtoList 批量新增研发机构月工资表信息
     * @return 批量新增研发机构月工资表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AgencyMonthWagesAddDto> addAgencyMonthWagesDtoList) {
        List<AgencyMonthWages> infoList = AgencyMonthWagesMapper.INSTANCE.addDtoList2Entity(addAgencyMonthWagesDtoList);
        if (addAgencyMonthWagesDtoList.get(0).getIsAutoFillSpecial() != null && addAgencyMonthWagesDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (AgencyMonthWages info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setUserName(StringUtils.defaultString(info.getUserName()));
            info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));
            info.setAgencyCode(StringUtils.defaultString(info.getAgencyCode()));
            info.setAgencyName(StringUtils.defaultString(info.getAgencyName()));
            info.setMonth(StringUtils.defaultString(info.getMonth()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新研发机构月工资表信息
     *
     * @param modifyAgencyMonthWagesDto 更新研发机构月工资表信息
     * @return 更新研发机构月工资表信息
     */
    @Override
    public Boolean update(AgencyMonthWagesModifyDto modifyAgencyMonthWagesDto) {
        AgencyMonthWages info = AgencyMonthWagesMapper.INSTANCE.modifyDto2Entity(modifyAgencyMonthWagesDto);
        if (modifyAgencyMonthWagesDto.getIsAutoFillSpecial() != null && modifyAgencyMonthWagesDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<AgencyMonthWages> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(AgencyMonthWages::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除研发机构月工资表信息
     *
     * @param id 研发机构月工资表Id
     * @return 删除研发机构月工资表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<AgencyMonthWages> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AgencyMonthWages::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询研发机构月工资表 信息
     *
     * @param queryAgencyMonthWagesDto 查询研发机构月工资表dto
     * @return 研发机构月工资表 信息
     */
    @Override
    public AgencyMonthWages queryByModel(AgencyMonthWagesQueryDto queryAgencyMonthWagesDto) {
        QueryWrapper<AgencyMonthWages> queryWrapper = buildQueryWrapper(queryAgencyMonthWagesDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据研发机构月工资表ID查询研发机构月工资表信息
     *
     * @param id 研发机构月工资表ID
     * @return 根据研发机构月工资表ID查询研发机构月工资表信息
     */
    @Override
    public AgencyMonthWages queryById(String id) {
        QueryWrapper<AgencyMonthWages> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AgencyMonthWages::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询研发机构月工资表列表（不分页）
     *
     * @param queryAgencyMonthWagesDto 查询研发机构月工资表dto
     * @return 研发机构月工资表列表
     */
    @Override
    public List<AgencyMonthWages> queryList(AgencyMonthWagesQueryDto queryAgencyMonthWagesDto) {

        // 1、查询研发机构月工资表列表信息
        return dao.selectList(buildQueryWrapper(queryAgencyMonthWagesDto));
    }


    /**
     * 分页查询研发机构月工资表列表
     *
     * @param queryAgencyMonthWagesDto 查询研发机构月工资表dto
     * @return 研发机构月工资表列表
     */
    @Override
    public PageInfo<AgencyMonthWagesViewDto> queryAgencyMonthWagesPage(AgencyMonthWagesQueryDto queryAgencyMonthWagesDto) {
        if (queryAgencyMonthWagesDto.getIndex() != null && queryAgencyMonthWagesDto.getSize() != null) {
            PageHelper.startPage(queryAgencyMonthWagesDto.getIndex(), queryAgencyMonthWagesDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询研发机构月工资表列表信息
        List<AgencyMonthWages> infoList = dao.selectList(buildQueryWrapper(queryAgencyMonthWagesDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<AgencyMonthWages> srcPageInfo = new PageInfo<>(infoList);

        return AgencyMonthWagesMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }



    /**
     * 组装查询研发机构月工资表条件信息
     *
     * @param queryAgencyMonthWagesDto 查询研发机构月工资表dto
     * @return 查询研发机构月工资表条件
     */
    private QueryWrapper<AgencyMonthWages> buildQueryWrapper(AgencyMonthWagesQueryDto queryAgencyMonthWagesDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryAgencyMonthWagesDto);
    }
}
