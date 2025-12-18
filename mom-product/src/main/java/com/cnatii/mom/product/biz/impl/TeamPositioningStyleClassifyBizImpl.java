package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataStyleClassifyClient;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.modify.TeamPositioningStyleClassifyModifyDto;
import com.cnatii.mom.common.product.dto.query.TeamPositioningStyleClassifyQueryDto;
import com.cnatii.mom.common.product.dto.view.TeamPositioningStyleClassifyViewDto;
import com.cnatii.mom.product.biz.TeamPositioningStyleClassifyBiz;
import com.cnatii.mom.product.dao.TeamPositioningStyleClassifyDao;
import com.cnatii.mom.product.entity.TeamPositioningStyleClassify;
import jakarta.annotation.Resource;
import jodd.util.StringUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 班组定位 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Service
public class TeamPositioningStyleClassifyBizImpl extends ServiceImpl<TeamPositioningStyleClassifyDao, TeamPositioningStyleClassify> implements TeamPositioningStyleClassifyBiz {

    @Resource
    private TeamPositioningStyleClassifyDao dao;
    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;
    @Resource
    private DataStyleClassifyClient dataStyleClassifyClient;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void savePositioningStyleClassify(String teamPositioningId, List<TeamPositioningStyleClassifyModifyDto> styleClassify) {
        if (CollUtil.isEmpty(styleClassify)) {
            return;
        }

        List<TeamPositioningStyleClassifyModifyDto> styleClassifyList = styleClassify.stream().filter(f ->
                CollUtil.isNotEmpty(f.getStyleClassifyIdList()) && StringUtil.isNotEmpty(f.getQuarterDictionaryDetailCode())
        ).toList();
        if (CollUtil.isEmpty(styleClassifyList)) {
            return;
        }


        // 1. 批量删除：根据 positionId 删除现有记录
        List<TeamPositioningStyleClassify> styleClassifies = dao.selectList(QueryWrapperUtil.buildQueryWrapper(
                TeamPositioningStyleClassifyQueryDto.builder().teamPositioningId(teamPositioningId).build()
        ));
        if (CollUtil.isNotEmpty(styleClassifies)) {
            List<String> modifyIds = styleClassifyList.stream().map(TeamPositioningStyleClassifyModifyDto::getId).toList();
            List<String> delIds = styleClassifies.stream().map(TeamPositioningStyleClassify::getId)
                    .filter(f -> !modifyIds.contains(f))
                    .toList();
            if (CollUtil.isNotEmpty(delIds)) {
                dao.deleteBatchIds(delIds);
            }
        }

        // 2. 批量新增/更新
        List<TeamPositioningStyleClassify> entitiesToSave = styleClassifyList.stream()
                .map(dto -> {
                    TeamPositioningStyleClassify entity = new TeamPositioningStyleClassify();
                    entity.setId(dto.getId()); // 可能为 null，表示新增
                    entity.setTeamPositioningId(teamPositioningId);
                    entity.setDataStyleClassifyId(StrUtil.join(StrUtil.COMMA, dto.getStyleClassifyIdList()));
                    entity.setQuarterDictionaryDetailCode(dto.getQuarterDictionaryDetailCode());
                    entity.setSort(dto.getSort());
                    return entity;
                })
                .toList();

        saveOrUpdateBatch(entitiesToSave);
    }

    @Override
    public Map<String, List<TeamPositioningStyleClassifyViewDto>> queryMapByTeamPositioningIds(List<String> teamPositioningIdList) {
        if (CollUtil.isEmpty(teamPositioningIdList)) {
            return Map.of();
        }

        List<TeamPositioningStyleClassify> styleClassifyList = dao.selectList(QueryWrapperUtil.buildQueryWrapper(
                TeamPositioningStyleClassifyQueryDto.builder().teamPositioningIdList(teamPositioningIdList).build()
        ));
        if (CollUtil.isEmpty(styleClassifyList)) {
            return Map.of();
        }

        List<TeamPositioningStyleClassifyViewDto> teamPositioningStyleClassifyList = new ArrayList<>();
        for (TeamPositioningStyleClassify styleClassify : styleClassifyList) {
            List<String> dataStyleClassifyIdList = StrUtil.split(styleClassify.getDataStyleClassifyId(), StrUtil.COMMA);
            teamPositioningStyleClassifyList.add(TeamPositioningStyleClassifyViewDto.builder()
                    .id(styleClassify.getId())
                    .key(styleClassify.getId())
                    .teamPositioningId(styleClassify.getTeamPositioningId())
                    .styleClassifyIdList(dataStyleClassifyIdList)
                    .quarterDictionaryDetailCode(styleClassify.getQuarterDictionaryDetailCode())
                    .sort(styleClassify.getSort())
                    .build());
        }

        return teamPositioningStyleClassifyList.stream().collect(Collectors.groupingBy(TeamPositioningStyleClassifyViewDto::getTeamPositioningId));
    }

    @Override
    public List<TeamPositioningStyleClassify> queryList(TeamPositioningStyleClassifyQueryDto queryDto) {
        return dao.selectList(QueryWrapperUtil.buildQueryWrapper(queryDto));
    }

}
