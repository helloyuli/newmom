package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.AgencySalaryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencySalaryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencySalaryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencySalaryViewDto;
import com.cnatii.mom.pdm.biz.AgencySalaryBiz;
import com.cnatii.mom.pdm.dao.AgencySalaryDao;
import com.cnatii.mom.pdm.entity.AgencySalary;
import com.cnatii.mom.pdm.mapper.AgencySalaryMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 研发机构薪资表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@Service
public class AgencySalaryBizImpl extends ServiceImpl<AgencySalaryDao, AgencySalary> implements AgencySalaryBiz {

    private final AgencySalaryDao dao;

    @Autowired(required = false)
    public AgencySalaryBizImpl(AgencySalaryDao dao) {
        this.dao = dao;
    }


    /**
     * 新增研发机构薪资表信息
     *
     * @param addAgencySalaryDto 新增研发机构薪资表信息
     * @return 新增研发机构薪资表信息
     */
    @Override
    public Boolean add(AgencySalaryAddDto addAgencySalaryDto) {
        AgencySalary info = AgencySalaryMapper.INSTANCE.addDto2Entity(addAgencySalaryDto);
        if (addAgencySalaryDto.getIsAutoFillSpecial() != null && addAgencySalaryDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setAgencyCode(StringUtils.defaultString(info.getAgencyCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增研发机构薪资表信息
     *
     * @param addAgencySalaryDtoList 批量新增研发机构薪资表信息
     * @return 批量新增研发机构薪资表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AgencySalaryAddDto> addAgencySalaryDtoList) {
        List<AgencySalary> infoList = AgencySalaryMapper.INSTANCE.addDtoList2Entity(addAgencySalaryDtoList);
        if (addAgencySalaryDtoList.get(0).getIsAutoFillSpecial() != null && addAgencySalaryDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (AgencySalary info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setAgencyCode(StringUtils.defaultString(info.getAgencyCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新研发机构薪资表信息
     *
     * @param modifyAgencySalaryDto 更新研发机构薪资表信息
     * @return 更新研发机构薪资表信息
     */
    @Override
    public Boolean update(AgencySalaryModifyDto modifyAgencySalaryDto) {
        AgencySalary info = AgencySalaryMapper.INSTANCE.modifyDto2Entity(modifyAgencySalaryDto);
        if (modifyAgencySalaryDto.getIsAutoFillSpecial() != null && modifyAgencySalaryDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<AgencySalary> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(AgencySalary::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除研发机构薪资表信息
     *
     * @param id 研发机构薪资表Id
     * @return 删除研发机构薪资表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<AgencySalary> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AgencySalary::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询研发机构薪资表 信息
     *
     * @param queryAgencySalaryDto 查询研发机构薪资表dto
     * @return 研发机构薪资表 信息
     */
    @Override
    public AgencySalary queryByModel(AgencySalaryQueryDto queryAgencySalaryDto) {
        QueryWrapper<AgencySalary> queryWrapper = buildQueryWrapper(queryAgencySalaryDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据研发机构薪资表ID查询研发机构薪资表信息
     *
     * @param id 研发机构薪资表ID
     * @return 根据研发机构薪资表ID查询研发机构薪资表信息
     */
    @Override
    public AgencySalary queryById(String id) {
        QueryWrapper<AgencySalary> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AgencySalary::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询研发机构薪资表列表（不分页）
     *
     * @param queryAgencySalaryDto 查询研发机构薪资表dto
     * @return 研发机构薪资表列表
     */
    @Override
    public List<AgencySalary> queryList(AgencySalaryQueryDto queryAgencySalaryDto) {

        // 1、查询研发机构薪资表列表信息
        return dao.selectList(buildQueryWrapper(queryAgencySalaryDto));
    }


    /**
     * 分页查询研发机构薪资表列表
     *
     * @param queryAgencySalaryDto 查询研发机构薪资表dto
     * @return 研发机构薪资表列表
     */
    @Override
    public PageInfo<AgencySalaryViewDto> queryAgencySalaryPage(AgencySalaryQueryDto queryAgencySalaryDto) {
        if (queryAgencySalaryDto.getIndex() != null && queryAgencySalaryDto.getSize() != null) {
            PageHelper.startPage(queryAgencySalaryDto.getIndex(), queryAgencySalaryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询研发机构薪资表列表信息
        List<AgencySalary> infoList = dao.selectList(buildQueryWrapper(queryAgencySalaryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<AgencySalary> srcPageInfo = new PageInfo<>(infoList);

        return AgencySalaryMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询研发机构薪资表条件信息
     *
     * @param queryAgencySalaryDto 查询研发机构薪资表dto
     * @return 查询研发机构薪资表条件
     */
    private QueryWrapper<AgencySalary> buildQueryWrapper(AgencySalaryQueryDto queryAgencySalaryDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryAgencySalaryDto);
    }
}
