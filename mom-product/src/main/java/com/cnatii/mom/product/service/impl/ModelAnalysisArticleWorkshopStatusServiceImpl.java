package com.cnatii.mom.product.service.impl;


import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataBasicInfoConfigClient;
import com.cnatii.mom.common.data.client.DataDictionaryClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.data.BasicInfoConfigCodeEnum;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleAuditHisAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleWorkshopStatusAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisWagesArticleNoAddDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdWageClient;
import com.cnatii.mom.common.third.dto.wage.ThirdWageRoutePriceDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.service.ModelAnalysisArticleWorkshopStatusService;
import com.cnatii.mom.product.vo.input.EasyPoiModelAnalysisExistProcess;
import com.cnatii.mom.product.vo.input.ModelAnalysisArticleWorkshopStatusPutVo;
import com.cnatii.mom.product.vo.input.poi.EasyPoiAnalysisProcessExport;
import com.cnatii.mom.product.vo.query.ModelAnalysisArticleWorkshopStatusQueryVo;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 工价创建货号工段状态表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-03
 */
@Slf4j
@Service
public class ModelAnalysisArticleWorkshopStatusServiceImpl implements ModelAnalysisArticleWorkshopStatusService {


    private final ModelAnalysisArticleWorkshopStatusBiz biz;
    private final ModelBiz modelBiz;
    private final ModelAnalysisArticleAuditHisBiz modelAnalysisArticleAuditHisBiz;
    private final ModelAnalysisBiz modelAnalysisBiz;
    private final ModelAnalysisProcessBiz modelAnalysisProcessBiz;
    private final ModelColourGroupBiz modelColourGroupBiz;
    private final ModelAnalysisWagesArticleNoBiz modelAnalysisWagesArticleNoBiz;

    @Resource
    private DataWorkshopClient dataWorkshopClient;
    @Resource
    private ThirdWageClient thirdWageClient;


    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Autowired
    public ModelAnalysisArticleWorkshopStatusServiceImpl(ModelAnalysisArticleWorkshopStatusBiz biz, ModelBiz modelBiz, ModelAnalysisArticleAuditHisBiz modelAnalysisArticleAuditHisBiz, ModelAnalysisBiz modelAnalysisBiz, ModelAnalysisProcessBiz modelAnalysisProcessBiz, ModelColourGroupBiz modelColourGroupBiz, ModelAnalysisWagesArticleNoBiz modelAnalysisWagesArticleNoBiz) {
        this.biz = biz;
        this.modelBiz = modelBiz;
        this.modelAnalysisArticleAuditHisBiz = modelAnalysisArticleAuditHisBiz;
        this.modelAnalysisBiz = modelAnalysisBiz;
        this.modelAnalysisProcessBiz = modelAnalysisProcessBiz;
        this.modelColourGroupBiz = modelColourGroupBiz;
        this.modelAnalysisWagesArticleNoBiz = modelAnalysisWagesArticleNoBiz;
    }

    /**
     * 提交确认
     *
     * @param addDto
     */
    @Override
    public void submitConfirm(ModelAnalysisArticleWorkshopStatusAddDto addDto) {

        //校验并获取数据
        if (StrUtil.isBlank(addDto.getArticleStatusId())) {
            throw new CheckedException("请提交对应款式货号记录表的主键");
        }
        //查询记录
        ModelAnalysisArticleWorkshopStatus articleWorkshopStatus = biz.queryById(addDto.getArticleStatusId());
        if (articleWorkshopStatus == null) {
            throw new CheckedException("查询不到对应有效工价工段记录");
        }
        articleWorkshopStatus.setStatus(AnalysisArticleStatus.CREATED_UPLOADED.getCode());
        articleWorkshopStatus.setAuditStatus(AuditStatusEnum.APPROVED.getCode());
        articleWorkshopStatus.setConfirmPerson(LoginHelper.getUserId());
        articleWorkshopStatus.setConfirmPersonName(LoginHelper.getNickname());
        articleWorkshopStatus.setConfirmTime(LocalDateTime.now());
        //修改数据
        biz.updateById(articleWorkshopStatus);
        //查询款式
        Model model = modelBiz.queryById(articleWorkshopStatus.getModelId());
        //获取确认人的信息写入LOG
        String confirmPersonName = LoginHelper.getNickname();
        //保存LOG
        saveLogSingle(articleWorkshopStatus, model, AnalysisArticleHisType.CONFIRM.getCode(),
                AnalysisArticleHisActionType.PASS.getCode(), "工段:" + articleWorkshopStatus.getWorkshopName() + "," + LoginHelper.getNickname() + "提交确认，以下人员可进行确认:" + confirmPersonName);
    }

    /**
     * 批量确认
     *
     * @param addDto
     */
    @Override
    public void batchConfirm(ModelAnalysisArticleWorkshopStatusAddDto addDto) {

        List<ModelAnalysisArticleWorkshopStatus> articleWorkshopStatuses = getAnalysisArticleStatusListAndCheck(addDto);
        List<String> modelIdList = articleWorkshopStatuses.stream().map(ModelAnalysisArticleWorkshopStatus::getModelId).distinct().toList();
        Map<String, Model> modelMap = getModelMap(modelIdList);

        //确认修改
        List<ModelAnalysisArticleWorkshopStatus> statusArrayList = new ArrayList<>();
        //修改状态并更新
        for (ModelAnalysisArticleWorkshopStatus articleWorkshopStatus : articleWorkshopStatuses) {
            if (articleWorkshopStatus.getStatus() != null && AnalysisArticleStatus.NO_CREATED.getCode().equals(articleWorkshopStatus.getStatus())) {
                articleWorkshopStatus.setStatus(AnalysisArticleStatus.CREATED_UPLOADED.getCode());
                articleWorkshopStatus.setAuditStatus(AuditStatusEnum.APPROVED.getCode());
                articleWorkshopStatus.setConfirmPerson(LoginHelper.getUserId());
                articleWorkshopStatus.setConfirmPersonName(LoginHelper.getNickname());
                articleWorkshopStatus.setConfirmTime(LocalDateTime.now());
                articleWorkshopStatus.setConfirmMemo(addDto.getConfirmMemo());
                statusArrayList.add(articleWorkshopStatus);
            }
        }
        //校验确认状态，有可能需要提交审核的也被点了
        if (CollUtil.isEmpty(statusArrayList)) {
            throw new ServiceException("请正确选择需要确认工价工段记录");
        }
        biz.updateBatchById(articleWorkshopStatuses);
        //记录Log(只记录请求确认通过的数据)
        saveLog(articleWorkshopStatuses, modelMap, AnalysisArticleHisType.CONFIRM.getCode(),
                AnalysisArticleHisActionType.PASS.getCode(), "审核意见:" + addDto.getConfirmMemo() + ",工段工价审核");
    }

    /**
     * 提交审核
     *
     * @param addDto
     */
    @Override
    public void submitAudit(ModelAnalysisArticleWorkshopStatusAddDto addDto) {
        ModelAnalysisArticleWorkshopStatus articleWorkshopStatus = biz.queryById(addDto.getArticleStatusId());
        if (ObjectUtil.isNull(articleWorkshopStatus)) {
            throw new CheckedException("找不到对应工价创建货号工段状态表");
        }
        if (!AnalysisArticleStatus.CREATED_UPLOADED.getCode().equals(articleWorkshopStatus.getStatus())) {
            throw new CheckedException("当前记录还未确认，请确认后再提交审核。");
        }

        articleWorkshopStatus.setAuditSubmitFlag(BooleanEnum.YES.getIntCode());
        articleWorkshopStatus.setAuditStatus(AuditStatusEnum.APPROVED.getCode());
        articleWorkshopStatus.setAuditPerson(LoginHelper.getUserId());
        articleWorkshopStatus.setAuditPersonName(LoginHelper.getNickname());
        articleWorkshopStatus.setAuditTime(LocalDateTime.now());

        biz.updateById(articleWorkshopStatus);

        //获得当前款信息
        Model model = modelBiz.queryById(articleWorkshopStatus.getModelId());
        //保存LOG
        saveLogSingle(articleWorkshopStatus, model, AnalysisArticleHisType.AUDIT.getCode(),
                AnalysisArticleHisActionType.PASS.getCode(), "工段:" + articleWorkshopStatus.getWorkshopName() + "," + LoginHelper.getNickname() + "提交审核");

    }

