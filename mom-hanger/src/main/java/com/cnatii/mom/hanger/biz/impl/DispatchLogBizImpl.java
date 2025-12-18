package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.hanger.dto.add.DispatchLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchLogViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.DispatchLogBiz;
import com.cnatii.mom.hanger.dao.DispatchLogDao;
import com.cnatii.mom.hanger.entity.DispatchLog;
import com.cnatii.mom.hanger.mapper.DispatchLogMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 派工日志表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Service
public class DispatchLogBizImpl extends ServiceImpl<DispatchLogDao, DispatchLog> implements DispatchLogBiz {

    private final DispatchLogDao dao;

    @Autowired(required = false)
    public DispatchLogBizImpl(DispatchLogDao dao) {
        this.dao = dao;
    }


    /**
     * 新增派工日志表信息
     *
     * @param addDispatchLogDto 新增派工日志表信息
     * @return 新增派工日志表信息
     */
    @Override
    public Boolean add(DispatchLogAddDto addDispatchLogDto) {
        DispatchLog info = DispatchLogMapper.INSTANCE.addDto2Entity(addDispatchLogDto);
        if (addDispatchLogDto.getIsAutoFillSpecial() != null && addDispatchLogDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addDispatchLogDto.getIsAutoFill() != null && addDispatchLogDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setDispatchId(StringUtils.defaultString(info.getDispatchId()));
        info.setOperator(StringUtils.defaultString(info.getOperator()));
        info.setOperatorName(StringUtils.defaultString(info.getOperatorName()));
        info.setOperateInfo(StringUtils.defaultString(info.getOperateInfo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增派工日志表信息
     *
     * @param addDispatchLogDtoList 批量新增派工日志表信息
     * @return 批量新增派工日志表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DispatchLogAddDto> addDispatchLogDtoList) {
        List<DispatchLog> infoList = DispatchLogMapper.INSTANCE.addDtoList2Entity(addDispatchLogDtoList);
        if (addDispatchLogDtoList.get(0).getIsAutoFill() != null && addDispatchLogDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addDispatchLogDtoList.get(0).getIsAutoFillSpecial() != null && addDispatchLogDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (DispatchLog info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDispatchId(StringUtils.defaultString(info.getDispatchId()));
            info.setOperator(StringUtils.defaultString(info.getOperator()));
            info.setOperatorName(StringUtils.defaultString(info.getOperatorName()));
            info.setOperateInfo(StringUtils.defaultString(info.getOperateInfo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新派工日志表信息
     *
     * @param modifyDispatchLogDto 更新派工日志表信息
     * @return 更新派工日志表信息
     */
    @Override
    public Boolean update(DispatchLogModifyDto modifyDispatchLogDto) {
        DispatchLog info = DispatchLogMapper.INSTANCE.modifyDto2Entity(modifyDispatchLogDto);
        if (modifyDispatchLogDto.getIsAutoFillSpecial() != null && modifyDispatchLogDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyDispatchLogDto.getIsAutoFill() != null && modifyDispatchLogDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<DispatchLog> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DispatchLog::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除派工日志表信息
     *
     * @param id 派工日志表Id
     * @return 删除派工日志表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DispatchLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DispatchLog::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询派工日志表 信息
     *
     * @param queryDispatchLogDto 查询派工日志表dto
     * @return 派工日志表 信息
     */
    @Override
    public DispatchLog queryByModel(DispatchLogQueryDto queryDispatchLogDto) {
        QueryWrapper<DispatchLog> queryWrapper = buildQueryWrapper(queryDispatchLogDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据派工日志表ID查询派工日志表信息
     *
     * @param id 派工日志表ID
     * @return 根据派工日志表ID查询派工日志表信息
     */
    @Override
    public DispatchLog queryById(String id) {
        QueryWrapper<DispatchLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DispatchLog::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询派工日志表列表（不分页）
     *
     * @param queryDispatchLogDto 查询派工日志表dto
     * @return 派工日志表列表
     */
    @Override
    public List<DispatchLog> queryList(DispatchLogQueryDto queryDispatchLogDto) {

        // 1、查询派工日志表列表信息
        return dao.selectList(buildQueryWrapper(queryDispatchLogDto));
    }


    /**
     * 分页查询派工日志表列表
     *
     * @param queryDispatchLogDto 查询派工日志表dto
     * @return 派工日志表列表
     */
    @Override
    public PageInfo<DispatchLogViewDto> queryDispatchLogPage(DispatchLogQueryDto queryDispatchLogDto) {
        if (queryDispatchLogDto.getIndex() != null && queryDispatchLogDto.getSize() != null) {
            PageHelper.startPage(queryDispatchLogDto.getIndex(), queryDispatchLogDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询派工日志表列表信息
        List<DispatchLog> infoList = dao.selectList(buildQueryWrapper(queryDispatchLogDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DispatchLog> srcPageInfo = new PageInfo<>(infoList);

        return DispatchLogMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询派工日志表条件信息
     *
     * @param queryDispatchLogDto 查询派工日志表dto
     * @return 查询派工日志表条件
     */
    private QueryWrapper<DispatchLog> buildQueryWrapper(DispatchLogQueryDto queryDispatchLogDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryDispatchLogDto);
    }
}
