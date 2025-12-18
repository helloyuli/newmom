package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelTemplateAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateReportQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateViewDto;
import com.cnatii.mom.product.biz.ModelTemplateBiz;
import com.cnatii.mom.product.dao.ModelTemplateDao;
import com.cnatii.mom.product.entity.ModelTemplate;
import com.cnatii.mom.product.mapper.ModelTemplateMapper;
import com.cnatii.mom.product.vo.output.ModelTemplateReportGetVo;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * <p>
 * 模板管理主表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Slf4j
@Service
public class ModelTemplateBizImpl extends ServiceImpl<ModelTemplateDao, ModelTemplate> implements ModelTemplateBiz {

    private final ModelTemplateDao dao;

    @Autowired(required = false)
    public ModelTemplateBizImpl(ModelTemplateDao dao) {
        this.dao = dao;
    }

    @Resource
    private AccountUserClient accountUserClient;


    /**
     * 新增模板管理主表信息
     *
     * @param addModelTemplateDto 新增模板管理主表信息
     * @return 新增模板管理主表信息
     */
    @Override
    public String add(ModelTemplateAddDto addModelTemplateDto) {
        ModelTemplate info = ModelTemplateMapper.INSTANCE.addDto2Entity(addModelTemplateDto);
        if (addModelTemplateDto.getIsAutoFillSpecial() != null && addModelTemplateDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelTemplateDto.getIsAutoFill() != null && addModelTemplateDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setApplyNo(StringUtils.defaultString(info.getApplyNo()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setQuarterCode(StringUtils.defaultString(info.getQuarterCode()));
        info.setQuarterName(StringUtils.defaultString(info.getQuarterName()));
        info.setCraftsmanId(StringUtils.defaultString(info.getCraftsmanId()));
        info.setCraftsmanName(StringUtils.defaultString(info.getCraftsmanName()));
        info.setDesignerId(StringUtils.defaultString(info.getDesignerId()));
        info.setDesignerName(StringUtils.defaultString(info.getDesignerName()));
        info.setPatternMakerId(StringUtils.defaultString(info.getPatternMakerId()));
        info.setPatternMakerName(StringUtils.defaultString(info.getPatternMakerName()));
        info.setNoticeId(StringUtils.defaultString(info.getNoticeId()));
        info.setNoticeName(StringUtils.defaultString(info.getNoticeName()));

        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增模板管理主表信息
     *
     * @param addModelTemplateDtoList 批量新增模板管理主表信息
     * @return 批量新增模板管理主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelTemplateAddDto> addModelTemplateDtoList) {
        List<ModelTemplate> infoList = ModelTemplateMapper.INSTANCE.addDtoList2Entity(addModelTemplateDtoList);
        if (addModelTemplateDtoList.get(0).getIsAutoFill() != null && addModelTemplateDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelTemplateDtoList.get(0).getIsAutoFillSpecial() != null && addModelTemplateDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelTemplate info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setApplyNo(StringUtils.defaultString(info.getApplyNo()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setQuarterCode(StringUtils.defaultString(info.getQuarterCode()));
            info.setQuarterName(StringUtils.defaultString(info.getQuarterName()));
            info.setCraftsmanId(StringUtils.defaultString(info.getCraftsmanId()));
            info.setCraftsmanName(StringUtils.defaultString(info.getCraftsmanName()));
            info.setDesignerId(StringUtils.defaultString(info.getDesignerId()));
            info.setDesignerName(StringUtils.defaultString(info.getDesignerName()));
            info.setPatternMakerId(StringUtils.defaultString(info.getPatternMakerId()));
            info.setPatternMakerName(StringUtils.defaultString(info.getPatternMakerName()));
            info.setNoticeId(StringUtils.defaultString(info.getNoticeId()));
            info.setNoticeName(StringUtils.defaultString(info.getNoticeName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新模板管理主表信息
     *
     * @param modifyModelTemplateDto 更新模板管理主表信息
     * @return 更新模板管理主表信息
     */
    @Override
    public Boolean update(ModelTemplateModifyDto modifyModelTemplateDto) {
        ModelTemplate info = ModelTemplateMapper.INSTANCE.modifyDto2Entity(modifyModelTemplateDto);
        if (modifyModelTemplateDto.getIsAutoFillSpecial() != null && modifyModelTemplateDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelTemplateDto.getIsAutoFill() != null && modifyModelTemplateDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelTemplate> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelTemplate::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除模板管理主表信息
     *
     * @param id 模板管理主表Id
     * @return 删除模板管理主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelTemplate> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelTemplate::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询模板管理主表 信息
     *
     * @param queryModelTemplateDto 查询模板管理主表dto
     * @return 模板管理主表 信息
     */
    @Override
    public ModelTemplate queryByModel(ModelTemplateQueryDto queryModelTemplateDto) {
        QueryWrapper<ModelTemplate> queryWrapper = buildQueryWrapper(queryModelTemplateDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据模板管理主表ID查询模板管理主表信息
     *
     * @param id 模板管理主表ID
     * @return 根据模板管理主表ID查询模板管理主表信息
     */
    @Override
    public ModelTemplate queryById(String id) {
        QueryWrapper<ModelTemplate> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelTemplate::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询模板管理主表列表（不分页）
     *
     * @param queryModelTemplateDto 查询模板管理主表dto
     * @return 模板管理主表列表
     */
    @Override
    public List<ModelTemplate> queryList(ModelTemplateQueryDto queryModelTemplateDto) {

        // 1、查询模板管理主表列表信息
        return dao.selectList(buildQueryWrapper(queryModelTemplateDto));
    }


    /**
     * 分页查询模板管理主表列表
     *
     * @param queryModelTemplateDto 查询模板管理主表dto
     * @return 模板管理主表列表
     */
    @Override
    public PageInfo<ModelTemplateViewDto> queryModelTemplatePage(ModelTemplateQueryDto queryModelTemplateDto) {
        if (queryModelTemplateDto.getIndex() != null && queryModelTemplateDto.getSize() != null) {
            PageHelper.startPage(queryModelTemplateDto.getIndex(), queryModelTemplateDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询模板管理主表列表信息
        List<ModelTemplate> infoList = dao.selectList(buildQueryWrapper(queryModelTemplateDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelTemplate> srcPageInfo = new PageInfo<>(infoList);

        return ModelTemplateMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<ModelTemplateReportGetVo> queryTemplateReport(ModelTemplateReportQueryDto queryDto) {
        log.info("开始查询模板报表，查询参数: {}", JSONUtil.toJsonStr(queryDto));

        // 1. 查询原始数据
        List<ModelTemplateReportGetVo> rawDataList = queryRawData(queryDto);

        if (CollUtil.isEmpty(rawDataList)) {
            log.info("查询结果为空，返回空列表");
            return rawDataList;
        }

        // 2. 查询用户信息并构建 creator -> teamName 映射
        Map<String, String> creatorToTeamMap = queryCreatorToTeamMap(rawDataList);

        // 3. 按月份和班组分组统计数据
        Map<String, Map<String, ModelTemplateReportGetVo>> groupedData = groupAndAggregateData(rawDataList, creatorToTeamMap);

        // 4. 转换为最终返回列表并排序
        List<ModelTemplateReportGetVo> resultList = convertToResultList(groupedData);

        log.info("模板报表查询完成，共返回 {} 条数据", resultList.size());
        return resultList;
    }

    /**
     * 查询原始数据
     */
    private List<ModelTemplateReportGetVo> queryRawData(ModelTemplateReportQueryDto queryDto) {
        return dao.queryTemplateReport(queryDto.getStartMonth(), queryDto.getEndMonth());
    }

    /**
     * 查询用户信息并构建 creator -> teamName 映射
     */
    private Map<String, String> queryCreatorToTeamMap(List<ModelTemplateReportGetVo> rawDataList) {
        // 提取所有creator
        List<String> creatorList = rawDataList.stream()
                .map(ModelTemplateReportGetVo::getCreator)
                .filter(StrUtil::isNotBlank)
                .distinct()
                .toList();

        log.info("需要查询的用户creator列表: {}", creatorList);

        Map<String, String> creatorToTeamMap = new HashMap<>();
        if (CollUtil.isEmpty(creatorList)) {
            return creatorToTeamMap;
        }

        try {
            // 批量查询用户信息
            List<AccountUserViewDto> userList = accountUserClient.getAllInfo(creatorList);

            // 构建 creator -> departmentName 映射
            if (CollUtil.isNotEmpty(userList)) {
                for (AccountUserViewDto user : userList) {
                    if (user != null && CharSequenceUtil.isNotBlank(user.getId())) {
                        creatorToTeamMap.put(user.getId(),
                                CharSequenceUtil.isNotBlank(user.getDepartmentName()) ?
                                        user.getDepartmentName() : "未分配班组");
                    }
                }
            }
            log.info("成功查询到 {} 个用户信息", userList != null ? userList.size() : 0);
        } catch (Exception e) {
            log.error("查询用户部门信息失败", e);
            // 查询失败时使用默认值
            for (String creator : creatorList) {
                creatorToTeamMap.put(creator, "查询失败");
            }
        }

        return creatorToTeamMap;
    }

    /**
     * 按月份和班组分组统计数据
     */
    private Map<String, Map<String, ModelTemplateReportGetVo>> groupAndAggregateData(
            List<ModelTemplateReportGetVo> rawDataList,
            Map<String, String> creatorToTeamMap) {

        Map<String, Map<String, ModelTemplateReportGetVo>> groupedData = new HashMap<>();

        for (ModelTemplateReportGetVo vo : rawDataList) {
            String creator = vo.getCreator();
            String month = vo.getMonth();

            // 转换creator为teamName
            String teamName = convertCreatorToTeamName(creator, creatorToTeamMap);

            // 按月份分组
            if (!groupedData.containsKey(month)) {
                groupedData.put(month, new HashMap<>());
            }
            Map<String, ModelTemplateReportGetVo> monthGroup = groupedData.get(month);

            // 获取或创建汇总记录
            ModelTemplateReportGetVo aggregatedVo = getOrCreateAggregatedVo(monthGroup, month, teamName, creator);

            // 累加各项指标
            aggregateMetrics(aggregatedVo, vo);
        }

        return groupedData;
    }

    /**
     * 转换creator为teamName
     */
    private String convertCreatorToTeamName(String creator, Map<String, String> creatorToTeamMap) {
        if (CharSequenceUtil.isNotBlank(creator)) {
            String teamName = creatorToTeamMap.get(creator);
            if (CharSequenceUtil.isBlank(teamName)) {
                // 添加调试信息
                log.warn("creator[{}] 未找到对应的班组信息，可能用户查询API返回数据不完整", creator);
                return "未分配班组";
            }
            return teamName;
        }
        return "未分配班组";
    }

    /**
     * 获取或创建汇总记录
     */
    private ModelTemplateReportGetVo getOrCreateAggregatedVo(
            Map<String, ModelTemplateReportGetVo> monthGroup,
            String month,
            String teamName,
            String creator) {

        if (!monthGroup.containsKey(teamName)) {
            monthGroup.put(teamName, ModelTemplateReportGetVo.builder()
                    .month(month)
                    .teamName(teamName)
                    .creator(creator)  // ✅ 保留原始creator信息
                    .orderCount(0)
                    .templateCount(0L)
                    .returnCount(0L)
                    .avgWeight(0.0)
                    .returnTimes(0)
                    .build());
        }
        return monthGroup.get(teamName);
    }

    /**
     * 累加各项指标
     */
    private void aggregateMetrics(ModelTemplateReportGetVo aggregatedVo, ModelTemplateReportGetVo vo) {
        // 累加基本指标
        aggregatedVo.setOrderCount(aggregatedVo.getOrderCount() + vo.getOrderCount());
        aggregatedVo.setTemplateCount(aggregatedVo.getTemplateCount() + vo.getTemplateCount());
        aggregatedVo.setReturnCount(aggregatedVo.getReturnCount() + vo.getReturnCount());
        aggregatedVo.setReturnTimes(aggregatedVo.getReturnTimes() + vo.getReturnTimes());

        // 计算平均克重（简单算术平均）
        calculateAvgWeight(aggregatedVo, vo);
    }

    /**
     * 计算平均克重（简单算术平均）
     */
    private void calculateAvgWeight(ModelTemplateReportGetVo aggregatedVo, ModelTemplateReportGetVo vo) {
        // 只计算有有效数据的记录
        if (vo.getTemplateCount() > 0 && vo.getAvgWeight() > 0) {
            // 如果是第一次累加
            if (aggregatedVo.getTemplateCount() == 0) {
                // 直接使用当前记录的值
                aggregatedVo.setAvgWeight(vo.getAvgWeight());
            } else {
                // 计算增量算术平均：(之前平均值 × 之前数量 + 当前平均值) / (之前数量 + 1)
                double sum = aggregatedVo.getAvgWeight() * (aggregatedVo.getTemplateCount() - vo.getTemplateCount()) + vo.getAvgWeight();
                long newCount = aggregatedVo.getTemplateCount();
                aggregatedVo.setAvgWeight(sum / newCount);
            }
        }
    }

    /**
     * 转换为最终返回列表并排序
     */
    private List<ModelTemplateReportGetVo> convertToResultList(
            Map<String, Map<String, ModelTemplateReportGetVo>> groupedData) {

        List<ModelTemplateReportGetVo> resultList = new ArrayList<>();
        for (Map.Entry<String, Map<String, ModelTemplateReportGetVo>> monthEntry : groupedData.entrySet()) {
            resultList.addAll(monthEntry.getValue().values());
        }

        // 按月份排序
        resultList.sort(Comparator.comparing(ModelTemplateReportGetVo::getMonth)
                .thenComparing(ModelTemplateReportGetVo::getTeamName));

        return resultList;
    }


    /**
     * 组装查询模板管理主表条件信息
     *
     * @param queryModelTemplateDto 查询模板管理主表dto
     * @return 查询模板管理主表条件
     */
    private QueryWrapper<ModelTemplate> buildQueryWrapper(ModelTemplateQueryDto queryModelTemplateDto) {
        QueryWrapper<ModelTemplate> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryModelTemplateDto);

        if (queryModelTemplateDto.getQueryDataStatus() != null) {
            queryWrapper.eq("data_status", queryModelTemplateDto.getQueryDataStatus());
        }
        return queryWrapper;
    }
}
