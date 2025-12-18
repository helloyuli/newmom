package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.*;
import com.cnatii.mom.common.data.dto.add.DataProcessLibAddDto;
import com.cnatii.mom.common.data.dto.query.*;
import com.cnatii.mom.common.data.dto.view.*;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.enums.product.AnalysisStatus;
import com.cnatii.mom.common.enums.product.DefaultClothingType;
import com.cnatii.mom.common.enums.product.DefaultWorkShop;
import com.cnatii.mom.common.product.dto.add.AnalysisProcessDraftsAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.AnalysisProcessDraftsModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.AnalysisProcessDraftsViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.AnalysisProcessDraftsMapper;
import com.cnatii.mom.product.service.AnalysisProcessDraftsService;
import com.cnatii.mom.product.service.ModelAnalysisProcessService;
import com.cnatii.mom.product.vo.input.EasyPoiAnalysisProcessDrafts;
import com.cnatii.mom.product.vo.input.poi.EasyPoiBatchAnalysisProcessDrafts;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 工序分析草稿箱表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-05-23
 */
@Service
@Slf4j
public class AnalysisProcessDraftsServiceImpl implements AnalysisProcessDraftsService {

    @Resource
    private AnalysisProcessDraftsBiz analysisProcessDraftsBiz;

    @Resource
    private DataProcessLibClient dataProcessLibClient;

    @Resource
    private DataProcessLibInfoDataClient dataProcessLibInfoDataClient;

    @Resource
    private ModelAnalysisBiz modelAnalysisBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private DataStyleClassifyClient dataStyleClassifyClient;

    @Resource
    private ModelAnalysisProcessBiz modelAnalysisProcessBiz;

    @Resource
    private DataWorkshopClient dataWorkshopClient;

    @Resource
    private DataComponentClient dataComponentClient;

    @Resource
    private ClothingTypeClient clothingTypeClient;

    @Resource
    private DataProcessLevelClient dataProcessLevelClient;

    @Resource
    private CommonLogic commonLogic;

    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private ModelAnalysisProcessService modelAnalysisProcessService;

    /**
     * 新增工序到草稿箱
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean createProcess(AnalysisProcessDraftsAddDto addDto) {
        //1.拿主表信息
        ModelAnalysis modelAnalysis = modelAnalysisBiz.queryById(addDto.getAnalysisId());
        if (modelAnalysis == null) {
            throw new ServiceException("数据有误，找不到当前工序分析的数据");
        }

        int startNumber = 1;
        int costSortNumber = 1;
        List<AnalysisProcessDrafts> analysisProcessList = analysisProcessDraftsBiz.queryList(AnalysisProcessDraftsQueryDto.builder()
                .eqAnalysisId(modelAnalysis.getId()).eqArticleNo(addDto.getArticleNo()).build());
        if (CollUtil.isNotEmpty(analysisProcessList)) {
            startNumber = startNumber + analysisProcessList.stream().filter(i -> DefaultWorkShop.DG.getName().equals(i.getWorkshopName())).toList().size();
            costSortNumber = costSortNumber + analysisProcessList.size();
        }

        //2. 查询需要关联的工序列表
        List<DataProcessLibViewDto> processList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder().idList(addDto.getProcessIdList()).build());

        // 查询当前草稿箱下的已存在工序
        List<AnalysisProcessDrafts> modelAnalysisProcessList = analysisProcessDraftsBiz.queryList(AnalysisProcessDraftsQueryDto.builder()
                .eqAnalysisId(addDto.getAnalysisId()).eqArticleNo(addDto.getArticleNo()).build());
        if (CollUtil.isNotEmpty(modelAnalysisProcessList)) {
            List<String> existProcessList = modelAnalysisProcessList.stream().map(AnalysisProcessDrafts::getProcessName).toList();
            List<DataProcessLibViewDto> newProcessList = processList.stream().filter(item -> existProcessList.contains(item.getProcessName())).toList();
            if (CollUtil.isNotEmpty(newProcessList)) {
                throw new ServiceException("工序:" + newProcessList.stream().map(DataProcessLibViewDto::getProcessName).collect(Collectors.joining(",")) + " 已存在，请查验");
            }
        }

        // 这里反查下工段信息 因为后面保存工序的时候会有工段代码报错不正确的情况
        List<String> workshopList = processList.stream().filter(s -> StrUtil.isNotBlank(s.getWorkshop())).map(DataProcessLibViewDto::getWorkshop).distinct().toList();
        List<DataWorkshopViewDto> dataWorkshopViewDtos = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().idList(workshopList).build());
        Map<String, DataWorkshopViewDto> dataWorkshopViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(dataWorkshopViewDtos)){
            dataWorkshopViewDtoMap = dataWorkshopViewDtos.stream().collect(Collectors.toMap(DataWorkshopViewDto::getId, Function.identity()));
        }

        List<AnalysisProcessDraftsAddDto> addList = new ArrayList<>();
        if (CollUtil.isNotEmpty(processList)) {
            for (DataProcessLibViewDto processLibVo : processList) {
                AnalysisProcessDraftsAddDto processVo = getProcessVo(processLibVo, modelAnalysis, addDto);
                if (dataWorkshopViewDtoMap.containsKey(processLibVo.getWorkshop())){
                    DataWorkshopViewDto workshopViewDto = dataWorkshopViewDtoMap.get(processLibVo.getWorkshop());
                    processVo.setWorkshopCode(workshopViewDto.getId());
                    processVo.setWorkshopName(workshopViewDto.getName());
                    processVo.setWorkshopNo(workshopViewDto.getCode());
                }
                processVo.setCostSortNumber(costSortNumber);
                costSortNumber++;
                if (DefaultWorkShop.DG.getName().equals(processLibVo.getWorkshopName())) {
                    processVo.setSortNum(startNumber);
                    startNumber++;
                }
                addList.add(processVo);
            }
        }
        if (CollUtil.isNotEmpty(addList)) {
            analysisProcessDraftsBiz.batchAdd(addList);
        }
        //工序分析在第一次增加工序，更新状态为创建中
        if (AnalysisStatus.MAINTENANCE.getCode().equals(modelAnalysis.getStatus()) &&
                AnalysisStage.PROCESS_ANALYSIS.getCode().equals(modelAnalysis.getStage())) {
            modelAnalysisBiz.update(new LambdaUpdateWrapper<ModelAnalysis>()
                    .set(ModelAnalysis::getStatus, AnalysisStatus.CREATED.getCode())
                    .eq(ModelAnalysis::getId, modelAnalysis.getId()));
        }
        return true;
    }

    /**
     * 更新工序
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean update(AnalysisProcessDraftsModifyDto modifyDto) {
        //如果工段改变，则需要将冗余字段同步更新
        AnalysisProcessDrafts currentDrafts = analysisProcessDraftsBiz.queryById(modifyDto.getId());
        if (StrUtil.isNotBlank(modifyDto.getWorkshopCode()) && !currentDrafts.getWorkshopCode().equals(modifyDto.getWorkshopCode())) {
            DataWorkshopViewDto dataWorkshopViewDto = dataWorkshopClient.queryById(modifyDto.getWorkshopCode());
            if (dataWorkshopViewDto != null) {
                modifyDto.setWorkshopName(dataWorkshopViewDto.getName());
                modifyDto.setWorkshopNo(dataWorkshopViewDto.getCode());
            }
        }
        //1.更新数据
        analysisProcessDraftsBiz.update(modifyDto);
        //重新获取数据
        List<AnalysisProcessDrafts> analysisProcessDrafts = analysisProcessDraftsBiz.queryList(AnalysisProcessDraftsQueryDto.builder().eqAnalysisId(modifyDto.getAnalysisId())
                .eqArticleNo(modifyDto.getArticleNo()).build());
        //校验并存数据
        checkAndUpdateData(analysisProcessDrafts, modifyDto.getAnalysisId());
        return true;
    }

    /**
     * 更新工序名称
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateProcessName(AnalysisProcessDraftsModifyDto modifyDto) {

        analysisProcessDraftsBiz.update(new LambdaUpdateWrapper<AnalysisProcessDrafts>()
                .set(AnalysisProcessDrafts::getProcessName, modifyDto.getProcessName())
                .set(AnalysisProcessDrafts::getProcessCode, null)
                .eq(AnalysisProcessDrafts::getId, modifyDto.getId()));
        //重新获取数据
        List<AnalysisProcessDrafts> analysisProcessDrafts = analysisProcessDraftsBiz.queryList(AnalysisProcessDraftsQueryDto.builder().eqAnalysisId(modifyDto.getAnalysisId())
                .eqArticleNo(modifyDto.getArticleNo()).build());
        //校验并存数据
        checkAndUpdateData(analysisProcessDrafts, modifyDto.getAnalysisId());
        return true;
    }


    /**
     * 更新工序代码
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateProcessCode(AnalysisProcessDraftsModifyDto modifyDto) {
        //工序主键反查回填
        DataProcessLibViewDto dataProcessLibViewDto = dataProcessLibClient.queryById(modifyDto.getProcessId());

        analysisProcessDraftsBiz.update(new LambdaUpdateWrapper<AnalysisProcessDrafts>()
                .set(AnalysisProcessDrafts::getProcessCode, dataProcessLibViewDto.getProcessCode())
                .set(AnalysisProcessDrafts::getProcessId, modifyDto.getProcessId())
                .set(AnalysisProcessDrafts::getErrorFlag, 0)
                .set(AnalysisProcessDrafts::getMatchMoreCodeFlag, 0)
                .set(AnalysisProcessDrafts::getErrorMessage, "")
                .eq(AnalysisProcessDrafts::getId, modifyDto.getId()));
        //重新获取数据
        List<AnalysisProcessDrafts> analysisProcessDrafts = analysisProcessDraftsBiz.queryList(AnalysisProcessDraftsQueryDto.builder().eqAnalysisId(modifyDto.getAnalysisId())
                .eqArticleNo(modifyDto.getArticleNo()).build());
        //校验并存数据
        checkAndUpdateData(analysisProcessDrafts, modifyDto.getAnalysisId());
        return true;
    }

    /**
     * 检查数据
     * 思路：无论是选择，匹配还是自动生成，最终目的是拿到工序代码
     * 先校验，没有问题的记录清空错误标志及工序代码为空记录进行工序匹配
     *
     * @param analysisProcessDrafts 分析过程草稿
     */
    private void checkAndUpdateData(List<AnalysisProcessDrafts> analysisProcessDrafts, String analysisId) {
        if (CollUtil.isEmpty(analysisProcessDrafts)) {
            return;
        }
        List<DataProcessLibViewDto> dataProcessList = getDataProcessLibViewDtoList(analysisProcessDrafts);
        //查询出款式分析主表记录
        ModelAnalysis modelAnalysis = modelAnalysisBiz.queryById(analysisId);
        //查询出款式主表记录
        Model model = modelBiz.queryById(modelAnalysis.getModelId());
        //获取品类代码
        DataStyleClassifyViewDto dataStyleClassifyViewDto = dataStyleClassifyClient.queryById(model.getStyleClassifyId());

        //校验匹配规则
        checkMatchRules(analysisProcessDrafts, dataProcessList, Boolean.TRUE);
        //查询所有的基础数据
        DataProcessLibInfoDataQueryDto queryDto = new DataProcessLibInfoDataQueryDto();
        queryDto.setClothingTypeIdList(analysisProcessDrafts.stream().map(AnalysisProcessDrafts::getClothingTypeCode).distinct().toList());
        queryDto.setComponentIdList(analysisProcessDrafts.stream().map(AnalysisProcessDrafts::getComponentCode).distinct().toList());
        DataProcessLibInfoDataViewDto infoData = dataProcessLibInfoDataClient.getInfoData(queryDto);
        //基础数据做键值对
        Map<String, ClothingTypeViewDto> clothingTypeMap = getClothingTypeMap(infoData);
        Map<String, DataComponentViewDto> componentMap = getDataComponentViewDtoMap(infoData);

        List<AnalysisProcessDraftsViewDto> checkProcessCodeList = new ArrayList<>();

        //匹配工序代码
        matchingCode(analysisProcessDrafts, dataProcessList, clothingTypeMap, componentMap, model, dataStyleClassifyViewDto, checkProcessCodeList);
        //对每次新生成的工序代码进行校验
        checkProcessCode(analysisProcessDrafts, checkProcessCodeList);
        //更新
        analysisProcessDraftsBiz.updateBatchById(analysisProcessDrafts);
    }

    /**
     * 匹配工序代码
     *
     * @param analysisProcessDrafts 进程列表
     * @param dataProcessList 工序库列表
     * @param clothingTypeMap 针布类别双列集合
     * @param componentMap 部件双列集合
     * @param model 款式信息
     * @param dataStyleClassifyViewDto 品类视图dto
     * @param checkProcessCodeList 校验工序编码code
     */
    private void matchingCode(List<AnalysisProcessDrafts> analysisProcessDrafts, List<DataProcessLibViewDto> dataProcessList, Map<String, ClothingTypeViewDto> clothingTypeMap, Map<String, DataComponentViewDto> componentMap, Model model, DataStyleClassifyViewDto dataStyleClassifyViewDto, List<AnalysisProcessDraftsViewDto> checkProcessCodeList) {
        for (AnalysisProcessDrafts tmpDrafts : analysisProcessDrafts) {
            //存在错误则不匹配代码
            if (tmpDrafts.getErrorFlag() == 1 || StrUtil.isNotBlank(tmpDrafts.getProcessCode())) {
                continue;
            }
            //在临时工序库中存在的记录直接匹配
            initProcessInfo(tmpDrafts, dataProcessList);
            if (StrUtil.isBlank(tmpDrafts.getProcessCode())) {
                //如果在临时工序库中匹配不到则自动生成
                ClothingTypeViewDto clothingTypeViewDto = null;
                DataComponentViewDto dataComponentViewDto = null;
                if (CollUtil.isNotEmpty(clothingTypeMap)) {
                    clothingTypeViewDto = clothingTypeMap.get(tmpDrafts.getClothingTypeCode());
                }
                if (CollUtil.isNotEmpty(componentMap)) {
                    dataComponentViewDto = componentMap.get(tmpDrafts.getComponentCode());
                }
                initProcessInfo(tmpDrafts, clothingTypeViewDto, dataComponentViewDto, model, dataStyleClassifyViewDto, checkProcessCodeList);
            }
        }
    }