    /**
     * 批量提交审核
     *
     * @param addDto
     */
    @Override
    public void batchAudit(ModelAnalysisArticleWorkshopStatusAddDto addDto) {
        //校验并获取数据
        List<ModelAnalysisArticleWorkshopStatus> analysisArticleWorkshopStatusList = getAnalysisArticleStatusListAndCheck(addDto);
        List<String> modelIdList = analysisArticleWorkshopStatusList.stream().map(ModelAnalysisArticleWorkshopStatus::getModelId).distinct().toList();
        Map<String, Model> modelMap = getModelMap(modelIdList);
        //修改状态并更新
        for (ModelAnalysisArticleWorkshopStatus articleWorkshopStatus : analysisArticleWorkshopStatusList) {
            if (AuditStatusEnum.APPROVED.getCode().equals(articleWorkshopStatus.getAuditStatus())) {
                throw new CheckedException("款号:" + articleWorkshopStatus.getModelCode() + "审核已经提交，无需再审核");
            }
            articleWorkshopStatus.setAuditStatus(AuditStatusEnum.APPROVED.getCode());
            articleWorkshopStatus.setAuditPerson(LoginHelper.getUserId());
            articleWorkshopStatus.setAuditPersonName(LoginHelper.getNickname());
            articleWorkshopStatus.setAuditTime(LocalDateTime.now());
        }
        biz.updateBatchById(analysisArticleWorkshopStatusList);

        saveLog(analysisArticleWorkshopStatusList, modelMap, AnalysisArticleHisType.AUDIT.getCode(),
                AuditEnum.PASS.getCode(), addDto.getAuditMemo());


    }


