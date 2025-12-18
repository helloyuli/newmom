package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisOperateAuditAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisVersionAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisOperateAuditModifyDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisVersionModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisOperateAuditQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisVersionQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.service.ModelAnalysisVersionService;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式分析版本表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-08-20
 */
@Service
public class ModelAnalysisVersionServiceImpl implements ModelAnalysisVersionService {
    @Resource
    private ModelAnalysisVersionBiz biz;

    @Resource
    private ModelAnalysisOperateAuditBiz modelAnalysisOperateAuditBiz;

    @Resource
    private ModelAnalysisBiz analysisBiz;

    @Resource
    private ModelColourGroupBiz groupBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private ModelAnalysisProcessBiz processBiz;

    /**
     * 新增款式分析版本表
     *
     * @param addDto 新增dto
     * @return {@link Boolean }
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean createVersion(ModelAnalysisVersionAddDto addDto) {
        // 校验款式分析
        ModelAnalysis analysis = analysisBiz.queryById(addDto.getAnalysisId());
        if (analysis == null) {
            throw new ServiceException("未找到对应的款式分析");
        }
        // 校验当前的版本名称
        checkProduceArticleNo(addDto, analysis.getStage());

        // 查询款式信息
        Model model = modelBiz.queryById(analysis.getModelId());

        // 查询对应的货号信息
        Map<String, String> modelColourGroupMap = getmodelColourGroupMap(analysis.getModelId());
        List<String> articleNoList = addDto.getArticleNoList();
        // 校验货号是否合理
        checkArticleNo(articleNoList, modelColourGroupMap);

        // 查询审核记录表，看是否存在已审核的货号
        int versionNumber = getVersionNumber(addDto);
        ModelAnalysisOperateAuditAddDto auditAddDto = ModelAnalysisOperateAuditAddDto.builder()
                .analysisId(analysis.getId())
                .modelId(addDto.getModelId())
                .modelCode(model.getModelCode())
                .auditStatus(BooleanEnum.NO.getIntCode())
                .stage(analysis.getStage())
                .produceArticleNo(addDto.getProduceArticleNo())
                .versionNumber(versionNumber)
                .build();

        List<ModelAnalysisVersionAddDto> modelAnalysisVersionAddDtoList = getModelAnalysisVersionAddDtoList(addDto, articleNoList, modelColourGroupMap, model, versionNumber);

        Boolean auditAdd = modelAnalysisOperateAuditBiz.add(auditAddDto);
        Boolean versionAdd = Boolean.FALSE;
        if (CollUtil.isNotEmpty(modelAnalysisVersionAddDtoList)) {
            versionAdd = biz.batchAdd(modelAnalysisVersionAddDtoList);
        }

        return auditAdd && versionAdd;
    }

    /**
     *  获取当前版本号
     *
     * @param addDto 新增dto
     * @return int
     */
    private int getVersionNumber(ModelAnalysisVersionAddDto addDto) {
        List<ModelAnalysisOperateAudit> modelAnalysisOperateAudits = modelAnalysisOperateAuditBiz.queryList(ModelAnalysisOperateAuditQueryDto
                .builder().analysisId(addDto.getAnalysisId()).build());

        // 查询款式工序主键对应的版本记录
//        versionArticleNo(analysis.getId(), modelAnalysisOperateAudits, articleNoList);
        // 数据落地：1.新增货号审核记录表；2.新增款式工序分析版本表;
        return modelAnalysisOperateAudits.stream()
                .mapToInt(ModelAnalysisOperateAudit::getVersionNumber)
                .max()
                .orElse(0) + 1;
    }

    /**
     *  校验货号合理性
     *
     * @param articleNoList 货号列表
     * @param modelColourGroupMap 款色域信息
     */
    private void checkArticleNo(List<String> articleNoList, Map<String, String> modelColourGroupMap) {
        List<String> checkArticleNoList = new ArrayList<>();
        for (String articleNo : articleNoList) {
            if (!modelColourGroupMap.containsKey(articleNo)) {
                checkArticleNoList.add(articleNo + "货号" + articleNo + "不存在");
            }
        }
        if (CollUtil.isNotEmpty(checkArticleNoList)) {
            throw new ServiceException("货号信息有误：" + String.join(",", checkArticleNoList));
        }
    }