    /**
     * 校验匹配规则
     *
     * @param analysisProcessDrafts 工序草稿箱列表
     * @param dataProcessList 工序库列表
     */
    private void checkMatchRules(List<AnalysisProcessDrafts> analysisProcessDrafts, List<DataProcessLibViewDto> dataProcessList, Boolean isCheck) {
        for (AnalysisProcessDrafts draft : analysisProcessDrafts) {
//            if (StrUtil.isNotBlank(draft.getProcessCode())) {
//                continue;
//            }
            List<String> errorMsg = new ArrayList<>();
            checkProcessNameLength(draft, errorMsg);
            //校验在表格内是否存在重复
            checkTableRepeat(analysisProcessDrafts, draft, errorMsg);
            //校验是否在临时工序库能匹配多个
            checkMatchMore(draft, dataProcessList, errorMsg);

            checkParamBlank(draft, errorMsg, isCheck);
            initErrorMessageInfo(draft, errorMsg);
        }
    }

    /**
     * 获取工序库数据
     *
     * @param analysisProcessDrafts 工序草稿箱
     * @return {@link List }<{@link DataProcessLibViewDto }>
     */
    private List<DataProcessLibViewDto> getDataProcessLibViewDtoList(List<AnalysisProcessDrafts> analysisProcessDrafts) {
        //获取所有临时工序库的记录
        List<DataProcessLibViewDto> dataProcessList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder().noSpaceProcessNameList(analysisProcessDrafts.stream()
                .map(AnalysisProcessDrafts::getProcessName).distinct().toList()).build());
        //临时工序库工序名称和代码去除空格
        if (CollUtil.isNotEmpty(dataProcessList)) {
            for (DataProcessLibViewDto dataProcessLibViewDto : dataProcessList) {
                dataProcessLibViewDto.setProcessName(StrUtil.trim(dataProcessLibViewDto.getProcessName()));
                dataProcessLibViewDto.setProcessCode(StrUtil.trim(dataProcessLibViewDto.getProcessCode()));
            }
        }
        return dataProcessList;
    }

    /**
     * 检查流程代码
     *
     * @param analysisProcessDrafts 分析过程草稿
     * @param checkProcessCodeList  检查流程代码列表
     */
    private void checkProcessCode(List<AnalysisProcessDrafts> analysisProcessDrafts, List<AnalysisProcessDraftsViewDto> checkProcessCodeList) {
        if (CollUtil.isNotEmpty(checkProcessCodeList)) {
            List<AnalysisProcessDraftsViewDto> checkCodeList = dataProcessLibClient.checkCode(checkProcessCodeList);
            Map<String, AnalysisProcessDraftsViewDto> checkMap = checkCodeList.stream().collect(Collectors.toMap(AnalysisProcessDraftsViewDto::getId, Function.identity()));
            for (AnalysisProcessDrafts analysisProcessDraft : analysisProcessDrafts) {
                if (CollUtil.isNotEmpty(checkMap) && checkMap.containsKey(analysisProcessDraft.getId())) {
                    analysisProcessDraft.setProcessCode(checkMap.get(analysisProcessDraft.getId()).getProcessCode());
                }
            }
        }
    }

    /**
     * 初始化进程信息
     *
     * @param tmpDrafts                tmp草稿
     * @param clothingTypeViewDto      服装类型视图dto
     * @param dataComponentViewDto     数据组件视图dto
     * @param model                    模型
     * @param dataStyleClassifyViewDto 数据样式分类视图dto
     * @param checkProcessCodeList     检查流程代码列表
     */
    private void initProcessInfo(AnalysisProcessDrafts tmpDrafts, ClothingTypeViewDto clothingTypeViewDto, DataComponentViewDto dataComponentViewDto, Model model, DataStyleClassifyViewDto dataStyleClassifyViewDto, List<AnalysisProcessDraftsViewDto> checkProcessCodeList) {
        if (clothingTypeViewDto != null && dataComponentViewDto != null) {
            tmpDrafts.setProcessCode(model.getKnitWovenDictionaryDetailCode() + dataStyleClassifyViewDto.getMemo() +
                    dataComponentViewDto.getCode() + clothingTypeViewDto.getCode() + RandomUtil.randomNumbers(4));
            //加入校验的列表
            AnalysisProcessDraftsViewDto tmpView = AnalysisProcessDraftsMapper.INSTANCE.entity2ViewDto(tmpDrafts);
            tmpView.setStyleClassifyMemo(dataStyleClassifyViewDto.getMemo());
            tmpView.setKnitWovenDictionaryDetailCode(model.getKnitWovenDictionaryDetailCode());
            tmpView.setComposeCodeComponentCode(dataComponentViewDto.getCode());
            tmpView.setComposeCodeClothingTypeCode(clothingTypeViewDto.getCode());
            checkProcessCodeList.add(tmpView);
        }
    }

    /**
     * 初始化进程信息
     *
     * @param tmpDrafts       tmp草稿
     * @param dataProcessList 数据处理列表
     */
    private void initProcessInfo(AnalysisProcessDrafts tmpDrafts, List<DataProcessLibViewDto> dataProcessList) {
        if (CollUtil.isNotEmpty(dataProcessList)) {
            List<DataProcessLibViewDto> tmpDataProcessList = dataProcessList.stream().filter(i -> i.getProcessName().equals(tmpDrafts.getProcessName())).toList();
            if (CollUtil.isNotEmpty(tmpDataProcessList)) {
                tmpDrafts.setProcessCode(tmpDataProcessList.stream().map(DataProcessLibViewDto::getProcessCode).findFirst().orElse(null));
                tmpDrafts.setProcessId(tmpDataProcessList.stream().map(DataProcessLibViewDto::getId).findFirst().orElse(null));
            }
        }
    }

    /**
     * 获取数据组件视图dto映射
     *
     * @param infoData 信息数据
     * @return {@link Map }<{@link String }, {@link DataComponentViewDto }>
     */
    private Map<String, DataComponentViewDto> getDataComponentViewDtoMap(DataProcessLibInfoDataViewDto infoData) {
        Map<String, DataComponentViewDto> componentMap = null;
        if (CollUtil.isNotEmpty(infoData.getComponentList())) {
            componentMap = infoData.getComponentList().stream().collect(Collectors.toMap(DataComponentViewDto::getId, Function.identity()));
        }
        return componentMap;
    }

    /**
     * 获取服装类型图
     *
     * @param infoData 信息数据
     * @return {@link Map }<{@link String }, {@link ClothingTypeViewDto }>
     */
    private Map<String, ClothingTypeViewDto> getClothingTypeMap(DataProcessLibInfoDataViewDto infoData) {
        Map<String, ClothingTypeViewDto> clothingTypeMap = null;
        if (CollUtil.isNotEmpty(infoData.getClothingTypeList())) {
            clothingTypeMap = infoData.getClothingTypeList().stream().collect(Collectors.toMap(ClothingTypeViewDto::getId, Function.identity()));
        }
        return clothingTypeMap;
    }

    /**
     * init错误消息信息
     *
     * @param draft    草案
     * @param errorMsg 错误消息
     */
    private void initErrorMessageInfo(AnalysisProcessDrafts draft, List<String> errorMsg) {
        if (CollUtil.isNotEmpty(errorMsg)) {
            draft.setErrorMessage(String.join(",", errorMsg));
            draft.setErrorFlag(1);
        } else {
            draft.setErrorFlag(0);
            draft.setErrorMessage("");
        }
    }

    /**
     * 检查参数空白
     *
     * @param draft    草案
     * @param errorMsg 错误消息
     */
    private void checkParamBlank(AnalysisProcessDrafts draft, List<String> errorMsg, Boolean isCheck) {
        if (StrUtil.isBlank(draft.getMachineType()) && StrUtil.isNotBlank(draft.getMachineTypeName()) && isCheck) {
            errorMsg.add("机种匹配失败");
        }
        if (StrUtil.isBlank(draft.getProcessLevel()) && StrUtil.isNotBlank(draft.getProcessLevelName())) {
            errorMsg.add("工序等级匹配失败");
        }
        if (StrUtil.isBlank(draft.getWorkshopCode()) && StrUtil.isBlank(draft.getWorkshopName())) {
            errorMsg.add("工段为空");
        }
        if (StrUtil.isBlank(draft.getWorkshopCode()) && StrUtil.isNotBlank(draft.getWorkshopName())) {
            errorMsg.add("工段匹配失败");
        }
        checkParamBlank2(draft, errorMsg);
    }

    /**
     * 单纯为了应付集团的扫描而拆分
     *
     * @param draft
     * @param errorMsg
     */
    private static void checkParamBlank2(AnalysisProcessDrafts draft, List<String> errorMsg) {
        if (StrUtil.isBlank(draft.getComponentCode()) && StrUtil.isBlank(draft.getComponentName())) {
            errorMsg.add("部件为空");
        }
        if (StrUtil.isBlank(draft.getComponentCode()) && StrUtil.isNotBlank(draft.getComponentName())) {
            errorMsg.add("部件匹配失败");
        }
        if (StrUtil.isBlank(draft.getClothingTypeCode()) && StrUtil.isBlank(draft.getClothingTypeName())) {
            errorMsg.add("针步类别为空");
        }
        if (StrUtil.isBlank(draft.getClothingTypeCode()) && StrUtil.isNotBlank(draft.getClothingTypeName())) {
            errorMsg.add("针步类别匹配失败");
        }
    }

    /**
     * 检查匹配更多
     *
     * @param draft           草案
     * @param dataProcessList 数据处理列表
     * @param errorMsg        错误消息
     */
    private void checkMatchMore(AnalysisProcessDrafts draft, List<DataProcessLibViewDto> dataProcessList, List<String> errorMsg) {
        if (CollUtil.isNotEmpty(dataProcessList)) {
            List<DataProcessLibViewDto> tmpDataProcessList = dataProcessList.stream().filter(i -> i.getProcessName().equals(draft.getProcessName())).toList();
            if (CollUtil.isNotEmpty(tmpDataProcessList) && tmpDataProcessList.size() > 1) {
                errorMsg.add("在临时工序库匹配多条记录");
                //存在多个代码匹配状态
                draft.setMatchMoreCodeFlag(1);
            }
        }
    }

    /**
     * 检查表重复
     *
     * @param analysisProcessDrafts 分析过程草稿
     * @param draft                 草案
     * @param errorMsg              错误消息
     */
    private void checkTableRepeat(List<AnalysisProcessDrafts> analysisProcessDrafts, AnalysisProcessDrafts draft, List<String> errorMsg) {
        List<AnalysisProcessDrafts> processDrafts = analysisProcessDrafts.stream().filter(i ->
                draft.getProcessName().equals(i.getProcessName()) && !draft.getId().equals(i.getId())).toList();
        if (CollUtil.isNotEmpty(processDrafts)) {
            errorMsg.add("当前草稿箱内存在名称重复");

        }
    }

    /**
     * 检查进程名称长度
     *
     * @param draft    草案
     * @param errorMsg 错误消息
     */
    private void checkProcessNameLength(AnalysisProcessDrafts draft, List<String> errorMsg) {
        if (draft.getProcessName().toCharArray().length > 20) {
            errorMsg.add("工序名称字符超过20");
        }
    }

    /**
     * 导入草稿箱
     *
     * @param file       文件
     * @param analysisId 分析id
     * @param articleNo  文章编号
     * @return {@link Boolean}
     */
    @Override
    public Boolean importDraftsExcel(MultipartFile file, String analysisId, String articleNo) {
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiAnalysisProcessDrafts> processList;
        try {
            processList = ExcelImportUtil.importExcel(fileStream, EasyPoiAnalysisProcessDrafts.class, params);
        } catch (Exception e) {
            log.error("工序分析导入草稿箱出错:" + e.getMessage());
            return false;
        }

        // 判断是否有工序代码
        setProcessName(processList);

        //去除空行
        processList = processList.stream().filter(i -> StrUtil.isNotBlank(i.getProcessName())).toList();
        //导入为空的校验
        if (CollUtil.isEmpty(processList)) {
            throw new CheckedException("导入没有数据，请查验");
        }
        List<String> errorMsg = new ArrayList<>();
        processList.stream().collect(Collectors.groupingBy(EasyPoiAnalysisProcessDrafts::getProcessName)).forEach((processName, tmpList)->{
            if (tmpList.size() > 1) {
                errorMsg.add(processName);
            }
        });
        if (CollUtil.isNotEmpty(errorMsg)) {
            throw new CheckedException("在表格中以下工序名称重复:" + CollUtil.join(errorMsg, ","));
        }
        //获取所有的导入的工序名称
        List<String> allProcessName = processList.stream().map(EasyPoiAnalysisProcessDrafts::getProcessName).distinct().toList();
        List<AnalysisProcessDrafts> processDrafts = analysisProcessDraftsBiz.queryList(AnalysisProcessDraftsQueryDto.builder()
                .eqArticleNo(articleNo).eqAnalysisId(analysisId).processNameList(allProcessName).build());
        if (CollUtil.isNotEmpty(processDrafts)) {
            throw new CheckedException("以下工序在当前草稿箱已存在:" + processDrafts.stream().map(AnalysisProcessDrafts::getProcessName).collect(Collectors.joining(",")));
        }
        //给默认顺序号 如果只有部分顺序号，则获取最大值，如果都为空，则获取最大值
        int maxCostSortNumber = processList.stream().filter(i -> i.getCostSortNumber() != null).mapToInt(EasyPoiAnalysisProcessDrafts::getCostSortNumber).max().orElse(0) + 1;
        for (EasyPoiAnalysisProcessDrafts draft : processList.stream().filter(i -> i.getCostSortNumber() == null).toList()) {
            draft.setCostSortNumber(maxCostSortNumber);
            maxCostSortNumber++;
        }
        //导入并校验
        resolveDrafts(processList);
        //获取工序分析主表数据
        ModelAnalysis modelAnalysis = modelAnalysisBiz.queryById(analysisId);
        //写入信息 先删后插
        if (CollUtil.isNotEmpty(processList)) {
//            analysisProcessDraftsBiz.remove(new LambdaQueryWrapper<AnalysisProcessDrafts>()
//                    .eq(AnalysisProcessDrafts::getAnalysisId, analysisId)
//                    .eq(AnalysisProcessDrafts::getArticleNo, articleNo));
            List<AnalysisProcessDraftsAddDto> batchAddList = new ArrayList<>();
            for (EasyPoiAnalysisProcessDrafts drafts : processList) {
                AnalysisProcessDraftsAddDto tmpAddDto = AnalysisProcessDraftsMapper.INSTANCE.easyPoi2AddDto(drafts);
                tmpAddDto.setAnalysisId(analysisId);
                tmpAddDto.setProcessName(StrUtil.trim(tmpAddDto.getProcessName()));
                tmpAddDto.setArticleNo(articleNo);
                tmpAddDto.setComponentCode(drafts.getComponent());
                batchAddList.add(tmpAddDto);
            }
            analysisProcessDraftsBiz.batchAdd(batchAddList);
        }
        List<AnalysisProcessDrafts> analysisProcessDrafts = analysisProcessDraftsBiz.queryList(AnalysisProcessDraftsQueryDto.builder()
                .eqAnalysisId(analysisId).eqArticleNo(articleNo).build());
        this.checkAndUpdateData(analysisProcessDrafts, analysisId);
        //工序分析在第一次增加工序，更新状态为创建中
        if (AnalysisStatus.MAINTENANCE.getCode().equals(modelAnalysis.getStatus()) &&
                AnalysisStage.PROCESS_ANALYSIS.getCode().equals(modelAnalysis.getStage())) {
            modelAnalysisBiz.update(new LambdaUpdateWrapper<ModelAnalysis>()
                    .set(ModelAnalysis::getStatus, AnalysisStatus.CREATED.getCode())
                    .eq(ModelAnalysis::getId, modelAnalysis.getId()));
        }
        return true;
    }

    /**
     * 处理有工序代码的逻辑
     * @param processList
     */
    private void setProcessName(List<EasyPoiAnalysisProcessDrafts> processList) {
        List<String> processCodeList = processList.stream().filter(i -> StrUtil.isNotBlank(i.getProcessCode())).map(EasyPoiAnalysisProcessDrafts::getProcessCode).distinct().toList();
        // 查询工序库
        List<DataProcessLibViewDto> dataProcessList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder().processCodeList(processCodeList).build());
        if (CollUtil.isNotEmpty(dataProcessList)){
            //获取所有的导入的工序名称
            List<String> processCodes = dataProcessList.stream().map(DataProcessLibViewDto::getProcessCode).distinct().toList();
            Map<String, List<DataProcessLibViewDto>> dataProcessLibMap = dataProcessList.stream().collect(Collectors.groupingBy(DataProcessLibViewDto::getProcessCode));
            processList.stream().filter(i -> processCodes.contains(i.getProcessCode())).forEach(i -> {
                if (dataProcessLibMap.containsKey(i.getProcessCode())){
                    i.setProcessName(dataProcessLibMap.get(i.getProcessCode()).get(0).getProcessName());
                }
            });
        }
    }

    /**
     * 将工序复制到草稿
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean copyProcessToDrafts(AnalysisProcessDraftsAddDto addDto) {
        if (StrUtil.isBlank(addDto.getParam())) {
            throw new ServiceException("参数异常,参数为空");
        }
        if (!addDto.getParam().contains("+")) {
            throw new ServiceException("参数异常，拼接参数格式异常");
        }
        String[] paramArray = addDto.getParam().split("\\+");
        String analysisId = paramArray[0];
        String articleNo = paramArray[1];
        if (StrUtil.isBlank(analysisId) || StrUtil.isBlank(articleNo)) {
            throw new ServiceException("参数异常，拷贝的货号/款式工序分析主键不能为空");
        }
        if (StrUtil.isBlank(addDto.getAnalysisId()) || StrUtil.isBlank(addDto.getArticleNo())) {
            throw new ServiceException("参数异常，货号/款式工序分析主键不能为空");
        }
        //获取拷贝的工序
        List<ModelAnalysisProcess> copyProcess = modelAnalysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder()
                .analysisId(analysisId).articleNo(articleNo).build());
        //拷贝的工序清除一下工序名称和代码前后的空格
        copyProcess.forEach(i -> {
            i.setProcessName(StrUtil.trim(i.getProcessName()));
            i.setProcessCode(StrUtil.trim(i.getProcessCode()));
        });
        if (CollUtil.isNotEmpty(copyProcess)) {
            //获取当前的工序
            int startNumber = 1;
            int costSortNumber = 1;
            List<AnalysisProcessDrafts> currentProcess = analysisProcessDraftsBiz.queryList(AnalysisProcessDraftsQueryDto.builder()
                    .eqAnalysisId(addDto.getAnalysisId()).eqArticleNo(addDto.getArticleNo()).build());
            //当前的工序清除一下工序名称和工序代码前后的空格
            currentProcess.forEach(i -> {
                i.setProcessName(StrUtil.trim(i.getProcessName()));
                i.setProcessCode(StrUtil.trim(i.getProcessCode()));
            });
            List<String> currentProcessNameList = null;
            if (CollUtil.isNotEmpty(currentProcess)) {
                currentProcessNameList = currentProcess.stream().map(AnalysisProcessDrafts::getProcessName).toList();
                startNumber = startNumber + currentProcess.stream().filter(i -> DefaultWorkShop.DG.getName().equals(i.getWorkshopName())).toList().size();
                costSortNumber = costSortNumber + currentProcess.size();
            }
            //筛选拷贝工序中不在当前工序列表中的数据，如果列表为空，则无需拷贝
            if (CollUtil.isNotEmpty(currentProcessNameList)) {
                List<String> finalCurrentProcessNameList = currentProcessNameList;
                copyProcess = copyProcess.stream().filter(i -> !finalCurrentProcessNameList.contains(i.getProcessName())).toList();
            }
            if (CollUtil.isEmpty(copyProcess)) {
                return true;
            }
            List<AnalysisProcessDraftsAddDto> batchAddList = new ArrayList<>();
            for (ModelAnalysisProcess process : copyProcess) {
                AnalysisProcessDraftsAddDto tmpAddDto = AnalysisProcessDraftsMapper.INSTANCE.modelAnalysisVo2DraftVo(process);
                tmpAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                tmpAddDto.setAnalysisId(addDto.getAnalysisId());
                tmpAddDto.setArticleNo(addDto.getArticleNo());
                tmpAddDto.setComponentCode(process.getComponent());
                tmpAddDto.setWorkshopCode(process.getWorkshop());
                tmpAddDto.setErrorFlag(0);
                //复制的话，顺序号重新生成
                tmpAddDto.setCostSortNumber(costSortNumber);
                costSortNumber++;
                if (DefaultWorkShop.DG.getName().equals(process.getWorkshopName())) {
                    tmpAddDto.setSortNum(startNumber);
                    startNumber++;
                }
                batchAddList.add(tmpAddDto);
            }
            if (CollUtil.isNotEmpty(batchAddList)) {
                return analysisProcessDraftsBiz.batchAdd(batchAddList);
            }
        }
        return true;
    }

    /**
     * 同步工序分析
     *
     * @param queryDto 查询dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean syncAnalysis(AnalysisProcessDraftsQueryDto queryDto, Boolean syncFlag) {
        if (StrUtil.isBlank(queryDto.getAnalysisId()) || StrUtil.isBlank(queryDto.getArticleNo()) || StrUtil.isBlank(queryDto.getWorkshopNo())) {
            throw new CheckedException("工序分析主键或货号及工段为空，无法同步");
        }
        String workshopNo = queryDto.getWorkshopNo();
        List<AnalysisProcessDrafts> analysisProcessDrafts = analysisProcessDraftsBiz.queryList(AnalysisProcessDraftsQueryDto.builder()
                .eqAnalysisId(queryDto.getAnalysisId()).eqArticleNo(queryDto.getArticleNo()).workshopNo(workshopNo).build());
        if (CollUtil.isEmpty(analysisProcessDrafts)) {
            throw new ServiceException("未找到该货号对应工段的工序分析草稿数据");
        }
        if (CollUtil.isNotEmpty(analysisProcessDrafts)) {
            //草稿箱的工序列表名称和代码去除空格
            analysisProcessDrafts.forEach(i -> {
                i.setProcessName(StrUtil.trim(i.getProcessName()));
                i.setProcessCode(StrUtil.trim(i.getProcessCode()));
            });
            checkData(analysisProcessDrafts);
            //查询款式工序分析主表信息
            ModelAnalysis modelAnalysis = modelAnalysisBiz.queryById(queryDto.getAnalysisId());

            List<String> processCodeList = analysisProcessDrafts.stream().map(AnalysisProcessDrafts::getProcessCode).distinct().toList();
            Map<String, List<DataProcessLibViewDto>> dataProcessLibMap = new HashMap<>();
            if (CollUtil.isNotEmpty(processCodeList)) {
                List<DataProcessLibViewDto> dataProcessList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder()
                        .processCodeList(processCodeList).build());
                if (CollUtil.isNotEmpty(dataProcessList)) {
                    dataProcessLibMap = dataProcessList.stream().collect(Collectors.groupingBy(s -> s.getProcessCode() + s.getProcessName()));
                }
            }
            //同步临时工序库
            List<DataProcessLibAddDto> batchProcessLibList = new ArrayList<>();
            for (AnalysisProcessDrafts tmpDrafts : analysisProcessDrafts) {
                //如果在临时工序库中存在，则不在临时工序库新增
                if (dataProcessLibMap.containsKey(tmpDrafts.getProcessCode() + tmpDrafts.getProcessName())){
                    tmpDrafts.setProcessId(dataProcessLibMap.get(tmpDrafts.getProcessCode() + tmpDrafts.getProcessName()).get(0).getId());
                    continue;
                }
                String dataProcessLibId = IdUtil.getSnowflakeNextIdStr();
                DataProcessLibAddDto tmpAddDto = new DataProcessLibAddDto();
                tmpAddDto.setProcessCode(tmpDrafts.getProcessCode());
                tmpAddDto.setProcessName(tmpDrafts.getProcessName());
                tmpAddDto.setMachineType(tmpDrafts.getMachineType());
                tmpAddDto.setMachineName(tmpDrafts.getMachineTypeName());
                tmpAddDto.setWorkshop(tmpDrafts.getWorkshopCode());
                tmpAddDto.setWorkshopNo(tmpDrafts.getWorkshopNo());
                tmpAddDto.setWorkshopName(tmpDrafts.getWorkshopName());
                tmpAddDto.setClothingTypeCode(tmpDrafts.getClothingTypeCode());
                tmpAddDto.setClothingTypeName(tmpDrafts.getClothingTypeName());
                tmpAddDto.setComponent(tmpDrafts.getComponentCode());
                tmpAddDto.setComponentName(tmpDrafts.getComponentName());
                tmpAddDto.setAnalysisTime(tmpDrafts.getAnalysisTime());
                tmpAddDto.setAbnormalTime(tmpDrafts.getAbnormalTime());
                tmpAddDto.setProcessLevel(tmpDrafts.getProcessLevel());
                tmpAddDto.setDifficultyLevel(tmpDrafts.getDifficultyLevel());
                tmpAddDto.setStandTime(tmpDrafts.getStandTime());
                tmpAddDto.setWages(tmpDrafts.getWages());
                tmpAddDto.setId(dataProcessLibId);
                tmpDrafts.setProcessId(dataProcessLibId);
                batchProcessLibList.add(tmpAddDto);
            }

            //同步工序分析
            List<ModelAnalysisProcessAddDto> batchAnalysisList = new ArrayList<>();
            for (AnalysisProcessDrafts tmpDrafts : analysisProcessDrafts) {
                ModelAnalysisProcessAddDto tmpAdd = AnalysisProcessDraftsMapper.INSTANCE.draftsVo2AnalysisAddDto(tmpDrafts);
                tmpAdd.setId(null);
                tmpAdd.setModelId(modelAnalysis.getModelId());
                tmpAdd.setSortNumber(tmpDrafts.getSortNum());
                tmpAdd.setCostSortNumber(tmpDrafts.getCostSortNumber());
                tmpAdd.setWorkshop(tmpDrafts.getWorkshopCode());
                tmpAdd.setComponent(tmpDrafts.getComponentCode());
                tmpAdd.setLeadTime(tmpDrafts.getLeadTime());
//                tmpAdd.setDisableFlag(tmpDrafts.getErrorFlag() == 3 ? DisableFlag.DISABLE.getCode(): DisableFlag.ABLE.getCode());
                batchAnalysisList.add(tmpAdd);
            }
            //草稿箱也要重新更新一下数据，否则二次同步会缺失数据
            analysisProcessDraftsBiz.updateBatchById(analysisProcessDrafts);
            //工序分析做先删后插
            if (CollUtil.isNotEmpty(batchAnalysisList)) {
                modelAnalysisProcessBiz.remove(new LambdaQueryWrapper<ModelAnalysisProcess>()
                        .eq(ModelAnalysisProcess::getAnalysisId, queryDto.getAnalysisId())
                        .eq(ModelAnalysisProcess::getArticleNo, queryDto.getArticleNo())
                        .eq(ModelAnalysisProcess::getWorkshopNo, workshopNo));
                modelAnalysisProcessBiz.batchAdd(batchAnalysisList);
            }
            if (CollUtil.isNotEmpty(batchProcessLibList)) {
                dataProcessLibClient.batchAddProcessLib(batchProcessLibList);
            }
        }
        if (syncFlag != null && syncFlag) {
            syncToOtherColors(queryDto.getAnalysisId(), queryDto.getArticleNo(), workshopNo);
        }

        return true;
    }

    private static void checkData(List<AnalysisProcessDrafts> analysisProcessDrafts) {
        List<AnalysisProcessDrafts> checkErrorList = analysisProcessDrafts.stream().filter(i -> i.getErrorFlag() == 1).toList();
        if (CollUtil.isNotEmpty(checkErrorList)) {
            throw new CheckedException("存在没有处理完的错误，无法同步");
        }
        List<AnalysisProcessDrafts> checkCodeList = analysisProcessDrafts.stream().filter(i -> i.getProcessCode().toCharArray().length > 20).toList();
        if (CollUtil.isNotEmpty(checkCodeList)) {
            throw new CheckedException("工序代码:" + checkCodeList.stream().map(AnalysisProcessDrafts::getProcessCode).toList() + " 超过10个字符,请查验");
        }
        //对相同重复的代码进行校验
        List<String> checkProcessCodeList = new ArrayList<>();
        analysisProcessDrafts.stream().collect(Collectors.groupingBy(AnalysisProcessDrafts::getProcessCode)).forEach((processCode, tmpList) -> {
            {
                if (tmpList.size() > 1) {
                    checkProcessCodeList.add(processCode);
                }
            }
        });
        if (CollUtil.isNotEmpty(checkProcessCodeList)) {
            throw new CheckedException("存在重复工序代码:" + checkProcessCodeList + ",请查验并重新导入");
        }
    }

    /**
     * 同步工序分析到同款下的其他色号
     *
     * @param analysisId
     * @param articleNo
     * @return {@link Boolean}
     */
    private Boolean syncToOtherColors(String analysisId, String articleNo, String workshopNo) {
        // 获取当前 articleNo 的工序草稿数据
        List<AnalysisProcessDrafts> analysisProcessDrafts = analysisProcessDraftsBiz.queryList(
                AnalysisProcessDraftsQueryDto.builder()
                        .eqAnalysisId(analysisId)
                        .eqArticleNo(articleNo)
                        .workshopNo(workshopNo)
                        .build()
        );

        if (CollUtil.isEmpty(analysisProcessDrafts)) {
            return false;
        }

        // 获取款式信息
        ModelAnalysis modelAnalysis = modelAnalysisBiz.queryById(analysisId);
        String modelId = modelAnalysis.getModelId();

        // 获取所有色域信息（含 colourArticleNo 和 suit）
        List<ModelColourGroup> colourGroups = modelColourGroupBiz.queryList(
                ModelColourGroupQueryDto.builder()
                        .eqModelId(modelId)
                        .build()
        );

        if (CollUtil.isEmpty(colourGroups)) {
            throw new CheckedException("该款式无色域信息");
        }

        List<String> targetArticleNos = getArticleNos(articleNo, colourGroups);

        if (CollUtil.isEmpty(targetArticleNos)) {
            return false; // 没有需要同步的目标
        }

        // 查询当前工序分析主表中的已有记录，用于后续删除旧数据
        List<ModelAnalysisProcess> existingProcesses = modelAnalysisProcessBiz.queryList(
                ModelAnalysisProcessQueryDto.builder()
                        .analysisId(analysisId)
                        .articleNo(articleNo)
                        .workshopNo(workshopNo)
                        .build()
        );

        if (CollUtil.isEmpty(existingProcesses)) {
            return false; // 没有可复制的数据
        }
        // 加入工段不需要过滤
//        List<ModelAnalysisProcess> processes = existingProcesses.stream()
//                .filter(process -> !WorkshopCodeEnum.DG.getCode().equals(process.getWorkshopNo()))
//                .collect(Collectors.toList());

        // 开始复制
        for (String targetArticleNo : targetArticleNos) {
            // 删除目标 articleNo 下的旧数据
            LambdaQueryWrapper<ModelAnalysisProcess> wrapper = new LambdaQueryWrapper<ModelAnalysisProcess>()
                    .eq(ModelAnalysisProcess::getAnalysisId, analysisId);
            if (workshopNo != null) {
                wrapper.eq(ModelAnalysisProcess::getWorkshopNo, workshopNo);
            }
            wrapper.eq(ModelAnalysisProcess::getArticleNo, targetArticleNo);
            modelAnalysisProcessBiz.remove(wrapper);

            // 构建新的插入列表
            List<ModelAnalysisProcessAddDto> batchInsertList = existingProcesses.stream()
                    .map(process -> {
                        ModelAnalysisProcessAddDto addDto = new ModelAnalysisProcessAddDto();
                        BeanUtils.copyProperties(process, addDto);
                        addDto.setId(IdUtil.getSnowflakeNextIdStr());
                        addDto.setArticleNo(targetArticleNo);
                        return addDto;
                    })
                    .collect(Collectors.toList());

            if (CollUtil.isNotEmpty(batchInsertList)) {
                modelAnalysisProcessBiz.batchAdd(batchInsertList);
            }
        }

        return true;
    }

    private static List<String> getArticleNos(String articleNo, List<ModelColourGroup> colourGroups) {
        String currentSuit = null;

        // 查找当前 articleNo 所属的 suit
        for (ModelColourGroup group : colourGroups) {
            if (group.getColourArticleNo().equals(articleNo)) {
                currentSuit = group.getSuit();
                break;
            }
        }

        // 筛选同款同 suit 的其他 colourArticleNo
        List<String> targetArticleNos = new ArrayList<>();
        for (ModelColourGroup group : colourGroups) {
            if (!group.getColourArticleNo().equals(articleNo)) {
                if ((currentSuit == null && group.getSuit() == null) ||
                        (currentSuit != null && currentSuit.equals(group.getSuit()))) {
                    targetArticleNos.add(group.getColourArticleNo());
                }
            }
        }
        return targetArticleNos;
    }

    /**
     * 草稿箱列表查询
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link AnalysisProcessDraftsViewDto}>
     */
    @Override
    public List<AnalysisProcessDraftsViewDto> queryList(AnalysisProcessDraftsQueryDto queryDto) {
        List<AnalysisProcessDrafts> analysisProcessDrafts = analysisProcessDraftsBiz.queryList(queryDto);
        if (CollUtil.isEmpty(analysisProcessDrafts)) {
            return null;
        }
        List<AnalysisProcessDraftsViewDto> viewDtoList = AnalysisProcessDraftsMapper.INSTANCE.entityList2ViewDtoList(analysisProcessDrafts);
        initListResult(viewDtoList);
        return viewDtoList;
    }

    @Override
    public JSONArray queryDraftsList(AnalysisProcessDraftsQueryDto queryDto) {
        List<AnalysisProcessDraftsViewDto> viewDtoList = this.queryList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return null;
        }
        return initConfig(viewDtoList);
    }

    /**
     * 批量保存工序
     *
     * @param addDto 添加dto模型分析
     * @return {@link Boolean }
     */
    @Override
    public Boolean batchSaveDraftsProcess(ModelAnalysisAddDto addDto) {
        checkBatchSaveProcess(addDto);
        //批量添加保存的工序，对工序代码和名称做前后清除空格的处理
        addDto.getProcessList().forEach(tmp -> {
            tmp.setProcessName(StrUtil.trim(tmp.getProcessName()));
            tmp.setProcessCode(StrUtil.trim(tmp.getProcessCode()));
        });
        checkProcessNameLength(addDto);
        checkProcessCodeLength(addDto);
        //校验批量添加的工序，工序名称是否存在重复
        checkExistsProcessName(addDto);
        //校验批量添加的工序，工序代码是否存在重复
        checkExistsProcessCode(addDto);

        //1. 查询工序分析草稿箱中当前已有工序并做校验
        int sortNumber = checkAnalysisExistsProcessName(addDto);
        //2. 写入工序分析草稿箱
        //获取款式信息
        Model model = modelBiz.queryById(addDto.getModelId());
        DataComponentViewDto component = getComponent(addDto);
        //获取吊挂工段的信息
        DataWorkshopViewDto dataWorkshopViewDto = getWorkshopViewDto(addDto);
        //获取默认针步类别的信息
        ClothingTypeViewDto clothingTypeViewDto = clothingTypeClient.queryModel(ClothingTypeQueryDto.builder().eqName(DefaultClothingType.HF.getName()).build());

        //2.1 从临时工序库获取键值对
        List<ModelAnalysisProcessAddDto> existProcessList = addDto.getProcessList().stream().filter(i -> Boolean.TRUE.equals(i.getExistFlag())).toList();
        Map<String, DataProcessLibViewDto> existsDataProcessMap = getExistsDataProcessMap(existProcessList);

        //3. 写入临时工序库
        List<ModelAnalysisProcessAddDto> processLibInsertList = addDto.getProcessList().stream().filter(i -> Boolean.FALSE.equals(i.getExistFlag())).toList();
        List<DataProcessLibAddDto> batchAddList = new ArrayList<>();
        for (ModelAnalysisProcessAddDto dto : processLibInsertList) {
            DataProcessLibAddDto tmpAdd = new DataProcessLibAddDto();
            tmpAdd.setProcessCode(dto.getProcessCode());
            tmpAdd.setProcessName(dto.getProcessName());
            initSaveProcessInfo(model, tmpAdd, component, dataWorkshopViewDto, clothingTypeViewDto);
            batchAddList.add(tmpAdd);
        }
        Map<String, DataProcessLibViewDto> dataProcessMap = getDataProcessLibViewDtoMap(batchAddList);
        List<String> processLevelNameList = addDto.getProcessList().stream().map(ModelAnalysisProcessAddDto::getProcessLevelName).filter(StrUtil::isNotBlank).toList();
        Map<String, List<DataProcessLevelViewDto>> processLevelMap = getProcessLevelMap(processLevelNameList);
        //插入临时数据
        List<AnalysisProcessDraftsAddDto> batchSaveList = new ArrayList<>();
        for (ModelAnalysisProcessAddDto processAddDto : addDto.getProcessList()) {
            AnalysisProcessDraftsAddDto tmpAdd = new AnalysisProcessDraftsAddDto();
            tmpAdd.setProcessName(processAddDto.getProcessName());
            tmpAdd.setProcessCode(processAddDto.getProcessCode());
            tmpAdd.setCostSortNumber(processAddDto.getCostSortNumber());
            tmpAdd.setAnalysisId(addDto.getAnalysisId());
            tmpAdd.setArticleNo(addDto.getArticleNo());
            tmpAdd.setErrorFlag(0);
            tmpAdd.setAnalysisTime(processAddDto.getAnalysisTime());
            tmpAdd.setAbnormalTime(processAddDto.getAbnormalTime());
            tmpAdd.setStandTime(processAddDto.getStandTime());
            tmpAdd.setWages(processAddDto.getWages());
            tmpAdd.setLeadTime(processAddDto.getLeadTime());
            initClothingTypeInfo(clothingTypeViewDto, tmpAdd);
            initProcessLevelInfo(processAddDto, processLevelMap, tmpAdd);

            initModelInfo(processAddDto, model);
            initComponentInfo(component, tmpAdd);
            sortNumber = initWorkShopInfo(dataWorkshopViewDto, tmpAdd, sortNumber);
            initExistFlag(processAddDto, existsDataProcessMap, tmpAdd, dataProcessMap);
            batchSaveList.add(tmpAdd);
        }
        analysisProcessDraftsBiz.batchAdd(batchSaveList);
        //重排顺序号
        resolveSortNumber(addDto);
        return true;
    }

    /**
     * 解析排序编号
     *
     * @param addDto 添加dto
     */
    private void resolveSortNumber(ModelAnalysisAddDto addDto) {
        List<AnalysisProcessDrafts> resolveProcessList = analysisProcessDraftsBiz.queryList(AnalysisProcessDraftsQueryDto.builder().eqAnalysisId(addDto.getAnalysisId()).eqArticleNo(addDto.getArticleNo()).build());
        if (CollUtil.isNotEmpty(resolveProcessList)) {
            List<String> processList = addDto.getProcessList().stream().map(ModelAnalysisProcessAddDto::getProcessCode).toList();

            for (ModelAnalysisProcessAddDto insertProcess : addDto.getProcessList()) {
                for (AnalysisProcessDrafts tmpResolveProcess : resolveProcessList) {
                    if (processList.contains(tmpResolveProcess.getProcessCode())) {
                        continue;
                    }
                    if (tmpResolveProcess.getCostSortNumber() >= insertProcess.getCostSortNumber()) {
                        tmpResolveProcess.setCostSortNumber(tmpResolveProcess.getCostSortNumber() + 1);
                    }
                }
            }
            analysisProcessDraftsBiz.updateBatchById(resolveProcessList);
        }
    }

    /**
     * init存在标志
     *
     * @param processAddDto        进程添加数据
     * @param existsDataProcessMap 存在数据处理图
     * @param tmpAdd               tmp添加
     * @param dataProcessMap       数据处理图
     */
    private void initExistFlag(ModelAnalysisProcessAddDto processAddDto, Map<String, DataProcessLibViewDto> existsDataProcessMap, AnalysisProcessDraftsAddDto tmpAdd, Map<String, DataProcessLibViewDto> dataProcessMap) {
        if (Boolean.TRUE.equals(processAddDto.getExistFlag())) {
            if (CollUtil.isNotEmpty(existsDataProcessMap) && existsDataProcessMap.containsKey(processAddDto.getProcessCode())) {
                tmpAdd.setProcessId(existsDataProcessMap.get(processAddDto.getProcessCode()).getId());
            }
        }
        if (Boolean.FALSE.equals(processAddDto.getExistFlag())) {
            if (CollUtil.isNotEmpty(dataProcessMap)) {
                DataProcessLibViewDto dto = dataProcessMap.get(processAddDto.getProcessName());
                if (dto != null) {
                    tmpAdd.setProcessId(dto.getId());
                }
            }
        }
    }

    /**
     * 初始化车间信息
     *
     * @param dataWorkshopViewDto 数据车间视图dto
     * @param tmpAdd              tmp添加
     * @param sortNumber          排序编号
     * @return int
     */
    private int initWorkShopInfo(DataWorkshopViewDto dataWorkshopViewDto, AnalysisProcessDraftsAddDto tmpAdd, int sortNumber) {
        if (dataWorkshopViewDto != null) {
            tmpAdd.setWorkshopCode(dataWorkshopViewDto.getId());
            tmpAdd.setWorkshopNo(dataWorkshopViewDto.getCode());
            tmpAdd.setWorkshopName(dataWorkshopViewDto.getName());
            if (DefaultWorkShop.DG.getName().equals(dataWorkshopViewDto.getName())) {
                tmpAdd.setSortNum(sortNumber);
                sortNumber++;
            }
        }
        return sortNumber;
    }

    /**
     * init组件信息
     *
     * @param component 成分
     * @param tmpAdd    tmp添加
     */
    private void initComponentInfo(DataComponentViewDto component, AnalysisProcessDraftsAddDto tmpAdd) {
        if (component != null) {
            tmpAdd.setComponentCode(component.getId());
            tmpAdd.setComponentName(component.getName());
        }
    }

    /**
     * 初始化模型信息
     *
     * @param processAddDto 进程添加数据
     * @param model         模型
     */
    private void initModelInfo(ModelAnalysisProcessAddDto processAddDto, Model model) {
        if (model != null) {
            processAddDto.setStyleType(model.getStyleClassifyId());
            processAddDto.setStyleTypeName(model.getStyleClassifyName());
        }
    }

    /**
     * init进程级别信息
     *
     * @param processAddDto   进程添加数据
     * @param processLevelMap 过程级图
     * @param tmpAdd          tmp添加
     */
    private void initProcessLevelInfo(ModelAnalysisProcessAddDto processAddDto, Map<String, List<DataProcessLevelViewDto>> processLevelMap, AnalysisProcessDraftsAddDto tmpAdd) {
        if (CollUtil.isNotEmpty(processLevelMap) && processLevelMap.containsKey(processAddDto.getProcessLevelName())) {
            DataProcessLevelViewDto tmpDto = processLevelMap.get(processAddDto.getProcessLevelName()).stream().findFirst().orElse(null);
            if (tmpDto != null) {
                tmpAdd.setProcessLevel(tmpDto.getId());
                tmpAdd.setProcessLevelName(tmpDto.getName());
                tmpAdd.setDifficultyLevel(tmpDto.getCoefficient());
            }
        }
    }

    /**
     * init服装类型信息
     *
     * @param clothingTypeViewDto 服装类型视图dto
     * @param tmpAdd              tmp添加
     */
    private void initClothingTypeInfo(ClothingTypeViewDto clothingTypeViewDto, AnalysisProcessDraftsAddDto tmpAdd) {
        if (clothingTypeViewDto != null) {
            tmpAdd.setClothingTypeCode(clothingTypeViewDto.getId());
            tmpAdd.setClothingTypeName(clothingTypeViewDto.getName());
        }
    }

    /**
     * 获取流程级映射
     *
     * @param processLevelNameList 进程级名称列表
     * @return {@link Map }<{@link String }, {@link List }<{@link DataProcessLevelViewDto }>>
     */
    private Map<String, List<DataProcessLevelViewDto>> getProcessLevelMap(List<String> processLevelNameList) {
        Map<String, List<DataProcessLevelViewDto>> processLevelMap = null;
        if (CollUtil.isNotEmpty(processLevelNameList)) {
            List<DataProcessLevelViewDto> processLevelViewDtoList = dataProcessLevelClient.queryList(DataProcessLevelQueryDto.builder().nameList(processLevelNameList).build());
            if (CollUtil.isNotEmpty(processLevelViewDtoList)) {
                processLevelMap = processLevelViewDtoList.stream().collect(Collectors.groupingBy(DataProcessLevelViewDto::getName));
            }
        }
        return processLevelMap;
    }

    /**
     * 获取数据处理库视图dto映射
     *
     * @param batchAddList 批量添加列表
     * @return {@link Map }<{@link String }, {@link DataProcessLibViewDto }>
     */
    private Map<String, DataProcessLibViewDto> getDataProcessLibViewDtoMap(List<DataProcessLibAddDto> batchAddList) {
        Map<String, DataProcessLibViewDto> dataProcessMap = null;
        if (CollUtil.isNotEmpty(batchAddList)) {
            List<DataProcessLibViewDto> dataProcessList = dataProcessLibClient.batchAddProcessLib(batchAddList);
            if (CollUtil.isEmpty(dataProcessList)) {
                throw new CheckedException("临时工序库新增失败");
            }
            dataProcessMap = dataProcessList.stream().collect(Collectors.toMap(DataProcessLibViewDto::getProcessName, Function.identity()));
        }
        return dataProcessMap;
    }

    /**
     * init保存进程信息
     *
     * @param model               模型
     * @param tmpAdd              tmp添加
     * @param component           成分
     * @param dataWorkshopViewDto 数据车间视图dto
     * @param clothingTypeViewDto 服装类型视图dto
     */
    private void initSaveProcessInfo(Model model, DataProcessLibAddDto tmpAdd, DataComponentViewDto component, DataWorkshopViewDto dataWorkshopViewDto, ClothingTypeViewDto clothingTypeViewDto) {
        if (model != null) {
            tmpAdd.setStyleType(model.getStyleClassifyId());
            tmpAdd.setKnittingCode(model.getKnitWovenDictionaryDetailCode());
            tmpAdd.setKnittingName(model.getKnitWovenDictionaryDetailName());
        }
        if (component != null) {
            tmpAdd.setComponent(component.getId());
            tmpAdd.setComponentName(component.getName());
        }
        if (dataWorkshopViewDto != null) {
            tmpAdd.setWorkshop(dataWorkshopViewDto.getId());
            tmpAdd.setWorkshopNo(dataWorkshopViewDto.getCode());
            tmpAdd.setWorkshopName(dataWorkshopViewDto.getName());
        }
        if (clothingTypeViewDto != null) {
            tmpAdd.setClothingTypeCode(clothingTypeViewDto.getId());
            tmpAdd.setClothingTypeName(clothingTypeViewDto.getName());
        }
    }

    /**
     * 获取现有数据处理图
     *
     * @param existProcessList 现有进程列表
     * @return {@link Map }<{@link String }, {@link DataProcessLibViewDto }>
     */
    private Map<String, DataProcessLibViewDto> getExistsDataProcessMap(List<ModelAnalysisProcessAddDto> existProcessList) {
        Map<String, DataProcessLibViewDto> existsDataProcessMap = null;
        if (CollUtil.isNotEmpty(existProcessList)) {
            List<String> existProcessCodeList = existProcessList.stream().map(ModelAnalysisProcessAddDto::getProcessCode).toList();
            if (CollUtil.isNotEmpty(existProcessCodeList)) {
                List<DataProcessLibViewDto> existDataProcessList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder().processCodeList(existProcessCodeList).build());
                if (CollUtil.isNotEmpty(existDataProcessList)) {
                    existsDataProcessMap = existDataProcessList.stream().collect(Collectors.toMap(DataProcessLibViewDto::getProcessCode, Function.identity()));
                }
            }
        }
        return existsDataProcessMap;
    }

    /**
     * 获取车间视图dto
     *
     * @param addDto 添加dto
     * @return {@link DataWorkshopViewDto }
     */
    private DataWorkshopViewDto getWorkshopViewDto(ModelAnalysisAddDto addDto) {
        DataWorkshopViewDto dataWorkshopViewDto = null;
        if (StrUtil.isNotBlank(addDto.getWorkshop())) {
            dataWorkshopViewDto = dataWorkshopClient.queryById(addDto.getWorkshop());
        }
        return dataWorkshopViewDto;
    }

    /**
     * 获取组件
     *
     * @param addDto 添加dto
     * @return {@link DataComponentViewDto }
     */
    private DataComponentViewDto getComponent(ModelAnalysisAddDto addDto) {
        DataComponentViewDto component = null;
        if (StrUtil.isNotBlank(addDto.getComponent())) {
            component = dataComponentClient.queryById(addDto.getComponent());
        }
        return component;
    }

    /**
     * 检查分析是否存在进程名称
     *
     * @param addDto 添加dto
     * @return int
     */
    private int checkAnalysisExistsProcessName(ModelAnalysisAddDto addDto) {
        int sortNumber = 1;
        List<AnalysisProcessDrafts> modelAnalysisProcesses = analysisProcessDraftsBiz.queryList(AnalysisProcessDraftsQueryDto.builder().eqAnalysisId(addDto.getAnalysisId())
                .eqArticleNo(addDto.getArticleNo()).build());
        if (CollUtil.isNotEmpty(modelAnalysisProcesses)) {
            int maxSortNum = modelAnalysisProcesses.stream().filter(i -> i.getSortNum() != null).mapToInt(AnalysisProcessDrafts::getSortNum).max().orElse(0);
            sortNumber = sortNumber + maxSortNum;
            List<ModelAnalysisProcessAddDto> existProcess = addDto.getProcessList().stream().filter(i -> modelAnalysisProcesses.stream().anyMatch(j -> j.getProcessName().equals(i.getProcessName()))).toList();
            if (CollUtil.isNotEmpty(existProcess)) {
                throw new CheckedException("工序:" + existProcess.stream().map(ModelAnalysisProcessAddDto::getProcessName).collect(Collectors.joining(",")) + " 在工序分析草稿箱中已存在");
            }
        }
        return sortNumber;
    }

    /**
     * 检查是否存在进程代码
     *
     * @param addDto 添加dto
     */
    private void checkExistsProcessCode(ModelAnalysisAddDto addDto) {
        List<String> codeErrorMsg = new ArrayList<>();
        addDto.getProcessList().stream().collect(Collectors.groupingBy(ModelAnalysisProcessAddDto::getProcessCode)).forEach((processCode, tmpList) -> {
            if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                codeErrorMsg.add(processCode);
            }
        });
        if (CollUtil.isNotEmpty(codeErrorMsg)) {
            throw new CheckedException("工序代码:" + String.join(",", codeErrorMsg) + " 批量添加时存在重复");
        }
    }

    /**
     * 检查进程名称是否存在
     *
     * @param addDto 添加dto
     */
    private void checkExistsProcessName(ModelAnalysisAddDto addDto) {
        List<String> errorMsg = new ArrayList<>();
        addDto.getProcessList().stream().collect(Collectors.groupingBy(ModelAnalysisProcessAddDto::getProcessName)).forEach((processName, tmpList) -> {
            if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                errorMsg.add(processName);
            }
        });
        if (CollUtil.isNotEmpty(errorMsg)) {
            throw new CheckedException("工序:" + String.join(",", errorMsg) + " 批量添加时存在重复");
        }
    }

    /**
     * 检查流程代码长度
     *
     * @param addDto 添加dto
     */
    private void checkProcessCodeLength(ModelAnalysisAddDto addDto) {
        List<ModelAnalysisProcessAddDto> checkCodeList = addDto.getProcessList().stream().filter(i -> i.getProcessCode().toCharArray().length > 10).toList();
        if (CollUtil.isNotEmpty(checkCodeList)) {
            throw new CheckedException("工序名称:" + checkCodeList.stream().map(ModelAnalysisProcessAddDto::getProcessCode).toList() + " 超过了10个字符，无法保存");
        }
    }

    /**
     * 检查进程名称长度
     *
     * @param addDto 添加dto
     */
    private void checkProcessNameLength(ModelAnalysisAddDto addDto) {
        List<ModelAnalysisProcessAddDto> checkNameList = addDto.getProcessList().stream().filter(i -> i.getProcessName().toCharArray().length > 20).toList();
        if (CollUtil.isNotEmpty(checkNameList)) {
            throw new CheckedException("工序名称:" + checkNameList.stream().map(ModelAnalysisProcessAddDto::getProcessName).toList() + " 超过了20个字符，无法保存");
        }
    }

    /**
     * 检查批量保存过程
     *
     * @param addDto 添加dto
     */
    private void checkBatchSaveProcess(ModelAnalysisAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getProcessList())) {
            throw new CheckedException("批量保存工序不能为空");
        }
        if (StrUtil.isBlank(addDto.getAnalysisId())) {
            throw new CheckedException("工序编排主键不能为空");
        }
        if (StrUtil.isBlank(addDto.getArticleNo())) {
            throw new CheckedException("货号不能为空");
        }
    }

    /**
     * 计算工序的标准时间，工价等
     *
     * @param queryDto 查询dto
     * @return {@link AnalysisProcessDraftsViewDto }
     */
    @Override
    public AnalysisProcessDraftsViewDto computeDrafts(ModelAnalysisProcessQueryDto queryDto) {
        AnalysisProcessDraftsViewDto returnVo = new AnalysisProcessDraftsViewDto();
        if (StrUtil.isBlank(queryDto.getModelId())) {
            throw new CheckedException("款式主键不能为空");
        }
        //查询工序等级对应的系数
        DataProcessLevelViewDto dataProcessLevelViewDto = null;
        if (StrUtil.isNotBlank(queryDto.getProcessLevelName())) {
            dataProcessLevelViewDto = dataProcessLevelClient.queryModel(DataProcessLevelQueryDto.builder().eqName(queryDto.getProcessLevelName()).build());
        }
        //查询款维度的款宽放，订单系数，秒标准工价
        Model model = modelBiz.queryById(queryDto.getModelId());

        if (dataProcessLevelViewDto != null && model != null) {
            //计算标准时间
            returnVo.setStandTime(commonLogic.computeStandTime(queryDto.getAnalysisTime() == null ? new BigDecimal(0) : new BigDecimal(queryDto.getAnalysisTime()),
                    queryDto.getAbnormalTime(), model.getTimeAllowance(), dataProcessLevelViewDto.getCoefficient()));
            //计算带浮点的标准时间
            BigDecimal standTimeHasFloat = commonLogic.computeStandTimeHasFloat(queryDto.getAnalysisTime() == null ? new BigDecimal(0) : new BigDecimal(queryDto.getAnalysisTime()),
                    queryDto.getAbnormalTime(), model.getTimeAllowance(), dataProcessLevelViewDto.getCoefficient());
            //计算工价
            returnVo.setWages(commonLogic.computeWage(model.getSecondStandPrice(),
                    standTimeHasFloat == null ? new BigDecimal(0) : new BigDecimal(returnVo.getStandTime()),
                    model.getOrderCoefficient(), new BigDecimal(0)));
        } else {
            returnVo.setStandTime(0);
            returnVo.setWages(new BigDecimal(0));
        }
        //计算排单时间
        returnVo.setLeadTime(commonLogic.computeLeadTime(queryDto.getAnalysisTime(), queryDto.getAbnormalTime()));
        return returnVo;
    }

    /**
     * 工序维护查询(待确认)
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link AnalysisProcessDraftsViewDto }>
     */
    @Override
    public List<AnalysisProcessDraftsViewDto> queryProcessDraftsList(AnalysisProcessDraftsQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getModelCode())) {
            throw new CheckedException("款号不能为空");
        }
        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)){
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }

        //通过款号获取款信息
        Model model = modelBiz.queryByModel(ModelQueryDto.builder().notStageDictionaryDetailCodeList(
                dictCodeList).eqModelCode(queryDto.getModelCode()).build());
        ModelAnalysis modelAnalysis = getModelAnalysis(model);
        //通过款号获取第一个款号
        String articleNo = queryDto.getArticleNo();
        if (StrUtil.isBlank(articleNo)) {
            articleNo = getArticleNo(model);
        }

        if (StrUtil.isBlank(articleNo)) {
            throw new CheckedException("当前款获取不到对应货号");
        }

        // 查询已经生成工序分析的数据
        List<String> analysisProcessCodeList = new ArrayList<>();
        List<ModelAnalysisProcessViewDto> modelAnalysisProcessViewDtos =
                modelAnalysisProcessService.queryProcessList(ModelAnalysisProcessQueryDto.builder().modelCode(queryDto.getModelCode()).workshopName(queryDto.getEqWorkshopName()).build());
        if (CollUtil.isNotEmpty(modelAnalysisProcessViewDtos)){
           analysisProcessCodeList = modelAnalysisProcessViewDtos.stream().map(ModelAnalysisProcessViewDto::getProcessCode).distinct().toList();
        }

        List<AnalysisProcessDrafts> processDrafts = analysisProcessDraftsBiz.queryList(AnalysisProcessDraftsQueryDto.builder()
                .eqAnalysisId(modelAnalysis.getId()).eqArticleNo(articleNo).eqWorkshopName(queryDto.getEqWorkshopName()).neWorkshopName(DefaultWorkShop.DG.getName()).build());

        if (CollUtil.isNotEmpty(processDrafts)){
            List<String> finalAnalysisProcessCodeList = analysisProcessCodeList;
            processDrafts = processDrafts.stream().filter(i -> !finalAnalysisProcessCodeList.contains(i.getProcessCode())).toList();
        }

        return AnalysisProcessDraftsMapper.INSTANCE.entityList2ViewDtoList(processDrafts);
    }

    /**
     * 确认
     *
     * @param addDto 添加dto
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void processConfirm(AnalysisProcessDraftsAddDto addDto) {
        if (StrUtil.isBlank(addDto.getModelCode())) {
            throw new CheckedException("款号不能为空");
        }
        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)){
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }

        //通过款号获取款信息
        Model model = modelBiz.queryByModel(ModelQueryDto.builder().notStageDictionaryDetailCodeList(
                dictCodeList).eqModelCode(addDto.getModelCode()).build());
        ModelAnalysis modelAnalysis = getModelAnalysis(model);
        //通过款号获取第一个款号
        String articleNo = getArticleNo(model);

        //从草稿箱取出点击确定的工序
        AnalysisProcessDraftsQueryDto selectParam = new AnalysisProcessDraftsQueryDto();
        selectParam.setEqAnalysisId(modelAnalysis.getId());
        selectParam.setEqArticleNo(articleNo);
        selectParam.setEqProcessCode(addDto.getProcessCode());
        //如果临时工序库不存在，则没有工序代码，需要先匹配，在添加
        if (StrUtil.isBlank(addDto.getProcessCode())) {
            selectParam.setEqProcessName(addDto.getProcessName());
        }
        AnalysisProcessDrafts analysisProcessDrafts = analysisProcessDraftsBiz.queryByModel(selectParam);
        if (analysisProcessDrafts == null) {
            throw new CheckedException("草稿箱中查询不到对应工序");
        }
        //如果没有工序主键，则写入临时工序库
        DataProcessLibViewDto dataProcess = null;
        if (StrUtil.isBlank(analysisProcessDrafts.getProcessId())) {
            //先校验并写入临时工序库
            DataProcessLibAddDto saveEntity = new DataProcessLibAddDto();
            saveEntity.setProcessName(addDto.getProcessName());
            saveEntity.setStyleClassifyId(model.getStyleClassifyId());
            saveEntity.setKnittingCode(model.getKnitWovenDictionaryDetailCode());
            saveEntity.setWorkshopCode(analysisProcessDrafts.getWorkshopCode());
            saveEntity.setClothingTypeCode(addDto.getClothingType());
            dataProcess = dataProcessLibClient.draftsSave(saveEntity);
            if (dataProcess == null) {
                throw new CheckedException("写入临时工序库失败");
            }
        }
        // 查询现有的 工序分析数据
        Map<String, List<ModelAnalysisProcess>> modelAnalysisProcessMap = new HashMap<>();
        List<ModelAnalysisProcess> allModelAnalysisProcessList = modelAnalysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder().modelId(model.getId()).build());
        if (CollUtil.isNotEmpty(allModelAnalysisProcessList)) {
            modelAnalysisProcessMap = allModelAnalysisProcessList.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getArticleNo));
        }


        //获取对应工序分析的成本顺序号
        int costSortNumber = 1;
        List<ModelAnalysisProcess> existProcessList = modelAnalysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(modelAnalysis.getId()).articleNo(articleNo).build());
        if (CollUtil.isNotEmpty(existProcessList)) {
            costSortNumber = existProcessList.stream().filter(i->i.getCostSortNumber() != null).max(Comparator.comparing(ModelAnalysisProcess::getCostSortNumber)).map(ModelAnalysisProcess::getCostSortNumber).orElse(0) + 1;
        }
        //写入工序分析
        ModelAnalysisProcessAddDto processAddDto = new ModelAnalysisProcessAddDto();
        if (StrUtil.isNotBlank(addDto.getProcessCode())) {
            List<String> modelProcessCodeList = new ArrayList<>();
            if (modelAnalysisProcessMap.containsKey(analysisProcessDrafts.getArticleNo())){
                modelProcessCodeList = modelAnalysisProcessMap.get(analysisProcessDrafts.getArticleNo()).stream().map(ModelAnalysisProcess::getProcessCode).distinct().toList();
            }
            // 不存在这个工序编号 才新增
            if (!modelProcessCodeList.contains(analysisProcessDrafts.getProcessCode())){
                processAddDto = AnalysisProcessDraftsMapper.INSTANCE.draftsVo2AnalysisAddDto(analysisProcessDrafts);
            }
        }else {
            List<String> modelProcessCodeList = new ArrayList<>();
            if (modelAnalysisProcessMap.containsKey(articleNo)){
                modelProcessCodeList = modelAnalysisProcessMap.get(articleNo).stream().map(ModelAnalysisProcess::getProcessCode).distinct().toList();
            }
            // 不存在这个工序编号 才新增
            if (!modelProcessCodeList.contains(analysisProcessDrafts.getProcessCode())){
                processAddDto = AnalysisProcessDraftsMapper.INSTANCE.dataProcessLib2AddDto(dataProcess);
                processAddDto.setArticleNo(articleNo);
                processAddDto.setAnalysisId(modelAnalysis.getId());
                processAddDto.setCostSortNumber(costSortNumber);
            }

        }
        if (StrUtil.isNotBlank(processAddDto.getProcessCode())){
            processAddDto.setModelId(model.getId());
            modelAnalysisProcessBiz.add(processAddDto);
        }
        //删除草稿箱的对应数据
//        analysisProcessDraftsBiz.delete(analysisProcessDrafts.getId());
        syncToOtherColors(processAddDto.getAnalysisId(), processAddDto.getArticleNo(), null);
    }


    private String getArticleNo(Model model) {
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder()
                .eqModelId(model.getId()).build());
        String articleNo = null;
        if (CollUtil.isNotEmpty(modelColourGroups)) {
            articleNo = modelColourGroups.stream().sorted(Comparator.comparing(ModelColourGroup::getSort)).map(ModelColourGroup::getColourArticleNo).findFirst().orElse(null);
        }
        return articleNo;
    }

    private ModelAnalysis getModelAnalysis(Model model) {
        ModelAnalysis modelAnalysis = modelAnalysisBiz.queryByModel(ModelAnalysisQueryDto.builder().eqModelId(model.getId())
                .stage(AnalysisStage.PROCESS_ANALYSIS.getCode()).build());
        if (modelAnalysis == null) {
            throw new CheckedException("获取不到对应款式工序分析的记录");
        }
        return modelAnalysis;
    }

    /**
     * 初始化配置
     *
     * @param viewDtoList 查看dto列表
     * @return {@link JSONArray }
     */
    private JSONArray initConfig(List<AnalysisProcessDraftsViewDto> viewDtoList) {
        JSONArray returnArray = JSONUtil.createArray();
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (AnalysisProcessDraftsViewDto draftsViewDto : viewDtoList) {
                JSONObject tmpObj = JSONUtil.parseObj(draftsViewDto);
                if (StrUtil.isNotBlank(draftsViewDto.getErrorMessage())) {
                    JSONObject styleConf = JSONUtil.createObj();
                    JSONObject tmpConf = JSONUtil.createObj();
                    tmpConf.set("color", "#ff6770");
                    tmpConf.set("font-weight", "bold");
                    styleConf.set("style", tmpConf);
                    tmpObj.set("errorMessage_cellConfig", styleConf);
                }
                returnArray.add(tmpObj);
            }
        }
        return returnArray;
    }

    /**
     * 初始化列表查询
     *
     * @param resultList 分析过程草稿
     */
    private void initListResult(List<AnalysisProcessDraftsViewDto> resultList) {
        if (CollUtil.isNotEmpty(resultList)) {

            for (AnalysisProcessDraftsViewDto drafts : resultList) {
                //给前端使用去获取临时工序库的精准匹配工序名称的字段 赋值
                drafts.setEqProcessName(drafts.getProcessName());
                //如果存在错误，则行颜色给红色
//                if (drafts.getErrorFlag() != null && drafts.getErrorFlag() == 1) {
//                    drafts.setRowColorType(1);
//                }
                //如果存在匹配到多个工序代码的记录，则动态显示按钮
                if (drafts.getMatchMoreCodeFlag() != null && drafts.getMatchMoreCodeFlag() == 1) {
                    drafts.setBtnsStatus(0);
                } else {
                    drafts.setBtnsStatus(1);
                }
            }
        }
    }

    /**
     * 填充工序对象
     *
     * @param processLibVo  进程lib-vo
     * @param modelAnalysis 模型分析
     * @return {@link ModelAnalysisProcessAddDto}
     */
    private AnalysisProcessDraftsAddDto getProcessVo(DataProcessLibViewDto processLibVo, ModelAnalysis modelAnalysis, AnalysisProcessDraftsAddDto addDto) {
        AnalysisProcessDraftsAddDto tmpAdd = AnalysisProcessDraftsMapper.INSTANCE.dataDto2ProductDto(processLibVo);
        tmpAdd.setArticleNo(addDto.getArticleNo());
        tmpAdd.setAnalysisId(modelAnalysis.getId());
        tmpAdd.setProcessId(processLibVo.getId());
        tmpAdd.setMachineTypeName(processLibVo.getMachineName());
        tmpAdd.setAnalysisTime(processLibVo.getAnalysisTime() == null ? 0 : processLibVo.getAnalysisTime());
        tmpAdd.setId(IdUtil.getSnowflakeNextIdStr());
        tmpAdd.setErrorFlag(0);
        return tmpAdd;
    }


    /**
     * 解析草稿导入对象
     *
     * @param processList 进程列表
     */
    private void resolveDrafts(List<EasyPoiAnalysisProcessDrafts> processList) {
        if (CollUtil.isNotEmpty(processList)) {
            //获取基础数据信息
            DataProcessLibInfoDataViewDto infoData = getInfoData(processList);
            for (EasyPoiAnalysisProcessDrafts tmpDrafts : processList) {
                //导入的工序名称和工序代码重新赋值，去除前后空格
                tmpDrafts.setProcessName(StrUtil.trim(tmpDrafts.getProcessName()));
                tmpDrafts.setProcessCode(StrUtil.trim(tmpDrafts.getProcessCode()));
                mateData(infoData, tmpDrafts);
            }
        }
    }


    /**
     * 中文数据匹配主键
     *
     * @param infoData       信息数据
     * @param easyPoiProcess 简单然后处理
     */
    private void mateData(DataProcessLibInfoDataViewDto infoData, EasyPoiAnalysisProcessDrafts easyPoiProcess) {
        easyPoiProcess.setSortNum(easyPoiProcess.getCostSortNumber());
        //部件
        setComponentDataInfo(infoData, easyPoiProcess);

        //工段
        setWorkshopInfo(infoData, easyPoiProcess);

        //针布类别
        setClothingType(infoData, easyPoiProcess);

        //机种
        setMatchType(infoData, easyPoiProcess);
        setProcessLevelInfo(infoData, easyPoiProcess);
        setDefaultData(easyPoiProcess);
    }

    /**
     * 设置默认数据
     *
     * @param easyPoiProcess 然后简单处理
     */
    private void setDefaultData(EasyPoiAnalysisProcessDrafts easyPoiProcess) {
        if (easyPoiProcess.getAnalysisTime() == null) {
            easyPoiProcess.setAnalysisTime(0);
        }
        if (easyPoiProcess.getStandTime() == null) {
            easyPoiProcess.setStandTime(0);
        }
        if (easyPoiProcess.getWages() == null) {
            easyPoiProcess.setWages(new BigDecimal(0));
        }
        if (easyPoiProcess.getDifficultyLevel() == null) {
            easyPoiProcess.setDifficultyLevel(new BigDecimal(0));
        }
    }

    /**
     * 设置流程级别信息
     *
     * @param infoData       信息数据
     * @param easyPoiProcess 然后简单处理
     */
    private void setProcessLevelInfo(DataProcessLibInfoDataViewDto infoData, EasyPoiAnalysisProcessDrafts easyPoiProcess) {
        //如果工序等级为空，则给C
        if (CollUtil.isNotEmpty(infoData.getProcessLevelList()) && StrUtil.isBlank(easyPoiProcess.getProcessLevelName())) {
            DataProcessLevelViewDto dataProcessLevelViewDto = infoData.getProcessLevelList().stream().filter(i -> "C".equals(i.getName())).findFirst().orElse(null);
            if (dataProcessLevelViewDto != null) {
                easyPoiProcess.setProcessLevelName(dataProcessLevelViewDto.getName());
                easyPoiProcess.setProcessLevel(dataProcessLevelViewDto.getId());
            }
        }

        //工序等级
        if (CollUtil.isNotEmpty(infoData.getProcessLevelList()) && StrUtil.isNotBlank(easyPoiProcess.getProcessLevelName())) {
            String processLevel = infoData.getProcessLevelList().stream().filter(i -> easyPoiProcess.getProcessLevelName().equals(i.getName())).map(DataProcessLevelViewDto::getId).findFirst().orElse(null);
            if (StrUtil.isNotBlank(processLevel)) {
                easyPoiProcess.setProcessLevel(processLevel);
            }
        }
    }

    /**
     * 设置匹配类型
     *
     * @param infoData       信息数据
     * @param easyPoiProcess 然后简单处理
     */
    private void setMatchType(DataProcessLibInfoDataViewDto infoData, EasyPoiAnalysisProcessDrafts easyPoiProcess) {
        if (CollUtil.isNotEmpty(infoData.getDeviceTypeList()) && StrUtil.isNotBlank(easyPoiProcess.getMachineTypeName())) {
            String deviceType = infoData.getDeviceTypeList().stream().filter(i -> easyPoiProcess.getMachineTypeName().equals(i.getTypeName())).map(DataDeviceTypeViewDto::getId).findFirst().orElse(null);
            if (StrUtil.isNotBlank(deviceType)) {
                easyPoiProcess.setMachineType(deviceType);
            }
        }
    }

    /**
     * 设定服装类型
     *
     * @param infoData       信息数据
     * @param easyPoiProcess 然后简单处理
     */
    private void setClothingType(DataProcessLibInfoDataViewDto infoData, EasyPoiAnalysisProcessDrafts easyPoiProcess) {
        if (CollUtil.isNotEmpty(infoData.getClothingTypeList()) && StrUtil.isNotBlank(easyPoiProcess.getClothingTypeName())) {
            List<ClothingTypeViewDto> clothingTypeViewDtoList = infoData.getClothingTypeList().stream()
                    .filter(i -> easyPoiProcess.getClothingTypeName().equals(i.getName())).toList();
            if (CollUtil.isNotEmpty(clothingTypeViewDtoList)) {
                easyPoiProcess.setClothingTypeCode(clothingTypeViewDtoList.stream().map(ClothingTypeViewDto::getId).findFirst().orElse(null));
                easyPoiProcess.setClothingTypeNo(clothingTypeViewDtoList.stream().map(ClothingTypeViewDto::getCode).findFirst().orElse(null));
            }
        }
    }

    /**
     * 设置车间信息
     *
     * @param infoData       信息数据
     * @param easyPoiProcess 然后简单处理
     */
    private void setWorkshopInfo(DataProcessLibInfoDataViewDto infoData, EasyPoiAnalysisProcessDrafts easyPoiProcess) {
        if (CollUtil.isNotEmpty(infoData.getWorkshopList()) && StrUtil.isNotBlank(easyPoiProcess.getWorkshopName())) {
            String workShop = infoData.getWorkshopList().stream().filter(i -> easyPoiProcess.getWorkshopName().equals(i.getName())).map(DataWorkshopViewDto::getId).findFirst().orElse(null);
            if (StrUtil.isNotBlank(workShop)) {
                easyPoiProcess.setWorkshopCode(workShop);
            }
            easyPoiProcess.setWorkshopNo(infoData.getWorkshopList().stream().filter(i -> easyPoiProcess.getWorkshopName().equals(i.getName())).map(DataWorkshopViewDto::getCode).findFirst().orElse(null));
        }
    }

    /**
     * 设置组件数据信息
     *
     * @param infoData       信息数据
     * @param easyPoiProcess 然后简单处理
     */
    private void setComponentDataInfo(DataProcessLibInfoDataViewDto infoData, EasyPoiAnalysisProcessDrafts easyPoiProcess) {
        if (CollUtil.isNotEmpty(infoData.getComponentList()) && StrUtil.isNotBlank(easyPoiProcess.getComponentName())) {
            List<DataComponentViewDto> componentViewDtoList = infoData.getComponentList().stream().filter(i -> easyPoiProcess.getComponentName().equals(i.getName())).toList();
            if (CollUtil.isNotEmpty(componentViewDtoList)) {
                easyPoiProcess.setComponent(componentViewDtoList.stream().map(DataComponentViewDto::getId).findFirst().orElse(null));
                easyPoiProcess.setComponentCode(componentViewDtoList.stream().map(DataComponentViewDto::getCode).findFirst().orElse(null));
            }
        }
    }

    /**
     * 获取基础信息数据
     *
     * @param processList 进程列表
     * @return {@link DataProcessLibInfoDataViewDto}
     */
    private DataProcessLibInfoDataViewDto getInfoData(List<EasyPoiAnalysisProcessDrafts> processList) {
        DataProcessLibInfoDataQueryDto queryDto = new DataProcessLibInfoDataQueryDto();
        //部件
        List<String> componentNameList = processList.stream().map(EasyPoiAnalysisProcessDrafts::getComponentName).filter(StrUtil::isNotBlank).distinct().toList();
        queryDto.setComponentNameList(componentNameList);
        //工段
        List<String> workshopNameList = processList.stream().map(EasyPoiAnalysisProcessDrafts::getWorkshopName).filter(StrUtil::isNotBlank).distinct().toList();
        queryDto.setWorkShopNameList(workshopNameList);
        //针布类别
        List<String> clothingTypeNameList = processList.stream().map(EasyPoiAnalysisProcessDrafts::getClothingTypeName).filter(StrUtil::isNotBlank).distinct().toList();
        queryDto.setClothingTypeNameList(clothingTypeNameList);
        //机种
        List<String> machineTypeNameList = processList.stream().map(EasyPoiAnalysisProcessDrafts::getMachineTypeName).filter(StrUtil::isNotBlank).distinct().toList();
        queryDto.setMachineTypeNameList(machineTypeNameList);
        //工序等级
        List<String> processLevelNameList = new ArrayList<>(processList.stream().map(EasyPoiAnalysisProcessDrafts::getProcessLevelName).filter(StrUtil::isNotBlank).distinct().toList());
        //如果工序等级为空，则要带默认C
        processLevelNameList.add("C");
        queryDto.setProcessLevelNameList(processLevelNameList);
        //获取数据
        return dataProcessLibInfoDataClient.getInfoData(queryDto);
    }


    /**
     * 批量导入草稿箱
     *
     * @param file 文件
     * @return {@link Boolean }
     */
    @Override
    public Boolean batchImportDraftsExcel(MultipartFile file) {
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiBatchAnalysisProcessDrafts> processList;
        try {
            processList = ExcelImportUtil.importExcel(fileStream, EasyPoiBatchAnalysisProcessDrafts.class, params);
        } catch (Exception e) {
            log.error("工序分析批量导入草稿箱出错:" + e.getMessage());
            return false;
        }

        processList = getProcessDraftsList(processList);
        // 提取款号和工序名称
        List<Model> modelList = getModels(processList);
        Map<String, Model> modelMap = modelList
                .stream()
                .collect(Collectors.toMap(model -> model.getModelCode() + model.getStageDictionaryDetailName(), Function.identity()));

        Map<String, Model> modelIdMap = modelList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));

        // 提取款式主键
        List<String> modelIdList = modelList.stream().map(Model::getId).distinct().toList();

        // 款式分析表
        List<ModelAnalysis> modelAnalyses = modelAnalysisBiz.queryList(ModelAnalysisQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(modelAnalyses)) {
            throw new CheckedException("导入的款号，没有对应的款式分析表");
        }

        // 基础数据处理
        DataProcessLibInfoDataViewDto libInfoDataViewDto = getDataInfo(processList);
        checkData(processList, libInfoDataViewDto);

        Map<String, ModelAnalysis> modelAnalysisMap = modelAnalyses
                .stream().collect(Collectors.toMap(ModelAnalysis::getModelId, Function.identity()));

        Map<String, ModelAnalysis> modelAnalysisIdMap = modelAnalyses
                .stream().collect(Collectors.toMap(ModelAnalysis::getId, Function.identity()));
        Map<String, Map<String, AnalysisProcessDrafts>> analysisProcessDraftMap = getAnalysisProcessDraftMap(modelAnalyses);
        Map<String, List<ModelColourGroup>> modelledColourGroupMap = modelColourGroupMap(modelIdList);

        List<AnalysisProcessDraftsAddDto> saveList = new ArrayList<>();
        Set<String> errorList = new HashSet<>();
        Set<String> analysisIdList = new HashSet<>();
        for (EasyPoiBatchAnalysisProcessDrafts process : processList) {
            process.setProcessName(StrUtil.trim(process.getProcessName()));
            checkMode(process, modelMap, errorList, modelAnalysisMap, analysisProcessDraftMap, modelledColourGroupMap, analysisIdList, saveList);
        }
        if (CollUtil.isNotEmpty(errorList)) {
            throw new CheckedException("导入失败，请查看错误信息：" + String.join(",", errorList));
        }

        // 查询基础数据品类
        Map<String, DataStyleClassifyViewDto> styleClassifyViewMap = getStyleClassifyViewMap(modelList);

        if (CollUtil.isNotEmpty(saveList)) {
            analysisProcessDraftsBiz.batchAdd(saveList);
        }

        // 查询工序草稿箱
        List<AnalysisProcessDrafts> analysisProcessDrafts = analysisProcessDraftsBiz
                .queryList(AnalysisProcessDraftsQueryDto.builder().analysisIdList(new ArrayList<>(analysisIdList)).build());
        if (CollUtil.isEmpty(analysisProcessDrafts)) {
            throw new CheckedException("导入的数据存储失败");
        }
        List<DataProcessLibViewDto> dataProcessLibViewDtoList = getDataProcessLibViewDtoList(analysisProcessDrafts);

        //查询所有的基础数据做键值对
        Map<String, ClothingTypeViewDto> clothingTypeMap = getClothingTypeMap(libInfoDataViewDto);
        Map<String, DataComponentViewDto> componentMap = getDataComponentViewDtoMap(libInfoDataViewDto);
        List<AnalysisProcessDraftsViewDto> checkProcessCodeList = new ArrayList<>();

        // 分组
        analysisProcessDrafts.stream().collect(Collectors.groupingBy(analyst -> analyst.getAnalysisId() + analyst.getArticleNo())).forEach((key, list) -> {
            AnalysisProcessDrafts processDrafts = list.get(0);
            if (CollUtil.isEmpty(list)) {
                return;
            }
            ModelAnalysis modelAnalysis = modelAnalysisIdMap.get(processDrafts.getAnalysisId());
            if (modelAnalysis == null) {
                return;
            }
            // 获取款式信息
            Model model = modelIdMap.get(modelAnalysis.getModelId());
            if (model == null) {
                return;
            }
            // 获取品类信息
            DataStyleClassifyViewDto classifyViewDto = styleClassifyViewMap.get(model.getStyleClassifyId());
            //校验匹配规则
            checkMatchRules(list, dataProcessLibViewDtoList, Boolean.FALSE);
            // 匹配工序代码
            matchingCode(list, dataProcessLibViewDtoList, clothingTypeMap, componentMap, model, classifyViewDto, checkProcessCodeList);
            if (AnalysisStatus.MAINTENANCE.getCode().equals(modelAnalysis.getStatus()) &&
                    AnalysisStage.PROCESS_ANALYSIS.getCode().equals(modelAnalysis.getStage())) {
                modelAnalysisBiz.update(new LambdaUpdateWrapper<ModelAnalysis>()
                        .set(ModelAnalysis::getStatus, AnalysisStatus.CREATED.getCode())
                        .eq(ModelAnalysis::getId, modelAnalysis.getId()));
            }
        });

        checkProcessCode(analysisProcessDrafts, checkProcessCodeList);
        analysisProcessDraftsBiz.updateBatchById(analysisProcessDrafts);
        return true;
    }

    /**
     * 获取品类双列集合
     *
     * @param modelList 款式列表
     * @return {@link Map }<{@link String }, {@link DataStyleClassifyViewDto }>
     */
    private Map<String, DataStyleClassifyViewDto> getStyleClassifyViewMap(List<Model> modelList) {
        List<String> styleClassifyIdList = modelList.stream().map(Model::getStyleClassifyId).distinct().toList();
        List<DataStyleClassifyViewDto> classifyViewDtoList = dataStyleClassifyClient.queryList(DataStyleClassifyQueryDto.builder().idList(styleClassifyIdList).build());
        if (CollUtil.isEmpty(classifyViewDtoList)) {
            throw new CheckedException("款式品类查询为空");
        }
        return classifyViewDtoList.stream().collect(Collectors.toMap(DataStyleClassifyViewDto::getId, Function.identity()));
    }

    /**
     * 基础数据处理
     *
     * @param processList 工序列表
     */
    private void checkData(List<EasyPoiBatchAnalysisProcessDrafts> processList, DataProcessLibInfoDataViewDto libInfoDataViewDto) {
        if (CollUtil.isNotEmpty(processList)) {
            AtomicInteger sortNumber = new AtomicInteger();
            processList.stream().collect(Collectors.groupingBy(EasyPoiBatchAnalysisProcessDrafts::getModelCode)).forEach((modelCode, tmpProcessList) -> {
                tmpProcessList.forEach(process -> {
                    process.setCostSortNumber(sortNumber.incrementAndGet());
                    process.setProcessName(StrUtil.trim(process.getProcessName()));
                    dataInitial(process, libInfoDataViewDto);
                });
            });
        }
    }


    /**
     * 基础数据初始化
     *
     * @param process            工序列表
     * @param libInfoDataViewDto 款式工序分析基础数据展示对象
     */
    private void dataInitial(EasyPoiBatchAnalysisProcessDrafts process, DataProcessLibInfoDataViewDto libInfoDataViewDto) {
        if (StrUtil.isNotBlank(process.getWorkshopName()) && CollUtil.isNotEmpty(libInfoDataViewDto.getWorkshopList())) {
            List<DataWorkshopViewDto> workshopViewDtoList = libInfoDataViewDto.getWorkshopList()
                    .stream().filter(work -> work.getName().equals(process.getWorkshopName())).toList();
            if (CollUtil.isNotEmpty(workshopViewDtoList)) {
                process.setWorkshopCode(workshopViewDtoList.stream().map(DataWorkshopViewDto::getId).findFirst().orElse(null));
                process.setWorkshopNo(workshopViewDtoList.stream().map(DataWorkshopViewDto::getCode).findFirst().orElse(null));
            }
        }

        if (StrUtil.isNotBlank(process.getComponentName()) && CollUtil.isNotEmpty(libInfoDataViewDto.getComponentList())) {
            List<DataComponentViewDto> componentViewDtoList = libInfoDataViewDto.getComponentList().stream().filter(com -> com.getName().equals(process.getComponentName())).toList();
            if (CollUtil.isNotEmpty(componentViewDtoList)) {
                process.setComponentCode(componentViewDtoList.stream().map(DataComponentViewDto::getId).findFirst().orElse(null));
            }
        }

        if (StrUtil.isNotBlank(process.getClothingTypeName()) && CollUtil.isNotEmpty(libInfoDataViewDto.getClothingTypeList())) {
            List<ClothingTypeViewDto> clothingTypeViewDtoList = libInfoDataViewDto.getClothingTypeList().stream().filter(clo -> clo.getName().equals(process.getClothingTypeName())).toList();
            if (CollUtil.isNotEmpty(clothingTypeViewDtoList)) {
                process.setClothingTypeCode(clothingTypeViewDtoList.stream().map(ClothingTypeViewDto::getId).findFirst().orElse(null));
            }
        }
        if (CollUtil.isNotEmpty(libInfoDataViewDto.getProcessLevelList())) {
            DataProcessLevelViewDto processLevelViewDto = libInfoDataViewDto.getProcessLevelList().get(0);
            process.setProcessLevel(processLevelViewDto.getId());
            process.setProcessLevelName(processLevelViewDto.getName());

        }
    }

    /**
     * 基础细腻
     *
     * @param processList 工序列表
     * @return {@link DataProcessLibInfoDataViewDto }
     */
    private DataProcessLibInfoDataViewDto getDataInfo(List<EasyPoiBatchAnalysisProcessDrafts> processList) {
        DataProcessLibInfoDataQueryDto queryDto = new DataProcessLibInfoDataQueryDto();
        queryDto.setComponentNameList(processList.stream().map(EasyPoiBatchAnalysisProcessDrafts::getComponentName).filter(StrUtil::isNotBlank).distinct().toList());
        // 工段
        queryDto.setWorkShopNameList(processList.stream().map(EasyPoiBatchAnalysisProcessDrafts::getWorkshopName).filter(StrUtil::isNotBlank).distinct().toList());
        // 针布类别
        List<String> clothingTypeNameList = processList.stream().map(EasyPoiBatchAnalysisProcessDrafts::getClothingTypeName).filter(StrUtil::isNotBlank).distinct().toList();
        queryDto.setClothingTypeNameList(clothingTypeNameList);
        queryDto.setProcessLevelNameList(Collections.singletonList("C"));
        return dataProcessLibInfoDataClient.getInfoData(queryDto);
    }

    /**
     * 查询款式信息
     *
     * @param processList 工序列表
     * @return {@link List }<{@link Model }>
     */
    private List<Model> getModels(List<EasyPoiBatchAnalysisProcessDrafts> processList) {
        List<String> modelCodeList = processList.stream().map(EasyPoiBatchAnalysisProcessDrafts::getModelCode).distinct().toList();
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().modelCodeList(modelCodeList).build());
        if (CollUtil.isEmpty(modelList)) {
            throw new CheckedException("导入的款号，查询不到");
        }

        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList.addAll(dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList());
        }
        modelList = modelList.stream().filter(model -> model.getStageDictionaryDetailCode() != null && !dictCodeList.contains(model.getStageDictionaryDetailCode())).toList();
        if (CollUtil.isEmpty(modelList)) {
            throw new ServiceException("没有符合的款号，导入失败");
        }
        return modelList;
    }

    /**
     * 查询工序草稿箱
     *
     * @param modelAnalyses 款分析表
     * @return {@link Map }<{@link String }, {@link Map }<{@link String }, {@link AnalysisProcessDrafts }>>
     */
    private Map<String, Map<String, AnalysisProcessDrafts>> getAnalysisProcessDraftMap(List<ModelAnalysis> modelAnalyses) {
        // 查询款式工序草稿箱
        List<String> modelAnalyseIdList = modelAnalyses.stream().map(ModelAnalysis::getId).distinct().toList();
        List<AnalysisProcessDrafts> analysisProcessDraftList = analysisProcessDraftsBiz.queryList(AnalysisProcessDraftsQueryDto.builder().analysisIdList(modelAnalyseIdList).build());
        Map<String, Map<String, AnalysisProcessDrafts>> analysisProcessDraftMap = new HashMap<>();
        if (CollUtil.isNotEmpty(analysisProcessDraftList)) {
            analysisProcessDraftMap.putAll(analysisProcessDraftList.stream().collect(Collectors.groupingBy(AnalysisProcessDrafts::getAnalysisId, Collectors.toMap(anal -> anal.getArticleNo() + anal.getProcessName(), Function.identity()))));
        }
        return analysisProcessDraftMap;
    }

    /**
     * 色域信息
     *
     * @param modelIdList 款式主键列表
     * @return {@link Map }<{@link String }, {@link Map }<{@link String }, {@link ModelColourGroup }>>
     */
    private Map<String, List<ModelColourGroup>> modelColourGroupMap(List<String> modelIdList) {
        List<ModelColourGroup> modelColourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(modelColourGroupList)) {
            throw new CheckedException("导入的款号，没有对应的款式色域信息");
        }
        return modelColourGroupList.stream().collect(Collectors.groupingBy(ModelColourGroup::getModelId));

    }

    /**
     * 校验款式信息和款式工序分析
     *
     * @param process          工序列表
     * @param modelMap         款式集合
     * @param errorList        错误信息
     * @param modelAnalysisMap 款式分析集合
     */
    private void checkMode(EasyPoiBatchAnalysisProcessDrafts process,
                           Map<String, Model> modelMap,
                           Set<String> errorList,
                           Map<String, ModelAnalysis> modelAnalysisMap,
                           Map<String, Map<String, AnalysisProcessDrafts>> analysisProcessDraftMap,
                           Map<String, List<ModelColourGroup>> modelledColourGroupMap,
                           Set<String> analysisIdList,
                           List<AnalysisProcessDraftsAddDto> saveList
    ) {
        Model model = modelMap.get(process.getModelCode() + process.getStageName());
        if (model == null) {
            errorList.add(process.getModelCode() + "-" + process.getStageName() + " 款号未找到");
            return;
        }
        // 获取工序列表主信息
        ModelAnalysis modelAnalysis = modelAnalysisMap.get(model.getId());
        if (modelAnalysis == null) {
            errorList.add(process.getModelCode() + "-" + process.getStageName() + " 款式工序未找到");
            return;
        }
        analysisIdList.add(modelAnalysis.getId());

        // 获取色域信息
        List<ModelColourGroup> modelColourGroups = modelledColourGroupMap.get(model.getId());
        if (CollUtil.isEmpty(modelledColourGroupMap)) {
            errorList.add(process.getModelCode() + "-" + process.getStageName() + " 款式色域信息未找到");
            return;
        }
        Map<String, AnalysisProcessDrafts> processDraftsMap = new HashMap<>();
        if (CollUtil.isNotEmpty(analysisProcessDraftMap) && analysisProcessDraftMap.containsKey(modelAnalysis.getId())) {
            processDraftsMap.putAll(analysisProcessDraftMap.get(modelAnalysis.getId()));
        }

        // 获取款式工序草稿箱
        modelColourGroups.forEach(modelColourGroup -> {
            String key = modelColourGroup.getColourArticleNo() + process.getProcessName();
            if (CollUtil.isNotEmpty(processDraftsMap) && processDraftsMap.containsKey(key)) {
                errorList.add(process.getModelCode() + "-" + process.getStageName() + "-" + modelColourGroup.getColourArticleNo() + "-" + process.getProcessName() + " 工序已存在");
                return;
            }

            AnalysisProcessDraftsAddDto draftsAddDto = AnalysisProcessDraftsMapper.INSTANCE.easyPoiBatch2AddDto(process);
            draftsAddDto.setSortNum(process.getCostSortNumber());
            draftsAddDto.setAnalysisId(modelAnalysis.getId());
            draftsAddDto.setArticleNo(modelColourGroup.getColourArticleNo());
            draftsAddDto.setAnalysisTime(0);
            draftsAddDto.setStandTime(0);
            draftsAddDto.setWages(new BigDecimal(0));
            draftsAddDto.setDifficultyLevel(new BigDecimal(0));
            saveList.add(draftsAddDto);
        });
    }

    /**
     * 校验过滤导入工序列表
     *
     * @param processList 工序列表
     * @return {@link List }<{@link EasyPoiBatchAnalysisProcessDrafts }>
     */
    private List<EasyPoiBatchAnalysisProcessDrafts> getProcessDraftsList(List<EasyPoiBatchAnalysisProcessDrafts> processList) {
        if (CollUtil.isEmpty(processList)) {
            throw new CheckedException("表格内无数据，请查验");
        }
        // 过滤出空数据
        processList = processList
                .stream()
                .filter(item -> StrUtil.isNotBlank(item.getModelCode()) || StrUtil.isNotBlank(item.getStageName()) || StrUtil.isNotBlank(item.getProcessName())).toList();
        if (CollUtil.isEmpty(processList)) {
            throw new CheckedException("表格内过滤无数据,无法导入");
        }
        List<String> errorMsg = new ArrayList<>();

        processList.stream().collect(Collectors.groupingBy(draft -> draft.getModelCode() + "-" + draft.getStageName() + "-" + draft.getProcessName())).forEach((processName, tmpList) -> {
            if (tmpList.size() > 1) {
                errorMsg.add(processName);
            }
        });
        if (CollUtil.isNotEmpty(errorMsg)) {
            throw new CheckedException("在表格中以下工序名称重复:" + CollUtil.join(errorMsg, ","));
        }
        return processList;
    }

}
