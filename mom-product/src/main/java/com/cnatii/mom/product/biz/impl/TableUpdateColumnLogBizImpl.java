package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.TableUpdateColumnLogAddDto;
import com.cnatii.mom.common.product.dto.modify.TableUpdateColumnLogModifyDto;
import com.cnatii.mom.common.product.dto.query.TableUpdateColumnLogQueryDto;
import com.cnatii.mom.common.product.dto.view.TableUpdateColumnLogViewDto;
import com.cnatii.mom.product.biz.TableUpdateColumnLogBiz;
import com.cnatii.mom.product.dao.TableUpdateColumnLogDao;
import com.cnatii.mom.product.entity.TableUpdateColumnLog;
import com.cnatii.mom.product.mapper.TableUpdateColumnLogMapper;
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
 * 表字段更新记录 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-11-24
 */
@Service
public class TableUpdateColumnLogBizImpl extends ServiceImpl<TableUpdateColumnLogDao, TableUpdateColumnLog> implements TableUpdateColumnLogBiz {

    private final TableUpdateColumnLogDao dao;

    @Autowired(required = false)
    public TableUpdateColumnLogBizImpl(TableUpdateColumnLogDao dao) {
        this.dao = dao;
    }


    /**
     * 新增表字段更新记录信息
     *
     * @param addTableUpdateColumnLogDto 新增表字段更新记录信息
     * @return 新增表字段更新记录信息
     */
    @Override
    public Boolean add(TableUpdateColumnLogAddDto addTableUpdateColumnLogDto) {
        TableUpdateColumnLog info = TableUpdateColumnLogMapper.INSTANCE.addDto2Entity(addTableUpdateColumnLogDto);
        if (addTableUpdateColumnLogDto.getIsAutoFillSpecial() != null && addTableUpdateColumnLogDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setBusinessId(StringUtils.defaultString(info.getBusinessId()));
        info.setBusinessTable(StringUtils.defaultString(info.getBusinessTable()));
        info.setUpdateColumn(StringUtils.defaultString(info.getUpdateColumn()));
        info.setUpdateColumnName(StringUtils.defaultString(info.getUpdateColumnName()));
        info.setUpdateBefore(StringUtils.defaultString(info.getUpdateBefore()));
        info.setUpdateAfter(StringUtils.defaultString(info.getUpdateAfter()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增表字段更新记录信息
     *
     * @param addTableUpdateColumnLogDtoList 批量新增表字段更新记录信息
     * @return 批量新增表字段更新记录信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<TableUpdateColumnLogAddDto> addTableUpdateColumnLogDtoList) {
        List<TableUpdateColumnLog> infoList = TableUpdateColumnLogMapper.INSTANCE.addDtoList2Entity(addTableUpdateColumnLogDtoList);
        if (addTableUpdateColumnLogDtoList.get(0).getIsAutoFillSpecial() != null && addTableUpdateColumnLogDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (TableUpdateColumnLog info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setBusinessId(StringUtils.defaultString(info.getBusinessId()));
            info.setBusinessTable(StringUtils.defaultString(info.getBusinessTable()));
            info.setUpdateColumn(StringUtils.defaultString(info.getUpdateColumn()));
            info.setUpdateColumnName(StringUtils.defaultString(info.getUpdateColumnName()));
            info.setUpdateBefore(StringUtils.defaultString(info.getUpdateBefore()));
            info.setUpdateAfter(StringUtils.defaultString(info.getUpdateAfter()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新表字段更新记录信息
     *
     * @param modifyTableUpdateColumnLogDto 更新表字段更新记录信息
     * @return 更新表字段更新记录信息
     */
    @Override
    public Boolean update(TableUpdateColumnLogModifyDto modifyTableUpdateColumnLogDto) {
        TableUpdateColumnLog info = TableUpdateColumnLogMapper.INSTANCE.modifyDto2Entity(modifyTableUpdateColumnLogDto);
        if (modifyTableUpdateColumnLogDto.getIsAutoFillSpecial() != null && modifyTableUpdateColumnLogDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<TableUpdateColumnLog> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(TableUpdateColumnLog::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除表字段更新记录信息
     *
     * @param id 表字段更新记录Id
     * @return 删除表字段更新记录信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<TableUpdateColumnLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TableUpdateColumnLog::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询表字段更新记录 信息
     *
     * @param queryTableUpdateColumnLogDto 查询表字段更新记录dto
     * @return 表字段更新记录 信息
     */
    @Override
    public TableUpdateColumnLog queryByModel(TableUpdateColumnLogQueryDto queryTableUpdateColumnLogDto) {
        QueryWrapper<TableUpdateColumnLog> queryWrapper = buildQueryWrapper(queryTableUpdateColumnLogDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据表字段更新记录ID查询表字段更新记录信息
     *
     * @param id 表字段更新记录ID
     * @return 根据表字段更新记录ID查询表字段更新记录信息
     */
    @Override
    public TableUpdateColumnLog queryById(String id) {
        QueryWrapper<TableUpdateColumnLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TableUpdateColumnLog::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询表字段更新记录列表（不分页）
     *
     * @param queryTableUpdateColumnLogDto 查询表字段更新记录dto
     * @return 表字段更新记录列表
     */
    @Override
    public List<TableUpdateColumnLog> queryList(TableUpdateColumnLogQueryDto queryTableUpdateColumnLogDto) {

        // 1、查询表字段更新记录列表信息
        return dao.selectList(buildQueryWrapper(queryTableUpdateColumnLogDto));
    }


    /**
     * 分页查询表字段更新记录列表
     *
     * @param queryTableUpdateColumnLogDto 查询表字段更新记录dto
     * @return 表字段更新记录列表
     */
    @Override
    public PageInfo<TableUpdateColumnLogViewDto> queryTableUpdateColumnLogPage(TableUpdateColumnLogQueryDto queryTableUpdateColumnLogDto) {
        if (queryTableUpdateColumnLogDto.getIndex() != null && queryTableUpdateColumnLogDto.getSize() != null) {
            PageHelper.startPage(queryTableUpdateColumnLogDto.getIndex(), queryTableUpdateColumnLogDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询表字段更新记录列表信息
        List<TableUpdateColumnLog> infoList = dao.selectList(buildQueryWrapper(queryTableUpdateColumnLogDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<TableUpdateColumnLog> srcPageInfo = new PageInfo<>(infoList);

        return TableUpdateColumnLogMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询表字段更新记录条件信息
     *
     * @param queryTableUpdateColumnLogDto 查询表字段更新记录dto
     * @return 查询表字段更新记录条件
     */
    private QueryWrapper<TableUpdateColumnLog> buildQueryWrapper(TableUpdateColumnLogQueryDto queryTableUpdateColumnLogDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryTableUpdateColumnLogDto);
    }
}