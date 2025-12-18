package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.pdm.PdmModelDetailSizeType;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.dto.add.*;
import com.cnatii.mom.common.pdm.dto.modify.ModelDetailSizeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.client.ProductModelSizeClient;
import com.cnatii.mom.common.product.dto.modify.ModelColourGroupModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.third.client.ThirdEScmClient;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmModelDetailSizeDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmQueryDetailSizeDto;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.service.ModelDetailSizeService;
import com.cnatii.mom.pdm.service.ModelDevelopOrderGroupService;
import com.cnatii.mom.pdm.vo.query.ModelDetailSizeQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式细码表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@Service
public class ModelDetailSizeServiceImpl implements ModelDetailSizeService {

    @Resource
    private ModelDetailSizeBiz biz;
    @Resource
    private ProductModelSizeClient productModelSizeClient;
    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;

    @Resource
    private ModelConfirmBiz modelConfirmBiz;
//    private final ModelBarcodeBiz barcodeBiz;
//    private final ModelDetailBarcodeBiz detailBarcodeBiz;
    @Resource
    private ProductModelClient modelClient;

    @Resource
    private ModelBarcodeBiz modelBarcodeBiz;

    @Resource
    private ModelDetailBarcodeBiz modelDetailBarcodeBiz;

    @Resource
    private ModelSamplingTaskBiz modelSamplingTaskBiz;

    @Resource
    private ModelDevelopOrderGroupBiz modelDevelopOrderGroupBiz;
    @Resource
    private ModelDetailSizeBiz modelDetailSizeBiz;

    @Resource
    private ThirdEScmClient thirdEScmClient;

    @Resource
    private ModelDevelopOrderGroupService modelDevelopOrderGroupService;


    /**
     * 查询款式细码比表数据
     * @param queryModelDetailSizeVo
     * @return
     */
    @Override
    public RestResult<ObjectNode> queryDetailSize(ModelDetailSizeQueryVo queryModelDetailSizeVo) {

        if (StrUtil.isEmpty(queryModelDetailSizeVo.getModelId())){
            return null;
        }
        //尺码数据
        List<ModelSizeViewDto> modelSizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(queryModelDetailSizeVo.getModelId()).build());

        //货号数据
        List<ModelColourGroupViewDto> colourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelId(queryModelDetailSizeVo.getModelId()).build());

        //查询确认人信息
        List<TotalVO> totalList = new ArrayList<>(1);
        ModelConfirmQueryDto confirmQueryDto = ModelConfirmQueryDto.builder().modelId(queryModelDetailSizeVo.getModelId()).build();
        confirmQueryDto.setSortColumn("-CreateTime");
        ModelConfirm modelConfirm = modelConfirmBiz.queryByModel(confirmQueryDto);
        if (ObjectUtil.isNotEmpty(modelConfirm)){
            totalList.add(TotalVO.builder().title(modelConfirm.getCreateName()).number(CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, modelConfirm.getCreateTime())).build());
        }



        //组装确认按钮数据
        List<ObjectNode> buttonsConfigArray = new ArrayList<>(1);
        ObjectNode buttonsConfig = JsonUtils.createJson();
        buttonsConfigArray.add(buttonsConfig);
        buttonsConfig.put("title","确认");
        buttonsConfig.put("url","/pdm/model-detail-size/saveOrUpdate");
        buttonsConfig.put("funType","page_confirm");
        buttonsConfig.put("needSearchValues",true);
        ObjectNode modalConfig = JsonUtils.createJson();
        modalConfig.put("title","确认");
        buttonsConfig.putPOJO("modalConfig",modalConfig);

        List<ObjectNode> columnsArray = getColumnsArray(modelSizeViewDtos, modalConfig);

        List<ObjectNode> dataSourceArray = getDataSourceArray(queryModelDetailSizeVo, colourGroupViewDtos, modelSizeViewDtos,false);


        //返回数据组装
        ObjectNode tableConfig = JsonUtils.createJson();
        tableConfig.putPOJO("columns",columnsArray);
        tableConfig.putPOJO("dataSource",dataSourceArray);
        tableConfig.put("modelId",queryModelDetailSizeVo.getModelId());
        tableConfig.put("isHideOperation",true);
        tableConfig.put("isHideOperation",true);

        //返回数据
        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("buttonsConfig",buttonsConfigArray);
        returnNode.putPOJO("tableConfig",tableConfig);


        return RestResult.success(returnNode,null,totalList);
    }



    /**
     * 同安-查询款式任务细码表数据
     * @param queryModelDetailSizeVo 模型细节尺寸查询vo
     * @return
     */
    @Override
    public RestResult<ObjectNode> taQueryDetailSizeByTaskId(ModelDetailSizeQueryVo queryModelDetailSizeVo) {

        //校验款式数据
        if (StrUtil.isBlank(queryModelDetailSizeVo.getModelId())){
            throw new ServiceException("缺少款式条件:modelId");
        }
        //尺码数据
        List<ModelSizeViewDto> modelSizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(queryModelDetailSizeVo.getModelId()).build());

        //货号数据
        List<ModelColourGroupViewDto> colourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelId(queryModelDetailSizeVo.getModelId()).build());

        List<ObjectNode> columnsArray = getColumnsArray(modelSizeViewDtos, null);

        List<ObjectNode> dataSourceArray = getDataSourceArray(queryModelDetailSizeVo, colourGroupViewDtos, modelSizeViewDtos,false);

        //返回数据组装
        ObjectNode tableConfig = JsonUtils.createJson();
        tableConfig.putPOJO("columns",columnsArray);
        tableConfig.putPOJO("dataSource",dataSourceArray);
        tableConfig.put("modelId",queryModelDetailSizeVo.getModelId());
        tableConfig.put("isHideOperation",true);
        tableConfig.put("isHideOperation",true);

        //返回数据
        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("buttonsConfig",null);
        returnNode.putPOJO("tableConfig",tableConfig);


        return RestResult.success(returnNode);
    }

    /**
     * 查询款式细码表模板
     *
     * @param queryModelDetailSizeVo 查询模型详情尺寸签证官
     * @return {@link RestResult<ObjectNode> }
     */
    @Override
    public RestResult<ObjectNode> queryDetailSizeTemplate(ModelDetailSizeQueryVo queryModelDetailSizeVo) {
        if (StrUtil.isBlank(queryModelDetailSizeVo.getModelId())){
            throw new ServiceException("缺少款式条件");
        }

        //尺码数据
        List<ModelSizeViewDto> modelSizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(queryModelDetailSizeVo.getModelId()).build());

        //货号数据
        List<ModelColourGroupViewDto> colourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelId(queryModelDetailSizeVo.getModelId()).build());

        List<ObjectNode> columnsArray = getColumnsArray(modelSizeViewDtos, null);

        List<ObjectNode> dataSourceArray = getDataSourceArray(queryModelDetailSizeVo, colourGroupViewDtos, modelSizeViewDtos,true);

        //返回数据组装
        ObjectNode tableConfig = JsonUtils.createJson();
        tableConfig.putPOJO("columns",columnsArray);
        tableConfig.putPOJO("dataSource",dataSourceArray);
        tableConfig.put("modelId",queryModelDetailSizeVo.getModelId());
        tableConfig.put("isHideOperation",true);
        tableConfig.put("isHideOperation",true);
        //返回模板数据
        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("tableConfig",tableConfig);
        return RestResult.success(returnNode);
    }

    /**
     * 同步款式细码表数据
     *
     * @param queryModelDetailSizeVo 模型详情尺寸签证官
     * @return {@link RestResult<String> }
     */
    @Override