    /**
     *  获取款式色域信息列表
     *
     * @param modelId 款式分析
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getmodelColourGroupMap(String modelId) {
        List<ModelColourGroup> modelColourGroupList = groupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(modelColourGroupList)) {
            throw new ServiceException("未找到对应的款式色域信息");
        }
        return modelColourGroupList.stream()
                .collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getColourDetails, (k1, k2) -> k1));
    }

    /**
     * 校验版本货号
     *
     * @param analysisId 款式分析主键
     * @param modelAnalysisOperateAudits 审核记录表
     * @param articleNoList 货号列表
     */
    private void versionArticleNo(String analysisId, List<ModelAnalysisOperateAudit> modelAnalysisOperateAudits, List<String> articleNoList) {
        List<ModelAnalysisVersion> analysisVersionList = biz.queryList(ModelAnalysisVersionQueryDto
                .builder().analysisId(analysisId).build());

        // 校验新增货号是否与已审核货号冲突
        List<Integer> versionNumberList = getAuditedVersionNumbers(modelAnalysisOperateAudits.stream().filter(audit -> BooleanEnum.YES.getIntCode().equals(audit.getAuditStatus())).toList());
        List<String> auditArticleNoList = getAuditedArticleNos(analysisVersionList, versionNumberList);
        checkArticleNoConflict(auditArticleNoList, articleNoList);
        // 删除其他版本的货号,, 假如删除其他版本了，然后删除的对应某个版本没有关联的货号了，之后就要删除对应的审核记录表
        deleteOtherVersionArticleNo(analysisVersionList, articleNoList, modelAnalysisOperateAudits);
    }

    /**
     * 删除其他版本的货号
     *
     * @param analysisVersionList 版本列表
     * @param articleNoList       货号列表
     */
    private void deleteOtherVersionArticleNo(List<ModelAnalysisVersion> analysisVersionList,
                                             List<String> articleNoList,
                                             List<ModelAnalysisOperateAudit> modelAnalysisOperateAudits) {
        // 参数校验
        if (CollUtil.isEmpty(analysisVersionList)
                || CollUtil.isEmpty(articleNoList)
                || CollUtil.isEmpty(modelAnalysisOperateAudits)) {
            return;
        }

        // 删除符合条件的版本记录
        List<ModelAnalysisVersion> delVersions = new ArrayList<>();
        Iterator<ModelAnalysisVersion> iterator = analysisVersionList.iterator();
        while (iterator.hasNext()) {
            ModelAnalysisVersion analysisVersion = iterator.next();
            if (articleNoList.contains(analysisVersion.getArticleNo())) {
                delVersions.add(analysisVersion);
                iterator.remove();
            }
        }

        // 如果没有需要删除的版本记录，直接返回
        if (CollUtil.isEmpty(delVersions)) {
            return;
        }

        // 处理审核记录
        List<ModelAnalysisOperateAudit> delAudits = new ArrayList<>();
        Map<Integer, List<ModelAnalysisVersion>> analysisVersionGroup = CollUtil.isEmpty(analysisVersionList) ? new HashMap<>() : analysisVersionList.stream()
                .collect(Collectors.groupingBy(ModelAnalysisVersion::getVersionNumber));

        for (ModelAnalysisOperateAudit analysisOperateAudit : modelAnalysisOperateAudits) {
            if (!analysisVersionGroup.containsKey(analysisOperateAudit.getVersionNumber())
                    || CollUtil.isEmpty(analysisVersionGroup.get(analysisOperateAudit.getVersionNumber()))) {
                delAudits.add(analysisOperateAudit);
            }
        }

        // 批量删除审核记录
        if (CollUtil.isNotEmpty(delAudits)) {
            List<String> produceArticleNoList = delAudits.stream().map(ModelAnalysisOperateAudit::getProduceArticleNo).toList();
            throw new ServiceException("不可新增, " + String.join("," , produceArticleNoList) + "会存在关联的货号为空的情况");
        }
        // 批量删除版本记录
        biz.removeBatchByIds(delVersions);
    }

