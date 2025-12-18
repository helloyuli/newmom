package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.RankLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankLogViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.hanger.biz.RankLogBiz;
import com.cnatii.mom.hanger.dao.RankLogDao;
import com.cnatii.mom.hanger.entity.RankLog;
import com.cnatii.mom.hanger.mapper.RankLogMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * <p>
 * 人机排位日志表 服务实现类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Service
public class RankLogBizImpl extends ServiceImpl<RankLogDao, RankLog> implements RankLogBiz {

    private static DateTimeFormatter TIME_TTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final RankLogDao dao;

    @Autowired(required = false)
    public RankLogBizImpl(RankLogDao dao) {
        this.dao = dao;
    }


    /**
     * 新增人机排位日志表信息
     *
     * @param addRankLogDto 新增人机排位日志表信息
     * @return 新增人机排位日志表信息
     */
    @Override
    public Boolean add(RankLogAddDto addRankLogDto) {
        RankLog info = RankLogMapper.INSTANCE.addDto2Entity(addRankLogDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setLogNo(StringUtils.defaultString(info.getLogNo()));
        info.setRankId(StringUtils.defaultString(info.getRankId()));
        info.setChengePersonId(StringUtils.defaultString(info.getChengePersonId()));
        info.setChangePersonName(StringUtils.defaultString(info.getChangePersonName()));
        info.setChangeField(StringUtils.defaultString(info.getChangeField()));
        info.setChangeBefore(StringUtils.defaultString(info.getChangeBefore()));
        info.setChangeAfter(StringUtils.defaultString(info.getChangeAfter()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增人机排位日志表信息
     *
     * @param addRankLogDtoList 批量新增人机排位日志表信息
     * @return 批量新增人机排位日志表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RankLogAddDto> addRankLogDtoList) {
        List<RankLog> infoList = RankLogMapper.INSTANCE.addDtoList2Entity(addRankLogDtoList);

        int size = infoList.size();
        int count = 0;
        for (RankLog info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLogNo(StringUtils.defaultString(info.getLogNo()));
            info.setRankId(StringUtils.defaultString(info.getRankId()));
            info.setChengePersonId(StringUtils.defaultString(info.getChengePersonId()));
            info.setChangePersonName(StringUtils.defaultString(info.getChangePersonName()));
            info.setChangeField(StringUtils.defaultString(info.getChangeField()));
            info.setChangeBefore(StringUtils.defaultString(info.getChangeBefore()));
            info.setChangeAfter(StringUtils.defaultString(info.getChangeAfter()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新人机排位日志表信息
     *
     * @param modifyRankLogDto 更新人机排位日志表信息
     * @return 更新人机排位日志表信息
     */
    @Override
    public Boolean update(RankLogModifyDto modifyRankLogDto) {
        RankLog info = RankLogMapper.INSTANCE.modifyDto2Entity(modifyRankLogDto);

        UpdateWrapper<RankLog> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RankLog::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除人机排位日志表信息
     *
     * @param id 人机排位日志表Id
     * @return 删除人机排位日志表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RankLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankLog::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询人机排位日志表 信息
     *
     * @param queryRankLogDto 查询人机排位日志表dto
     * @return 人机排位日志表 信息
     */
    @Override
    public RankLog queryByModel(RankLogQueryDto queryRankLogDto) {
        QueryWrapper<RankLog> queryWrapper = buildQueryWrapper(queryRankLogDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据人机排位日志表ID查询人机排位日志表信息
     *
     * @param id 人机排位日志表ID
     * @return 根据人机排位日志表ID查询人机排位日志表信息
     */
    @Override
    public RankLog queryById(String id) {
        QueryWrapper<RankLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RankLog::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询人机排位日志表列表（不分页）
     *
     * @param queryRankLogDto 查询人机排位日志表dto
     * @return 人机排位日志表列表
     */
    @Override
    public List<RankLog> queryList(RankLogQueryDto queryRankLogDto) {

        // 1、查询人机排位日志表列表信息
        return dao.selectList(buildQueryWrapper(queryRankLogDto));
    }


    /**
     * 分页查询人机排位日志表列表
     *
     * @param queryRankLogDto 查询人机排位日志表dto
     * @return 人机排位日志表列表
     */
    @Override
    public PageInfo<RankLogViewDto> queryRankLogPage(RankLogQueryDto queryRankLogDto) {
        if (queryRankLogDto.getIndex() != null && queryRankLogDto.getSize() != null) {
            PageHelper.startPage(queryRankLogDto.getIndex(), queryRankLogDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 初始化时间查询策略
        if (CollUtil.isNotEmpty(queryRankLogDto.getChangeTimeInterval())) {
            String startChangeTime = queryRankLogDto.getChangeTimeInterval().get(0);
            String endChangeTime = queryRankLogDto.getChangeTimeInterval().get(1);

            if (StrUtil.isNotBlank(startChangeTime)) {
                queryRankLogDto.setChangeTimeBegin(LocalDateTime.parse(startChangeTime + " 00:00:00", TIME_TTER));
            }

            if (StrUtil.isNotBlank(endChangeTime)) {
                queryRankLogDto.setChangeTimeTo(LocalDateTime.parse(endChangeTime + " 23:59:59", TIME_TTER));
            }
        }

        // 查询人机排位日志表列表信息
        List<RankLog> infoList = dao.selectList(buildQueryWrapper(queryRankLogDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RankLog> srcPageInfo = new PageInfo<>(infoList);

        return RankLogMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询人机排位日志表条件信息
     *
     * @param queryRankLogDto 查询人机排位日志表dto
     * @return 查询人机排位日志表条件
     */
    private QueryWrapper<RankLog> buildQueryWrapper(RankLogQueryDto queryRankLogDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryRankLogDto);
    }
}