//    @Transactional(rollbackFor = Exception.class)
    public Boolean syncDetailSize(ModelDetailSizeQueryVo queryModelDetailSizeVo) {

        //查询任务
        List<String> taskIdList = new ArrayList<>();

        if (CollUtil.isNotEmpty(queryModelDetailSizeVo.getSampleingTaskIdList())){
            taskIdList = queryModelDetailSizeVo.getSampleingTaskIdList();
        }else {
            //校验行idList
            if (CollUtil.isEmpty(queryModelDetailSizeVo.getIdList())){
                throw new ServiceException("列表字段必填:idList");
            }

            //查询任务货号数据过滤任务
            //因为是从订单细码行数据过来的，这里的idLList 查询订单细码数据
            List<ModelDevelopOrderGroup> developOrderGroups = modelDevelopOrderGroupBiz.queryList(ModelDevelopOrderGroupQueryDto.builder().idList(queryModelDetailSizeVo.getIdList()).build());
            if (CollUtil.isEmpty(developOrderGroups)){
                throw new ServiceException("查询不到订单细码任务数据");
            }
            long confirmCount = developOrderGroups.stream().filter(ModelDevelopOrderGroup::getConfirmStatus).count();
            if (confirmCount > 0){
                throw new ServiceException("已确认的状态不可同步");
            }
            taskIdList = developOrderGroups.stream().map(ModelDevelopOrderGroup::getSampleingTaskId).distinct().toList();
        }

        for (String taskId : taskIdList) {
            ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(taskId);
            if (Objects.isNull(modelSamplingTask)) {
                log.error("更新细码,找不到任务数据,taskId:queryById:{}", taskId);

                modelSamplingTask = modelSamplingTaskBiz.queryByModel(ModelSamplingTaskQueryDto.builder().id(taskId).build());
                if (Objects.isNull(modelSamplingTask)){
                    log.error("更新细码,找不到任务数据,taskId:queryByModel:{}", taskId);
                    continue;
                }
            }
            if (modelSamplingTask.getFrequency() != null && modelSamplingTask.getFrequency() > 1) {
                continue;
            }
            ModelViewDto modelViewDto = modelClient.queryById(modelSamplingTask.getModelId());

            //查询样衣细码数据，删除历史
            List<ModelDetailSize> modelDetailSizes = biz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskId(modelSamplingTask.getId()).modelId(modelSamplingTask.getModelId()).build());
            if (CollUtil.isNotEmpty(modelDetailSizes)) {
                biz.removeBatchByIds(modelDetailSizes);
            }

            syncDetailSizeByTask(modelViewDto,modelSamplingTask);
        }
        return true;
    }


    /**
     * 这里拆分方法只弄部分的方法代码，是因为如果从款式那边同步过来，这里就查询不到，就很奇怪，只能区分一下了
     * 根据任务同步款式细码表数据
     * @param modelSamplingTask
     */
    @Override
    public void syncDetailSizeByTask(ModelViewDto modelViewDto,ModelSamplingTask modelSamplingTask) {
//        //查询样衣细码数据，删除历史
//        List<ModelDetailSize> modelDetailSizes = biz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskId(modelSamplingTask.getId()).modelId(modelSamplingTask.getModelId()).build());
//        if (CollUtil.isNotEmpty(modelDetailSizes)) {
//            biz.removeBatchByIds(modelDetailSizes);
//        }

        //查询escm的款式细码表数据
        ThirdEScmQueryDetailSizeDto detailSizeDto = ThirdEScmQueryDetailSizeDto.builder()
                .Brand(modelViewDto.getBrandName())
                .Season(modelViewDto.getQuarterDictionaryDetailName())
                .Stage(modelViewDto.getStageDictionaryDetailName())
                .StyleNo(modelViewDto.getModelCode())
                .build();

        List<ModelDetailSizeAddDto> detailSizeAddDtos = new ArrayList<>();

        List<ThirdEScmModelDetailSizeDto> modelDetailSizeList = thirdEScmClient.getModelDetailSize(detailSizeDto);
        if (CollUtil.isNotEmpty(modelDetailSizeList)) {

            //查询货号
            List<ModelColourGroupViewDto> colourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelId(modelSamplingTask.getModelId()).build());
            Map<String, String> articleNoIdMap = colourGroupViewDtos.stream().collect(Collectors.toMap(ModelColourGroupViewDto::getColourArticleNo, ModelColourGroupViewDto::getId, (k1, k2) -> k2));

            //查询订单细码
            Map<String, ModelDevelopOrderGroup> developOrderGroupMap;
            List<ModelDevelopOrderGroup> developOrderGroups = modelDevelopOrderGroupBiz.queryList(ModelDevelopOrderGroupQueryDto.builder().sampleingTaskId(modelSamplingTask.getId()).build());
            if (CollUtil.isNotEmpty(developOrderGroups)){
                developOrderGroupMap = developOrderGroups.stream().collect(Collectors.toMap(ModelDevelopOrderGroup::getArticleNo, Function.identity(), (k1, k2) -> k2));
            }else {
                developOrderGroupMap = new HashMap<>();
            }

            //遍历请求的数据
            modelDetailSizeList.forEach(modelDetailSize -> {

                ModelDetailSizeAddDto detailSizeAddDto = ModelDetailSizeAddDto
                        .builder()
                        .modelId(modelViewDto.getId())
                        .modelCode(modelViewDto.getModelCode())
                        .colorGroupId(articleNoIdMap.get(modelDetailSize.getArticleNo()))
                        .articleNo(modelDetailSize.getArticleNo())
                        .colorName(modelDetailSize.getColorName())
                        .sampleingTaskId(modelSamplingTask.getId())
                        .build();


                HashMap<String, List<ModelDetailSizeAddDto>> sizeAddDtoHashMap = getStringModelDetailSizeAddDtoHashMap(modelSamplingTask, modelDetailSize, detailSizeAddDto);

                handleDetailSizeAddDtos(modelViewDto, modelDetailSize, detailSizeAddDto, detailSizeAddDtos, sizeAddDtoHashMap);

                //更新备注
                ModelDevelopOrderGroup developOrderGroup = developOrderGroupMap.get(modelDetailSize.getArticleNo());
                if (developOrderGroup != null){
                    developOrderGroup.setMemo(modelDetailSize.getSizeNum());
                }
            });

            //新增订单细码
            if (CollUtil.isNotEmpty(detailSizeAddDtos)) {

                //同步过来的数据可能会出现重复数据
                Map<String, ModelDetailSizeAddDto> detailSizeAddDtoMap = detailSizeAddDtos.stream()
                        .peek(p -> {
                            p.setSampleingTaskId(StringUtils.defaultString(p.getSampleingTaskId()));
                            p.setArticleNo(StringUtils.defaultString(p.getArticleNo()));
                            p.setMeasure(StringUtils.defaultString(p.getMeasure()));
                            p.setMeasureType(StringUtils.defaultString(p.getMeasureType()));
                        })
                        .collect(Collectors.toMap(g -> g.getSampleingTaskId() + g.getArticleNo() + g.getMeasure() + g.getMeasureType(), Function.identity(), (k1, k2) -> k2));
                List<ModelDetailSizeAddDto> sizeAddDtos = detailSizeAddDtoMap.values().stream().toList();
                biz.batchAdd(sizeAddDtos);
            }

            //更新细码时间(实施需要的，实际不需要)
            if (CollUtil.isNotEmpty(developOrderGroups)){
                modelDevelopOrderGroupBiz.updateBatchById(developOrderGroups);
            }
        }else {

            UpdateWrapper<ModelDevelopOrderGroup> updateWrapper = new UpdateWrapper<>();
            updateWrapper.eq("sampleing_task_id", modelSamplingTask.getId());
            updateWrapper.set("update_time", LocalDateTime.now());
            modelDevelopOrderGroupBiz.update(updateWrapper);
        }

    }

    private static void handleDetailSizeAddDtos(ModelViewDto modelViewDto, ThirdEScmModelDetailSizeDto modelDetailSize, ModelDetailSizeAddDto detailSizeAddDto, List<ModelDetailSizeAddDto> detailSizeAddDtos, HashMap<String, List<ModelDetailSizeAddDto>> sizeAddDtoHashMap) {
        com.alibaba.fastjson2.JSONObject parseObject = JSON.parseObject(JSON.toJSONString(modelDetailSize));
        //遍历对应字段
        parseObject.forEach((key, value) -> {
            String measureType = PdmModelDetailSizeType.getCodeByField(key);
            //如果对应的key是 尺码类型的数据，校验数据插入尺码数据(不是空或者大于0)
            if (measureType != null && value != null && StrUtil.isNotBlank(value.toString()) && Integer.parseInt(value.toString()) > 0) {

                ModelDetailSizeAddDto sizeAddDto = BeanUtil.copyProperties(detailSizeAddDto, ModelDetailSizeAddDto.class);

                if (key.equals(PdmModelDetailSizeType.ROUTINE.getField())){
                    //常规样衣
                    sizeAddDto.setQuantity(Integer.parseInt(value.toString()));
                    sizeAddDto.setMeasureType(measureType);
                    sizeAddDto.setMeasure(modelDetailSize.getMeasure());
                    detailSizeAddDtos.add(sizeAddDto);
                }else if (sizeAddDtoHashMap.containsKey(key)){
                    //匹配备注样衣
                    List<ModelDetailSizeAddDto> modelDetailSizeAddDtos = sizeAddDtoHashMap.get(key);
                    detailSizeAddDtos.addAll(modelDetailSizeAddDtos);
                }else {
                    //匹配不到 默认男L女M
                    sizeAddDto.setQuantity(Integer.parseInt(value.toString()));
                    sizeAddDto.setMeasureType(measureType);
                    if (modelViewDto.getSexDictionaryDetailName().contains("男")){
                        sizeAddDto.setMeasure("L");
                    }else if (modelViewDto.getSexDictionaryDetailName().contains("女")){
                        sizeAddDto.setMeasure("M");
                    }
                    detailSizeAddDtos.add(sizeAddDto);
                }
            }
        });
    }

    private static HashMap<String, List<ModelDetailSizeAddDto>> getStringModelDetailSizeAddDtoHashMap(ModelSamplingTask modelSamplingTask, ThirdEScmModelDetailSizeDto modelDetailSize, ModelDetailSizeAddDto detailSizeAddDto) {
        HashMap<String, List<ModelDetailSizeAddDto>> sizeAddDtoHashMap = new HashMap<>();

        try {
            //拆分   模拟店:M 2 ;海外挑选:M 2 ;
            if (StrUtil.isNotBlank(modelDetailSize.getSizeNum())){
                //拆分
                String[] measureTypeStrSplit = modelDetailSize.getSizeNum().split(";");
                for (int i = 0; i < measureTypeStrSplit.length; i++) {
                    //模拟店:M 2
                    String measureTypeStrS = measureTypeStrSplit[i];
                    if (StrUtil.isBlank(measureTypeStrS)){
                        continue;
                    }
                    //["模拟店",[M 2]]
                    String[] measureTypeAndSizeSplit = measureTypeStrS.split(":");
                    if (measureTypeAndSizeSplit.length != 2){
                        continue;
                    }
                    //模拟店
                    String detailSizeTypeName = measureTypeAndSizeSplit[0];
                    //M 2
                    String sizeAndNum = measureTypeAndSizeSplit[1];
                    String[] sizeAndNumSplit = sizeAndNum.split(" ");
                    //L 1 M 1 XL 1(会有这么个情况)
                    if (sizeAndNumSplit.length < 2 && sizeAndNumSplit.length % 2 != 0){
                        continue;
                    }

                    List<ModelDetailSizeAddDto> detailSizeAddDtos = new ArrayList<>();

                    //L 1 M 1 XL 1(会有这么个情况)
                    int index = 0;
                    for (int j = 0; j < sizeAndNumSplit.length; j++) {

                        //索引对不上不处理
                        if (index != j){
                            continue;
                        }

                        //M
                        String size = sizeAndNumSplit[index];
                        //2
                        String num = sizeAndNumSplit[index + 1];
                        //校验是否数字
                        if (!NumberUtil.isNumber(num)){
                            continue;
                        }

                        //索引增加
                        index = index + 2;

                        ModelDetailSizeAddDto sizeAddDto = BeanUtil.copyProperties(detailSizeAddDto, ModelDetailSizeAddDto.class);
                        sizeAddDto.setMeasure(size);
                        sizeAddDto.setQuantity(Integer.parseInt(num));
                        sizeAddDto.setSampleingTaskId(modelSamplingTask.getId());
                        sizeAddDto.setMeasureType(PdmModelDetailSizeType.getCodeByName(detailSizeTypeName));

                        detailSizeAddDtos.add(sizeAddDto);
                    }

                    PdmModelDetailSizeType typeEnum = PdmModelDetailSizeType.getEnumByName(detailSizeTypeName);
                    if (typeEnum != null){
                        sizeAddDtoHashMap.put(typeEnum.getField(), detailSizeAddDtos);
                    }

                }

            }
        } catch (Exception ignored) {
        }
        return sizeAddDtoHashMap;
    }


    /**
     * 保存款式细码表数据
     *
     * @param param          param
     * @param chaseOrder     是否追单(0:否 1:是)
     * @param samplingTaskId 采样任务id
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/26 15:33:09
     */
    @Override
    public Boolean saveOrUpdate(String param,Boolean chaseOrder,String samplingTaskId) {

        JSONObject rootObj = JSONUtil.parseObj(param);
        JSONObject tableConfig = rootObj.getJSONObject("tableConfig");


        //获取款式数据
        String modelId = tableConfig.getStr("modelId");
        if (StrUtil.isBlank(modelId)){
            throw new ServiceException("缺少款式数据");
        }
        ModelViewDto modelViewDto = modelClient.queryById(modelId);

        //如果有数据则全量删除（全量删除细码表数据）
        deteleDateSize(chaseOrder, samplingTaskId, modelId);


        samplingTaskId = getSamplingTaskId(samplingTaskId, modelId);


        //尺码数据
        List<ModelSizeViewDto> modelSizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(modelId).build());


        //解析前端数据(新增细码表)
        JSONArray dataSourceArray = tableConfig.getJSONArray("dataSource");

        // 处理尺码数据
        processingSizeData(chaseOrder, samplingTaskId, dataSourceArray, modelSizeViewDtos, modelId, modelViewDto);

        return true;
    }

    /**
     * 同安-保存款式细码表数据
     *
     * @param param          param
     * @param chaseOrder     是否追单(0:否 1:是)
     * @param samplingTaskId 采样任务id
     * @param ignoreRows     是否忽略行数据(0:否 1:是)
     */
    @Override
    public Boolean taSaveOrUpdate(String param, Boolean chaseOrder, String samplingTaskId, Boolean ignoreRows) {

        //查询任务
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(samplingTaskId);
        //查询款式
        ModelViewDto modelViewDto = modelClient.queryById(modelSamplingTask.getModelId());
        //尺码数据
        List<ModelSizeViewDto> modelSizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(modelSamplingTask.getModelId()).build());
        if (CollUtil.isEmpty(modelSizeViewDtos)){
            throw new ServiceException("缺少尺码数据");
        }

        //新增开发任务订单细码
        cn.hutool.json.JSONObject rootObj = JSONUtil.parseObj(param);
        cn.hutool.json.JSONObject tableConfig = rootObj.getJSONObject("tableConfig");
        //新增开发订单货号
        List<ModelDevelopOrderGroupAddDto> orderGroupAddDtos = new ArrayList<>();
        //新增细码数据
        List<ModelDetailSizeAddDto> sizeAddDtos = new ArrayList<>();
        //解析前端数据(新增细码表)
        cn.hutool.json.JSONArray dataSourceArray = tableConfig.getJSONArray("dataSource");
        for (int i = 0; i < dataSourceArray.size(); i++) {
            cn.hutool.json.JSONObject dataSource = dataSourceArray.getJSONObject(i);
            String articleNo = dataSource.getStr("articleNo");
            String colorName = dataSource.getStr("colorName");
            String colorGroupId = dataSource.getStr("colorGroupId");
            Integer totalQuantity = Optional.ofNullable(dataSource.getInt("total")).orElse(0);
            Integer sumSizeQuantity = modelSizeViewDtos.stream()
                    .mapToInt(modelSizeViewDto ->
                            Optional.ofNullable(dataSource.getInt(modelSizeViewDto.getDataSizeName())).orElse(0)
                    )
                    .sum();

            if (!totalQuantity.equals(sumSizeQuantity)) {
                throw new ServiceException("尺码数据统计有误");
            }

            if ("colorName".equals(colorName) && totalQuantity == 0) {
                throw new ServiceException("请填写对应尺码数量信息");
            }
            //因为页面是有合计统计的，然后传过来也会把那条垃圾数据带过来，这里要做一个过滤
            if ("colorName".equals(colorName)){
                continue;
            }
            if (CollUtil.isEmpty(modelSizeViewDtos)) {
                continue;
            }
            if (ignoreRows && totalQuantity <= 0) {
                continue;
            }
            //新增开发订单货号信息
            ModelDevelopOrderGroupAddDto groupAddDto = ModelDevelopOrderGroupAddDto.builder()
                    .colorGroupId(colorGroupId)
                    .articleNo(articleNo)
                    .colorName(colorName)
                    .modelId(modelViewDto.getId())
                    .confirmStatus(Boolean.TRUE)
                    .modelCode(modelViewDto.getModelCode())
                    .sampleingTaskId(samplingTaskId)
                    .knitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode())
                    .businessPieceId(modelViewDto.getBusinessPieceId())
                    .seriesName(modelViewDto.getSeriesName())
                    .productLine(modelViewDto.getProductLine())
                    .build();
            orderGroupAddDtos.add(groupAddDto);

            //新增细码数据
            for (ModelSizeViewDto modelSizeViewDto : modelSizeViewDtos) {
                Integer quantity = dataSource.getInt(modelSizeViewDto.getDataSizeName());

                if (quantity == null || quantity <= 0){
                    continue;
                }
                ModelDetailSizeAddDto detailSizeAddDto = ModelDetailSizeAddDto.builder().build();
                sizeAddDtos.add(detailSizeAddDto);

                detailSizeAddDto.setModelId(modelViewDto.getModelId());
                detailSizeAddDto.setModelCode(modelViewDto.getModelCode());
                detailSizeAddDto.setColorGroupId(colorGroupId);
                detailSizeAddDto.setColorName(colorName);
                detailSizeAddDto.setArticleNo(articleNo);
                //新增为常规类型
                detailSizeAddDto.setMeasureType(PdmModelDetailSizeType.ROUTINE.getCode());
                detailSizeAddDto.setMeasure(modelSizeViewDto.getDataSizeName());
                detailSizeAddDto.setQuantity(quantity);
                detailSizeAddDto.setChaseOrder(Boolean.FALSE);
                detailSizeAddDto.setSampleingTaskId(samplingTaskId);
            }
        }

        //新增
        if (CollUtil.isNotEmpty(sizeAddDtos)){


            //同步过来的数据可能会出现重复数据
            Map<String, ModelDetailSizeAddDto> detailSizeAddDtoMap = sizeAddDtos.stream()
                    .peek(p -> {
                        p.setSampleingTaskId(StringUtils.defaultString(p.getSampleingTaskId()));
                        p.setArticleNo(StringUtils.defaultString(p.getArticleNo()));
                        p.setMeasure(StringUtils.defaultString(p.getMeasure()));
                        p.setMeasureType(StringUtils.defaultString(p.getMeasureType()));
                    })
                    .collect(Collectors.toMap(g -> g.getSampleingTaskId() + g.getArticleNo() + g.getMeasure() + g.getMeasureType(), Function.identity(), (k1, k2) -> k2));
            List<ModelDetailSizeAddDto> detailSizeAddDtos = detailSizeAddDtoMap.values().stream().toList();

            modelDetailSizeBiz.batchAdd(detailSizeAddDtos);
        }
        //新增货号
        if (CollUtil.isNotEmpty(orderGroupAddDtos)){
            modelDevelopOrderGroupBiz.batchAdd(orderGroupAddDtos);

            modelSamplingTaskBiz.updateById(ModelSamplingTask.builder()
                    .id(samplingTaskId)
                    .colorGroupId(orderGroupAddDtos.stream().map(ModelDevelopOrderGroupAddDto::getColorGroupId).collect(Collectors.joining( ",")))
                    .articleNo(orderGroupAddDtos.stream().map(ModelDevelopOrderGroupAddDto::getArticleNo).collect(Collectors.joining( ",")))
                    .build());
        }


        //复版(自动确认) 细吗数据
        if (chaseOrder != null && chaseOrder){
            ModelSamplingTask samplingTask = modelSamplingTaskBiz.queryById(samplingTaskId);
//            modelDevelopOrderGroupService.handleSaveOrUpdateSample(List.of(samplingTask));
            modelDevelopOrderGroupService.handleSyncRepeatTaskConfirmation(List.of(samplingTask),null);
        }

        return true;
    }

    private void deteleDateSize(Boolean chaseOrder, String samplingTaskId, String modelId) {
        ModelDetailSizeQueryDto sizeQueryDto = ModelDetailSizeQueryDto.builder().build();
        sizeQueryDto.setModelId(modelId);
        // 删除非补单的数据
        sizeQueryDto.setChaseOrder(chaseOrder);
        sizeQueryDto.setSampleingTaskId(samplingTaskId);

        List<ModelDetailSize> modelDetailSizes = biz.queryList(sizeQueryDto);
        if (CollUtil.isNotEmpty(modelDetailSizes)){
            List<String> detailSizeIdList = modelDetailSizes.stream().map(ModelDetailSize::getId).toList();
            biz.removeBatchByIds(detailSizeIdList);
        }
    }

    @Override
    public Boolean importUpdateDetailSize(ModelDetailSizeModifyDto modelDetailSizeModifyDto) {
        ModelViewDto modelViewDto = modelClient.queryById(modelDetailSizeModifyDto.getModelId());
        //尺码数据
        List<ModelSizeViewDto> modelSizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(modelDetailSizeModifyDto.getModelId()).build());

        String samplingTaskId = modelDetailSizeModifyDto.getSampleingTaskId();
        samplingTaskId = getSamplingTaskId(samplingTaskId, modelViewDto.getId());

        //如果有数据则全量删除（全量删除细码表数据）
        deteleDateSize(modelDetailSizeModifyDto.getChaseOrder(), samplingTaskId, modelViewDto.getId());

        // 处理尺码数据
        processingSizeData(modelDetailSizeModifyDto.getChaseOrder(), samplingTaskId, modelDetailSizeModifyDto.getDataSourceArray(), modelSizeViewDtos, modelDetailSizeModifyDto.getModelId(), modelViewDto);
        return true;
    }



    /**
     * 处理尺寸数据
     *
     * @param chaseOrder        追逐令
     * @param samplingTaskId    采样任务id
     * @param dataSourceArray   数据源阵列
     * @param modelSizeViewDtos 模型尺寸视图dtos
     * @param modelId           型号id
     * @param modelViewDto      模型视图dto
     * @author lifuhao
     * @date 2024/12/24 19:31:41
     */
    private void processingSizeData(Boolean chaseOrder, String samplingTaskId, JSONArray dataSourceArray, List<ModelSizeViewDto> modelSizeViewDtos, String modelId, ModelViewDto modelViewDto) {
        List<ModelDetailSizeAddDto> sizeAddDtos = new ArrayList<>();
        // 款式基础信息-关联色域修改备注集合
        List<ModelColourGroupModifyDto> modelColourGroupModifyDtoList = new ArrayList<>();
        for (int i = 0; i < dataSourceArray.size(); i++) {
            JSONObject dataSource = dataSourceArray.getJSONObject(i);
            String articleNo = dataSource.getStr("articleNo");
            String colorName = dataSource.getStr("colorName");
            String colorGroupId = dataSource.getStr("colorGroupId");
            String colorGroupRemark = dataSource.getStr("remark");
            //因为页面是有合计统计的，然后传过来也会把那条垃圾数据带过来，这里要做一个过滤
            if ("colorName".equals(colorName)){
                continue;
            }
            modelColourGroupModifyDtoList.add(ModelColourGroupModifyDto.builder().id(colorGroupId).remark(colorGroupRemark).build());

            //遍历尺码处理数据
            initModelSizeInfo(chaseOrder, samplingTaskId, modelSizeViewDtos, dataSource, sizeAddDtos, modelId, modelViewDto, colorGroupId, colorName, articleNo);

        }
        //新增
        if (CollUtil.isNotEmpty(sizeAddDtos)){
            biz.batchAdd(sizeAddDtos);
        }

        //查询二维码进行比对删除 （现有的数据）
        List<ModelBarcode> modelBarcodes = modelBarcodeBiz.queryList(ModelBarcodeQueryDto.builder().modelId(modelId).chaseOrder(chaseOrder).sampleingTaskId(samplingTaskId).build());
        List<ModelDetailBarcode> modelDetailBarcodes = getModelDetailBarcodes(modelBarcodes, modelId);
        //款条码表 根据货号-尺码 分组
        Map<String, ModelBarcode> articleNoAndMeasureMap = getArticleNoAndMeasureMap(modelBarcodes);
        // 未入库的详情码数据
        Map<String, List<ModelDetailBarcode>> modelDetailBarcodeGroup = getModelDetailBarcodeGroup(modelDetailBarcodes);
        // 入库的详情码数据
        Map<String, List<ModelDetailBarcode>> modelDetailBarcodeGroupStore = getModelDetailBarcodeGroupStore(modelDetailBarcodes);

        //查询细码数据比对
        List<ModelDetailSize> detailSizeList = biz.queryList(ModelDetailSizeQueryDto.builder().modelId(modelId).chaseOrder(chaseOrder).sampleingTaskId(samplingTaskId).build());
        List<ModelBarcodeAddDto> barcodeAddDtos = new ArrayList<>();
        List<ModelDetailBarcodeAddDto> detailBarcodeAddDtoList = new ArrayList<>();

        //数据转换
        Map<String, ModelBarcode> finalArticleNoAndMeasureMap = articleNoAndMeasureMap;
        List<String> finalDelModelBarcodeIdList = new ArrayList<>();
        Map<String, List<ModelDetailBarcode>> finalModelDetailBarcodeGroup = modelDetailBarcodeGroup;
        List<String> finalDelModelDetailBarcodeIdList = new ArrayList<>();
        //比对数据
        List<String> datakeyList = new ArrayList<>();
        detailSizeList.forEach(f -> {

            String key = f.getArticleNo() + "-" + f.getMeasure();
            datakeyList.add(key);
            ModelBarcode modelBarcode = finalArticleNoAndMeasureMap.get(key);

            //之前没新增生成过二维码,直接全量新增
            if (ObjectUtil.isEmpty(modelBarcode)){
                //生成款条码数据
                ModelBarcodeAddDto barcodeAddDto = ModelBarcodeAddDto.builder().build();
                barcodeAddDtos.add(barcodeAddDto);
                BeanUtil.copyProperties(f,barcodeAddDto);
                barcodeAddDto.setCreator(null);
                barcodeAddDto.setCreateName(null);
                barcodeAddDto.setUpdater(null);
                barcodeAddDto.setUpdateName(null);
                barcodeAddDto.setUpdateTime(null);
                barcodeAddDto.setChaseOrder(chaseOrder);
                barcodeAddDto.setSampleingTaskId(f.getSampleingTaskId());
                //款条码id
                barcodeAddDto.setId(IdUtil.getSnowflakeNextIdStr());

                //生成款详情码数据
                initBarcodeDetailInfo(barcodeAddDto, detailBarcodeAddDtoList);
            }else {
                int barcodeQuantity = modelBarcode.getQuantity();
                int detailSizeQuantity = f.getQuantity();

                //新的长度 减去 老的长度
                int difference = detailSizeQuantity - barcodeQuantity;
                updateDifferenceNew(f, difference, modelBarcode, finalModelDetailBarcodeGroup, finalDelModelDetailBarcodeIdList, detailBarcodeAddDtoList);
                // 如果新的长度等于0 并且当前条形码下没有已经入库的详情码数据 则删除该条形码
                if (f.getQuantity() == 0 && !modelDetailBarcodeGroupStore.containsKey(modelBarcode.getId())){
                    finalDelModelBarcodeIdList.add(modelBarcode.getId());
                }
            }
        });

        // 数据库现存的款条码数据key 货号-尺寸
        List<String> keyList = finalArticleNoAndMeasureMap.keySet().stream().toList();
        // datakeyList 前端页面传过来的key  需要过滤下有没有没有传过来的 没有的话 就说明数量为0 要删除之前的款条码数据
        List<String> deletKeyList = keyList.stream().filter(f -> !datakeyList.contains(f)).toList();
        for (String s : deletKeyList) {
            ModelBarcode modelBarcode = finalArticleNoAndMeasureMap.get(s);
            // 如果下面存在没有入过库详情码的 可以直接删除   如果有入库 就不能删除
            if (!modelDetailBarcodeGroupStore.containsKey(modelBarcode.getId())){
                finalDelModelBarcodeIdList.add(modelBarcode.getId());
                if (finalModelDetailBarcodeGroup.containsKey(modelBarcode.getId())){
                    List<ModelDetailBarcode> modelDetailBarcodes1 = finalModelDetailBarcodeGroup.get(modelBarcode.getId());
                    finalDelModelDetailBarcodeIdList.addAll(modelDetailBarcodes1.stream().map(ModelDetailBarcode::getId).toList());
                }
            }
        }

        updateInfo(barcodeAddDtos, detailBarcodeAddDtoList, modelViewDto, finalDelModelBarcodeIdList, finalDelModelDetailBarcodeIdList, modelId, modelColourGroupModifyDtoList);
    }

    /**
     * 更新信息
     *
     * @param barcodeAddDtos                   条形码添加数据
     * @param detailBarcodeAddDtoList          详细条形码添加到列表中
     * @param modelViewDto                     模型视图dto
     * @param finalDelModelBarcodeIdList       最终del模型条形码id列表
     * @param finalDelModelDetailBarcodeIdList 最终型号详细条形码id列表
     * @param modelId                          型号id
     * @param modelColourGroupModifyDtoList    模型颜色组修改数据列表
     */
    private void updateInfo(List<ModelBarcodeAddDto> barcodeAddDtos, List<ModelDetailBarcodeAddDto> detailBarcodeAddDtoList, ModelViewDto modelViewDto, List<String> finalDelModelBarcodeIdList, List<String> finalDelModelDetailBarcodeIdList, String modelId, List<ModelColourGroupModifyDto> modelColourGroupModifyDtoList) {
        if (CollUtil.isNotEmpty(barcodeAddDtos) && barcodeAddDtos.size() > 0){
            modelBarcodeBiz.batchAdd(barcodeAddDtos);
        }
        if (CollUtil.isNotEmpty(detailBarcodeAddDtoList) && detailBarcodeAddDtoList.size() > 0){
            //样衣编号优化(按照款式来查询统计数据)
            //编号变更(递增)
            long totoalCount = modelDetailBarcodeBiz.totoalCount(ModelDetailBarcodeQueryDto.builder().modelCode(modelViewDto.getModelCode()).build())+1;
            AtomicLong atomicCout = new AtomicLong(totoalCount);

            detailBarcodeAddDtoList.forEach(f -> f.setSampleNo(f.getModelCode() + String.format("%05d", atomicCout.getAndIncrement())));
            modelDetailBarcodeBiz.batchAdd(detailBarcodeAddDtoList);
        }
        if (CollUtil.isNotEmpty(finalDelModelBarcodeIdList) && finalDelModelBarcodeIdList.size() > 0){
            modelBarcodeBiz.removeBatchByIds(finalDelModelBarcodeIdList);
        }
        if (CollUtil.isNotEmpty(finalDelModelDetailBarcodeIdList) && finalDelModelDetailBarcodeIdList.size() > 0){
            modelDetailBarcodeBiz.removeBatchByIds(finalDelModelDetailBarcodeIdList);
        }

        //新增确认数据
        ModelConfirmAddDto confirmAddDto = ModelConfirmAddDto.builder().modelId(modelId)
                .modelCode(modelViewDto.getModelCode()).confirmStatus(Boolean.TRUE).confirmType(2).build();
        modelConfirmBiz.add(confirmAddDto);

        // 批量修改色域备注
        if (CollUtil.isNotEmpty(modelColourGroupModifyDtoList)){
            productModelColourGroupClient.updateBatchById(modelColourGroupModifyDtoList);
        }
    }

    /**
     * 获取模型详细信息条形码组 未入库的数据
     *
     * @param modelDetailBarcodes 模型详细条形码
     * @return {@link Map }<{@link String }, {@link List }<{@link ModelDetailBarcode }>>
     */
    private Map<String, List<ModelDetailBarcode>> getModelDetailBarcodeGroup(List<ModelDetailBarcode> modelDetailBarcodes) {
        Map<String, List<ModelDetailBarcode>> modelDetailBarcodeGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(modelDetailBarcodes)) {
            modelDetailBarcodeGroup = modelDetailBarcodes.stream().filter(s -> (Boolean.FALSE).equals(s.getStockStuts())).collect(Collectors.groupingBy(ModelDetailBarcode::getModelBarcodeId));
        }
        return modelDetailBarcodeGroup;
    }

    /**
     * 获取模型详细信息条形码组 入库的数据
     *
     * @param modelDetailBarcodes 模型详细条形码
     * @return {@link Map }<{@link String }, {@link List }<{@link ModelDetailBarcode }>>
     */
    private Map<String, List<ModelDetailBarcode>> getModelDetailBarcodeGroupStore(List<ModelDetailBarcode> modelDetailBarcodes) {
        Map<String, List<ModelDetailBarcode>> modelDetailBarcodeGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(modelDetailBarcodes)) {
            modelDetailBarcodeGroup = modelDetailBarcodes.stream().filter(s -> (Boolean.TRUE).equals(s.getStockStuts())).collect(Collectors.groupingBy(ModelDetailBarcode::getModelBarcodeId));
        }
        return modelDetailBarcodeGroup;
    }

    /**
     * 获取del模型详细条形码id列表
     *
     * @param modelDetailBarcodes 模型详细条形码
     * @return {@link List }<{@link String }>
     */
    private List<String> getDelModelDetailBarcodeIdList(List<ModelDetailBarcode> modelDetailBarcodes) {
        List<String> delModelDetailBarcodeIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelDetailBarcodes)){
            delModelDetailBarcodeIdList = modelDetailBarcodes.stream().filter(f -> !f.getStockStuts()).map(ModelDetailBarcode::getId).toList();
        }
        return delModelDetailBarcodeIdList;
    }

    /**
     * 获取物品编号和测量图
     *
     * @param modelBarcodes 型号条形码
     * @return {@link Map }<{@link String }, {@link ModelBarcode }>
     */
    private Map<String, ModelBarcode> getArticleNoAndMeasureMap(List<ModelBarcode> modelBarcodes) {
        Map<String, ModelBarcode> articleNoAndMeasureMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelBarcodes)) {
            articleNoAndMeasureMap = modelBarcodes.stream().collect(Collectors.toMap(m -> m.getArticleNo() + "-" + m.getMeasure(), Function.identity(),(k1,k2)->k1));
        }
        return articleNoAndMeasureMap;
    }

    /**
     * 获取del模型条形码id列表
     *
     * @param modelBarcodes 型号条形码
     * @return {@link List }<{@link String }>
     */
    private List<String> getDelModelBarcodeIdList(List<ModelBarcode> modelBarcodes) {
        List<String> delModelBarcodeIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelBarcodes)){
            delModelBarcodeIdList = modelBarcodes.stream().filter(f -> !f.getStockStuts()).map(ModelBarcode::getId).toList();
        }
        return delModelBarcodeIdList;
    }

    /**
     * 更新差异
     *
     * @param f                                f
     * @param difference                       差异
     * @param modelBarcode                     型号条形码
     * @param finalModelDetailBarcodeGroup     最终模型详细条形码组
     * @param finalDelModelDetailBarcodeIdList 最终型号详细条形码id列表
     * @param detailBarcodeAddDtoList          详细条形码添加到列表中
     */
    private void updateDifference(ModelDetailSize f, int difference, ModelBarcode modelBarcode, Map<String, List<ModelDetailBarcode>> finalModelDetailBarcodeGroup, List<String> finalDelModelDetailBarcodeIdList, List<ModelDetailBarcodeAddDto> detailBarcodeAddDtoList) {
        if (difference > 0 ){
            updateDifferenceBigZoneBarcode(f, modelBarcode, finalModelDetailBarcodeGroup, finalDelModelDetailBarcodeIdList, difference, detailBarcodeAddDtoList);
        }else if (difference == 0){
            updateDifferenceZoneBarcode(f, finalModelDetailBarcodeGroup, modelBarcode, finalDelModelDetailBarcodeIdList,detailBarcodeAddDtoList);
        }else {
            updateDifferenceSmallZoneBarcode(f, modelBarcode, finalModelDetailBarcodeGroup, difference, finalDelModelDetailBarcodeIdList,detailBarcodeAddDtoList);
        }
    }


    /**
     * 更新差异
     *
     * @param f                                f
     * @param difference                       差异
     * @param modelBarcode                     型号条形码
     * @param finalModelDetailBarcodeGroup     最终模型详细条形码组
     * @param finalDelModelDetailBarcodeIdList 最终型号详细条形码id列表
     * @param detailBarcodeAddDtoList          详细条形码添加到列表中
     */
    private void updateDifferenceNew(ModelDetailSize f, int difference, ModelBarcode modelBarcode, Map<String, List<ModelDetailBarcode>> finalModelDetailBarcodeGroup, List<String> finalDelModelDetailBarcodeIdList, List<ModelDetailBarcodeAddDto> detailBarcodeAddDtoList) {
        if (difference > 0 ){
            // 大于0 则需要新增详情码数据，并更新款条码的最新数量
            modelBarcode.setQuantity(f.getQuantity());
            modelBarcodeBiz.updateById(modelBarcode);
            // 循环差值 新增详情码数据
            addDetailBarcode(difference, detailBarcodeAddDtoList, modelBarcode);
        }else if (difference == 0){

        }else {
            //difference 是负数 要先调整为正数
            difference = Math.abs(difference);

            // 差值小于0 需要删除详情码数据 并更新最新款条码数量
            modelBarcode.setQuantity(f.getQuantity());
            modelBarcodeBiz.updateById(modelBarcode);

            if (finalModelDetailBarcodeGroup.containsKey(modelBarcode.getId())){
                List<ModelDetailBarcode> detailBarcodes = finalModelDetailBarcodeGroup.get(modelBarcode.getId());
                // 随机删除没有入库的款详情码数据
                int i = 1;
                for (ModelDetailBarcode detailBarcode : detailBarcodes) {
                    if (i > difference){
                        break;
                    }
                    finalDelModelDetailBarcodeIdList.add(detailBarcode.getId());
                    i++;
                }
            }
        }
    }


    /**
     * 更新差异小区条形码
     *
     * @param f                                f
     * @param modelBarcode                     型号条形码
     * @param finalModelDetailBarcodeGroup     最终模型详细条形码组
     * @param difference                       差异
     * @param finalDelModelDetailBarcodeIdList 最终型号详细条形码id列表
     */
    private void updateDifferenceSmallZoneBarcode(ModelDetailSize f, ModelBarcode modelBarcode, Map<String, List<ModelDetailBarcode>> finalModelDetailBarcodeGroup, int difference, List<String> finalDelModelDetailBarcodeIdList,List<ModelDetailBarcodeAddDto> detailBarcodeAddDtoList) {
        //更新历史的二维码的数量
//        modelBarcode.setQuantity(f.getQuantity());
//        modelBarcodeBiz.updateById(modelBarcode);
//
//        if (finalModelDetailBarcodeGroup.containsKey(modelBarcode.getId())){
//            List<ModelDetailBarcode> detailBarcodes = finalModelDetailBarcodeGroup.get(modelBarcode.getId());
//            //过滤出来没有入库的,入库过的数据不做处理
//            List<ModelDetailBarcode> detailBarcodeList = detailBarcodes.stream().filter(modelDetailBarcode -> !modelDetailBarcode.getStockStuts()).toList();
//            if (CollUtil.isNotEmpty(detailBarcodeList)){
//                if (detailBarcodeList.size() < Math.abs(difference)){
//                    List<String> modelDetailBarcodeIdList = detailBarcodeList.stream().map(ModelDetailBarcode::getId).toList();
//                    finalDelModelDetailBarcodeIdList.removeAll(modelDetailBarcodeIdList);
//                }else {
//                    //截去需要删除的款详情码数数据
//                    List<ModelDetailBarcode> modelDetailBarcodeList = detailBarcodeList.subList(Math.abs(difference), detailBarcodeList.size());
//                    List<String> modelDetailBarcodeIdList = modelDetailBarcodeList.stream().map(ModelDetailBarcode::getId).toList();
//                    finalDelModelDetailBarcodeIdList.removeAll(modelDetailBarcodeIdList);
//                }
//            }
//        }else {
//            //生成款详情码数据
//            addDetailBarcodeAddDtoList(modelBarcode, detailBarcodeAddDtoList);
//        }
        //difference 是负数 要先调整为正数
        difference = Math.abs(difference);

        // 差值小于0 怎需要删除详情码数据 并更新最新款条码数量
        modelBarcode.setQuantity(f.getQuantity());
        modelBarcodeBiz.updateById(modelBarcode);

        if (finalModelDetailBarcodeGroup.containsKey(modelBarcode.getId())){
            List<ModelDetailBarcode> detailBarcodes = finalModelDetailBarcodeGroup.get(modelBarcode.getId());
            // 随机删除没有入库的款详情码数据
            int i = 1;
            for (ModelDetailBarcode detailBarcode : detailBarcodes) {
                if (i > difference){
                    break;
                }
                finalDelModelDetailBarcodeIdList.add(detailBarcode.getId());
                i++;
            }
        }
    }

    private static void addDetailBarcodeAddDtoList(ModelBarcode modelBarcode, List<ModelDetailBarcodeAddDto> detailBarcodeAddDtoList) {
        addDetailBarcode(modelBarcode.getQuantity(), detailBarcodeAddDtoList, modelBarcode);
    }

    /**
     * 更新差异区域条形码
     *
     * @param f                                f
     * @param finalModelDetailBarcodeGroup     最终模型详细条形码组
     * @param modelBarcode                     型号条形码
     * @param finalDelModelDetailBarcodeIdList 最终型号详细条形码id列表
     */
    private void updateDifferenceZoneBarcode(ModelDetailSize f, Map<String, List<ModelDetailBarcode>> finalModelDetailBarcodeGroup, ModelBarcode modelBarcode, List<String> finalDelModelDetailBarcodeIdList,List<ModelDetailBarcodeAddDto> detailBarcodeAddDtoList) {


        //更新历史二维码的数量
//        if (finalModelDetailBarcodeGroup.containsKey(modelBarcode.getId())){
//            List<ModelDetailBarcode> detailBarcodes = finalModelDetailBarcodeGroup.get(modelBarcode.getId());
//
//            //如果没有被扫码入库的，直接全部删除，然后全量新增，如果已经入库的数据则不处理
//            if (CollUtil.isNotEmpty(detailBarcodes)){
//                detailBarcodes.forEach(detailBarcode-> detailBarcode.setQuantity(f.getQuantity()));
//                //去除删除数据
//                List<String> modelDetailBarcodeIdList = detailBarcodes.stream().map(ModelDetailBarcode::getId).toList();
//                finalDelModelDetailBarcodeIdList.removeAll(modelDetailBarcodeIdList);
//            }
//        }else {
//            //生成款详情码数据
//            addDetailBarcode(modelBarcode.getQuantity(), detailBarcodeAddDtoList, modelBarcode);
//        }
        // 差值等于0 则不需要什么操作

    }

    private static void addDetailBarcode(Integer modelBarcode, List<ModelDetailBarcodeAddDto> detailBarcodeAddDtoList, ModelBarcode modelBarcode1) {
        for (int i = 0; i < modelBarcode; i++) {
            ModelDetailBarcodeAddDto detailBarcodeAddDto = ModelDetailBarcodeAddDto.builder().build();
            detailBarcodeAddDtoList.add(detailBarcodeAddDto);
            BeanUtil.copyProperties(modelBarcode1, detailBarcodeAddDto);
            detailBarcodeAddDto.setModelBarcodeId(modelBarcode1.getId());
            detailBarcodeAddDto.setCreator(null);
            detailBarcodeAddDto.setCreateName(null);
            detailBarcodeAddDto.setUpdater(null);
            detailBarcodeAddDto.setUpdateName(null);
            detailBarcodeAddDto.setUpdateTime(null);
            detailBarcodeAddDto.setQuantity(1);
            detailBarcodeAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
        }
    }

    /**
     * 更新差异大区域条形码
     *
     * @param f                                f
     * @param modelBarcode                     型号条形码
     * @param finalModelDetailBarcodeGroup     最终模型详细条形码组
     * @param finalDelModelDetailBarcodeIdList 最终型号详细条形码id列表
     * @param difference                       差异
     * @param detailBarcodeAddDtoList          详细条形码添加到列表中
     */
    private void updateDifferenceBigZoneBarcode(ModelDetailSize f, ModelBarcode modelBarcode, Map<String, List<ModelDetailBarcode>> finalModelDetailBarcodeGroup, List<String> finalDelModelDetailBarcodeIdList, int difference, List<ModelDetailBarcodeAddDto> detailBarcodeAddDtoList) {
        //更新历史的二维码的数量
//        modelBarcode.setQuantity(f.getQuantity());
//        modelBarcodeBiz.updateById(modelBarcode);
//
//
//        //更新历史二维码的数量
//        if (finalModelDetailBarcodeGroup.containsKey(modelBarcode.getId())) {
//            List<ModelDetailBarcode> detailBarcodes = finalModelDetailBarcodeGroup.get(modelBarcode.getId());
//            detailBarcodes.forEach(detailBarcode -> detailBarcode.setQuantity(f.getQuantity()));
//
//            //去除删除数据
//            List<String> modelDetailBarcodeIdList = detailBarcodes.stream().map(ModelDetailBarcode::getId).toList();
//            finalDelModelDetailBarcodeIdList.removeAll(modelDetailBarcodeIdList);
//
//            //生成款详情码数据
//            addDetailBarcode(difference, detailBarcodeAddDtoList, modelBarcode);
//        }else {
//            //生成款详情码数据
//            addDetailBarcode(modelBarcode.getQuantity(), detailBarcodeAddDtoList, modelBarcode);
//        }

        // 大于0 则需要新增详情码数据，并更新款条码的最新数量
        modelBarcode.setQuantity(f.getQuantity());
        modelBarcodeBiz.updateById(modelBarcode);
        // 循环差值 新增详情码数据
        addDetailBarcode(difference, detailBarcodeAddDtoList, modelBarcode);
    }

    /**
     * init条形码详细信息
     *
     * @param barcodeAddDto           条形码添加数据
     * @param detailBarcodeAddDtoList 详细条形码添加到列表中
     */
    private void initBarcodeDetailInfo(ModelBarcodeAddDto barcodeAddDto, List<ModelDetailBarcodeAddDto> detailBarcodeAddDtoList) {
        for (int i = 0; i < barcodeAddDto.getQuantity(); i++) {
            ModelDetailBarcodeAddDto detailBarcodeAddDto = ModelDetailBarcodeAddDto.builder().build();
            detailBarcodeAddDtoList.add(detailBarcodeAddDto);
            BeanUtil.copyProperties(barcodeAddDto,detailBarcodeAddDto);
            detailBarcodeAddDto.setQuantity(1);
            detailBarcodeAddDto.setModelBarcodeId(barcodeAddDto.getId());
            detailBarcodeAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
        }
    }

    /**
     * 获取模型详细条形码
     *
     * @param modelBarcodes 型号条形码
     * @param modelId       型号id
     * @return {@link List }<{@link ModelDetailBarcode }>
     */
    private List<ModelDetailBarcode> getModelDetailBarcodes(List<ModelBarcode> modelBarcodes, String modelId) {
        List<ModelDetailBarcode> modelDetailBarcodes = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelBarcodes)){
            List<String> barcodeIdList = modelBarcodes.stream().map(ModelBarcode::getId).distinct().toList();
            modelDetailBarcodes = modelDetailBarcodeBiz.queryList(ModelDetailBarcodeQueryDto.builder()
                    .modelBarcodeIdList(barcodeIdList).modelId(modelId).build());
        }
        return modelDetailBarcodes;
    }

    /**
     * init模型大小信息
     *
     * @param chaseOrder        追逐令
     * @param samplingTaskId    采样任务id
     * @param modelSizeViewDtos 模型尺寸视图dtos
     * @param dataSource        数据源
     * @param sizeAddDtos       大小添加数据
     * @param modelId           型号id
     * @param modelViewDto      模型视图dto
     * @param colorGroupId      颜色组id
     * @param colorName         颜色名称
     * @param articleNo         文章编号
     */
    private void initModelSizeInfo(Boolean chaseOrder, String samplingTaskId, List<ModelSizeViewDto> modelSizeViewDtos, JSONObject dataSource, List<ModelDetailSizeAddDto> sizeAddDtos, String modelId, ModelViewDto modelViewDto, String colorGroupId, String colorName, String articleNo) {
        if (CollUtil.isEmpty(modelSizeViewDtos)) {
            return ;
        }
        for (ModelSizeViewDto modelSizeViewDto : modelSizeViewDtos) {
            Integer quantity = dataSource.getInt(modelSizeViewDto.getDataSizeName());

            if (quantity == null || quantity <= 0){
                continue;
            }
            ModelDetailSizeAddDto detailSizeAddDto = ModelDetailSizeAddDto.builder().build();
            sizeAddDtos.add(detailSizeAddDto);

            detailSizeAddDto.setModelId(modelId);
            detailSizeAddDto.setModelCode(modelViewDto.getModelCode());
            detailSizeAddDto.setColorGroupId(colorGroupId);
            detailSizeAddDto.setColorName(colorName);
            detailSizeAddDto.setArticleNo(articleNo);
            detailSizeAddDto.setMeasure(modelSizeViewDto.getDataSizeName());
            detailSizeAddDto.setQuantity(quantity);
            detailSizeAddDto.setChaseOrder(chaseOrder);
            detailSizeAddDto.setSampleingTaskId(samplingTaskId);
            detailSizeAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
        }
    }

    /**
     * 获取采样任务id
     *
     * @param samplingTaskId 采样任务id
     * @param modelId        型号id
     * @return {@link String }
     */
    private String getSamplingTaskId(String samplingTaskId, String modelId) {
        if (samplingTaskId == null){
            // 操作正常流程的细码表数据  非追单流程打样任务
            List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().modelId(modelId).chaseOrder(Boolean.FALSE).build());
            if (CollUtil.isNotEmpty(modelSamplingTasks)){
                samplingTaskId = modelSamplingTasks.get(0).getId();
            }
        }
        return samplingTaskId;
    }



    private List<ObjectNode> getDataSourceArray(ModelDetailSizeQueryVo queryModelDetailSizeVo, List<ModelColourGroupViewDto> colourGroupViewDtos, List<ModelSizeViewDto> modelSizeViewDtos,Boolean templateSourceFlag) {
        //数据源信息
        List<ObjectNode> dataSourceArray = new ArrayList<>();
        if (CollUtil.isNotEmpty(colourGroupViewDtos)){

            //查询细码尺码数据
            ModelDetailSizeQueryDto sizeQueryDto = ModelDetailSizeQueryDto.builder().build();
            sizeQueryDto.setModelId(queryModelDetailSizeVo.getModelId());
            sizeQueryDto.setChaseOrder(queryModelDetailSizeVo.getChaseOrder());
            sizeQueryDto.setSampleingTaskId(queryModelDetailSizeVo.getSampleingTaskId());
            List<ModelDetailSize> modelDetailSizes = biz.queryList(sizeQueryDto);

            //细码表保存的数据 按照货号分组，尺码映射出来
            Map<String, Map<String, Integer>> detailSizeGrpup = new HashMap<>();
            //如果不是从模板类型过来的数据，需要查询对细码数量
            if (templateSourceFlag == null || !templateSourceFlag){
                if (CollUtil.isNotEmpty(modelDetailSizes)){
                    detailSizeGrpup = modelDetailSizes.stream().collect(Collectors.groupingBy(ModelDetailSize::getArticleNo,
                            Collectors.groupingBy(ModelDetailSize::getMeasure, Collectors.summingInt(ModelDetailSize::getQuantity))));
                }
            }

            HashMap<String, Integer> totalHashMap = new HashMap<>();
            int sn = 0;
            //遍历货号颜色数据
            for (ModelColourGroupViewDto groupViewDto : colourGroupViewDtos) {

                ObjectNode dataSource = JsonUtils.createJson();
                dataSourceArray.add(dataSource);
                dataSource.put("sn",++sn);
                dataSource.put("colorName",groupViewDto.getColourDetails());
                dataSource.put("articleNo",groupViewDto.getColourArticleNo());
                dataSource.put("colorGroupId",groupViewDto.getId());
                dataSource.put("remark",groupViewDto.getRemark());

                //查看映射的货号是否维护数据
                Map<String, Integer> sizeMap = null;
                if (detailSizeGrpup != null){
                    sizeMap = detailSizeGrpup.get(groupViewDto.getColourArticleNo());
                }

                //遍历好吃吗数据
                if (CollUtil.isNotEmpty(modelSizeViewDtos)){

                    int totalQuantity = 0;
                    //遍历尺码数据
                    for (ModelSizeViewDto modelSizeViewDto : modelSizeViewDtos) {
                        //查询对应的尺码维护的细码数据
                        int quantity = 0;
                        if (sizeMap != null){
                            Integer quantityBigDecimal = sizeMap.get(modelSizeViewDto.getDataSizeName());
                            if (quantityBigDecimal != null){
                                quantity = quantityBigDecimal;
                            }
                        }
                        dataSource.put(modelSizeViewDto.getDataSizeName(),quantity);
                        //统计
                        totalHashMap.merge(modelSizeViewDto.getDataSizeName(),quantity,Integer::sum);

                        totalQuantity = totalQuantity + quantity;
                    }

                    //合计数据
                    dataSource.put("total",totalQuantity);
                    totalHashMap.merge("total",totalQuantity,Integer::sum);
                }
            }

            ObjectNode dataSource = JsonUtils.createJson();
            dataSourceArray.add(dataSource);
            dataSource.put("sn","合计");
            HashMap<String, Integer> sn_cellConfig = new HashMap<>();
            sn_cellConfig.put("colSpan",2);
            dataSource.putPOJO("sn_cellConfig",sn_cellConfig);
            dataSource.put("colorName","colorName");
            HashMap<String, Integer> colorName_cellConfig = new HashMap<>();
            colorName_cellConfig.put("colSpan",0);
            dataSource.putPOJO("colorName_cellConfig",colorName_cellConfig);
            //合计数据
            for (Map.Entry<String, Integer> entry : totalHashMap.entrySet()) {
                dataSource.put(entry.getKey(),entry.getValue());
            }
            dataSource.put("disabled",true);


        }
        return dataSourceArray;
    }

    private static List<ObjectNode> getColumnsArray(List<ModelSizeViewDto> modelSizeViewDtos, ObjectNode modalConfig) {
        //组装表头(标题)数据
        List<ObjectNode> columnsArray = new ArrayList<>(1);
        ObjectNode columns = JsonUtils.createJson();
        columns.put("dataIndex","sn");
        columns.put("title","序号");
        columnsArray.add(columns);
        columns = JsonUtils.createJson();
        columns.put("dataIndex","colorName");
        columns.put("title","颜色");
        columnsArray.add(columns);
        //可变尺码数据(组装表头)
        if (CollUtil.isNotEmpty(modelSizeViewDtos)){
            // 对 modelSizeViewDtos 按照 dataSizeName 字段进行升序排序
            List<ModelSizeViewDto> sortedModelSizeViewDtos = modelSizeViewDtos.stream()
                    .sorted(Comparator.comparingInt(ModelSizeViewDto::getSort))
                    .toList();

            for (ModelSizeViewDto modelSizeViewDto : sortedModelSizeViewDtos) {
                columns = JsonUtils.createJson();
                columns.put("dataIndex",modelSizeViewDto.getDataSizeName());
                columns.put("title",modelSizeViewDto.getDataSizeName());
                columns.put("valueType","number");
                columns.put("isColumnsTotals",true);


                ObjectNode fieldProps = JsonUtils.createJson();
                if (modalConfig != null){
                    //提示设置
                    modalConfig.put("min",0);
                    modalConfig.put("placeholder","请输入");
                    modalConfig.put("precision",true);
                }
                fieldProps.put("onlyPositiveNumber",true);
                columns.putPOJO("fieldProps",fieldProps);
                columnsArray.add(columns);
            }
        }

        //新增不需要备注设置
        if (ObjectUtil.isNotEmpty(modalConfig)){
            columns = JsonUtils.createJson();
            columns.put("dataIndex","remark");
            columns.put("title","备注");
            columns.put("valueType","text");
            columnsArray.add(columns);
        }

        columns = JsonUtils.createJson();
        columns.put("dataIndex","total");
        columns.put("title","合计");
        columns.put("isRowsTotals",true);
        columns.put("rowTotal",true);
        columnsArray.add(columns);
        return columnsArray;
    }

}