    /**
     * 获取新增款式工序版本表
     *
     * @param addDto                     新增dto
     * @param articleNoList              货号列表
     * @return {@link List }<{@link ModelAnalysisVersionAddDto }>
     */
    private List<ModelAnalysisVersionAddDto> getModelAnalysisVersionAddDtoList(ModelAnalysisVersionAddDto addDto, List<String> articleNoList,
                                                                               Map<String, String> modelColourGroupMap,
                                                                               Model model, int versionNumber) {
        List<ModelAnalysisVersionAddDto> modelAnalysisVersionAddDtoList = new ArrayList<>(articleNoList.size());
        // 找出审核记录中的最大版本号然后加1
        for (String articleNo : articleNoList) {
            ModelAnalysisVersionAddDto tmpAdd = new ModelAnalysisVersionAddDto();
            tmpAdd.setModelId(model.getId());
            tmpAdd.setAnalysisId(addDto.getAnalysisId());
            tmpAdd.setArticleNo(articleNo);
            tmpAdd.setVersionNumber(versionNumber);
            tmpAdd.setProduceArticleNo(addDto.getProduceArticleNo());
            tmpAdd.setColourDetails(modelColourGroupMap.getOrDefault(articleNo, ""));
            modelAnalysisVersionAddDtoList.add(tmpAdd);
        }
        return modelAnalysisVersionAddDtoList;
    }


    /**
     * 获取审核的版本号
     *
     * @param modelAnalysisOperateAudits 审核记录
     * @return {@link List }<{@link Integer }>
     */
    private List<Integer> getAuditedVersionNumbers(List<ModelAnalysisOperateAudit> modelAnalysisOperateAudits) {
        if (CollUtil.isEmpty(modelAnalysisOperateAudits)) {
            return Collections.emptyList();
        }
        return modelAnalysisOperateAudits.stream()
                .map(ModelAnalysisOperateAudit::getVersionNumber)
                .toList();
    }

    /**
     * 获取审核的货号
     *
     * @param analysisVersionList 版本号列表
     * @param versionNumberList   版本号
     * @return {@link List }<{@link String }>
     */
    private List<String> getAuditedArticleNos(List<ModelAnalysisVersion> analysisVersionList, List<Integer> versionNumberList) {
        if (CollUtil.isEmpty(analysisVersionList) || CollUtil.isEmpty(versionNumberList)) {
            return Collections.emptyList();
        }
        return analysisVersionList.stream()
                .filter(item -> versionNumberList.contains(item.getVersionNumber()))
                .map(ModelAnalysisVersion::getArticleNo)
                .toList();
    }


    /**
     * 校验货号是否冲突
     *
     * @param auditArticleNoList 审核货号列表
     * @param articleNoList      货号列表
     */
    private void checkArticleNoConflict(List<String> auditArticleNoList, List<String> articleNoList) {
        if (CollUtil.isEmpty(auditArticleNoList) || CollUtil.isEmpty(articleNoList)) {
            return;
        }

        List<String> existList = auditArticleNoList.stream()
                .filter(articleNoList::contains)
                .toList();

        if (CollUtil.isNotEmpty(existList)) {
            throw new ServiceException("当前货号:" + existList + "已审核，请勿重复添加！");
        }
    }


    /**
     * 校验生产货号是否已存在
     *
     * @param addDto 生产货号
     */
    private void checkProduceArticleNo(ModelAnalysisVersionAddDto addDto, Integer stage) {
        List<ModelAnalysisOperateAudit> operateAudits = modelAnalysisOperateAuditBiz.queryList(ModelAnalysisOperateAuditQueryDto
                .builder().produceArticleNo(addDto.getProduceArticleNo()).stage(stage).build());
        if (CollUtil.isNotEmpty(operateAudits)) {
            throw new ServiceException("当前工序版本名称已存在，请更换名称！");
        }

    }