    /**
     * 提交配套工价
     *
     * @param putVo
     * @return
     */
    @Override
    public boolean submitCropWage(ModelAnalysisArticleWorkshopStatusPutVo putVo) {

        //查询工段工价表
        ModelAnalysisArticleWorkshopStatus articleWorkshopStatus = biz.queryById(putVo.getArticleStatusId());
        if (articleWorkshopStatus == null) {
            throw new CheckedException("找不到款式工序分析货号工段状态表,id：" + putVo.getArticleStatusId());
        }

        ModelAnalysis modelAnalysis = modelAnalysisBiz.queryById(articleWorkshopStatus.getAnalysisId());
        if (modelAnalysis == null) {
            throw new CheckedException("找不到款式工价创建主表,id：" + putVo.getAnalysisId());
        }

        //查询工序数据
        LambdaQueryWrapper<ModelAnalysisProcess> lambdaQueryWrapper = new LambdaQueryWrapper<ModelAnalysisProcess>()
                .eq(ModelAnalysisProcess::getAnalysisId, modelAnalysis.getId())
                .eq(ModelAnalysisProcess::getWorkshopName, articleWorkshopStatus.getWorkshopName())
                .eq(ModelAnalysisProcess::getDisableFlag, DisableFlag.ABLE.getCode())
                .orderByAsc(ModelAnalysisProcess::getSortNumber);
        //如果是套装,则查询该套装标识的所以货号 | 如果不是套装直接查询全部工序下面进行分组就行了
        if (StrUtil.isNotBlank(articleWorkshopStatus.getSuit())) {
            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(articleWorkshopStatus.getModelId()).suit(articleWorkshopStatus.getSuit()).build());
            if (CollUtil.isEmpty(modelColourGroups)) {
                throw new ServiceException("套装" + articleWorkshopStatus.getSuit() + "没有货号");
            }
            lambdaQueryWrapper.in(ModelAnalysisProcess::getArticleNo, modelColourGroups.stream().map(ModelColourGroup::getColourArticleNo).collect(Collectors.toList()));
        }
        //查询对应的工段工序
        List<ModelAnalysisProcess> list = modelAnalysisProcessBiz.list(lambdaQueryWrapper);
        if (CollUtil.isEmpty(list)) {
            throw new CheckedException("款式工段工序不存在");
        }
        Map<String, List<ModelAnalysisProcess>> articleNoProcessGroup = list.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getArticleNo));

        //判断是否是拆分货号 或者 是按照款推送工价数据
        if (articleWorkshopStatus.getSplitArticleNoStatus() == null || !articleWorkshopStatus.getSplitArticleNoStatus()) {
            //按照款推送的话，只需要推送其中一个货号即可 （不拆分）
            list = articleNoProcessGroup.entrySet().iterator().next().getValue();
        }

        //查询工价推送生产货号历史数据（存在不新增）
        Set<String> produceArticleNoSet = getProduceArticleNoSet(modelAnalysis);


        HashMap<String, List<String>> wageDeptShopHashMap = handleDataBasicInfoConfigWageDeptShop();


        //生产货号没值就填写货号
        if (StrUtil.isBlank(putVo.getProduceArticleNo())) {
            putVo.setProduceArticleNo(putVo.getArticleNo());
        }

        //新增的生产货号推送数据(映射生产货号，防止数多次添加)
        List<ModelAnalysisWagesArticleNoAddDto> analysisWagesArticleNoList = new ArrayList<>();
        Set<String> addProduceArticleNoSet = new HashSet<>();


        List<ThirdWageRoutePriceDto> wageRoutePriceList = getThirdWageRoutePriceDtoList(putVo, list, wageDeptShopHashMap, articleWorkshopStatus, produceArticleNoSet, addProduceArticleNoSet, analysisWagesArticleNoList);
        //未确认，工价改成0
        Integer syncFlag = AnalysisArticleSyncFlag.SYNC.getCode();
        if (!AnalysisArticleAudiStatus.FINISH_AUDIT.getCode().equals(articleWorkshopStatus.getAuditStatus())
                || !AnalysisArticleStatus.CREATED_UPLOADED.getCode().equals(articleWorkshopStatus.getStatus())) {
            wageRoutePriceList.forEach(s -> s.setPrice(BigDecimal.ZERO));
            syncFlag = AnalysisArticleSyncFlag.NOT_SYNC.getCode();
        }
        //提交工资系统
        thirdWageClient.pushWageRoutePrice(LoginHelper.getTenantId(), wageRoutePriceList);
        //更新货号状态表的记录
        biz.update(new LambdaUpdateWrapper<ModelAnalysisArticleWorkshopStatus>()
                .set(ModelAnalysisArticleWorkshopStatus::getProduceArticleNo, putVo.getProduceArticleNo())
                .set(ModelAnalysisArticleWorkshopStatus::getSyncFlag, syncFlag)
                .set(BaseEntity::getUpdater, LoginHelper.getUserId())
                .set(BaseEntity::getUpdateName, LoginHelper.getUsername())
                .set(BaseEntity::getUpdateTime, LocalDateTime.now())
                .eq(ModelAnalysisArticleWorkshopStatus::getAnalysisId, putVo.getAnalysisId())
                .eq(ModelAnalysisArticleWorkshopStatus::getId, articleWorkshopStatus.getId())
        );

        // 更新状态
        articleWorkshopStatus.setSyncFlag(BooleanEnum.YES.getIntCode());
        articleWorkshopStatus.setTurnOrderPrefix(putVo.getTurnOrderPrefix());
        biz.updateById(articleWorkshopStatus);

        //新增工价同步推送记录
        if (CollUtil.isNotEmpty(analysisWagesArticleNoList)) {
            // 查询对应的记录
            List<ModelAnalysisWagesArticleNo> wagesArticleNoList = modelAnalysisWagesArticleNoBiz.queryList(ModelAnalysisWagesArticleNoQueryDto.builder().analysisId(articleWorkshopStatus.getAnalysisId())
                    .modelId(articleWorkshopStatus.getModelId()).workshop(articleWorkshopStatus.getWorkshop()).build());
            if (CollUtil.isNotEmpty(wagesArticleNoList)) {
                modelAnalysisWagesArticleNoBiz.removeBatchByIds(wagesArticleNoList);
            }
            modelAnalysisWagesArticleNoBiz.batchAdd(analysisWagesArticleNoList);
        }

        return true;
    }

    private HashMap<String, List<String>> handleDataBasicInfoConfigWageDeptShop() {
        HashMap<String, List<String>> wageDeptShopHashMap = new HashMap<>();

        List<BasicInfoConfigDto> basicInfoConfigDtos = dataBasicInfoConfigClient.queryListByParentCode(LoginHelper.getTenantId(), BasicInfoConfigCodeEnum.CROWORKSHOPWAGEROUTEPRICE_NEW.getCode());
        if (CollUtil.isNotEmpty(basicInfoConfigDtos)){
            //处理部门小组映射
            basicInfoConfigDtos.forEach(basicInfoConfigDto -> {
                List<String> deptList = new ArrayList<>(3);
                deptList.add(StringUtils.defaultString(basicInfoConfigDto.getExdStr1()));
                deptList.add(StringUtils.defaultString(basicInfoConfigDto.getExdStr2()));
                deptList.add(StringUtils.defaultString(basicInfoConfigDto.getExdStr3()));
                wageDeptShopHashMap.put(basicInfoConfigDto.getCode(), deptList);
            });
        }else {
            //查询基础数据配置工段以及部门小组映射(兼容老数据)
            List<BasicInfoConfigDto> oldBasicInfoConfigDtos = dataBasicInfoConfigClient.queryListByParentCode(LoginHelper.getTenantId(), BasicInfoConfigCodeEnum.CROWORKSHOPWAGEROUTEPRICE.getCode());
            //处理部门小组映射
            if (CollUtil.isNotEmpty(oldBasicInfoConfigDtos)){
                oldBasicInfoConfigDtos.forEach(basicInfoConfigDto -> {
                    //工段
                    String[] splitWrokshop = basicInfoConfigDto.getCode().split("_");
                    String workshopNo = splitWrokshop[0];
                    //部门 (部门code_部门name_款前缀)
                    String[] deptSplit = basicInfoConfigDto.getName().split("_");
                    wageDeptShopHashMap.put(workshopNo, Arrays.stream(deptSplit).toList());
                });
            }
//
//            if (CollUtil.isEmpty(basicInfoConfigDtos)) {
//                throw new ServiceException("查询不到工段和部门映射数据");
//            }
        }
        return wageDeptShopHashMap;
    }

    private Set<String> getProduceArticleNoSet(ModelAnalysis modelAnalysis) {
        Set<String> produceArticleNoSet;
        List<ModelAnalysisWagesArticleNo> wagesArticleNos = modelAnalysisWagesArticleNoBiz.queryList(ModelAnalysisWagesArticleNoQueryDto.builder().analysisId(modelAnalysis.getId()).build());
        if (CollUtil.isNotEmpty(wagesArticleNos)) {
            // 这个生产货号会存在重复的:需要加个工段
            produceArticleNoSet = wagesArticleNos.stream().map(wages -> wages.getWorkshopNo() + "-" + wages.getProduceArticleNo()).collect(Collectors.toSet());
        } else {
            produceArticleNoSet = new HashSet<>();
        }
        return produceArticleNoSet;
    }

    private static List<ThirdWageRoutePriceDto> getThirdWageRoutePriceDtoList(ModelAnalysisArticleWorkshopStatusPutVo putVo, List<ModelAnalysisProcess> list, HashMap<String, List<String>> wageDeptShopHashMap, ModelAnalysisArticleWorkshopStatus articleWorkshopStatus, Set<String> produceArticleNoSet, Set<String> addProduceArticleNoSet, List<ModelAnalysisWagesArticleNoAddDto> analysisWagesArticleNoList) {
        List<ThirdWageRoutePriceDto> wageRoutePriceList = list.stream()
                .map(s -> {
                    List<String> deptList = wageDeptShopHashMap.get(s.getWorkshopNo());
                    if (CollUtil.isEmpty(deptList)) {
                        throw new ServiceException("查询不到工段和部门映射数据");
                    }
                    String articleNo = deptList.get(2) + articleWorkshopStatus.getModelCode() + articleWorkshopStatus.getSuit();
                    if (StrUtil.isNotBlank(putVo.getTurnOrderPrefix())){
                        articleNo = deptList.get(2) + putVo.getTurnOrderPrefix() + articleWorkshopStatus.getModelCode() + articleWorkshopStatus.getSuit();
                    }
                    ThirdWageRoutePriceDto build = ThirdWageRoutePriceDto.builder()
                            .dataKey(s.getId())
                            .articleNo(articleNo)
                            .price(s.getWages())
                            .routeNo(s.getProcessCode())
                            .routeExplain(s.getProcessName())
                            //按照配套工段设置小组
                            .deptNo(deptList.get(0))
                            .deptNm(deptList.get(1))
                            .routeType("1")
                            .routeTypeNm("车缝")
                            .disabled("0")
                            .build();

                    //拆分货号 生产货号特殊处理
                    if (articleWorkshopStatus.getSplitArticleNoStatus() != null && articleWorkshopStatus.getSplitArticleNoStatus()) {
                        //按照货号拆分推送
                        String articleNo2 = deptList.get(2) + s.getArticleNo() + articleWorkshopStatus.getSuit();
                        if (StrUtil.isNotBlank(putVo.getTurnOrderPrefix())){
                            articleNo2 = deptList.get(2) + putVo.getTurnOrderPrefix() + s.getArticleNo() + articleWorkshopStatus.getSuit();
                        }
                        build.setArticleNo(articleNo2);
                    }

                    //禁用工价改成0
                    if (DisableFlag.DISABLE.getCode().equals(s.getDisableFlag())) {
                        build.setPrice(BigDecimal.ZERO);
                        build.setRouteNm(s.getProcessName() + "（禁用）");
                    }

                    //新增推送记录数据
                    handleAddSyncWagesArticleNo(s, produceArticleNoSet, build, addProduceArticleNoSet, articleWorkshopStatus, analysisWagesArticleNoList);
                    return build;
                }).collect(Collectors.toList());
        return wageRoutePriceList;
    }

    /**
     * 新增推送记录数据
     *
     * @param s
     * @param produceArticleNoSet
     * @param build
     * @param addProduceArticleNoSet
     * @param articleWorkshopStatus
     * @param analysisWagesArticleNoList
     */
    private static void handleAddSyncWagesArticleNo(ModelAnalysisProcess s, Set<String> produceArticleNoSet, ThirdWageRoutePriceDto build, Set<String> addProduceArticleNoSet, ModelAnalysisArticleWorkshopStatus articleWorkshopStatus, List<ModelAnalysisWagesArticleNoAddDto> analysisWagesArticleNoList) {
        String produceArticleNoKey = articleWorkshopStatus.getWorkshopNo() + "-" +  build.getArticleNo();
        if (!produceArticleNoSet.contains(produceArticleNoKey) && !addProduceArticleNoSet.contains(produceArticleNoKey)) {
            //推送工价记录
            ModelAnalysisWagesArticleNoAddDto articleNoAddDto = ModelAnalysisWagesArticleNoAddDto.builder().build();
            articleNoAddDto.setModelId(articleWorkshopStatus.getModelId())
                    .setModelCode(articleWorkshopStatus.getModelCode())
                    .setAnalysisId(articleWorkshopStatus.getAnalysisId())
                    .setWorkshop(articleWorkshopStatus.getWorkshop())
                    .setWorkshopNo(articleWorkshopStatus.getWorkshopNo())
                    .setWorkshopName(articleWorkshopStatus.getWorkshopName())
                    //线内
                    .setWorkshopType(Boolean.FALSE)
                    .setSplitArticleNoStatus(articleWorkshopStatus.getSplitArticleNoStatus())
                    .setSuit(articleWorkshopStatus.getSuit())
                    .setArticleNo(s.getArticleNo())
                    //生产货号
                    .setProduceArticleNo(build.getArticleNo())
                    .setWageDeptNm(build.getDeptNm())
                    .setWageDeptNo(build.getDeptNo())
                    .setWageRouteType(build.getRouteType())
                    .setWageRouteTypeNm(build.getRouteTypeNm());

            //推送类型设置
            if (StrUtil.isBlank(articleWorkshopStatus.getSuit()) && !articleWorkshopStatus.getSplitArticleNoStatus()) {
                articleNoAddDto.setPushType(1);
            } else if (StrUtil.isBlank(articleWorkshopStatus.getSuit()) && articleWorkshopStatus.getSplitArticleNoStatus()) {
                articleNoAddDto.setPushType(2);
            } else if (!StrUtil.isBlank(articleWorkshopStatus.getSuit()) && !articleWorkshopStatus.getSplitArticleNoStatus()) {
                articleNoAddDto.setPushType(3);
            } else if (!StrUtil.isBlank(articleWorkshopStatus.getSuit()) && articleWorkshopStatus.getSplitArticleNoStatus()) {
                articleNoAddDto.setPushType(4);
            }
            //添加映射，去重
            analysisWagesArticleNoList.add(articleNoAddDto);
            addProduceArticleNoSet.add(produceArticleNoKey);
        }
    }

    /**
     * 拆分货号推送工价
     *
     * @param addDto 模型分析文章状态修改vo
     * @return boolean
     */
    @Override
    public boolean splitArticleNoPush(ModelAnalysisArticleWorkshopStatusAddDto addDto) {
        //校验并获取数据
        if (StrUtil.isBlank(addDto.getArticleStatusId())) {
            throw new CheckedException("请提交对应款式货号记录表的主键");
        }
        //查询记录
        ModelAnalysisArticleWorkshopStatus articleWorkshopStatus = biz.queryById(addDto.getArticleStatusId());
        if (articleWorkshopStatus == null) {
            throw new CheckedException("查询不到对应有效工价工段记录");
        }

        ModelAnalysisArticleWorkshopStatus updateWorkshopStatus = ModelAnalysisArticleWorkshopStatus.builder().id(addDto.getArticleStatusId()).splitArticleNoStatus(addDto.getSplitArticleNoStatus()).build();
        return biz.updateById(updateWorkshopStatus);
    }


    /**
     * 工段工价导入
     */
    @Override
    public void importWagesExcel(MultipartFile file) {

        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiModelAnalysisExistProcess> processList;
        try {
            processList = ExcelImportUtil.importExcel(fileStream, EasyPoiModelAnalysisExistProcess.class, params);
        } catch (Exception e) {
            log.error("款式工序分析导入已存在的工序失败:" + e.getMessage());
            throw new ServiceException("款式工序分析导入已存在的工序失败");
        }
        processList = processList.stream().filter(item -> StrUtil.isNotBlank(item.getProcessCode()) && StrUtil.isNotBlank(item.getModelCode())).collect(Collectors.toList());
        if (CollUtil.isEmpty(processList)) {
            throw new CheckedException("表格内无数据，请查验");
        }

        List<String> modeCodeList = processList.stream().map(EasyPoiModelAnalysisExistProcess::getModelCode).filter(modelCode -> modelCode != null).distinct().toList();
        List<String> stageNameList = processList.stream().map(EasyPoiModelAnalysisExistProcess::getStage).filter(stage -> stage != null).distinct().toList();
        List<String> quarterNameList = processList.stream().map(EasyPoiModelAnalysisExistProcess::getQuarter).filter(quarter -> quarter != null).distinct().toList();
        List<Model> models = modelBiz.queryList(ModelQueryDto.builder()
                .modelCodeList(modeCodeList)
                .stageDictionaryDetailNameList(stageNameList)
                .quarterDictionaryDetailNameList(quarterNameList).build());
        Map<String, List<Model>> modelMap = new HashMap<>();
        if (CollUtil.isNotEmpty(models)) {
            modelMap = models.stream().collect(Collectors.groupingBy(s -> s.getModelCode() + "-" + s.getStageDictionaryDetailName() + "-" + s.getQuarterDictionaryDetailName()));
        }

        //修改工价信息
        List<ModelAnalysisProcess> updateProcessArrayList = new ArrayList<>();
        //按照款式分组
        Map<String, List<EasyPoiModelAnalysisExistProcess>> listMap = processList.stream().collect(Collectors.groupingBy(s -> s.getModelCode() + "-" + s.getStage() + "-" + s.getQuarter()));
        Map<String, List<Model>> finalModelMap = modelMap;
        listMap.forEach((keys, list) -> {
            if (!finalModelMap.containsKey(keys)) {
                return;
            }
            Model model = finalModelMap.get(keys).get(0);
            ModelAnalysisArticleWorkshopStatus articleWorkshopStatus = biz.queryByModel(ModelAnalysisArticleWorkshopStatusQueryDto.builder().modelId(model.getId()).build());
            if (articleWorkshopStatus == null) {
                throw new CheckedException("请先创建该款对应的工价创建");
            }
            //查询工价创建下面所有的工价信息
            List<ModelAnalysisProcess> analysisProcesses = modelAnalysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder()
                    .analysisId(articleWorkshopStatus.getAnalysisId())
                    .neWorkshopNo(WorkshopCodeEnum.DG.getCode())
                    .modelId(articleWorkshopStatus.getModelId()).build());
            if (CollUtil.isEmpty(analysisProcesses)) {
                throw new CheckedException("没有非吊挂工段工序明细");
            }

//            Model model = modelBiz.queryById(articleWorkshopStatus.getModelId());
            //查询套装货号数据
            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(articleWorkshopStatus.getModelId()).build());

            //工价工序按照款、工段、工序、货号进行分组
            Map<String, List<ModelAnalysisProcess>> wageProcessGroup = analysisProcesses.stream()
                    .collect(Collectors.groupingBy(g ->
                            model.getModelCode() + "_" + g.getWorkshopName() + "_" + g.getProcessCode()));

            //导入分组处理
            Map<String, EasyPoiModelAnalysisExistProcess> importGroup = list.stream()
                    .collect(Collectors.toMap(g ->
                            g.getModelCode() + "_" + g.getWorkshopName() + "_" + g.getProcessCode() + "_" + g.getArticleNo() + "_" + g.getSuit(), Function.identity(), (k1, k2) -> k2));
            importGroup.forEach((key, imortProcess) -> {

                //货号
                String oldArticleNo = imortProcess.getArticleNo() == null ? "" : imortProcess.getArticleNo();
                //套装
                String suit = imortProcess.getSuit() == null ? "" : imortProcess.getSuit();
                //修改工价信息对象组装
                updateProcessArrayListSetAdd(imortProcess, oldArticleNo, suit, analysisProcesses, model, updateProcessArrayList, modelColourGroups);
            });

        });

        //修改工价信息
        if (CollUtil.isEmpty(updateProcessArrayList)) {
            throw new ServiceException("没有可修改的工段工价信息");
        }
        modelAnalysisProcessBiz.updateBatchById(updateProcessArrayList);
    }

    /**
     * 修改工价信息对象组装
     * @param imortProcess
     * @param oldArticleNo
     * @param suit
     * @param analysisProcesses
     * @param model
     * @param updateProcessArrayList
     * @param modelColourGroups
     */
    private static void updateProcessArrayListSetAdd(EasyPoiModelAnalysisExistProcess imortProcess, String oldArticleNo, String suit, List<ModelAnalysisProcess> analysisProcesses, Model model, List<ModelAnalysisProcess> updateProcessArrayList, List<ModelColourGroup> modelColourGroups) {
        if (StrUtil.isBlank(oldArticleNo) && StrUtil.isBlank(suit)) {
            //没货号，没套装（按照标准的处理）
            List<ModelAnalysisProcess> updateProcesses = analysisProcesses.stream()
                    .filter(f ->
                            (model.getModelCode() + "_" + f.getWorkshopName() + "_" + f.getProcessCode())
                                    .equals(imortProcess.getModelCode() + "_" + imortProcess.getWorkshopName() + "_" + imortProcess.getProcessCode())).toList();
            List<ModelAnalysisProcess> processes = updateProcesses.stream().map(m -> ModelAnalysisProcess.builder().id(m.getId()).wages(imortProcess.getWages()).build()).toList();
            //修改工价信息
            updateProcessArrayList.addAll(processes);

        } else if (StrUtil.isBlank(oldArticleNo) && StrUtil.isNotBlank(suit)) {
            //没货号、有套装 (按照套装下所有货号进行处理)
            List<ModelColourGroup> modelColourGroupList = modelColourGroups.stream().filter(f -> f.getSuit().equals(suit)).toList();
            List<String> newArticleNoList = modelColourGroupList.stream().map(ModelColourGroup::getColourArticleNo).toList();

            //没货号，没套装（按照标准的处理）
            List<ModelAnalysisProcess> updateProcesses = analysisProcesses.stream()
                    .filter(f ->
                            newArticleNoList.contains(f.getArticleNo())
                                    && (model.getModelCode() + "_" + f.getWorkshopName() + "_" + f.getProcessCode())
                                    .equals(imortProcess.getModelCode() + "_" + imortProcess.getWorkshopName() + "_" + imortProcess.getProcessCode()))
                    .toList();
            List<ModelAnalysisProcess> processes = updateProcesses.stream().map(m -> ModelAnalysisProcess.builder().id(m.getId()).wages(imortProcess.getWages()).build()).toList();
            //修改工价信息
            updateProcessArrayList.addAll(processes);

        } else if (StrUtil.isNotBlank(oldArticleNo) && StrUtil.isBlank(suit)) {
            //有货号、没套装 (按照货号下面的工序进行处理)
            List<ModelAnalysisProcess> updateProcesses = analysisProcesses.stream()
                    .filter(f ->
                            oldArticleNo.equals(f.getArticleNo())
                                    && (model.getModelCode() + "_" + f.getWorkshopName() + "_" + f.getProcessCode())
                                    .equals(imortProcess.getModelCode() + "_" + imortProcess.getWorkshopName() + "_" + imortProcess.getProcessCode()))
                    .toList();
            List<ModelAnalysisProcess> processes = updateProcesses.stream().map(m -> ModelAnalysisProcess.builder().id(m.getId()).wages(imortProcess.getWages()).build()).toList();
            //修改工价信息
            updateProcessArrayList.addAll(processes);

        } else if (StrUtil.isNotBlank(oldArticleNo) && StrUtil.isNotBlank(suit)) {
            //有货号、有套装 (按照货号下面的工序进行处理)
            List<ModelColourGroup> modelColourGroupList = modelColourGroups.stream().filter(f -> f.getOldArticleNo().equals(oldArticleNo) && f.getSuit().equals(suit)).toList();
            List<String> newArticleNoList = modelColourGroupList.stream().map(ModelColourGroup::getColourArticleNo).toList();
            //没货号，没套装（按照标准的处理）
            List<ModelAnalysisProcess> updateProcesses = analysisProcesses.stream()
                    .filter(f ->
                            newArticleNoList.contains(f.getArticleNo())
                                    && (model.getModelCode() + "_" + f.getWorkshopName() + "_" + f.getProcessCode())
                                    .equals(imortProcess.getModelCode() + "_" + imortProcess.getWorkshopName() + "_" + imortProcess.getProcessCode()))
                    .toList();
            List<ModelAnalysisProcess> processes = updateProcesses.stream().map(m -> ModelAnalysisProcess.builder().id(m.getId()).wages(imortProcess.getWages()).build()).toList();
            //修改工价信息
            updateProcessArrayList.addAll(processes);

        }
    }

    /**
     * 工段工价预览
     */
    @Override
    public JSONObject workshopPricePreview(ModelAnalysisArticleWorkshopStatusQueryDto queryDto) {

        if (StrUtil.isBlank(queryDto.getWorkshop())) {
            throw new ServiceException("工段未选择");
        }

        DataWorkshopViewDto dataWorkshopViewDto = dataWorkshopClient.queryById(queryDto.getWorkshop());

        //款式套装状态列表
        List<String> articleStatusIdList = queryDto.getArticleStatusIdList();
        //查询状态列表信息
        List<ModelAnalysisArticleWorkshopStatus> workshopStatusList = biz.queryList(ModelAnalysisArticleWorkshopStatusQueryDto.builder().workshopName(dataWorkshopViewDto.getName()).idList(articleStatusIdList).build());
        if (CollUtil.isEmpty(workshopStatusList)) {
            throw new ServiceException("未查询到数据");
        }
        //查询工序明细信息（查询非吊挂信息数据）
        ModelAnalysisProcessQueryDto processQueryDto = ModelAnalysisProcessQueryDto.builder().build();
        processQueryDto.setAnalysisIdList(workshopStatusList.stream().map(ModelAnalysisArticleWorkshopStatus::getAnalysisId).distinct().toList());
        processQueryDto.setEqWorkshopName(dataWorkshopViewDto.getName());
        processQueryDto.setWorkshop(dataWorkshopViewDto.getId());
        List<ModelAnalysisProcess> analysisProcessList = modelAnalysisProcessBiz.queryList(processQueryDto);
        Map<String, List<ModelAnalysisProcess>> modelAndWorkshopGroup = analysisProcessList.stream().collect(Collectors.groupingBy(g -> g.getModelId() + "_" + g.getWorkshopName()));

        //查询货号进行分组
        List<String> modelIdList = workshopStatusList.stream().map(ModelAnalysisArticleWorkshopStatus::getModelId).distinct().toList();
        List<ModelColourGroup> modelColourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, Model> modelMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelList)){
            modelMap = modelList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
        }
        Map<String, List<String>> modelIdAndSuitGroup = modelColourGroupList.stream()
                .map(modelColourGroup -> modelColourGroup.setSuit(modelColourGroup.getSuit() == null ? "" : modelColourGroup.getSuit()))
                .collect(Collectors.groupingBy(g -> g.getModelId() + "_" + g.getSuit(), Collectors.mapping(ModelColourGroup::getColourArticleNo, Collectors.toList())));

        List<EasyPoiAnalysisProcessExport> analysisProcessExports = getEasyPoiAnalysisProcessExports(workshopStatusList, modelAndWorkshopGroup, modelIdAndSuitGroup,modelMap);

        //返回
        List<HashMap<String, Object>> mapArrayList = getExportMap(analysisProcessExports);

        JSONObject object = new JSONObject();
        object.put("workshopName", dataWorkshopViewDto.getName());
        object.put("analysisProcessList", mapArrayList);
        return object;
    }

    /**
     * 工序导出
     *
     * @param queryVo  查询签证官
     * @param response 响应
     */
    @Override
    public void exportWagesExcel(ModelAnalysisArticleWorkshopStatusQueryVo queryVo, HttpServletResponse response) {

        if (CollUtil.isEmpty(queryVo.getIdList())) {
            throw new ServiceException("请选择需要导出的工价信息");
        }

        //款式套装状态列表
        List<String> articleStatusIdList = queryVo.getIdList();
        //查询状态列表信息
        List<ModelAnalysisArticleWorkshopStatus> workshopStatusList = biz.queryList(ModelAnalysisArticleWorkshopStatusQueryDto.builder().idList(articleStatusIdList).build());
        if (CollUtil.isEmpty(workshopStatusList)) {
            throw new ServiceException("未查询到数据");
        }

        //查询工序明细信息（查询非吊挂信息数据）
        ModelAnalysisProcessQueryDto processQueryDto = ModelAnalysisProcessQueryDto.builder().build();
        processQueryDto.setAnalysisIdList(workshopStatusList.stream().map(ModelAnalysisArticleWorkshopStatus::getAnalysisId).distinct().toList());
        processQueryDto.setNeWorkshopNo(WorkshopCodeEnum.DG.getCode());
        processQueryDto.setDisableFlag(DisableFlag.ABLE.getCode());
        List<ModelAnalysisProcess> analysisProcessList = modelAnalysisProcessBiz.queryList(processQueryDto);
        Map<String, List<ModelAnalysisProcess>> modelAndWorkshopGroup = analysisProcessList.stream().collect(Collectors.groupingBy(g -> g.getModelId() + "_" + g.getWorkshopName()));

        //查询货号进行分组
        List<String> modelIdList = workshopStatusList.stream().map(ModelAnalysisArticleWorkshopStatus::getModelId).distinct().toList();
        List<ModelColourGroup> modelColourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, Model> modelMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelList)){
            modelMap = modelList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
        }
        Map<String, List<String>> modelIdAndSuitGroup = modelColourGroupList.stream()
                .map(modelColourGroup -> modelColourGroup.setSuit(modelColourGroup.getSuit() == null ? "" : modelColourGroup.getSuit()))
                .collect(Collectors.groupingBy(g -> g.getModelId() + "_" + g.getSuit(), Collectors.mapping(ModelColourGroup::getColourArticleNo, Collectors.toList())));


        //工单工价导出
        List<EasyPoiAnalysisProcessExport> analysisProcessExports = getEasyPoiAnalysisProcessExports(workshopStatusList, modelAndWorkshopGroup, modelIdAndSuitGroup,modelMap);

        Map<String, Map<String, Map<String, Map<String, List<EasyPoiAnalysisProcessExport>>>>> group = analysisProcessExports.stream()
                .collect(Collectors.groupingBy(EasyPoiAnalysisProcessExport::getModelCode,
                        Collectors.groupingBy(EasyPoiAnalysisProcessExport::getArticleNo,
                                Collectors.groupingBy(EasyPoiAnalysisProcessExport::getSuit,
                                        Collectors.groupingBy(EasyPoiAnalysisProcessExport::getWorkshopName)))));

        List<EasyPoiAnalysisProcessExport> returnProcessExports = new ArrayList<>();
        group.forEach((modelCode, articleMap) -> {
            articleMap.forEach((articleNo, suitMap) -> {
                suitMap.forEach((suit, workshopNameMap) -> {
                    workshopNameMap.forEach((workshopName, processList) -> {
                        returnProcessExports.addAll(processList);
                    });
                });
            });
        });

        ExcelUtil.exportExcel(returnProcessExports, "工序导出", EasyPoiAnalysisProcessExport.class, response);
    }

    /**
     * 导出工价预览
     *
     * @param queryVo 模型分析文章状态查询签证官
     * @return {@link List }<{@link JSONObject }>
     */
    @Override
    public void exportWagesPreview(ModelAnalysisArticleWorkshopStatusQueryVo queryVo, HttpServletResponse response) {

        if (StrUtil.isBlank(queryVo.getWorkshopName())) {
            throw new ServiceException("工段未选择");
        }

        //款式套装状态列表
        List<String> articleStatusIdList = queryVo.getArticleStatusIdList();
        //查询状态列表信息
        List<ModelAnalysisArticleWorkshopStatus> workshopStatusList = biz.queryList(ModelAnalysisArticleWorkshopStatusQueryDto.builder().workshopName(queryVo.getWorkshopName()).idList(articleStatusIdList).build());
        if (CollUtil.isEmpty(workshopStatusList)) {
            throw new ServiceException("未查询到数据");
        }

        //查询工序明细信息（查询非吊挂信息数据）
        ModelAnalysisProcessQueryDto processQueryDto = ModelAnalysisProcessQueryDto.builder().build();
        processQueryDto.setAnalysisIdList(workshopStatusList.stream().map(ModelAnalysisArticleWorkshopStatus::getAnalysisId).distinct().toList());
        processQueryDto.setEqWorkshopName(queryVo.getWorkshopName());
        List<ModelAnalysisProcess> analysisProcessList = modelAnalysisProcessBiz.queryList(processQueryDto);
        Map<String, List<ModelAnalysisProcess>> modelAndWorkshopGroup = analysisProcessList.stream().collect(Collectors.groupingBy(g -> g.getModelId() + "_" + g.getWorkshopName()));


        //查询货号进行分组
        List<String> modelIdList = workshopStatusList.stream().map(ModelAnalysisArticleWorkshopStatus::getModelId).distinct().toList();
        List<ModelColourGroup> modelColourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, Model> modelMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelList)){
            modelMap = modelList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
        }
        Map<String, List<String>> modelIdAndSuitGroup = modelColourGroupList.stream()
                .map(modelColourGroup -> modelColourGroup.setSuit(modelColourGroup.getSuit() == null ? "" : modelColourGroup.getSuit()))
                .collect(Collectors.groupingBy(g -> g.getModelId() + "_" + g.getSuit(), Collectors.mapping(ModelColourGroup::getColourArticleNo, Collectors.toList())));


        List<EasyPoiAnalysisProcessExport> analysisProcessExports = getEasyPoiAnalysisProcessExports(workshopStatusList, modelAndWorkshopGroup, modelIdAndSuitGroup,modelMap);


        List<HashMap<String, Object>> mapArrayList = getExportMap(analysisProcessExports);


        HashMap<String, Object> map = new HashMap<>();
        map.put("modelCode", "总监审批:");
        map.put("processCode", "IE经理审核:");
        map.put("wages", "生产经理审核:");
        mapArrayList.add(map);

        //获取表头
        List<ExcelExportEntity> headList = new ArrayList<>();
        ExcelExportEntity excelExportEntity = new ExcelExportEntity("款号", "modelCode");
        excelExportEntity.setMergeVertical(true);
        headList.add(excelExportEntity);
        headList.add(new ExcelExportEntity("序号", "sortNum"));
        headList.add(new ExcelExportEntity("工序代码", "processCode"));
        headList.add(new ExcelExportEntity("工价", "wages"));
        headList.add(new ExcelExportEntity("工序名称", "processName"));


        try {
            ExportParams exportParams = new ExportParams(queryVo.getWorkshopName(), "工价预览");
            Workbook workbook = ExcelExportUtil.exportExcel(exportParams, headList, mapArrayList);
            // 设置响应头
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode("工价预览导出", "utf-8"));
            // 写入到流中
