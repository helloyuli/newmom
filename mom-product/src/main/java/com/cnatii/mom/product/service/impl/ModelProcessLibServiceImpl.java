package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.data.client.DataProcessLevelClient;
import com.cnatii.mom.common.data.client.DataProcessLibClient;
import com.cnatii.mom.common.data.dto.query.DataProcessLevelQueryDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLevelViewDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.enums.data.FileType;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.client.ProcessFlowClient;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowAddDto;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowDeleteSyncDto;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowSyncAddDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.ModelProcessLibAddDto;
import com.cnatii.mom.common.product.dto.add.ModelProcessLibDeleteLineViewDto;
import com.cnatii.mom.common.product.dto.add.ModelProcessLibLineToAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelProcessLibModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelProcessLibQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibComponentViewDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibShowViewDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibViewDto;
import com.cnatii.mom.common.third.client.ThirdWageClient;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.ModelProcessLibMapper;
import com.cnatii.mom.product.service.ModelProcessLibService;
import com.cnatii.mom.product.vo.input.ModelProcessLibAddVo;
import com.cnatii.mom.product.vo.output.ModelProcessLibExportVo;
import com.cnatii.mom.product.vo.output.ModelProcessLibShowGetVo;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式信息-工序表 服务实现类
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@RequiredArgsConstructor
@Service
@Slf4j
public class ModelProcessLibServiceImpl implements ModelProcessLibService {

    private final ModelBiz modelBiz;
    private final ModelColourGroupBiz modelColourGroupBiz;
    private final ModelProcessLibBiz biz;
    private final DataProcessLibClient dataProcessLibClient;
    private final ThirdWageClient thirdWageClient;
    private final OrderDetailsBiz orderDetailsBiz;

    private final WorkFileBiz workFileBiz;

    private final ProcessFlowClient processFlowClient;

    private final DataProcessLevelClient dataProcessLevelClient;

    @Override
    public JSONObject getLatestStage(String modelId) {
        JSONObject responseJb = new JSONObject();
        responseJb.put("latestStage", 1);
        // 1、查询款式信息-工序表列表信息
        List<ModelProcessLib> processLibs = biz.queryList(ModelProcessLibQueryDto.builder().eqModelId(modelId).build());
        // 获取款式下最新阶段的工序数据
        if (CollUtil.isNotEmpty(processLibs)) {
            // 获取最大的阶段
            ModelProcessLib modelProcessLib = processLibs.stream().filter(item -> item.getStage() != null).max(Comparator.comparing(ModelProcessLib::getStage)).orElse(null);
            if (modelProcessLib != null) {
                responseJb.put("latestStage", modelProcessLib.getStage());
            }
        }
        JSONArray ja = new JSONArray();
        for (AnalysisStage stage : AnalysisStage.values()) {
            JSONObject jb = new JSONObject();
            jb.put("value", stage.getCode());
            jb.put("label", stage.getName());
            ja.add(jb);
        }
        responseJb.put("options", ja);
        return responseJb;
    }

    /**
     * 导出工序
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    @Override
    public void exportExcel(ModelProcessLibQueryDto queryDto, HttpServletResponse response) {
        //1. 校验请求参数
        checkExportQueryVo(queryDto);
        //2. 查询款式工序数据
        ModelProcessLibQueryDto libQueryDto = ModelProcessLibQueryDto.builder().eqModelId(queryDto.getModelId()).eqModelColourGroupId(queryDto.getModelColourGroupId()).stage(queryDto.getStage()).build();
        libQueryDto.setSortColumn("+sortNumber,-createTime,-id");
        List<ModelProcessLib> modelProcessLibList = biz.queryList(libQueryDto);
        //3. 拼装数据
        List<ModelProcessLibExportVo> processLibExportVoList = initExportVo(modelProcessLibList, queryDto.getModelId(), queryDto.getModelColourGroupId());
        //4. 表格导出
        ExcelUtil.exportExcel(processLibExportVoList, "款式工序导出", ModelProcessLibExportVo.class, response);
    }

    /**
     * 检查导出的请求对象
     *
     * @param queryDto 查询dto
     */
    private void checkExportQueryVo(ModelProcessLibQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getModelId())) {
            throw new CheckedException("款式主键为空");
        }
        if (StrUtil.isBlank(queryDto.getModelColourGroupId())) {
            throw new CheckedException("款式颜色主键不能为空");
        }
        if (queryDto.getStage() == null) {
            throw new CheckedException("阶段不能为空");
        }
    }


    /**
     * 初始化导出对象
     *
     * @param modelProcessLibList 模型进程库列表
     * @param modelId             型号id
     * @param colorGroupId        颜色组id
     * @return {@link List}<{@link ModelProcessLibExportVo}>
     */
    private List<ModelProcessLibExportVo> initExportVo(List<ModelProcessLib> modelProcessLibList, String modelId, String colorGroupId) {
        List<ModelProcessLibExportVo> returnList = new LinkedList<>();

        if (CollUtil.isNotEmpty(modelProcessLibList)) {
            //1. 获取款式信息
            Model model = modelBiz.queryById(modelId);
            //2. 获取款式颜色信息
            ModelColourGroup modelColourGroup = modelColourGroupBiz.queryById(colorGroupId);
            //3. 返回列表赋值
            returnList = ModelProcessLibMapper.INSTANCE.entityList2ExportList(modelProcessLibList);

            for (ModelProcessLibExportVo exportVo : returnList) {
                exportVo.setStyleClassifyName(model.getStyleClassifyName());
                exportVo.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
                exportVo.setColor(modelColourGroup.getColourDetails());
                exportVo.setStageName(AnalysisStage.getNameByCode(exportVo.getStage().intValue()));
            }
        }

        return returnList;
    }


    @Override
    public Boolean batchAdd(ModelProcessLibAddVo vo) {

        //查询款式色域id
        ModelColourGroup modelColourGroup = modelColourGroupBiz.queryByModel(ModelColourGroupQueryDto.builder().eqModelId(vo.getModelId()).colourDetails(vo.getColourDetails()).build());
        if (Objects.isNull(modelColourGroup)) {
            throw new ServiceException("不存在的颜色");
        }
        vo.setModelColourGroupId(modelColourGroup.getId());

        //校验工序重复
        List<@NotBlank String> processLibIdList = vo.getProcessLibIdList();
        List<ModelProcessLib> modelProcessLibs = biz.queryList(ModelProcessLibQueryDto.builder().eqModelId(vo.getModelId())
                .eqModelColourGroupId(vo.getModelColourGroupId()).processLibIdList(processLibIdList).build());
        if (CollUtil.isNotEmpty(modelProcessLibs)) {
            throw new ServiceException("选择工序有重复");
        }


        Model model = modelBiz.queryById(vo.getModelId());
        if (Objects.isNull(model)) {
            throw new ServiceException("不存在的款号");
        }
        vo.setModelCode(model.getModelCode());


        List<DataProcessLibViewDto> processLibViewDtoList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder().idList(vo.getProcessLibIdList()).build());
        List<ModelProcessLibAddDto> list = processLibViewDtoList.stream().map(i -> this.buildModelProcessLib(i, vo)).toList();
        list.stream().collect(Collectors.groupingBy(ModelProcessLibAddDto::getComponentId)).forEach((componentId, tmpList) -> {
            for (int i = 0; i < tmpList.size(); i++) {
                tmpList.get(i).setSortNum(i + 1);
            }
        });
        //同步款式工序流   修改款式工序流同步的形式，修改为feign调用的形式.
        ProcessFlowSyncAddDto processFlowSyncAddDto = new ProcessFlowSyncAddDto();
        List<ProcessFlowAddDto> processList = new ArrayList<>();
        processFlowSyncAddDto.setModelId(vo.getModelId());
        processFlowSyncAddDto.setArticleNo(modelColourGroup.getColourArticleNo());
        for (DataProcessLibViewDto dataProcessLibViewDto : processLibViewDtoList) {
            ProcessFlowAddDto tmpAdd = new ProcessFlowAddDto();
            tmpAdd.setModelId(vo.getModelId());
            tmpAdd.setModelCode(model.getModelCode());
            tmpAdd.setArticleNo(modelColourGroup.getColourArticleNo());
            tmpAdd.setComponentId(dataProcessLibViewDto.getComponent());
            tmpAdd.setComponentCode(dataProcessLibViewDto.getComponentCode());
            tmpAdd.setComponentName(dataProcessLibViewDto.getComponentName());
            tmpAdd.setProcessId(dataProcessLibViewDto.getId());
            tmpAdd.setProcessName(dataProcessLibViewDto.getProcessName());
            tmpAdd.setStandTime(dataProcessLibViewDto.getStandTime());
            tmpAdd.setWorkshopId(dataProcessLibViewDto.getMachineType());
            tmpAdd.setWorkshopName(dataProcessLibViewDto.getMachineName());
            processList.add(tmpAdd);
        }
        processFlowSyncAddDto.setProcessList(processList);
        processFlowClient.syncProcess(processFlowSyncAddDto);
