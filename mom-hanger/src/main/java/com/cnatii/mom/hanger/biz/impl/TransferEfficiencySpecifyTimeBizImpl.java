package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.hanger.dto.add.TransferEfficiencySpecifyTimeAddDto;
import com.cnatii.mom.common.hanger.dto.modify.TransferEfficiencySpecifyTimeModifyDto;
import com.cnatii.mom.common.hanger.dto.query.TransferEfficiencySpecifyTimeQueryDto;
import com.cnatii.mom.common.hanger.dto.view.TransferEfficiencySpecifyTimeViewDto;
import com.cnatii.mom.hanger.biz.TransferEfficiencySpecifyTimeBiz;
import com.cnatii.mom.hanger.dao.TransferEfficiencySpecifyTimeDao;
import com.cnatii.mom.hanger.entity.TransferEfficiencySpecifyTime;
import com.cnatii.mom.hanger.mapper.TransferEfficiencySpecifyTimeMapper;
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
 * 转款效率指定时间表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-08-19
 */
@Service
public class TransferEfficiencySpecifyTimeBizImpl extends ServiceImpl<TransferEfficiencySpecifyTimeDao, TransferEfficiencySpecifyTime> implements TransferEfficiencySpecifyTimeBiz {

    private final TransferEfficiencySpecifyTimeDao dao;

    @Autowired(required = false)
    public TransferEfficiencySpecifyTimeBizImpl(TransferEfficiencySpecifyTimeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增转款效率指定时间表信息
     *
     * @param addTransferEfficiencySpecifyTimeDto 新增转款效率指定时间表信息
     * @return 新增转款效率指定时间表信息
     */
    @Override
    public Boolean add(TransferEfficiencySpecifyTimeAddDto addTransferEfficiencySpecifyTimeDto) {
        TransferEfficiencySpecifyTime info = TransferEfficiencySpecifyTimeMapper.INSTANCE.addDto2Entity(addTransferEfficiencySpecifyTimeDto);
        if (addTransferEfficiencySpecifyTimeDto.getIsAutoFillSpecial() != null && addTransferEfficiencySpecifyTimeDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addTransferEfficiencySpecifyTimeDto.getIsAutoFill() != null && addTransferEfficiencySpecifyTimeDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setRecordDays(StringUtils.defaultString(info.getRecordDays()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增转款效率指定时间表信息
     *
     * @param addTransferEfficiencySpecifyTimeDtoList 批量新增转款效率指定时间表信息
     * @return 批量新增转款效率指定时间表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<TransferEfficiencySpecifyTimeAddDto> addTransferEfficiencySpecifyTimeDtoList) {
        List<TransferEfficiencySpecifyTime> infoList = TransferEfficiencySpecifyTimeMapper.INSTANCE.addDtoList2Entity(addTransferEfficiencySpecifyTimeDtoList);
        if (addTransferEfficiencySpecifyTimeDtoList.get(0).getIsAutoFill() != null && addTransferEfficiencySpecifyTimeDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addTransferEfficiencySpecifyTimeDtoList.get(0).getIsAutoFillSpecial() != null && addTransferEfficiencySpecifyTimeDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (TransferEfficiencySpecifyTime info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRecordDays(StringUtils.defaultString(info.getRecordDays()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新转款效率指定时间表信息
     *
     * @param modifyTransferEfficiencySpecifyTimeDto 更新转款效率指定时间表信息
     * @return 更新转款效率指定时间表信息
     */
    @Override
    public Boolean update(TransferEfficiencySpecifyTimeModifyDto modifyTransferEfficiencySpecifyTimeDto) {
        TransferEfficiencySpecifyTime info = TransferEfficiencySpecifyTimeMapper.INSTANCE.modifyDto2Entity(modifyTransferEfficiencySpecifyTimeDto);
        if (modifyTransferEfficiencySpecifyTimeDto.getIsAutoFillSpecial() != null && modifyTransferEfficiencySpecifyTimeDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyTransferEfficiencySpecifyTimeDto.getIsAutoFill() != null && modifyTransferEfficiencySpecifyTimeDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<TransferEfficiencySpecifyTime> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(TransferEfficiencySpecifyTime::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除转款效率指定时间表信息
     *
     * @param id 转款效率指定时间表Id
     * @return 删除转款效率指定时间表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<TransferEfficiencySpecifyTime> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TransferEfficiencySpecifyTime::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询转款效率指定时间表 信息
     *
     * @param queryTransferEfficiencySpecifyTimeDto 查询转款效率指定时间表dto
     * @return 转款效率指定时间表 信息
     */
    @Override
    public TransferEfficiencySpecifyTime queryByModel(TransferEfficiencySpecifyTimeQueryDto queryTransferEfficiencySpecifyTimeDto) {
        QueryWrapper<TransferEfficiencySpecifyTime> queryWrapper = buildQueryWrapper(queryTransferEfficiencySpecifyTimeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据转款效率指定时间表ID查询转款效率指定时间表信息
     *
     * @param id 转款效率指定时间表ID
     * @return 根据转款效率指定时间表ID查询转款效率指定时间表信息
     */
    @Override
    public TransferEfficiencySpecifyTime queryById(String id) {
        QueryWrapper<TransferEfficiencySpecifyTime> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TransferEfficiencySpecifyTime::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询转款效率指定时间表列表（不分页）
     *
     * @param queryTransferEfficiencySpecifyTimeDto 查询转款效率指定时间表dto
     * @return 转款效率指定时间表列表
     */
    @Override
    public List<TransferEfficiencySpecifyTime> queryList(TransferEfficiencySpecifyTimeQueryDto queryTransferEfficiencySpecifyTimeDto) {

        // 1、查询转款效率指定时间表列表信息
        return dao.selectList(buildQueryWrapper(queryTransferEfficiencySpecifyTimeDto));
    }


    /**
     * 分页查询转款效率指定时间表列表
     *
     * @param queryTransferEfficiencySpecifyTimeDto 查询转款效率指定时间表dto
     * @return 转款效率指定时间表列表
     */
    @Override
    public PageInfo<TransferEfficiencySpecifyTimeViewDto> queryTransferEfficiencySpecifyTimePage(TransferEfficiencySpecifyTimeQueryDto queryTransferEfficiencySpecifyTimeDto) {
        if (queryTransferEfficiencySpecifyTimeDto.getIndex() != null && queryTransferEfficiencySpecifyTimeDto.getSize() != null) {
            PageHelper.startPage(queryTransferEfficiencySpecifyTimeDto.getIndex(), queryTransferEfficiencySpecifyTimeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询转款效率指定时间表列表信息
        List<TransferEfficiencySpecifyTime> infoList = dao.selectList(buildQueryWrapper(queryTransferEfficiencySpecifyTimeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<TransferEfficiencySpecifyTime> srcPageInfo = new PageInfo<>(infoList);

        return TransferEfficiencySpecifyTimeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询转款效率指定时间表条件信息
     *
     * @param queryTransferEfficiencySpecifyTimeDto 查询转款效率指定时间表dto
     * @return 查询转款效率指定时间表条件
     */
    private QueryWrapper<TransferEfficiencySpecifyTime> buildQueryWrapper(TransferEfficiencySpecifyTimeQueryDto queryTransferEfficiencySpecifyTimeDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryTransferEfficiencySpecifyTimeDto);
    }
}
