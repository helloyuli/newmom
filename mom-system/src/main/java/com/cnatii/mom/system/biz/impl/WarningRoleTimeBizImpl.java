package com.cnatii.mom.system.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.system.dto.add.WarningRoleTimeAddDto;
import com.cnatii.mom.common.system.dto.modify.WarningRoleTimeModifyDto;
import com.cnatii.mom.common.system.dto.query.WarningRoleTimeQueryDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleTimeViewDto;
import com.cnatii.mom.system.biz.WarningRoleTimeBiz;
import com.cnatii.mom.system.dao.WarningRoleTimeDao;
import com.cnatii.mom.system.entity.WarningRoleTime;
import com.cnatii.mom.system.mapper.WarningRoleTimeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 消息预警规则时间表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@Service
public class WarningRoleTimeBizImpl extends ServiceImpl<WarningRoleTimeDao, WarningRoleTime> implements WarningRoleTimeBiz {

    private final WarningRoleTimeDao dao;

    @Autowired(required = false)
    public WarningRoleTimeBizImpl(WarningRoleTimeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增消息预警规则时间表信息
     *
     * @param addWarningRoleTimeDto 新增消息预警规则时间表信息
     * @return 新增消息预警规则时间表信息
     */
    @Override
    public Boolean add(WarningRoleTimeAddDto addWarningRoleTimeDto) {
        WarningRoleTime info = WarningRoleTimeMapper.INSTANCE.addDto2Entity(addWarningRoleTimeDto);
        if (addWarningRoleTimeDto.getIsAutoFillSpecial() != null && addWarningRoleTimeDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addWarningRoleTimeDto.getIsAutoFill() != null && addWarningRoleTimeDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setWarningRoleId(StringUtils.defaultString(info.getWarningRoleId()));
        info.setWarningRoleCode(StringUtils.defaultString(info.getWarningRoleCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增消息预警规则时间表信息
     *
     * @param addWarningRoleTimeDtoList 批量新增消息预警规则时间表信息
     * @return 批量新增消息预警规则时间表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WarningRoleTimeAddDto> addWarningRoleTimeDtoList) {
        List<WarningRoleTime> infoList = WarningRoleTimeMapper.INSTANCE.addDtoList2Entity(addWarningRoleTimeDtoList);
        if (addWarningRoleTimeDtoList.get(0).getIsAutoFill() != null && addWarningRoleTimeDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addWarningRoleTimeDtoList.get(0).getIsAutoFillSpecial() != null && addWarningRoleTimeDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (WarningRoleTime info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWarningRoleId(StringUtils.defaultString(info.getWarningRoleId()));
            info.setWarningRoleCode(StringUtils.defaultString(info.getWarningRoleCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新消息预警规则时间表信息
     *
     * @param modifyWarningRoleTimeDto 更新消息预警规则时间表信息
     * @return 更新消息预警规则时间表信息
     */
    @Override
    public Boolean update(WarningRoleTimeModifyDto modifyWarningRoleTimeDto) {
        WarningRoleTime info = WarningRoleTimeMapper.INSTANCE.modifyDto2Entity(modifyWarningRoleTimeDto);
        if (modifyWarningRoleTimeDto.getIsAutoFillSpecial() != null && modifyWarningRoleTimeDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyWarningRoleTimeDto.getIsAutoFill() != null && modifyWarningRoleTimeDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<WarningRoleTime> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(WarningRoleTime::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除消息预警规则时间表信息
     *
     * @param id 消息预警规则时间表Id
     * @return 删除消息预警规则时间表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<WarningRoleTime> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WarningRoleTime::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询消息预警规则时间表 信息
     *
     * @param queryWarningRoleTimeDto 查询消息预警规则时间表dto
     * @return 消息预警规则时间表 信息
     */
    @Override
    public WarningRoleTime queryByModel(WarningRoleTimeQueryDto queryWarningRoleTimeDto) {
        QueryWrapper<WarningRoleTime> queryWrapper = buildQueryWrapper(queryWarningRoleTimeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据消息预警规则时间表ID查询消息预警规则时间表信息
     *
     * @param id 消息预警规则时间表ID
     * @return 根据消息预警规则时间表ID查询消息预警规则时间表信息
     */
    @Override
    public WarningRoleTime queryById(String id) {
        QueryWrapper<WarningRoleTime> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WarningRoleTime::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询消息预警规则时间表列表（不分页）
     *
     * @param queryWarningRoleTimeDto 查询消息预警规则时间表dto
     * @return 消息预警规则时间表列表
     */
    @Override
    public List<WarningRoleTime> queryList(WarningRoleTimeQueryDto queryWarningRoleTimeDto) {

        // 1、查询消息预警规则时间表列表信息
        return dao.selectList(buildQueryWrapper(queryWarningRoleTimeDto));
    }


    /**
     * 分页查询消息预警规则时间表列表
     *
     * @param queryWarningRoleTimeDto 查询消息预警规则时间表dto
     * @return 消息预警规则时间表列表
     */
    @Override
    public PageInfo<WarningRoleTimeViewDto> queryWarningRoleTimePage(WarningRoleTimeQueryDto queryWarningRoleTimeDto) {
        if (queryWarningRoleTimeDto.getIndex() != null && queryWarningRoleTimeDto.getSize() != null) {
            PageHelper.startPage(queryWarningRoleTimeDto.getIndex(), queryWarningRoleTimeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询消息预警规则时间表列表信息
        List<WarningRoleTime> infoList = dao.selectList(buildQueryWrapper(queryWarningRoleTimeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<WarningRoleTime> srcPageInfo = new PageInfo<>(infoList);

        return WarningRoleTimeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<WarningRoleTime> buildQueryWrapper(WarningRoleTimeQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }


}