//        log.info("**************同步款式工序流新增**********begin****************");
//        JSONObject rootObj = new JSONObject();
//        rootObj.put("modelId", vo.getModelId());
//        rootObj.put("articleNo", modelColourGroup.getColourArticleNo());
//        JSONArray processArray = new JSONArray();
//        for (DataProcessLibViewDto dataProcessLibViewDto : processLibViewDtoList) {
//            JSONObject tmpObj = new JSONObject();
//            tmpObj.put("modelId", vo.getModelId());
//            tmpObj.put("modelCode", model.getModelCode());
//            tmpObj.put("articleNo", modelColourGroup.getColourArticleNo());
//            tmpObj.put("componentId", dataProcessLibViewDto.getComponent());
//            tmpObj.put("componentCode", dataProcessLibViewDto.getComponentCode());
//            tmpObj.put("componentName", dataProcessLibViewDto.getComponentName());
//            tmpObj.put("processId", dataProcessLibViewDto.getId());
//            tmpObj.put("processName", dataProcessLibViewDto.getProcessName());
//            tmpObj.put("standTime", dataProcessLibViewDto.getStandTime());
//            tmpObj.put("workshopId", dataProcessLibViewDto.getMachineType());
//            tmpObj.put("workshopName", dataProcessLibViewDto.getMachineTypeName());
//            processArray.add(tmpObj);
//        }
//        rootObj.put("processList", processArray);
//        Map<String, String> headerMap = new HashMap<>();
//        headerMap.put("Content-Type", "application/json");
//        headerMap.put("Authorization", StpUtil.getTokenValue());
//        headerMap.put("Clientid", StpUtil.getLoginIdAsString());
//        log.info("同步款式工序流请求报文:" + rootObj.toJSONString());
//        HttpResponse httpResponse = HttpApiUtil.postBody(hangApiUrl + "/hanger/processFlow/syncProcess", rootObj.toJSONString(), headerMap);
//        log.info("同步款式工序流返回报文:" + httpResponse.body());
//        log.info("**************同步款式工序流********end******************");
        return biz.batchAdd(list);
    }

    /**
     * 删除款式工序
     *
     * @param id id
     * @return {@link Boolean}
     */
    @Override
    public Boolean delete(String id) {
        ModelProcessLib modelProcessLib = biz.queryById(id);

        ModelColourGroup modelColourGroup = modelColourGroupBiz.queryById(modelProcessLib.getModelColourGroupId());

        ProcessFlowDeleteSyncDto deleteSyncDto = new ProcessFlowDeleteSyncDto();
        deleteSyncDto.setModelId(modelProcessLib.getModelId());
        deleteSyncDto.setArticleNo(modelColourGroup.getColourArticleNo());
        deleteSyncDto.setProcessId(modelProcessLib.getProcessLibId());
        processFlowClient.deleteSyncProcess(deleteSyncDto);
//        log.info("**************同步款式工序流删除**********begin****************");
//        JSONObject rootObj = new JSONObject();
//        rootObj.put("modelId", modelProcessLib.getModelId());
//        rootObj.put("articleNo", modelColourGroup.getColourArticleNo());
//        rootObj.put("processId", id);
//        log.info("同步款式工序流请求报文:" + rootObj.toJSONString());
//        Map<String, String> headerMap = new HashMap<>();
//        headerMap.put("Content-Type", "application/json");
//        headerMap.put("Authorization", StpUtil.getTokenValue());
//        headerMap.put("Clientid", StpUtil.getLoginIdAsString());
//        HttpResponse httpResponse = HttpApiUtil.postBody(hangApiUrl + "/hanger/processFlow/deleteSyncProcess", rootObj.toJSONString(), headerMap);
//        log.info("同步款式工序流返回报文:" + httpResponse.body());
//        log.info("**************同步款式工序流********end******************");
        return biz.delete(id);
    }

    /**
     * 更新款式工序库   实现方法
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean update(ModelProcessLibModifyDto modifyDto) {
        DataProcessLibViewDto processLibViewDto = dataProcessLibClient.queryById(modifyDto.getProcessLibId());
        if (processLibViewDto == null) {
            throw new ServiceException("款式工序不存在，请检查");
        }
        modifyDto.setWorkshopId(processLibViewDto.getWorkshop());
        modifyDto.setWorkshopName(processLibViewDto.getWorkshopName());
        modifyDto.setWorkshopCode(processLibViewDto.getWorkshopCode());
        if (CollUtil.isNotEmpty(modifyDto.getBeforeProcessIdList())) {
            modifyDto.setBeforeProcessIdStr(String.join(",", modifyDto.getBeforeProcessIdList()));
        } else {
            modifyDto.setBeforeProcessIdStr("");
        }

        return biz.update(modifyDto);
    }

    /**
     * 通过主键查询款式工序库单个工序的详情    实现方法
     *
     * @param id id
     * @return {@link ModelProcessLibViewDto}
     */
    @Override
    public ModelProcessLibViewDto queryById(String id) {
        ModelProcessLib modelProcessLib = biz.queryById(id);
        if (modelProcessLib == null) {
            return null;
        }
        ModelProcessLibViewDto modelProcessLibViewDto = ModelProcessLibMapper.INSTANCE.entity2ViewDto(modelProcessLib);
        initVoResult(modelProcessLibViewDto);
        return modelProcessLibViewDto;
    }

    /**
     * 拷贝其他款式货号下的工序顺序   实现方法
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean copyOtherModelProcessLib(ModelProcessLibModifyDto modifyDto) {

        //current process lib
        List<ModelProcessLib> modelProcessLibList = biz.queryList(ModelProcessLibQueryDto.builder().eqModelId(modifyDto.getModelId()).eqModelColourGroupId(modifyDto.getModelColourGroupId()).build());
        //copy process lib
        List<ModelProcessLib> copyModelProcessLibList = biz.queryList(ModelProcessLibQueryDto.builder().eqModelId(modifyDto.getCopyModelId()).eqModelColourGroupId(modifyDto.getCopyModelColourGroupId()).build());
        if (CollUtil.isEmpty(modelProcessLibList)) {
            throw new ServiceException("当前款式颜色下无工序");
        }
        if (CollUtil.isEmpty(copyModelProcessLibList)) {
            throw new ServiceException("拷贝的款式颜色下无工序");
        }
        if (ObjectUtil.notEqual(modelProcessLibList.size(), copyModelProcessLibList.size())) {
            throw new ServiceException("两个款式颜色下的工序不相等");
        }
        List<String> modelProcessIdList = modelProcessLibList.stream().map(ModelProcessLib::getProcessLibId).filter(StrUtil::isNotBlank).distinct().toList();
        List<String> copyModelProcessIdList = copyModelProcessLibList.stream().map(ModelProcessLib::getProcessLibId).filter(StrUtil::isNotBlank).distinct().toList();
        Set<String> checkSet = new HashSet<>();
        checkSet.addAll(modelProcessIdList);
        checkSet.addAll(copyModelProcessIdList);
        if (CollUtil.isNotEmpty(checkSet)) {
            if (ObjectUtil.notEqual(checkSet.size(), modelProcessIdList)) {
                throw new ServiceException("两个款式颜色下的工序不相等");
            }
        }
        Map<String, ModelProcessLib> copyProcessLibMap = copyModelProcessLibList.stream().collect(Collectors.toMap(ModelProcessLib::getProcessLibId, Function.identity()));

        for (ModelProcessLib modelProcessLib : modelProcessLibList) {
            ModelProcessLib tmpProcessLib = copyProcessLibMap.get(modelProcessLib.getProcessLibId());
            if (tmpProcessLib != null) {
                modelProcessLib.setSortNum(tmpProcessLib.getSortNum());
                modelProcessLib.setBeforeProcessIdStr(tmpProcessLib.getBeforeProcessIdStr());
                modelProcessLib.setNextProcessId(tmpProcessLib.getNextProcessId());
                modelProcessLib.setLineType(tmpProcessLib.getLineType());
            }
        }

        return biz.updateBatchById(modelProcessLibList);
    }

    @Override
    public PageInfo<ModelProcessLibViewDto> queryPage(ModelProcessLibQueryDto queryModelProcessLibDto) {

        if (StrUtil.isNotBlank(queryModelProcessLibDto.getColourDetails())) {
            ModelColourGroup modelColourGroup = modelColourGroupBiz.queryByModel(ModelColourGroupQueryDto.builder().eqModelId(queryModelProcessLibDto.getModelId()).colourDetails(queryModelProcessLibDto.getColourDetails()).build());
            queryModelProcessLibDto.setEqModelColourGroupId(modelColourGroup.getId());
            queryModelProcessLibDto.setColourDetails(null);
        }

        PageInfo<ModelProcessLibViewDto> info = biz.queryModelProcessLibPage(queryModelProcessLibDto);
        if (Objects.isNull(info)) {
            return null;
        }
//        List<ModelProcessLibViewDto> list = initListResult(info.getList());
        getResult(info.getList());
        return info;
    }

    @Override
    public List<ModelProcessLibViewDto> queryList(ModelProcessLibQueryDto queryModelProcessLibDto) {
        if (StrUtil.isNotBlank(queryModelProcessLibDto.getColourDetails()) || StrUtil.isNotBlank(queryModelProcessLibDto.getArticleNo())) {
            ModelColourGroup modelColourGroup = modelColourGroupBiz.queryByModel(ModelColourGroupQueryDto.builder()
                    .eqModelId(queryModelProcessLibDto.getModelId()).colourArticleNo(queryModelProcessLibDto.getArticleNo())
                    .colourDetails(queryModelProcessLibDto.getColourDetails()).build());
            queryModelProcessLibDto.setEqModelColourGroupId(modelColourGroup.getId());
            queryModelProcessLibDto.setColourDetails(null);
        }

        List<ModelProcessLib> modelProcessLibList = biz.queryList(queryModelProcessLibDto);
        if (CollUtil.isEmpty(modelProcessLibList)) {
            return null;
        }

        List<ModelProcessLibViewDto> modelProcessLibViewDtoList = ModelProcessLibMapper.INSTANCE.entityList2ViewDtoList(modelProcessLibList);
//        List<ModelProcessLibViewDto> list = initListResult(modelProcessLibViewDtos);
        getResult(modelProcessLibViewDtoList);
        return modelProcessLibViewDtoList;
    }

    /**
     * 初始化列表查询结果
     *
     * @param list 列表
     */
    private void getResult(List<ModelProcessLibViewDto> list) {
        if (CollUtil.isNotEmpty(list)) {
            //写入工序等级名称
            List<String> processLevelIdList = list.stream().map(ModelProcessLibViewDto::getProcessLevel).distinct().toList();
            Map<String, DataProcessLevelViewDto> levelMap = new HashMap<>();
            if (CollUtil.isNotEmpty(processLevelIdList)) {
                List<DataProcessLevelViewDto> dataProcessLevelViewDtoList = dataProcessLevelClient.queryList(DataProcessLevelQueryDto.builder().idList(processLevelIdList).build());
                if (CollUtil.isNotEmpty(dataProcessLevelViewDtoList)) {
                    levelMap = dataProcessLevelViewDtoList.stream().collect(Collectors.toMap(DataProcessLevelViewDto::getId, Function.identity()));
                }
            }

            //工序文件列表
            List<String> analysisIdList = list.stream().map(ModelProcessLibViewDto::getModelAnalysisProcessId).filter(StrUtil::isNotBlank).distinct().toList();
            Map<String, List<WorkFile>> fileMap = new HashMap<>();
            if (CollUtil.isNotEmpty(analysisIdList)) {
                List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().linkIdList(analysisIdList).fileNode(WorkFileNode.PROCESS_ANALYSIS.getCode()).build());
                if (CollUtil.isNotEmpty(workFiles)) {
                    fileMap = workFiles.stream().collect(Collectors.groupingBy(WorkFile::getLinkId));
                }
            }

            for (ModelProcessLibViewDto modelProcessLibViewDto : list) {
                //赋值工序等级名称
                if (CollUtil.isNotEmpty(levelMap) && StrUtil.isNotBlank(modelProcessLibViewDto.getProcessLevel())) {
                    DataProcessLevelViewDto dataProcessLevelViewDto = levelMap.get(modelProcessLibViewDto.getProcessLevel());
                    if (dataProcessLevelViewDto != null) {
                        modelProcessLibViewDto.setProcessLevelName(dataProcessLevelViewDto.getName());
                    }
                }
                //赋值图片和视频
                if (CollUtil.isNotEmpty(fileMap) && StrUtil.isNotBlank(modelProcessLibViewDto.getModelAnalysisProcessId())) {
                    List<WorkFile> workFiles = fileMap.get(modelProcessLibViewDto.getModelAnalysisProcessId());
                    if (CollUtil.isNotEmpty(workFiles)) {
                        modelProcessLibViewDto.setImageList(workFiles.stream().filter(i -> i.getFileType().equals(WorkFileType.IMAGE.getCode())).map(WorkFile::getUrl).toList());
                        modelProcessLibViewDto.setVideoList(workFiles.stream().filter(i -> i.getFileType().equals(WorkFileType.VIDEO.getCode())).map(WorkFile::getUrl).toList());
                    }
                }
            }
        }
    }

    /**
     * 款式工序抽屉滑出详情
     *
     * @param modelId 款式id
     * @return 模板详情
     */
    @Override
    public ArrayNode queryModelProcessLibByModelId(String modelId) {

        Model model = modelBiz.queryById(modelId);

        //2、款式色域
        List<ModelColourGroup> colourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(modelId).build());
        if (CollUtil.isEmpty(colourGroupList)) {
            return null;
        }

        //款式图片
        List<String> urlList = new ArrayList<>();
        List<WorkFile> workFileList = workFileBiz.queryList(WorkFileQueryDto.builder().eqFileNode(ProductFileNode.MODEL.getValue()).eqFileType(FileType.IMAGE.getCode()).eqLinkId(modelId).build());
        if (CollUtil.isNotEmpty(workFileList)) {
            urlList = workFileList.stream().map(WorkFile::getUrl).toList();
        }


        //1、查询款式工序
        Map<String, List<ModelProcessLibViewDto>> modelColourGroupIdGroup = new HashMap<>();
        List<ModelProcessLib> modelProcessLibs = biz.queryList(ModelProcessLibQueryDto.builder().eqModelId(modelId).build());
        if (CollUtil.isNotEmpty(modelProcessLibs)) {
            List<ModelProcessLibViewDto> modelProcessLibViewDtos = ModelProcessLibMapper.INSTANCE.entityList2ViewDtoList(modelProcessLibs);
            List<ModelProcessLibViewDto> list = initListResult(modelProcessLibViewDtos);
            //工序分组
            modelColourGroupIdGroup = list.stream().collect(Collectors.groupingBy(ModelProcessLibViewDto::getModelColourGroupId));
        }

        //查询订单 -->  处理对应的订单数量
        Map<String, LongSummaryStatistics> articleNoMap = new HashMap<>();
        List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().styleId(modelId).build());
        if (CollUtil.isNotEmpty(orderDetails)) {
            articleNoMap = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getArticleNo, Collectors.summarizingLong(OrderDetails::getNumber)));
        }

        //返回对象
        ArrayNode result = JsonUtils.createArrayJson();
        int i = 1;
        //3、组装返回数据
        for (ModelColourGroup modelColourGroup : colourGroupList) {

            //组装单个色域信息
            ObjectNode json = getJsonNodes(modelColourGroupIdGroup, modelColourGroup, model, articleNoMap, urlList);
            json.put("key", i);
            i++;
            result.add(json);
        }
        return result;
    }

    /**
     * 创建选择的款式货号模板
     *
     * @param dataJson 查询选择的款式对应的款式工序
     * @return 返回状态
     */
    @Override
    public Boolean selectSaveModelArticleNo(ObjectNode dataJson) {

        boolean selectColourGroupIdBoolean = dataJson.has("selectColourGroupId");
        boolean colourDetailsBoolean = dataJson.has("colourDetails");
        boolean modelIdBoolean = dataJson.has("modelId");
        if (!selectColourGroupIdBoolean || !colourDetailsBoolean || !modelIdBoolean) {
            throw new ServiceException("未传入必填数据:所选款式色域、当前款式、颜色");
        }
        //解析数据
        //字段前端框架问题
        ArrayNode selectColourGroupIds = dataJson.withArray("selectColourGroupId");
        String selectColourGroupId = selectColourGroupIds.get(0).asText();
        String colourDetails = dataJson.get("colourDetails").asText();
        //自身保存的款式id
        String modelId = dataJson.get("modelId").asText();
        Model model = modelBiz.queryById(modelId);
        String modelCode = model.getModelCode();

        if (StrUtil.isBlank(modelId) || StrUtil.isBlank(colourDetails)) {
            throw new ServiceException("款式或颜色没有选择");
        }
        //查询选择款式对应的工序数据
        ModelColourGroup selectModelColourGroup = modelColourGroupBiz.queryByModel(ModelColourGroupQueryDto.builder().colourDetails(colourDetails).id(selectColourGroupId).build());
        if (Objects.isNull(selectModelColourGroup)) {
            throw new ServiceException("选择的款式没有对的这个颜色");
        }
        List<ModelProcessLib> selectModelProcessLibList = biz.queryList(ModelProcessLibQueryDto.builder().eqModelColourGroupId(selectModelColourGroup.getId()).eqModelId(selectModelColourGroup.getModelId()).build());
        if (CollUtil.isEmpty(selectModelProcessLibList)) {
            throw new ServiceException("款式对应的货号颜色没有工序");
        }

        //查询自身款式数据
        Set<String> processLibIdSet = new HashSet<>();
        ModelColourGroup modelColourGroup = modelColourGroupBiz.queryByModel(ModelColourGroupQueryDto.builder().colourDetails(colourDetails).eqModelId(modelId).build());
        List<ModelProcessLib> modelProcessLibList = biz.queryList(ModelProcessLibQueryDto.builder().eqModelColourGroupId(modelColourGroup.getId()).eqModelId(modelId).build());
        if (CollUtil.isNotEmpty(modelProcessLibList)) {
            processLibIdSet = modelProcessLibList.stream().map(ModelProcessLib::getProcessLibId).collect(Collectors.toSet());
        }

        //查自身款号
//        Model model = modelBiz.queryById(modelId);
        List<ModelProcessLibAddDto> libAddDtos = new ArrayList<>();
        for (ModelProcessLib modelProcessLib : selectModelProcessLibList) {
            if (processLibIdSet.contains(modelProcessLib.getProcessLibId())) {
                continue;
            }
            ModelProcessLibAddDto addDto = ModelProcessLibMapper.INSTANCE.entity2AddDto(modelProcessLib);
            addDto.setModelId(modelId);
//            addDto.setModelCode(model.getModelCode());
            addDto.setModelCode(modelCode);
            addDto.setModelColourGroupId(modelColourGroup.getId());
            addDto.setColourDetails(modelColourGroup.getColourDetails());
            libAddDtos.add(addDto);
        }
        if (CollUtil.isEmpty(libAddDtos)) {
            throw new ServiceException("所选款式颜色对应工序全部已存在");
        }
        //同步款式工序流   修改款式工序流同步的形式，修改为feign调用的形式.
        ProcessFlowSyncAddDto processFlowSyncAddDto = new ProcessFlowSyncAddDto();
        List<ProcessFlowAddDto> processList = new ArrayList<>();
        processFlowSyncAddDto.setModelId(modelId);
        processFlowSyncAddDto.setArticleNo(modelColourGroup.getColourArticleNo());
        for (ModelProcessLibAddDto dataProcessLibViewDto : libAddDtos) {
            ProcessFlowAddDto tmpAdd = new ProcessFlowAddDto();
            tmpAdd.setModelId(modelId);
            tmpAdd.setModelCode(model.getModelCode());
            tmpAdd.setArticleNo(modelColourGroup.getColourArticleNo());
            tmpAdd.setComponentId(dataProcessLibViewDto.getComponentId());
            tmpAdd.setComponentCode(dataProcessLibViewDto.getComponentCode());
            tmpAdd.setComponentName(dataProcessLibViewDto.getComponentName());
            tmpAdd.setProcessId(dataProcessLibViewDto.getProcessLibId());
            tmpAdd.setProcessName(dataProcessLibViewDto.getProcessName());
            tmpAdd.setStandTime(dataProcessLibViewDto.getStandTime());
            tmpAdd.setWorkshopId(dataProcessLibViewDto.getMachineType());
            tmpAdd.setWorkshopName(dataProcessLibViewDto.getMachineTypeName());
            processList.add(tmpAdd);
        }
        processFlowSyncAddDto.setProcessList(processList);
        processFlowClient.syncProcess(processFlowSyncAddDto);

        return biz.batchAdd(libAddDtos);
    }

    /**
     * 查询并加载款式工序流
     *
     * @param modelProcessLibQueryDto 模型进程库查询dto
     */
    @Override
    public List<ModelProcessLibShowViewDto> queryProcessLibFlow(ModelProcessLibQueryDto modelProcessLibQueryDto) {

        if (StrUtil.isBlank(modelProcessLibQueryDto.getModelColourGroupId())) {
            throw new ServiceException("色组主键不能为空");
        }
        if (StrUtil.isBlank(modelProcessLibQueryDto.getModelId())) {
            throw new ServiceException("款式主键不能为空");
        }
        List<ModelProcessLib> modelProcessLibs = biz.queryList(modelProcessLibQueryDto);
        if (CollUtil.isEmpty(modelProcessLibs)) {
            return null;
        }
        List<ModelProcessLibViewDto> processLibViewDtoList = ModelProcessLibMapper.INSTANCE.entityList2ViewDtoList(modelProcessLibs);
        return initFlow(processLibViewDtoList);
    }

    /**
     * 款式工序流跨行连线
     * 1.计算终点所在部件之前节点的数量。
     * 2.跨部件连接过来的节点的顺序号需要变更。
     * 3. 计算跨部件连接过来节点有多少的数量。
     * 4. 变更终点以及终点之后相关节点的顺序号
     *
     * @param addDto 添加dto
     */
    @Override
    public List<ModelProcessLibShowViewDto> lineTo(ModelProcessLibLineToAddDto addDto) {
        checkData(addDto);
        //将工序流修改后的前后节点关系维护进模型图中
        //上级节点的规则是(部位主键-工序主键,部位主键-工序主键)

        //线的起点
        ModelProcessLibViewDto beginPointVo = addDto.getBeginPointVo();
        //线的终点
        ModelProcessLibViewDto endPointVo = addDto.getEndPointVo();
        //款式工序流模型
        List<ModelProcessLibShowViewDto> modelList = addDto.getAllLineList();
        for (ModelProcessLibShowViewDto showViewDto : modelList) {
            //维护起始节点的关系
            initStart(showViewDto, beginPointVo, endPointVo);
            //维护终点节点的关系
            initEnd(showViewDto, endPointVo, beginPointVo);
        }
        //维护起点的上下游关系
        beginPointVo.setNextComponentId(endPointVo.getComponentId());
        beginPointVo.setNextProcessId(endPointVo.getProcessLibId());
        //维护终点的上下游关系
        if (StrUtil.isBlank(endPointVo.getBeforeProcessIdStr())) {
            endPointVo.setBeforeProcessIdStr(beginPointVo.getComponentId() + "-" + beginPointVo.getProcessLibId());
        } else {
            endPointVo.setBeforeProcessIdStr(endPointVo.getBeforeProcessIdStr() + "," + beginPointVo.getComponentId() + "-" + beginPointVo.getProcessLibId());
        }

        //获取部件的列表键值对
        Map<String, List<ModelProcessLibViewDto>> componentMap = modelList.stream().collect(Collectors.toMap(i -> i.getComponentVo().getComponentId(), ModelProcessLibShowViewDto::getProcessLibList));

        //起点和终点所有的工序流节点
        List<ModelProcessLibViewDto> beginComponentList;
        List<ModelProcessLibViewDto> endComponentList;
        Map<String, Integer> updateSortNumber = new HashMap<>();
        if (CollUtil.isNotEmpty(componentMap)) {
            //起点所有的部件工序流
            beginComponentList = componentMap.get(beginPointVo.getComponentId());
            //终点所在的部件
            endComponentList = componentMap.get(endPointVo.getComponentId());
            checkData(beginComponentList, endComponentList, beginPointVo);
            //1. 计算终点节点之前的节点个数，子分支顺序号增加的个数和这个节点个数有关
            Integer songAddSortDiff = 0;
            if (StrUtil.isNotBlank(endPointVo.getBeforeProcessIdStr())) {
                if (endPointVo.getBeforeProcessIdStr().contains(",")) {
                    songAddSortDiff = getSongAddSortDiff(endPointVo, beginPointVo, componentMap, songAddSortDiff);
                } else {
                    songAddSortDiff = endComponentList.stream().filter(i -> i.getSortNum() < endPointVo.getSortNum() && i.getSortNum() != 0).mapToInt(ModelProcessLibViewDto::getSortNum).max().orElse(0);
                }
                //2.获取串联过来的部件及关联的部件列表
                List<ModelProcessLibViewDto> addProcessList = new ArrayList<>();
                Integer addNewPoint = 0;
                addProcess(beginComponentList, componentMap, addProcessList);
                if (CollUtil.isNotEmpty(addProcessList)) {
                    for (ModelProcessLibViewDto viewDto : addProcessList) {
                        updateSortNumber.put(viewDto.getId(), viewDto.getSortNum() + songAddSortDiff);
                    }
                    //3.计算串联过来的节点数量
                    addNewPoint = addProcessList.size();
                }
                //3.1 提前将终点的顺序号数量加好。
                updateSortNumber.put(endPointVo.getId(), endPointVo.getSortNum() + addNewPoint);

                //4. 变更终点及终点相关联节点的顺序号。
                addProcessList = new ArrayList<>();
                List<ModelProcessLibViewDto> endProcessList = endComponentList.stream().filter(i -> i.getSortNum() > endPointVo.getSortNum()).toList();
                if (CollUtil.isNotEmpty(endProcessList)) {
                    addProcess(endProcessList, componentMap, addProcessList);
                }
                if (CollUtil.isNotEmpty(addProcessList)) {
                    for (ModelProcessLibViewDto viewDto : addProcessList) {
                        updateSortNumber.put(viewDto.getId(), viewDto.getSortNum() + addNewPoint);
                    }
                }
            }
        }
        changeSortNumber(updateSortNumber, modelList);

        return modelList;
    }

    private static void checkData(List<ModelProcessLibViewDto> beginComponentList, List<ModelProcessLibViewDto> endComponentList, ModelProcessLibViewDto beginPointVo) {
        if (CollUtil.isEmpty(beginComponentList) || CollUtil.isEmpty(endComponentList)) {
            throw new ServiceException("数据异常");
        }

        //判断起点是否为当前部件工序流最大的节点，如果不是，则报错
        ModelProcessLibViewDto modelProcessLibViewDto = beginComponentList.stream().filter(i -> Objects.nonNull(i.getSortNum())).max(Comparator.comparing(ModelProcessLibViewDto::getSortNum)).orElse(null);
        if (modelProcessLibViewDto == null) {
            throw new ServiceException("数据异常");
        }
        if (!StrUtil.equals(beginPointVo.getId(), modelProcessLibViewDto.getId())) {
            throw new ServiceException("当前的起始节点不是部件：" + beginPointVo.getComponentName() + "的最后一个节点。操作失败");
        }
    }

    private static Integer getSongAddSortDiff(ModelProcessLibViewDto endPointVo, ModelProcessLibViewDto beginPointVo, Map<String, List<ModelProcessLibViewDto>> componentMap, Integer songAddSortDiff) {
        //获取所有的上一级节点
        List<String> contentsComponent = new ArrayList<>();
        List<ModelProcessLibViewDto> beforeAllProcess = new ArrayList<>();
        for (String s : endPointVo.getBeforeProcessIdStr().split(",")) {
            String[] split = s.split("-");
            if (!Objects.equals(beginPointVo.getComponentId(), split[0])) {
                contentsComponent.add(split[0]);
            }
        }
        if (CollUtil.isNotEmpty(contentsComponent)) {
            for (String component : contentsComponent) {
                List<ModelProcessLibViewDto> processLibViewDtoList = componentMap.get(component);
                if (Objects.equals(endPointVo.getComponentId(), component)) {
                    processLibViewDtoList = processLibViewDtoList.stream().filter(i -> i.getSortNum() < endPointVo.getSortNum()).toList();
                }
                beforeAllProcess.addAll(processLibViewDtoList);
            }
        }
        if (CollUtil.isNotEmpty(beforeAllProcess)) {
            songAddSortDiff = beforeAllProcess.stream().mapToInt(ModelProcessLibViewDto::getSortNum).max().orElse(0);
        }
        return songAddSortDiff;
    }

    private static void initEnd(ModelProcessLibShowViewDto showViewDto, ModelProcessLibViewDto endPointVo, ModelProcessLibViewDto beginPointVo) {
        if (showViewDto.getComponentId().equals(endPointVo.getComponentId())) {
            if (CollUtil.isNotEmpty(showViewDto.getProcessLibList())) {
                for (ModelProcessLibViewDto modelProcessLibViewDto : showViewDto.getProcessLibList()) {
                    if (endPointVo.getId().equals(modelProcessLibViewDto.getId())) {
                        if (StrUtil.isBlank(modelProcessLibViewDto.getBeforeProcessIdStr())) {
                            modelProcessLibViewDto.setBeforeProcessIdStr(beginPointVo.getComponentId() + "-" + beginPointVo.getProcessLibId());
                        } else {
                            modelProcessLibViewDto.setBeforeProcessIdStr(modelProcessLibViewDto.getBeforeProcessIdStr() + "," + beginPointVo.getComponentId() + "-" + beginPointVo.getProcessLibId());
                        }
                    }
                }
            }
        }
    }

    private static void initStart(ModelProcessLibShowViewDto showViewDto, ModelProcessLibViewDto beginPointVo, ModelProcessLibViewDto endPointVo) {
        if (showViewDto.getComponentId().equals(beginPointVo.getComponentId())) {
            if (CollUtil.isNotEmpty(showViewDto.getProcessLibList())) {
                for (ModelProcessLibViewDto modelProcessLibViewDto : showViewDto.getProcessLibList()) {
                    if (beginPointVo.getId().equals(modelProcessLibViewDto.getId())) {
                        modelProcessLibViewDto.setNextProcessId(endPointVo.getProcessLibId());
                        modelProcessLibViewDto.setNextComponentProcessId(endPointVo.getComponentId());
                    }
                }
            }
        }
    }

    private static void checkData(ModelProcessLibLineToAddDto addDto) {
        if (addDto.getBeginPointVo() == null || addDto.getEndPointVo() == null) {
            throw new ServiceException("连线的起点或者终点为空，数据异常");
        }
        if (CollUtil.isEmpty(addDto.getAllLineList())) {
            throw new ServiceException("款式工序流模型为空，数据异常");
        }
        if (addDto.getBeginPointVo().getSortNum() == null) {
            throw new ServiceException("连线起点的顺序号为空");
        }
    }

    /**
     * 删除连线
     *
     * @param deleteDto 删除dto
     * @return {@link List}<{@link ModelProcessLibShowGetVo}>
     */
    @Override
    public List<ModelProcessLibShowViewDto> deleteLine(ModelProcessLibDeleteLineViewDto deleteDto) {
        if (CollUtil.isEmpty(deleteDto.getLineConnectPointList()) || CollUtil.isEmpty(deleteDto.getAllLineList())) {
            throw new ServiceException("数据异常");
        }
        if (deleteDto.getLineConnectPointList().size() != 2) {
            throw new ServiceException("数据异常");
        }
        //1. 通过关联的两个节点，判断要删除线的起点和终点
        ModelProcessLibViewDto startPoint;
        ModelProcessLibViewDto endPoint;
        List<ModelProcessLibViewDto> lineConnectPointList = deleteDto.getLineConnectPointList();
        Map<String, Integer> updateSortNumber = new HashMap<>();
        List<ModelProcessLibShowViewDto> allLineList = deleteDto.getAllLineList();
        if (lineConnectPointList.get(0).getSortNum() > lineConnectPointList.get(1).getSortNum()) {
            startPoint = lineConnectPointList.get(1);
            endPoint = lineConnectPointList.get(0);
        } else {
            startPoint = lineConnectPointList.get(0);
            endPoint = lineConnectPointList.get(1);
        }
        //2. 款式工序流的图，起点，终点，将关联关系删除。
        //起点置空下级节点
        startPoint.setNextComponentId(null);
        startPoint.setNextProcessId(null);
        startPoint.setNextComponentProcessId(null);
        //终点删除相关上级节点
        if (StrUtil.isNotBlank(endPoint.getBeforeProcessIdStr())) {
            if (endPoint.getBeforeProcessIdStr().contains(",")) {
                ArrayList<String> beforeStr = CollUtil.toList(endPoint.getBeforeProcessIdStr().split(","));
                if (CollUtil.isNotEmpty(beforeStr)) {
                    endPoint.setBeforeProcessIdStr(beforeStr.stream().filter(i -> i.contains(startPoint.getComponentId() + "-" + startPoint.getId())).collect(Collectors.joining(",")));
                }
            }
        }
        //图中对起点和终点进行修改
        for (ModelProcessLibShowViewDto showViewDto : allLineList) {
            handleData(showViewDto, startPoint, endPoint);
        }
        //获取部件的列表键值对
        Map<String, List<ModelProcessLibViewDto>> componentMap = allLineList.stream().collect(Collectors.toMap(i -> i.getComponentVo().getComponentId(), ModelProcessLibShowViewDto::getProcessLibList));
        List<ModelProcessLibViewDto> startLine = componentMap.get(startPoint.getComponentId());
        List<ModelProcessLibViewDto> endLine = componentMap.get(endPoint.getComponentId());
        //3. 确认子流程，以及得到子流程最小的顺序号和1之间的差值，以及得到子流程中所有相关的流程节点数
        Integer diff = 0;
        Integer startIndex = 0;
        List<ModelProcessLibViewDto> addProcessList = new ArrayList<>();
        if (CollUtil.isNotEmpty(startLine)) {
            diff = startLine.stream().mapToInt(ModelProcessLibViewDto::getSortNum).min().orElse(0) - 1;
            addProcess(startLine, componentMap, addProcessList);
            if (CollUtil.isNotEmpty(addProcessList)) {
                startIndex = addProcessList.size();
                for (ModelProcessLibViewDto modelProcessLibViewDto : addProcessList) {
                    updateSortNumber.put(modelProcessLibViewDto.getId(), modelProcessLibViewDto.getSortNum() - diff);
                }
            }
        }
        //4. 起点以及起点后续后续的节点对顺序号进行处理
        if (CollUtil.isNotEmpty(endLine)) {
            handle(endLine, endPoint, componentMap, updateSortNumber, startIndex);
        }
        //5. 更新款式工序流的图
        changeSortNumber(updateSortNumber, allLineList);

        return allLineList;
    }

    private void handle(List<ModelProcessLibViewDto> endLine, ModelProcessLibViewDto endPoint, Map<String, List<ModelProcessLibViewDto>> componentMap, Map<String, Integer> updateSortNumber, Integer startIndex) {
        List<ModelProcessLibViewDto> addProcessList;
        List<ModelProcessLibViewDto> realEndLine = endLine.stream().filter(i -> i.getSortNum() >= endPoint.getSortNum()).toList();
        if (CollUtil.isNotEmpty(realEndLine)) {
            addProcessList = new ArrayList<>();
            addProcess(realEndLine, componentMap, addProcessList);
            if (CollUtil.isNotEmpty(addProcessList)) {
                for (ModelProcessLibViewDto modelProcessLibViewDto : addProcessList) {
                    updateSortNumber.put(modelProcessLibViewDto.getId(), modelProcessLibViewDto.getSortNum() - startIndex);
                }
            }
        }
    }

    private static void handleData(ModelProcessLibShowViewDto showViewDto, ModelProcessLibViewDto startPoint, ModelProcessLibViewDto endPoint) {
        if (CollUtil.isNotEmpty(showViewDto.getProcessLibList())) {
            for (ModelProcessLibViewDto modelProcessLibViewDto : showViewDto.getProcessLibList()) {
                if (modelProcessLibViewDto.getId().equals(startPoint.getId())) {
                    modelProcessLibViewDto.setNextComponentId(null);
                    modelProcessLibViewDto.setNextProcessId(null);
                    modelProcessLibViewDto.setNextComponentProcessId(null);
                }
                if (modelProcessLibViewDto.getId().equals(endPoint.getId())) {
                    modelProcessLibViewDto.setBeforeProcessIdStr(endPoint.getBeforeProcessIdStr());
                }
            }
        }
    }

    @Override
    public JSONArray initSummarySheet(ModelProcessLibQueryDto queryModelProcessLibDto) {
        if (StrUtil.isNotBlank(queryModelProcessLibDto.getColourDetails())) {
            ModelColourGroup modelColourGroup = modelColourGroupBiz.queryByModel(ModelColourGroupQueryDto.builder().eqModelId(queryModelProcessLibDto.getModelId()).colourDetails(queryModelProcessLibDto.getColourDetails()).build());
            queryModelProcessLibDto.setEqModelColourGroupId(modelColourGroup.getId());
            queryModelProcessLibDto.setColourDetails(null);
        }
        List<ModelProcessLib> modelProcessLibList = biz.queryList(queryModelProcessLibDto);
        if (CollUtil.isEmpty(modelProcessLibList)) {
            return null;
        }
        return initResult(modelProcessLibList);
    }


    private JSONArray initResult(List<ModelProcessLib> modelProcessLibList) {
        JSONArray ja = new JSONArray();
        ModelProcessLib modelProcessLib = modelProcessLibList.iterator().next();
        Map<String, List<ModelProcessLib>> groupByWorkshopProcessMap = modelProcessLibList.stream().collect(Collectors.groupingBy(ModelProcessLib::getWorkshopId));
        JSONObject jb = new JSONObject();
        jb.put("key", "1");
        jb.put("nameOne", "阶段");
        jb.put("borrow", modelProcessLib.getStage() == null ? "" : AnalysisStage.getNameByCode(modelProcessLib.getStage().intValue()));
        jb.put("nameTwo", "工序数量");
        jb.put("repayment", modelProcessLibList.size());
        ja.add(jb);
        JSONObject jb2 = new JSONObject();
        jb2.put("key", "2");
        jb2.put("nameOne", "更新人");
        jb2.put("borrow", modelProcessLib.getCreateName());
        jb2.put("nameTwo", "更新时间");
        jb2.put("repayment", modelProcessLib.getCreateTime());
        ja.add(jb2);

        AtomicInteger key = new AtomicInteger(3);
        groupByWorkshopProcessMap.forEach((k, v) -> {
            ModelProcessLib processLib = v.iterator().next();
            JSONObject jb3 = new JSONObject();
            jb3.put("key", key);
            jb3.put("nameOne", processLib.getWorkshopName() + "工时");
            jb3.put("borrow", v.stream().map(ModelProcessLib::getStandTime).filter(Objects::nonNull).mapToInt(i -> i).sum());
            jb3.put("nameTwo", processLib.getWorkshopName() + "工价");
            jb3.put("repayment", v.stream().map(ModelProcessLib::getWages).filter(Objects::nonNull).reduce(BigDecimal.ZERO, ((a, b) -> a.add(b))));
            ja.add(jb3);
            key.addAndGet(1);
        });
        JSONObject jb4 = new JSONObject();
        jb4.put("key", key);
        jb4.put("nameOne", "总工时");
        jb4.put("borrow", modelProcessLibList.stream().map(ModelProcessLib::getStandTime).filter(Objects::nonNull).mapToInt(i -> i).sum());
        jb4.put("nameTwo", "总工价");
        jb4.put("repayment", modelProcessLibList.stream().map(ModelProcessLib::getWages).filter(Objects::nonNull).reduce(BigDecimal.ZERO, ((a, b) -> a.add(b))));
        ja.add(jb4);
        return ja;
    }


    /**
     * 修改排序
     *
     * @param updateSortNumber 更新排序编号
     * @param allLineList      所有行列表
     */
    private void changeSortNumber(Map<String, Integer> updateSortNumber, List<ModelProcessLibShowViewDto> allLineList) {
        if (CollUtil.isNotEmpty(updateSortNumber)) {
            for (ModelProcessLibShowViewDto showViewDto : allLineList) {
                if (CollUtil.isNotEmpty(showViewDto.getProcessLibList())) {
                    for (ModelProcessLibViewDto modelProcessLibViewDto : showViewDto.getProcessLibList()) {
                        Integer sortNumber = updateSortNumber.get(modelProcessLibViewDto.getId());
                        if (sortNumber != null) {
                            modelProcessLibViewDto.setSortNum(sortNumber);
                        }
                    }
                }
            }
        }
    }

    /**
     * 整理并统计需要需改顺序号的节点
     *
     * @param startPointProcessList 起点流程列表
     * @param componentMap          组件映射
     * @param addProcessList        添加进程列表
     */
    private void addProcess(List<ModelProcessLibViewDto> startPointProcessList, Map<String, List<ModelProcessLibViewDto>> componentMap, List<ModelProcessLibViewDto> addProcessList) {
        if (CollUtil.isNotEmpty(startPointProcessList)) {
            //首先将起点所在部件的工序流加入要修改顺序号的列表中
            addProcessList.addAll(startPointProcessList);
            //当前主线的部件ID
            String componentId = startPointProcessList.get(0).getComponentId();
            List<ModelProcessLibViewDto> linePointList = startPointProcessList.stream().filter(i -> i.getBeforeProcessIdStr().contains(",")).toList();
            if (CollUtil.isNotEmpty(linePointList)) {
                for (ModelProcessLibViewDto modelProcessLibViewDto : linePointList) {
                    if (StrUtil.isNotBlank(modelProcessLibViewDto.getBeforeProcessIdStr())) {
                        String[] split = modelProcessLibViewDto.getBeforeProcessIdStr().split(",");
                        if (ArrayUtil.isNotEmpty(split)) {
                            for (String componentAndProcessLib : split) {
                                String[] tmpSplit = componentAndProcessLib.split("-");
                                if (ArrayUtil.isNotEmpty(tmpSplit)) {
                                    if (!tmpSplit[0].equals(componentId)) {
                                        List<ModelProcessLibViewDto> processLibViewDtoList = componentMap.get(tmpSplit[0]);
                                        if (CollUtil.isNotEmpty(processLibViewDtoList)) {
                                            addProcess(processLibViewDtoList, componentMap, addProcessList);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /**
     * 初始化工序流
     *
     * @param processLibViewDtoList 进程库视图dto列表
     * @return {@link List}<{@link ModelProcessLibShowViewDto}>
     */
    private List<ModelProcessLibShowViewDto> initFlow(List<ModelProcessLibViewDto> processLibViewDtoList) {
        List<ModelProcessLibShowViewDto> returnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(processLibViewDtoList)) {

            Map<String, String> processLibMap = processLibViewDtoList.stream().collect(Collectors.toMap(ModelProcessLibViewDto::getId, ModelProcessLibViewDto::getComponentId));
            Map<String, List<ModelProcessLibViewDto>> componentIdMap = processLibViewDtoList.stream().collect(Collectors.groupingBy(ModelProcessLibViewDto::getComponentId));
            componentIdMap.forEach((componentId, processLibList) -> {
                ModelProcessLibShowViewDto showViewDto = new ModelProcessLibShowViewDto();
                showViewDto.setComponentId(componentId);
                ModelProcessLibComponentViewDto componentViewDto = new ModelProcessLibComponentViewDto();
                componentViewDto.setComponentId(componentId);
                if (CollUtil.isNotEmpty(processLibList)) {
                    String componentCode = processLibList.stream().map(ModelProcessLibViewDto::getComponentCode).findFirst().orElse(null);
                    String componentName = processLibList.stream().map(ModelProcessLibViewDto::getComponentName).findFirst().orElse(null);
                    showViewDto.setComponentCode(componentCode);
                    showViewDto.setComponentName(componentName);
                    componentViewDto.setComponentCode(componentCode);
                    componentViewDto.setComponentName(componentName);
                }
                showViewDto.setComponentVo(componentViewDto);
                if (CollUtil.isNotEmpty(processLibMap)) {
                    for (ModelProcessLibViewDto modelProcessLibViewDto : processLibList) {
                        modelProcessLibViewDto.setNextComponentId(processLibMap.get(modelProcessLibViewDto.getProcessLibId()));
                    }
                }
                showViewDto.setProcessLibList(processLibList);
                returnList.add(showViewDto);
            });
        }
        return returnList;
    }


    /**
     * 组装单个色域信息
     *
     * @param modelColourGroupIdGroup 款式色域信息
     * @param modelColourGroup        工序按照色域分组
     * @return
     */
    private ObjectNode getJsonNodes(Map<String, List<ModelProcessLibViewDto>> modelColourGroupIdGroup, ModelColourGroup modelColourGroup, Model model, Map<String, LongSummaryStatistics> articleNoMap, List<String> urlList) {
        //色域对应的工序、货号
        ObjectNode json = JsonUtils.createJson();
        //1-颜色
        json.put("colourDetails", modelColourGroup.getColourDetails());

        //2-工序归类
        ObjectNode produceViewJson = JsonUtils.createJson();
        //货号
        produceViewJson.put("articleNo", modelColourGroup.getColourArticleNo());
        //创建日期
        produceViewJson.put("createTime", DateUtil.formatLocalDateTime(modelColourGroup.getCreateTime()));
        //品牌
        produceViewJson.put("brandName", model.getBrandName());
        //订单数
        LongSummaryStatistics longSummaryStatistics = articleNoMap.get(modelColourGroup.getColourArticleNo());
        if (Objects.nonNull(longSummaryStatistics)) {
            produceViewJson.put("orderNum", longSummaryStatistics.getSum());
        }
        //生产组别
        produceViewJson.put("produceGroup", "");
        //成本分析员
        produceViewJson.put("costAnalyst", "");
        //裁剪工价
        produceViewJson.put("wages1", "0");
        //车缝工价
        produceViewJson.put("wages2", "0");
        //包装工价
        produceViewJson.put("wages3", "0");
        //总工价
        produceViewJson.put("wagesTotal", "0");


        //3-工序表格组装
        ArrayNode libAssembleArrayNode = JsonUtils.createArrayJson();

        if (CollUtil.isNotEmpty(modelColourGroupIdGroup)) {

            List<ModelProcessLibViewDto> modelProcessLibList = modelColourGroupIdGroup.get(modelColourGroup.getId());
            if (CollUtil.isNotEmpty(modelProcessLibList)) {
                Map<String, List<ModelProcessLibViewDto>> workShopGroup = modelProcessLibList.stream().collect(Collectors.groupingBy(ModelProcessLibViewDto::getWorkshopCode));

                //裁剪
                BigDecimal cjwages = BigDecimal.ZERO;
                List<ModelProcessLibViewDto> cj = workShopGroup.get(ModelProcessLibWorkShopEnum.CROPPING.getName());
                if (CollUtil.isNotEmpty(cj)) {
                    cjwages = cj.stream()
                            .map(ModelProcessLibViewDto::getWages)
                            .filter(Objects::nonNull)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    produceViewJson.put("wages1", cjwages);
                }

                //车缝
                BigDecimal cfwages = BigDecimal.ZERO;
                List<ModelProcessLibViewDto> cf = workShopGroup.get(ModelProcessLibWorkShopEnum.SEWING.getName());
                if (CollUtil.isNotEmpty(cj)) {
                    cfwages = cf.stream()
                            .map(ModelProcessLibViewDto::getWages)
                            .filter(Objects::nonNull)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    produceViewJson.put("wages2", cfwages);
                }

                //包装
                BigDecimal bzages = BigDecimal.ZERO;
                List<ModelProcessLibViewDto> bz = workShopGroup.get(ModelProcessLibWorkShopEnum.PACKAGE.getName());
                if (CollUtil.isNotEmpty(cj)) {
                    bzages = bz.stream()
                            .map(ModelProcessLibViewDto::getWages)
                            .filter(Objects::nonNull)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    produceViewJson.put("wages3", bzages);
                }

                BigDecimal wagesTotal = cjwages.add(cfwages).add(bzages);
                produceViewJson.put("wagesTotal", wagesTotal);


                //对应货号下面工序按照部位分组
                Map<String, List<ModelProcessLibViewDto>> libComponentNameAndCodeMap = modelProcessLibList
                        .stream()
                        .collect(Collectors.groupingBy(g -> CommonStringUtils.defaultString(g.getComponentName()) + "-" + CommonStringUtils.defaultString(g.getComponentCode())));

                for (Map.Entry<String, List<ModelProcessLibViewDto>> entry : libComponentNameAndCodeMap.entrySet()) {
                    String libComponentNameAndCode = entry.getKey();
                    List<ModelProcessLibViewDto> processLibList = entry.getValue();

                    //工序、部位列表
                    ObjectNode componentGroupJson = JsonUtils.createJson();
                    componentGroupJson.put("componentNameAndCode", libComponentNameAndCode);

                    //工序列表数据映射组装
                    ArrayNode arrayNode = getprocessJsonNodeList(processLibList);
                    componentGroupJson.putPOJO("children", arrayNode);

                    libAssembleArrayNode.add(componentGroupJson);
                }
            }
        }


        //货号表单介绍
        json.putPOJO("produceView", produceViewJson);
        //工序列表
        json.putPOJO("libAssembleNode", libAssembleArrayNode);

        //工序查看图片
        json.putPOJO("imgUrlList", urlList);

        return json;
    }

    /**
     * 工序列表数据映射组装
     *
     * @param processLibList
     * @return
     */
    private ArrayNode getprocessJsonNodeList(List<ModelProcessLibViewDto> processLibList) {
        ArrayNode arrayNode = JsonUtils.createArrayJson();
        for (ModelProcessLibViewDto modelProcessLibViewDto : processLibList) {
            ObjectNode dataSourceJson = JsonUtils.createJson();
            //工序代码
            dataSourceJson.put("processCode", modelProcessLibViewDto.getProcessCode());
            //工序名称
            dataSourceJson.put("processName", modelProcessLibViewDto.getProcessName());
            //机种
            dataSourceJson.put("machineType", modelProcessLibViewDto.getMachineType());
            //工段
            dataSourceJson.put("workshopId", modelProcessLibViewDto.getWorkshopId());
            //工段
            dataSourceJson.put("workshopCode", modelProcessLibViewDto.getWorkshopCode());
            //工段
            dataSourceJson.put("workshopName", modelProcessLibViewDto.getWorkshopName());
            //分析时间
            dataSourceJson.put("analysisTime", modelProcessLibViewDto.getAnalysisTime());
            //宽放
            dataSourceJson.put("widthSite", modelProcessLibViewDto.getWidthSite());
            //工序等级
            dataSourceJson.put("processLevel", modelProcessLibViewDto.getProcessLevel());
            //难易系数
            dataSourceJson.put("difficultyLevel", modelProcessLibViewDto.getDifficultyLevel());
            //标准时间
            dataSourceJson.put("standTime", modelProcessLibViewDto.getStandTime());
            //图片列表
            dataSourceJson.putPOJO("imageList", modelProcessLibViewDto.getImageList());
            //视频列表
            dataSourceJson.putPOJO("videoList", modelProcessLibViewDto.getVideoList());
            arrayNode.add(dataSourceJson);
        }
        return arrayNode;
    }

    private List<ModelProcessLibViewDto> initListResult(List<ModelProcessLibViewDto> viewDtoList) {

        Map<String, List<ModelProcessLibViewDto>> libViewDtoGroup = viewDtoList.stream()
                .collect(Collectors.groupingBy(ModelProcessLibViewDto::getProcessLibId));


        //取出工序的详细数据
        List<DataProcessLibViewDto> processLibViewDtoList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder()
                .idList(viewDtoList.stream().map(ModelProcessLibViewDto::getProcessLibId).distinct().toList()).build());

        if (CollUtil.isEmpty(processLibViewDtoList)) {
            return viewDtoList;
        }

        //重新组装要返回的数据
        List<ModelProcessLibViewDto> viewDtos = new ArrayList<>();
        processLibViewDtoList.forEach(m -> {
            List<ModelProcessLibViewDto> processLibViewDtos = libViewDtoGroup.get(m.getId());
            for (ModelProcessLibViewDto processLibViewDto : processLibViewDtos) {
                ModelProcessLibViewDto libViewDto = ModelProcessLibViewDto.builder().build();
                BeanUtils.copyProperties(m, libViewDto);
                libViewDto.setModelId("");
                libViewDto.setProcessLibId(m.getId());
                libViewDto.setProcessCode(m.getProcessCode());
                libViewDto.setProcessName(m.getProcessName());
                libViewDto.setStyleTypeName(m.getStyleTypeName());
                libViewDto.setModelId(processLibViewDto.getModelId());
                libViewDto.setId(processLibViewDto.getId());
                libViewDto.setComponentId(processLibViewDto.getComponentId());
                libViewDto.setWidthSite(processLibViewDto.getWidthSite());
                libViewDto.setAnalysisTime(processLibViewDto.getAnalysisTime());
                libViewDto.setWages(processLibViewDto.getWages());
                libViewDto.setModelColourGroupId(processLibViewDto.getModelColourGroupId());
                libViewDto.setColourDetails(processLibViewDto.getColourDetails());
                libViewDto.setWorkshopId(m.getWorkshop());
                libViewDto.setWorkshopName(m.getWorkshopName());
                libViewDto.setWorkshopCode(m.getWorkshopCode());
                libViewDto.setFlowingWaterTime(processLibViewDto.getFlowingWaterTime());
                libViewDto.setMachineTypeName(m.getMachineName());
                libViewDto.setStage(processLibViewDto.getStage());
                viewDtos.add(libViewDto);
            }

        });
        return viewDtos;
    }

    private ModelProcessLibAddDto buildModelProcessLib(DataProcessLibViewDto viewDto, ModelProcessLibAddVo vo) {
        ModelProcessLibAddDto addDto = new ModelProcessLibAddDto();
        addDto.setModelId(vo.getModelId());
        addDto.setModelCode(vo.getModelCode());
        addDto.setModelColourGroupId(vo.getModelColourGroupId());
        addDto.setColourDetails(vo.getColourDetails());
        addDto.setComponentId(viewDto.getComponent());
        addDto.setComponentCode(viewDto.getComponentCode());
        addDto.setComponentName(viewDto.getComponentName());
        addDto.setProcessLibId(viewDto.getId());
        addDto.setProcessCode(viewDto.getProcessCode());
        addDto.setProcessName(viewDto.getProcessName());
        addDto.setWorkshopId(viewDto.getWorkshop());
        addDto.setWorkshopCode(viewDto.getWorkshopCode());
        addDto.setWorkshopName(viewDto.getWorkshopName());
        addDto.setWidthSite(viewDto.getWidthSite());
        addDto.setAnalysisTime(viewDto.getAnalysisTime());
        if (viewDto.getAnalysisTime() != null) {

            BigDecimal flowingWaterTime = BigDecimal.valueOf(viewDto.getAnalysisTime()).multiply(BigDecimal.valueOf(0.7)).setScale(2, RoundingMode.HALF_UP);

            addDto.setFlowingWaterTime(flowingWaterTime);
        }
        addDto.setWages(viewDto.getWages());
        return addDto;
    }


    /**
     * 初始化对象查询结果
     *
     * @param viewDto 模型进程库视图dto
     */
    private void initVoResult(ModelProcessLibViewDto viewDto) {
        if (viewDto != null) {
            if (StrUtil.isNotBlank(viewDto.getBeforeProcessIdStr())) {
                if (viewDto.getBeforeProcessIdStr().contains(",")) {
                    viewDto.setBeforeProcessIdList(Arrays.stream(viewDto.getBeforeProcessIdStr().split(",")).toList());
                } else {
                    viewDto.setBeforeProcessIdList(CollUtil.toList(viewDto.getBeforeProcessIdStr()));
                }
            }
        }
    }
}
