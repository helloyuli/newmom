package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.report.dto.add.YearProductionAddDto;
import com.cnatii.mom.common.report.dto.modify.YearProductionModifyDto;
import com.cnatii.mom.common.report.dto.query.YearProductionQueryDto;
import com.cnatii.mom.common.report.dto.view.YearProductionViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.YearProductionBiz;
import com.cnatii.mom.report.dao.YearProductionDao;
import com.cnatii.mom.report.entity.YearProduction;
import com.cnatii.mom.report.mapper.YearProductionMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author sxm
 * @since 2024-04-19
 */
@Service
public class YearProductionBizImpl extends ServiceImpl<YearProductionDao, YearProduction> implements YearProductionBiz {

    private final YearProductionDao dao;

    @Autowired(required = false)
    public YearProductionBizImpl(YearProductionDao dao) {
        this.dao = dao;
    }


    /**
     * 新增信息
     *
     * @param addYearProductionDto 新增信息
     * @return 新增信息
     */
    @Override
    public Boolean add(YearProductionAddDto addYearProductionDto) {
        YearProduction info = YearProductionMapper.INSTANCE.addDto2Entity(addYearProductionDto);
        LocalDateTime now = LocalDateTime.now();
        info.setCreateTime(now);
        info.setUpdateTime(now);
        info.setTenantId(TenantEnum.CHANGTING.getCode());
        return dao.insert(info) > 0;
    }


    /**
     * 批量新增信息
     *
     * @param addYearProductionDtoList 批量新增信息
     * @return 批量新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<YearProductionAddDto> addYearProductionDtoList) {
        List<YearProduction> infoList = YearProductionMapper.INSTANCE.addDtoList2Entity(addYearProductionDtoList);
        LocalDateTime now = LocalDateTime.now();
        for (YearProduction info : infoList) {
            info.setTenantId(TenantEnum.CHANGTING.getCode());
            info.setCreateTime(now);
            info.setUpdateTime(now);
        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新信息
     *
     * @param modifyYearProductionDto 更新信息
     * @return 更新信息
     */
    @Override
    public Boolean update(YearProductionModifyDto modifyYearProductionDto) {
        YearProduction info = YearProductionMapper.INSTANCE.modifyDto2Entity(modifyYearProductionDto);
        info.setUpdateTime(LocalDateTime.now());
        UpdateWrapper<YearProduction> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(YearProduction::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<YearProduction> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(YearProduction::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询 信息
     *
     * @param queryYearProductionDto 查询dto
     * @return 信息
     */
    @Override
    public YearProduction queryByModel(YearProductionQueryDto queryYearProductionDto) {
        QueryWrapper<YearProduction> queryWrapper = buildQueryWrapper(queryYearProductionDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    @Override
    public YearProduction queryById(String id) {
        QueryWrapper<YearProduction> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(YearProduction::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryYearProductionDto 查询dto
     * @return 列表
     */
    @Override
    public List<YearProduction> queryList(YearProductionQueryDto queryYearProductionDto) {

        // 1、查询列表信息
        return dao.selectList(buildQueryWrapper(queryYearProductionDto));
    }


    /**
     * 分页查询列表
     *
     * @param queryYearProductionDto 查询dto
     * @return 列表
     */
    @Override
    public PageInfo<YearProductionViewDto> queryYearProductionPage(YearProductionQueryDto queryYearProductionDto) {
        if (queryYearProductionDto.getIndex() != null && queryYearProductionDto.getSize() != null) {
            PageHelper.startPage(queryYearProductionDto.getIndex(), queryYearProductionDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询列表信息
        List<YearProduction> infoList = dao.selectList(buildQueryWrapper(queryYearProductionDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<YearProduction> srcPageInfo = new PageInfo<>(infoList);

        return YearProductionMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<YearProduction> buildQueryWrapper(YearProductionQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