    /**
     * 修改款式工序版本表
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean update(ModelAnalysisVersionModifyDto modifyDto) {
        ModelAnalysis analysis = analysisBiz.queryById(modifyDto.getAnalysisId());
        if (analysis == null) {
            throw new ServiceException("未找到对应的款式分析");
        }
        // 校验生产货号是否已存在
        updateCheckProduceArticleNo(modifyDto, modifyDto.getOperateAuditId(), analysis.getStage());

        ModelAnalysisOperateAudit operateAudit = modelAnalysisOperateAuditBiz.queryById(modifyDto.getOperateAuditId());
        if (operateAudit == null) {
            throw new ServiceException("当前数据不存在！");
        }
        if (BooleanEnum.YES.getIntCode().equals(operateAudit.getAuditStatus())) {
            throw new ServiceException("当前版本已经已审核，不允许修改版本数据");
        }
        List<String> articleNoList = modifyDto.getArticleNoList();
        // 查询当前版本记录表
        List<ModelAnalysisVersion> analysisVersionList = biz.queryList(ModelAnalysisVersionQueryDto.builder()
                .analysisId(operateAudit.getAnalysisId())
                .modelId(operateAudit.getModelId())
                .versionNumber(operateAudit.getVersionNumber())
                .build());
        List<ModelAnalysisOperateAudit> analysisOperateAuditList = modelAnalysisOperateAuditBiz
                .queryList(ModelAnalysisOperateAuditQueryDto.builder().analysisId(operateAudit.getAnalysisId()).neId(operateAudit.getId()).build());

        if (CollUtil.isEmpty(articleNoList)) {
            if (CollUtil.isEmpty(analysisOperateAuditList)) {
                throw new ServiceException("当前版本为最后版本,货号不能为空");
            }
            // 如果是货号为空的话，就直接删除当前版本 和对应的货号
            modelAnalysisOperateAuditBiz.removeById(operateAudit.getId());
            processBiz.remove(new LambdaQueryWrapper<ModelAnalysisProcess>().eq(ModelAnalysisProcess::getAnalysisId, operateAudit.getAnalysisId())
                    .eq(ModelAnalysisProcess::getVersionNumber, operateAudit.getVersionNumber()));
            return biz.removeByIds(analysisVersionList);
        }

        Map<String, String> modelColourGroupMap = getmodelColourGroupMap(operateAudit.getModelId());
        // 校验货号是否合理
        checkArticleNo(articleNoList, modelColourGroupMap);

        if (CollUtil.isEmpty(analysisVersionList)) {
            throw new ServiceException("查询不到当前版本关联的货号");
        }
        // 更新版本名称
        for (ModelAnalysisVersion modelAnalysisVersion : analysisVersionList) {
            modelAnalysisVersion.setProduceArticleNo(modifyDto.getProduceArticleNo());
        }
        biz.updateBatchById(analysisVersionList);
        // 校验新增货号是否与已审核货号冲突
//        versionArticleNo(operateAudit.getAnalysisId(), analysisOperateAuditList, articleNoList);

        // 过滤出删除的版本货号明细
        List<ModelAnalysisVersion> deleteVersionList = analysisVersionList.stream().filter(item -> !articleNoList.contains(item.getArticleNo())).toList();
        if (CollUtil.isNotEmpty(deleteVersionList)){
            biz.removeByIds(deleteVersionList);
        }

        // 过滤出要新增的版本货号
        List<String> addArticleNoList = articleNoList.stream().filter(item -> !analysisVersionList.stream().map(ModelAnalysisVersion::getArticleNo).toList()
                .contains(item)).toList();

        List<ModelAnalysisVersionAddDto> versionAddDtoList = new ArrayList<>(addArticleNoList.size());
        if (CollUtil.isNotEmpty(addArticleNoList)){
            for (String articleNo : addArticleNoList) {
                ModelAnalysisVersionAddDto addDto = new ModelAnalysisVersionAddDto();
                addDto.setModelId(operateAudit.getModelId());
                addDto.setAnalysisId(operateAudit.getAnalysisId());
                addDto.setArticleNo(articleNo);
                addDto.setVersionNumber(operateAudit.getVersionNumber());
                addDto.setProduceArticleNo(modifyDto.getProduceArticleNo());
                addDto.setColourDetails(modelColourGroupMap.getOrDefault(articleNo, ""));
                versionAddDtoList.add(addDto);
            }
        }

        if (CollUtil.isNotEmpty(versionAddDtoList)){
            biz.batchAdd(versionAddDtoList);
        }

//        biz.removeByIds(analysisVersionList);

        // 编辑版本名称
        modelAnalysisOperateAuditBiz.update(ModelAnalysisOperateAuditModifyDto
                .builder().id(operateAudit.getId()).produceArticleNo(modifyDto.getProduceArticleNo()).build());

        // 新增对应的版本  要过滤出要新增的版本关联货号




//        List<ModelAnalysisVersionAddDto> versionAddDtoList = new ArrayList<>(articleNoList.size());
//        for (String articleNo : articleNoList) {
//            ModelAnalysisVersionAddDto addDto = new ModelAnalysisVersionAddDto();
//            addDto.setModelId(operateAudit.getModelId());
//            addDto.setAnalysisId(operateAudit.getAnalysisId());
//            addDto.setArticleNo(articleNo);
//            addDto.setVersionNumber(operateAudit.getVersionNumber());
//            addDto.setProduceArticleNo(modifyDto.getProduceArticleNo());
//            addDto.setColourDetails(modelColourGroupMap.getOrDefault(articleNo, ""));
//            versionAddDtoList.add(addDto);
//        }

        return Boolean.TRUE;
    }

    /**
     * 新增或更新款式分析版本表-报工提交提示
     * @param modifyDto 修改dto
     * @return  提示框信息
     */
    @Override
    public ObjectNode createOrUpdateVersionPrompt(ModelAnalysisVersionModifyDto modifyDto) {
        // 返回数据
        ObjectNode objectNode = JsonUtils.createJson();
        // 二次提示是否开启  ture：开启 false: 关闭
        objectNode.put("isPrompt", Boolean.FALSE);
        objectNode.put("messages", "");

        ModelAnalysisOperateAudit operateAudit = modelAnalysisOperateAuditBiz.queryById(modifyDto.getOperateAuditId());
        // 查询工序分析
        ModelAnalysis analysis = analysisBiz.queryById(modifyDto.getAnalysisId());
        // 提交过来的货号
        List<String> articleNoList = modifyDto.getArticleNoList();
        if (analysis == null || CollUtil.isEmpty(articleNoList)) {
            return objectNode;
        }
        // 修改提交 要先过滤当前版本原有的货号 只保留新货号进行校验
        if (modifyDto.getProduceArticleNo() != null) {
            // 查询当前版本数据
            List<ModelAnalysisVersion> modelAnalysisVersions = biz.queryList(ModelAnalysisVersionQueryDto.builder()
                    .produceArticleNo(modifyDto.getProduceArticleNo()).build());
            if (CollUtil.isNotEmpty(modelAnalysisVersions)) {
                List<String> oldArticleNoList = modelAnalysisVersions.stream().map(ModelAnalysisVersion::getArticleNo).distinct().toList();
                articleNoList = articleNoList.stream().filter(articleNo -> !oldArticleNoList.contains(articleNo)).toList();
            }
        }
        if (CollUtil.isEmpty(articleNoList)) {
            return objectNode;
        }

        // 查询当前提交的货号对应所有的版本信息
        ModelAnalysisVersionQueryDto analysisVersionQueryDto = ModelAnalysisVersionQueryDto.builder()
                .analysisId(analysis.getId()).articleNoList(articleNoList).build();
        if (Objects.nonNull(operateAudit)){
            // 如果是修改则排除当前提交的版本
            analysisVersionQueryDto.setNeVersionNumber(operateAudit.getVersionNumber());
        }
        List<ModelAnalysisVersion> analysisVersionList = biz.queryList(analysisVersionQueryDto);
        if (CollUtil.isEmpty(analysisVersionList)) {
            return objectNode;
        }

        // 拼装提示消息
        String message1 = analysisVersionList.stream()
                .map(ModelAnalysisVersion::getColourDetails)
                .distinct()
                .collect(Collectors.joining(","));

        String message2 = analysisVersionList.stream()
                .map(ModelAnalysisVersion::getProduceArticleNo)
                .distinct()
                .collect(Collectors.joining(","));

        objectNode.put("isPrompt", Boolean.TRUE);
        objectNode.put("messages", "颜色:" + message1 + "已经" + message2 + "中存在\n请确认是否继续执行操作！");
        return objectNode;
    }