//            FileOutputStream outputStream = new FileOutputStream("D:/公司工作/anta长汀/安踏攻坚5月/工价导出.xlsx");
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            try {
                response.setHeader("Content-type", "text/html;charset=UTF-8");
                response.setCharacterEncoding("UTF-8");
                PrintWriter pw = response.getWriter();
                pw.write("导出文件异常！");
            } catch (IOException ex) {
            }

        }

    }

    /**
     * 反审核确认
     *
     * @param addDto 添加dto
     * @author lifuhao
     * @date 2025/06/13 14:06:52
     */
    @Override
    public void deApproveConfirm(ModelAnalysisArticleWorkshopStatusAddDto addDto) {
        ModelAnalysisArticleWorkshopStatus articleWorkshopStatus = biz.queryById(addDto.getArticleStatusId());
        if (ObjectUtil.isNull(articleWorkshopStatus)) {
            throw new CheckedException("找不到对应工价创建货号工段状态表");
        }
        if (!AuditStatusEnum.APPROVED.getCode().equals(articleWorkshopStatus.getAuditStatus())) {
            throw new CheckedException("当前记录还未审核，请确认后再反审核。");
        }

        articleWorkshopStatus.setAuditSubmitFlag(BooleanEnum.NO.getIntCode());
        articleWorkshopStatus.setAuditStatus(AuditStatusEnum.PENDING.getCode());
        articleWorkshopStatus.setAuditPerson(LoginHelper.getUserId());
        articleWorkshopStatus.setAuditPersonName(LoginHelper.getNickname());
        articleWorkshopStatus.setAuditTime(LocalDateTime.now());

        biz.updateById(articleWorkshopStatus);

        //获得当前款信息
        Model model = modelBiz.queryById(articleWorkshopStatus.getModelId());
        //保存LOG
        saveLogSingle(articleWorkshopStatus, model, AnalysisArticleHisType.COUNTER_AUDIT.getCode(),
                AnalysisArticleHisActionType.BACK.getCode(), "工段:" + articleWorkshopStatus.getWorkshopName() + "," + LoginHelper.getNickname() + "提交审核");
    }

    /**
     * 批量反审核
     *
     * @param addDto 添加dto
     * @author lifuhao
     * @date 2025/06/13 14:07:08
     */
    @Override
    public void batchDeApproveConfirm(ModelAnalysisArticleWorkshopStatusAddDto addDto) {
        //校验并获取数据
        List<ModelAnalysisArticleWorkshopStatus> analysisArticleWorkshopStatusList = getAnalysisArticleStatusListAndCheck(addDto);
        List<String> modelIdList = analysisArticleWorkshopStatusList.stream().map(ModelAnalysisArticleWorkshopStatus::getModelId).distinct().toList();
        Map<String, Model> modelMap = getModelMap(modelIdList);
        //修改状态并更新
        for (ModelAnalysisArticleWorkshopStatus articleWorkshopStatus : analysisArticleWorkshopStatusList) {
            if (!AuditStatusEnum.APPROVED.getCode().equals(articleWorkshopStatus.getAuditStatus())) {
                throw new CheckedException("款号:" + articleWorkshopStatus.getModelCode() + "不在已审核状态，无需反审");
            }
            articleWorkshopStatus.setAuditSubmitFlag(BooleanEnum.NO.getIntCode());
            articleWorkshopStatus.setAuditStatus(AuditStatusEnum.PENDING.getCode());
            articleWorkshopStatus.setAuditPerson(LoginHelper.getUserId());
            articleWorkshopStatus.setAuditPersonName(LoginHelper.getNickname());
            articleWorkshopStatus.setAuditTime(LocalDateTime.now());
        }
        biz.updateBatchById(analysisArticleWorkshopStatusList);

        saveLog(analysisArticleWorkshopStatusList, modelMap, AnalysisArticleHisType.COUNTER_AUDIT.getCode(),
                AuditEnum.BACK.getCode(), addDto.getAuditMemo());
    }

    private static List<HashMap<String, Object>> getExportMap(List<EasyPoiAnalysisProcessExport> analysisProcessExports) {
        Map<String, List<EasyPoiAnalysisProcessExport>> group = analysisProcessExports.stream()
                .collect(Collectors.groupingBy(EasyPoiAnalysisProcessExport::getModelCode));

        List<HashMap<String, Object>> mapArrayList = new ArrayList<>();
        group.forEach((modelCode, list) -> {

            AtomicInteger atomicInteger = new AtomicInteger(1);
            for (EasyPoiAnalysisProcessExport processExport : list) {
                HashMap<String, Object> map = new HashMap<>();
                map.put("modelCode", modelCode);
                map.put("sortNum", atomicInteger.getAndIncrement());
                map.put("wages", processExport.getWages());
                map.put("processCode", processExport.getProcessCode());
                map.put("processName", processExport.getProcessName());
                mapArrayList.add(map);
            }
            //合计
            BigDecimal decimal = list.stream().map(EasyPoiAnalysisProcessExport::getWages).reduce(BigDecimal.ZERO, BigDecimal::add);
            HashMap<String, Object> map = new HashMap<>();
            map.put("modelCode", modelCode);
            map.put("sortNum", "小计");
            map.put("wages", decimal);
            mapArrayList.add(map);
        });
        return mapArrayList;
    }


    /**
     * 获取导出数据处理
     *
     * @param workshopStatusList
     * @param modelAndWorkshopGroup
     * @param modelIdAndSuitGroup
     * @return
     */
    private static List<EasyPoiAnalysisProcessExport> getEasyPoiAnalysisProcessExports(List<ModelAnalysisArticleWorkshopStatus> workshopStatusList,
                                                                                       Map<String, List<ModelAnalysisProcess>> modelAndWorkshopGroup,
                                                                                       Map<String, List<String>> modelIdAndSuitGroup,
                                                                                       Map<String, Model> modelMap) {
        List<EasyPoiAnalysisProcessExport> analysisProcessExports = new ArrayList<>();
        //遍历工单工价创建表
        workshopStatusList.forEach(workshopStatus -> {

            // 获取工序分析数据
            Map<String, List<ModelAnalysisProcess>> listMap = getModelAnalysisProcessList(modelAndWorkshopGroup, workshopStatus);
            Model model = modelMap.getOrDefault(workshopStatus.getModelId(), new Model());
            Model finalModel = model;
            if (StrUtil.isNotBlank(workshopStatus.getSuit()) && !workshopStatus.getSplitArticleNoStatus() && CollUtil.isNotEmpty(listMap)) {

                // 针对 套装且不是拆单且工序分析数据不为空的做数据处理
                dataProcessingOne(workshopStatus, listMap, finalModel, analysisProcessExports);

                //是套装但是不是拆单
//                List<ModelAnalysisProcess> modelAnalysisProcesses = listMap.entrySet().iterator().next().getValue();
                //遍历处理(取第一个货号的即可)
//                for (ModelAnalysisProcess modelAnalysisProcess : modelAnalysisProcesses) {
//                    EasyPoiAnalysisProcessExport analysisProcessExport = new EasyPoiAnalysisProcessExport();
////                    analysisProcessExport.setModelCode(workshopStatus.getModelCode() + " " + workshopStatus.getSuit());
//                    analysisProcessExport.setModelCode(workshopStatus.getModelCode());
//                    analysisProcessExport.setProcessCode(modelAnalysisProcess.getProcessCode());
//                    analysisProcessExport.setProcessName(modelAnalysisProcess.getProcessName());
//                    analysisProcessExport.setWages(modelAnalysisProcess.getWages());
//                    analysisProcessExport.setArticleNo("");
//                    analysisProcessExport.setSuit(workshopStatus.getSuit());
//                    analysisProcessExport.setWorkshopName(workshopStatus.getWorkshopName());
//                    analysisProcessExports.add(analysisProcessExport);
//                }
            } else if (StrUtil.isNotBlank(workshopStatus.getSuit()) && !workshopStatus.getSplitArticleNoStatus() &&
                    modelIdAndSuitGroup.containsKey(workshopStatus.getModelId() + "_" + workshopStatus.getSuit())) {
                //是套装且 是拆单
                dataProcessingTwo(modelIdAndSuitGroup, workshopStatus, listMap, finalModel, analysisProcessExports);
            } else if (StrUtil.isBlank(workshopStatus.getSuit()) && !workshopStatus.getSplitArticleNoStatus() && CollUtil.isNotEmpty(listMap)) {
                //不是套装，不是拆单
                dataProcessingThree(workshopStatus, listMap, finalModel, analysisProcessExports);
            } else if (StrUtil.isBlank(workshopStatus.getSuit()) && workshopStatus.getSplitArticleNoStatus() && CollUtil.isNotEmpty(listMap)) {
                //不是套装，拆单
                dataProcessingFour(workshopStatus, listMap, finalModel, analysisProcessExports);
            }
        });
        return analysisProcessExports;
    }

    /**
     * 不是套装，拆单
     * @param workshopStatus
     * @param listMap
     * @param finalModel
     * @param analysisProcessExports
     */
    private static void dataProcessingFour(ModelAnalysisArticleWorkshopStatus workshopStatus,
                                           Map<String, List<ModelAnalysisProcess>> listMap,
                                           Model finalModel, List<EasyPoiAnalysisProcessExport> analysisProcessExports) {
        listMap.forEach((articleNo, modelAnalysisProcessList) -> {
            for (ModelAnalysisProcess modelAnalysisProcess : modelAnalysisProcessList) {
                EasyPoiAnalysisProcessExport analysisProcessExport = new EasyPoiAnalysisProcessExport();
                analysisProcessExport.setModelCode(modelAnalysisProcess.getArticleNo());
                analysisProcessExport.setProcessCode(modelAnalysisProcess.getProcessCode());
                analysisProcessExport.setProcessName(modelAnalysisProcess.getProcessName());
                analysisProcessExport.setWages(modelAnalysisProcess.getWages());
                analysisProcessExport.setSuit("");
                analysisProcessExport.setStage(finalModel.getStageDictionaryDetailName());
                analysisProcessExport.setQuarter(finalModel.getQuarterDictionaryDetailName());
                analysisProcessExport.setArticleNo(articleNo);
                analysisProcessExport.setWorkshopName(workshopStatus.getWorkshopName());
                analysisProcessExports.add(analysisProcessExport);
            }
        });
    }

    /**
     * 不是套装，不是拆单
     * @param workshopStatus
     * @param listMap
     * @param finalModel
     * @param analysisProcessExports
     */
    private static void dataProcessingThree(ModelAnalysisArticleWorkshopStatus workshopStatus, Map<String, List<ModelAnalysisProcess>> listMap,
                                            Model finalModel, List<EasyPoiAnalysisProcessExport> analysisProcessExports) {
        List<ModelAnalysisProcess> modelAnalysisProcesses = listMap.entrySet().iterator().next().getValue();
        for (ModelAnalysisProcess modelAnalysisProcess : modelAnalysisProcesses) {
            EasyPoiAnalysisProcessExport analysisProcessExport = new EasyPoiAnalysisProcessExport();
            analysisProcessExport.setModelCode(workshopStatus.getModelCode());
            analysisProcessExport.setProcessCode(modelAnalysisProcess.getProcessCode());
            analysisProcessExport.setProcessName(modelAnalysisProcess.getProcessName());
            analysisProcessExport.setWages(modelAnalysisProcess.getWages());
            analysisProcessExport.setSuit("");
            analysisProcessExport.setStage(finalModel.getStageDictionaryDetailName());
            analysisProcessExport.setQuarter(finalModel.getQuarterDictionaryDetailName());
            analysisProcessExport.setArticleNo("");
            analysisProcessExport.setWorkshopName(workshopStatus.getWorkshopName());
            analysisProcessExports.add(analysisProcessExport);
        }
    }

    /**
     * 是套装且 是拆单数据处理
     * @param modelIdAndSuitGroup
     * @param workshopStatus
     * @param listMap
     * @param finalModel
     * @param analysisProcessExports
     */
    private static void dataProcessingTwo(Map<String, List<String>> modelIdAndSuitGroup, ModelAnalysisArticleWorkshopStatus workshopStatus,
                                          Map<String, List<ModelAnalysisProcess>> listMap, Model finalModel,
                                          List<EasyPoiAnalysisProcessExport> analysisProcessExports) {
        List<String> articleNoList = modelIdAndSuitGroup.get(workshopStatus.getModelId() + "_" + workshopStatus.getSuit());
        articleNoList.forEach(articleNo -> {
            if (listMap.containsKey(articleNo)) {
                List<ModelAnalysisProcess> processList = listMap.get(articleNo);
                //遍历处理(取第一个货号的即可)
                for (ModelAnalysisProcess modelAnalysisProcess : processList) {
                    EasyPoiAnalysisProcessExport analysisProcessExport = new EasyPoiAnalysisProcessExport();
                    analysisProcessExport.setModelCode(articleNo);
                    analysisProcessExport.setProcessCode(modelAnalysisProcess.getProcessCode());
                    analysisProcessExport.setProcessName(modelAnalysisProcess.getProcessName());
                    analysisProcessExport.setWages(modelAnalysisProcess.getWages());
                    analysisProcessExport.setArticleNo(articleNo);
                    analysisProcessExport.setStage(finalModel.getStageDictionaryDetailName());
                    analysisProcessExport.setQuarter(finalModel.getQuarterDictionaryDetailName());
                    analysisProcessExport.setSuit(workshopStatus.getSuit());
                    analysisProcessExport.setWorkshopName(workshopStatus.getWorkshopName());
                    analysisProcessExports.add(analysisProcessExport);
                }
            }
        });
    }

    /**
     * 针对 套装且不是拆单且工序分析数据不为空的做数据处理
     * @param workshopStatus
     * @param listMap
     * @param finalModel
     * @param analysisProcessExports
     */
    private static void dataProcessingOne(ModelAnalysisArticleWorkshopStatus workshopStatus,
                                          Map<String, List<ModelAnalysisProcess>> listMap, Model finalModel,
                                          List<EasyPoiAnalysisProcessExport> analysisProcessExports) {
        listMap.forEach((articleNo, modelAnalysisProcessList) -> {
            if (articleNo.contains("/")){
                String suit = articleNo.split("/")[1];
                if (workshopStatus.getSuit().equals(suit)){
                    for (ModelAnalysisProcess modelAnalysisProcess : modelAnalysisProcessList) {
                        EasyPoiAnalysisProcessExport analysisProcessExport = new EasyPoiAnalysisProcessExport();
                        analysisProcessExport.setModelCode(workshopStatus.getModelCode());
                        analysisProcessExport.setProcessCode(modelAnalysisProcess.getProcessCode());
                        analysisProcessExport.setProcessName(modelAnalysisProcess.getProcessName());
                        analysisProcessExport.setWages(modelAnalysisProcess.getWages());
                        analysisProcessExport.setArticleNo("");
                        analysisProcessExport.setStage(finalModel.getStageDictionaryDetailName());
                        analysisProcessExport.setQuarter(finalModel.getQuarterDictionaryDetailName());
                        analysisProcessExport.setSuit(workshopStatus.getSuit());
                        analysisProcessExport.setWorkshopName(workshopStatus.getWorkshopName());
                        analysisProcessExports.add(analysisProcessExport);
                    }
                }
            }
        });
    }

    /**
     * 获取工序分析数据
     * @param modelAndWorkshopGroup
     * @param workshopStatus
     * @return
     */
    private static Map<String, List<ModelAnalysisProcess>> getModelAnalysisProcessList(Map<String, List<ModelAnalysisProcess>> modelAndWorkshopGroup, ModelAnalysisArticleWorkshopStatus workshopStatus) {
        Map<String, List<ModelAnalysisProcess>> listMap;
        if (modelAndWorkshopGroup.containsKey(workshopStatus.getModelId() + "_" + workshopStatus.getWorkshopName())) {
            List<ModelAnalysisProcess> analysisProcesses = modelAndWorkshopGroup.get(workshopStatus.getModelId() + "_" + workshopStatus.getWorkshopName());
            listMap = analysisProcesses.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getArticleNo));
        } else {
            listMap = new HashMap<>();
        }
        return listMap;
    }


    /**
     * 获取款式键值对
     *
     * @param modelIdList 款式主键列表
     * @return {@link Map }<{@link String }, {@link Model }>
     */
    private Map<String, Model> getModelMap(List<String> modelIdList) {
        Map<String, Model> modelMap = null;
        if (CollUtil.isNotEmpty(modelIdList)) {
            List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isNotEmpty(modelList)) {
                modelMap = modelList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
            }
        }
        return modelMap;
    }


    /**
     * 获取款式工序分析状态表的列表并校验
     *
     * @param addDto 添加dto
     * @return {@link List }<{@link ModelAnalysisArticleStatus }>
     */
    private List<ModelAnalysisArticleWorkshopStatus> getAnalysisArticleStatusListAndCheck(ModelAnalysisArticleWorkshopStatusAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getArticleStatusIdList())) {
            throw new CheckedException("请选择对应记录");
        }
        //查询记录
        List<ModelAnalysisArticleWorkshopStatus> analysisArticleWorkshopStatusList = biz.queryList(ModelAnalysisArticleWorkshopStatusQueryDto.builder()
                .idList(addDto.getArticleStatusIdList()).build());
        if (CollUtil.isEmpty(analysisArticleWorkshopStatusList)) {
            throw new CheckedException("查询不到对应有效的记录");
        }
        return analysisArticleWorkshopStatusList;
    }

    /**
     * 保存日志
     *
     * @param modelAnalysisArticleWorkshopStatusList 模型分析文章状态列表
     * @param modelMap                               模型地图
     */
    private void saveLog(List<ModelAnalysisArticleWorkshopStatus> modelAnalysisArticleWorkshopStatusList,
                         Map<String, Model> modelMap,
                         Integer type,
                         Integer actionType,
                         String memo) {
        List<ModelAnalysisArticleAuditHisAddDto> logAddDtoList = new ArrayList<>();
        for (ModelAnalysisArticleWorkshopStatus articleWorkshopStatus : modelAnalysisArticleWorkshopStatusList) {
            Model model = null;
            if (CollUtil.isNotEmpty(modelMap) && modelMap.containsKey(articleWorkshopStatus.getModelId())) {
                model = modelMap.get(articleWorkshopStatus.getModelId());
            }
            logAddDtoList.add(initLogInfo(articleWorkshopStatus, model, type, actionType, memo));
        }
        modelAnalysisArticleAuditHisBiz.batchAdd(logAddDtoList);
    }

    /**
     * 保存单条日志
     *
     * @param articleStatus 物品状态
     * @param model         模型
     * @param type          类型
     * @param actionType    动作类型
     */
    private void saveLogSingle(ModelAnalysisArticleWorkshopStatus articleStatus,
                               Model model, Integer type,
                               Integer actionType, String memo) {
        modelAnalysisArticleAuditHisBiz.add(initLogInfo(articleStatus, model, type, actionType, memo));
    }


    /**
     * 拼装日志信息
     *
     * @param articleStatus 物品状态
     * @param model         模型地图
     * @return {@link ModelAnalysisArticleAuditHisAddDto }
     */
    private ModelAnalysisArticleAuditHisAddDto initLogInfo(ModelAnalysisArticleWorkshopStatus articleStatus,
                                                           Model model,
                                                           Integer type,
                                                           Integer actionType,
                                                           String memo) {
        ModelAnalysisArticleAuditHisAddDto logAddDto = ModelAnalysisArticleAuditHisAddDto.builder().build();
        logAddDto.setModelId(articleStatus.getModelId());
        if (model != null) {
            logAddDto.setModelCode(model.getModelCode());
        }
        logAddDto.setArticleNo(articleStatus.getWorkshopName() + articleStatus.getModelCode() + articleStatus.getSuit());
        logAddDto.setAnalysisId(articleStatus.getAnalysisId());
        logAddDto.setArticleStatusId(articleStatus.getId());
        logAddDto.setType(type);
        logAddDto.setAuditPerson(LoginHelper.getUserId());
        logAddDto.setAuditPersonName(LoginHelper.getNickname());
        logAddDto.setAuditTime(LocalDateTime.now());
        logAddDto.setActionType(actionType);
        logAddDto.setMemo(memo);
        //新增记录数据
        logAddDto.setWorkshopCode(articleStatus.getWorkshopNo());
        logAddDto.setWorkshopName(articleStatus.getWorkshopName());
        return logAddDto;
    }
}
