package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.hanger.dto.add.RankProcessFlowLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessFlowLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowLogViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.RankProcessFlowLogBiz;
import com.cnatii.mom.hanger.dao.RankProcessFlowLogDao;
import com.cnatii.mom.hanger.entity.RankProcessFlowLog;
import com.cnatii.mom.hanger.mapper.RankProcessFlowLogMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式工序流日志表 服务实现类
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@Service
public class RankProcessFlowLogBizImpl extends ServiceImpl<RankProcessFlowLogDao, RankProcessFlowLog> implements RankProcessFlowLogBiz {

    private final RankProcessFlowLogDao dao;

    @Autowired(required = false)
    public RankProcessFlowLogBizImpl(RankProcessFlowLogDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式工序流日志表信息
     *
     * @param addRankProcessFlowLogDto 新增款式工序流日志表信息
     * @return 新增款式工序流日志表信息
     */
    @Override
    public Boolean add(RankProcessFlowLogAddDto addRankProcessFlowLogDto) {
        RankProcessFlowLog info = RankProcessFlowLogMapper.INSTANCE.addDto2Entity(addRankProcessFlowLogDto);
        if (addRankProcessFlowLogDto.getIsAutoFillSpecial() != null && addRankProcessFlowLogDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addRankProcessFlowLogDto.getIsAutoFill() != null && addRankProcessFlowLogDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setLogNo(StringUtils.defaultString(info.getLogNo()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setChengePersonId(StringUtils.defaultString(info.getChengePersonId()));
        info.setChangePersonName(StringUtils.defaultString(info.getChangePersonName()));
        info.setChangeField(StringUtils.defaultString(info.getChangeField()));
        info.setChangeBefore(StringUtils.defaultString(info.getChangeBefore()));
        info.setChangeAfter(StringUtils.defaultString(info.getChangeAfter()));
        info.setRankId(StringUtils.defaultString(info.getRankId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式工序流日志表信息
     *
     * @param addRankProcessFlowLogDtoList 批量新增款式工序流日志表信息
     * @return 批量新增款式工序流日志表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RankProcessFlowLogAddDto> addRankProcessFlowLogDtoList) {
        List<RankProcessFlowLog> infoList = RankProcessFlowLogMapper.INSTANCE.addDtoList2Entity(addRankProcessFlowLogDtoList);
        if (addRankProcessFlowLogDtoList.get(0).getIsAutoFill() != null && addRankProcessFlowLogDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }

        for (RankProcessFlowLog info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLogNo(StringUtils.defaultString(info.getLogNo()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setChengePersonId(StringUtils.defaultString(info.getChengePersonId()));
            info.setChangePersonName(StringUtils.defaultString(info.getChangePersonName()));
            info.setChangeField(StringUtils.defaultString(info.getChangeField()));
            info.setChangeBefore(StringUtils.defaultString(info.getChangeBefore()));
            info.setChangeAfter(StringUtils.defaultString(info.getChangeAfter()));
            info.setRankId(StringUtils.defaultString(info.getRankId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式工序流日志表信息
     *
     * @param modifyRankProcessFlowLogDto 更新款式工序流日志表信息
     * @return 更新款式工序流日志表信息
     */
    @Override
    public Boolean update(RankProcessFlowLogModifyDto modifyRankProcessFlowLogDto) {
        RankProcessFlowLog info = RankProcessFlowLogMapper.INSTANCE.modifyDto2Entity(modifyRankProcessFlowLogDto);
        if (modifyRankProcessFlowLogDto.getIsAutoFillSpecial() != null && modifyRankProcessFlowLogDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyRankProcessFlowLogDto.getIsAutoFill() != null && modifyRankProcessFlowLogDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<RankProcessFlowLog> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RankProcessFlowLog::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式工序流日志表信息
     *
     * @param id 款式工序流日志表Id
     * @return 删除款式工序流日志表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RankProcessFlowLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankProcessFlowLog::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式工序流日志表 信息
     *
     * @param queryRankProcessFlowLogDto 查询款式工序流日志表dto
     * @return 款式工序流日志表 信息
     */
    @Override
    public RankProcessFlowLog queryByModel(RankProcessFlowLogQueryDto queryRankProcessFlowLogDto) {
        QueryWrapper<RankProcessFlowLog> queryWrapper = buildQueryWrapper(queryRankProcessFlowLogDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式工序流日志表ID查询款式工序流日志表信息
     *
     * @param id 款式工序流日志表ID
     * @return 根据款式工序流日志表ID查询款式工序流日志表信息
     */
    @Override
    public RankProcessFlowLog queryById(String id) {
        QueryWrapper<RankProcessFlowLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankProcessFlowLog::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式工序流日志表列表（不分页）
     *
     * @param queryRankProcessFlowLogDto 查询款式工序流日志表dto
     * @return 款式工序流日志表列表
     */
    @Override
    public List<RankProcessFlowLog> queryList(RankProcessFlowLogQueryDto queryRankProcessFlowLogDto) {

        // 1、查询款式工序流日志表列表信息
        return dao.selectList(buildQueryWrapper(queryRankProcessFlowLogDto));
    }


    /**
     * 分页查询款式工序流日志表列表
     *
     * @param queryRankProcessFlowLogDto 查询款式工序流日志表dto
     * @return 款式工序流日志表列表
     */
    @Override
    public PageInfo<RankProcessFlowLogViewDto> queryRankProcessFlowLogPage(RankProcessFlowLogQueryDto queryRankProcessFlowLogDto) {
        if (queryRankProcessFlowLogDto.getIndex() != null && queryRankProcessFlowLogDto.getSize() != null) {
            PageHelper.startPage(queryRankProcessFlowLogDto.getIndex(), queryRankProcessFlowLogDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式工序流日志表列表信息
        List<RankProcessFlowLog> infoList = dao.selectList(buildQueryWrapper(queryRankProcessFlowLogDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RankProcessFlowLog> srcPageInfo = new PageInfo<>(infoList);

        return RankProcessFlowLogMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式工序流日志表条件信息
     *
     * @param queryRankProcessFlowLogDto 查询款式工序流日志表dto
     * @return 查询款式工序流日志表条件
     */
    private QueryWrapper<RankProcessFlowLog> buildQueryWrapper(RankProcessFlowLogQueryDto queryRankProcessFlowLogDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryRankProcessFlowLogDto);
    }
}