    /**
     *  创建对应的制单工序版本
     *
     * @param versionAddDto 新增dto
     */
    @Override
    public void createMakingVersion(ModelAnalysisVersionAddDto versionAddDto) {
        // 查询款式信息
        String modelId = versionAddDto.getModelId();
        // 工序版本
        String produceArticleNo = versionAddDto.getProduceArticleNo();
        Model model = modelBiz.queryById(modelId);
        if (model == null) {
            throw new ServiceException("未找到对应的款式信息！");
        }
        // 找到对应的款式工序编排阶段主表数据
        Integer stage = AnalysisStage.PROCESS_ARRANGE.getCode();
        ModelAnalysis modelAnalysis = analysisBiz.queryByModel(ModelAnalysisQueryDto.builder().modelId(modelId)
                .stage(AnalysisStage.PROCESS_ARRANGE.getCode()).build());
        if (modelAnalysis == null) {
            throw new ServiceException("未找到对应的款式工序编排阶段数据！");
        }

        // 查询对应的货号信息
        Map<String, String> modelColourGroupMap = getmodelColourGroupMap(modelId);

        // 找到对应的工序阶段审核表 -> 主要是校验对应的工序版本名称不能重复
        checkProduceArticleNo(versionAddDto, stage);

        // 查询审核记录表，看是否存在已审核的货号
        int versionNumber = getVersionNumber(versionAddDto);
        ModelAnalysisOperateAuditAddDto auditAddDto = ModelAnalysisOperateAuditAddDto.builder()
                .analysisId(modelAnalysis.getId())
                .modelId(modelAnalysis.getModelId())
                .modelCode(model.getModelCode())
                .auditStatus(BooleanEnum.NO.getIntCode())
                .stage(modelAnalysis.getStage())
                .produceArticleNo(produceArticleNo)
                .versionNumber(versionNumber)
                .build();

        List<ModelAnalysisVersionAddDto> modelAnalysisVersionAddDtoList = getModelAnalysisVersionAddDtoList(versionAddDto, versionAddDto.getArticleNoList(), modelColourGroupMap, model, versionNumber);
        modelAnalysisOperateAuditBiz.add(auditAddDto);
        if (CollUtil.isNotEmpty(modelAnalysisVersionAddDtoList)) {
            biz.batchAdd(modelAnalysisVersionAddDtoList);
        }
    }

    /**
     * 编辑校验默认版本
     *
     * @param modifyDto 生产货号
     * @param operateAuditId  操作审核id
     */
    private void updateCheckProduceArticleNo(ModelAnalysisVersionModifyDto modifyDto, String operateAuditId, Integer stage) {
        if (!"默认版本".equals(modifyDto.getProduceArticleNo())) {
            List<ModelAnalysisOperateAudit> operateAudits = modelAnalysisOperateAuditBiz.queryList(ModelAnalysisOperateAuditQueryDto
                    .builder().produceArticleNo(modifyDto.getProduceArticleNo()).neId(operateAuditId).stage(stage).build());
            if (CollUtil.isNotEmpty(operateAudits)) {
                throw new ServiceException("当前生产货号已存在，请更换名称！");
            }
        }
    }
}
