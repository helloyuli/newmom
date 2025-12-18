package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.hanger.RankStatus;
import com.cnatii.mom.common.hanger.client.RankClient;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisOperateAuditQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisVersionQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisOperateAuditViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisOperateAuditBiz;
import com.cnatii.mom.product.biz.ModelAnalysisVersionBiz;
import com.cnatii.mom.product.entity.ModelAnalysisOperateAudit;
import com.cnatii.mom.product.entity.ModelAnalysisVersion;
import com.cnatii.mom.product.mapper.ModelAnalysisOperateAuditMapper;
import com.cnatii.mom.product.service.ModelAnalysisOperateAuditService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-04-15
 */
@Service
public class ModelAnalysisOperateAuditServiceImpl implements ModelAnalysisOperateAuditService {

    @Resource
    private ModelAnalysisOperateAuditBiz biz;

    @Resource
    private ModelAnalysisVersionBiz versionBiz;

    @Resource
    private RankClient rankClient;

    /**
     * 查询审核完成/未完成货号列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link String }>
     */
    @Override
    public List<String> queryArticleNoList(ModelAnalysisOperateAuditQueryDto queryDto) {
        List<ModelAnalysisOperateAudit> auditList = getModelAnalysisOperateAudits(queryDto);
        return auditList.stream().map(ModelAnalysisOperateAudit::getArticleNo).toList();
    }

    /**
     *  查询审核完成/未完成货号列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisOperateAudit }>
     */
    private List<ModelAnalysisOperateAudit> getModelAnalysisOperateAudits(ModelAnalysisOperateAuditQueryDto queryDto) {
        queryDto.setSortColumn("+create_time");
        if (StrUtil.isBlank(queryDto.getAnalysisId())) {
            throw new CheckedException("款式工序分析主键不能为空");
        }
        if (queryDto.getAuditStatus() == null) {
            throw new CheckedException("审核状态不能为空");
        }
        List<ModelAnalysisOperateAudit> auditList = biz.queryList(ModelAnalysisOperateAuditQueryDto.builder()
                .analysisId(queryDto.getAnalysisId()).auditStatus(queryDto.getAuditStatus()).build());
        if (CollUtil.isEmpty(auditList)) {
            throw new CheckedException("没有需要审核/反审的数据");
        }
        return auditList;
    }

    /**
     *  查询审核完成/未完成的版本列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link String }>
     */
    @Override
    public List<String> queryVersionList(ModelAnalysisOperateAuditQueryDto queryDto) {
        List<ModelAnalysisOperateAudit> modelAnalysisOperateAudits = getModelAnalysisOperateAudits(queryDto);
        return modelAnalysisOperateAudits.stream().map(ModelAnalysisOperateAudit::getProduceArticleNo).toList();
    }

    /**
     *  查询审核列表
     *
     * @param queryModelAnalysisOperateAuditDto 查询dto
     * @return {@link List }<{@link ModelAnalysisOperateAudit }>
     */
    @Override
    public List<ModelAnalysisOperateAuditViewDto> queryAuditList(ModelAnalysisOperateAuditQueryDto queryModelAnalysisOperateAuditDto) {
        queryModelAnalysisOperateAuditDto.setSortColumn("+create_time");
        List<ModelAnalysisOperateAudit> operateAuditList = biz.queryList(queryModelAnalysisOperateAuditDto);
        if (CollUtil.isEmpty(operateAuditList)) {
            return null;
        }

        List<ModelAnalysisOperateAuditViewDto> auditViewDtoList = ModelAnalysisOperateAuditMapper.INSTANCE.entityList2ViewDtoList(operateAuditList);
        initListResult(auditViewDtoList);

        return auditViewDtoList;
    }

    /**
     *  初始化列表结果
     *
     * @param auditViewDtoList 列表
     */
    private void initListResult(List<ModelAnalysisOperateAuditViewDto> auditViewDtoList) {
        if (CollUtil.isEmpty(auditViewDtoList)) {
            return;
        }

        // 提取 analysisId 主键
        List<String> analysisIdList = auditViewDtoList.stream().map(ModelAnalysisOperateAuditViewDto::getAnalysisId)
                .distinct().toList();
        // 查询版本信息并构造 articleNoMap
        List<ModelAnalysisVersion> analysisVersionList = versionBiz.queryList(ModelAnalysisVersionQueryDto.builder().analysisIdList(analysisIdList).build());

        Map<String, List<String>> articleNoMap = new HashMap<>();
        List<String> articleNoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(analysisVersionList)) {
            articleNoMap = analysisVersionList.stream()
                    .collect(Collectors.groupingBy(
                            very -> very.getAnalysisId() + "-" + very.getVersionNumber(), Collectors.mapping(ModelAnalysisVersion::getArticleNo, Collectors.toList())));

            // 提取货号主键
            articleNoList = analysisVersionList.stream().map(ModelAnalysisVersion::getArticleNo).distinct().toList();
        }

        // 查询排名信息并构造 rankMap
        Map<String, List<RankViewDto>> rankMap = new HashMap<>();
        if (CollUtil.isNotEmpty(articleNoList)) {
            List<RankViewDto> rankViewDtoList = rankClient.queryList(RankQueryDto.builder().articleNoList(articleNoList).build());
            if (CollUtil.isNotEmpty(rankViewDtoList)) {
                rankMap = rankViewDtoList.stream().collect(Collectors.groupingBy(rank -> rank.getModelId() + rank.getArticleNo(), Collectors.toList()));
            }
        }


        for (ModelAnalysisOperateAuditViewDto viewDto : auditViewDtoList) {
            viewDto.setOperateAuditId(viewDto.getId());
            viewDto.setProductRankFlag(0);
            if (CollUtil.isNotEmpty(articleNoMap) && articleNoMap.containsKey(viewDto.getAnalysisId() + "-" + viewDto.getVersionNumber())) {
                List<String> articleNos = articleNoMap.get(viewDto.getAnalysisId() + "-" + viewDto.getVersionNumber());
                viewDto.setArticleNoList(articleNos);

                for (String articleNo : articleNos) {
                    if (CollUtil.isNotEmpty(rankMap) && rankMap.containsKey(viewDto.getModelId() + articleNo)) {
                        List<RankViewDto> tmpRankList = rankMap.get(viewDto.getModelId() + articleNo);
                        List<RankViewDto> checkList = tmpRankList.stream().filter(i -> !RankStatus.WAIT_ALLOCATION.getCode().equals(i.getStatus())).toList();
                        if (CollUtil.isNotEmpty(checkList)) {
                            viewDto.setProductRankFlag(1);
                            break;
                        }
                    }
                }
            }
        }

    }
}
