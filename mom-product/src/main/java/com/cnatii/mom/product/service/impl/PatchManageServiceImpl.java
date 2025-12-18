package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.PatchManageAddDto;
import com.cnatii.mom.common.product.dto.modify.PatchManageModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.PatchManageQueryDto;
import com.cnatii.mom.common.product.dto.view.PatchManageViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisProcessBiz;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.PatchManageBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelAnalysisProcess;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.PatchManageService;
import com.cnatii.mom.product.vo.input.PatchTypesPostVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 补片管理表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-09-13
 */
@Service
@RequiredArgsConstructor
public class PatchManageServiceImpl implements PatchManageService {

    private final PatchManageBiz biz;
    private final ModelBiz modelBiz;
    private final ModelAnalysisProcessBiz modelAnalysisProcessBiz;
    @Resource
    private final HangerLineClient hangerLineClient;
    @Resource
    private final DataDictionaryDetailClient dataDictionaryDetailClient;

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/13 19:51:38
     */
    @Override
    public Boolean add(PatchManageAddDto addDto) {
        addDto.setTenantId(TenantEnum.CHANGTING.getCode());
        // 处理补片类型数据
        initPatchTypeValuesMethod(addDto,null);

        biz.add(addDto);
        return Boolean.TRUE;
    }

    /**
     * 初始化补单类型数值方法
     *
     * @param addDto 添加dto
     * @author lifuhao
     * @date 2024/09/13 20:23:57
     */
    private static void initPatchTypeValuesMethod(PatchManageAddDto addDto,PatchManageModifyDto modifyDto) {
        List<String> patchTypeValues = new ArrayList<>();
        List<String> patchTypeCodes = new ArrayList<>();
        if (addDto != null){
            if (CollUtil.isNotEmpty(addDto.getPatchTypePostVoList())){
                // 过滤没有填数据的补片类型
                addDto.getPatchTypePostVoList().stream().filter(i -> StrUtil.isNotEmpty(i.getPatchTypeValue())).forEach(i -> {
                    patchTypeValues.add(i.getPatchTypeValue());
                    patchTypeCodes.add(i.getDictCode());
                });
                if (CollUtil.isNotEmpty(patchTypeValues)){
                    addDto.setPatchTypeValues(StrUtil.join(",", patchTypeValues));
                }
                if (CollUtil.isNotEmpty(patchTypeCodes)){
                    addDto.setPatchTypeCodes(StrUtil.join(",", patchTypeCodes));
                }
            }
        }else {
            if (CollUtil.isNotEmpty(modifyDto.getPatchTypePostVoList())){
                // 过滤没有填数据的补片类型
                modifyDto.getPatchTypePostVoList().stream().filter(i -> StrUtil.isNotEmpty(i.getPatchTypeValue())).forEach(i -> {
                    patchTypeValues.add(i.getPatchTypeValue());
                    patchTypeCodes.add(i.getDictCode());
                });
                if (CollUtil.isNotEmpty(patchTypeValues)){
                    modifyDto.setPatchTypeValues(StrUtil.join(",", patchTypeValues));
                }
                if (CollUtil.isNotEmpty(patchTypeCodes)){
                    modifyDto.setPatchTypeCodes(StrUtil.join(",", patchTypeCodes));
                }
            }
        }
    }

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/13 20:21:59
     */
    @Override
    public Boolean update(PatchManageModifyDto modifyDto) {
        initPatchTypeValuesMethod(null,modifyDto);
        return biz.update(modifyDto);
    }

    /**
     * 查询补片管理页面
     *
     * @param queryPatchManageDto 查询补丁管理dto
     * @return {@link PageInfo }<{@link PatchManageViewDto }>
     * @author lifuhao
     * @date 2024/09/13 20:35:03
     */
    @Override
    public RestResult<ObjectNode> queryPatchManagePage(PatchManageQueryDto queryPatchManageDto) {
        // 页面查询参数处理
        if (StrUtil.isNotBlank(queryPatchManageDto.getStyleClassifyName())||StrUtil.isNotBlank(queryPatchManageDto.getModelCode())){
            List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().styleClassifyName(queryPatchManageDto.getStyleClassifyName())
                    .modelCode(queryPatchManageDto.getModelCode()).build());
            if (CollUtil.isEmpty(modelList)){
                return new RestResult().setBody(new ArrayList<>()).setCode(0);
            }
            List<String> modelIdList = modelList.stream().map(Model::getId).distinct().toList();
            queryPatchManageDto.setModelIdList(modelIdList);
        }
        if (CollUtil.isNotEmpty(queryPatchManageDto.getCreateTimeList())){
            List<String> dayDates = queryPatchManageDto.getCreateTimeList();
            LocalDateTime startDateTime = LocalDate.parse(dayDates.get(0).toString(), DateTimeFormatter.ofPattern("yyyy-MM-dd")).atStartOfDay();
            LocalDateTime endDateTime = LocalDate.parse(dayDates.get(1).toString(), DateTimeFormatter.ofPattern("yyyy-MM-dd"))
                    .atTime(23, 59, 59, 999_999_999);
            queryPatchManageDto.setStartCreateTime(startDateTime);
            queryPatchManageDto.setEndCreateTime(endDateTime);
        }
        PageInfo<PatchManageViewDto> patchManageViewDtoPageInfo = biz.queryPatchManagePage(queryPatchManageDto);

        if (patchManageViewDtoPageInfo == null){
            return new RestResult().setBody(new ArrayList<>()).setCode(0);
        }
        // 产线信息键值对
        Map<String, HangerLineViewDto> hangerLineViewDtoMap = new HashMap<>();
        List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().build());
        if (CollUtil.isNotEmpty(hangerLineViewDtos)){
            hangerLineViewDtoMap = hangerLineViewDtos.stream().collect(Collectors.toMap(HangerLineViewDto::getId, item -> item));
        }

        // 款式信息键值对
        Map<String, Model> modelMap = getModelMap(patchManageViewDtoPageInfo);

        // 款式工序键值对
        Map<String, ModelAnalysisProcess> processMap = getProcessMap(patchManageViewDtoPageInfo);

        // 补片类型键值对
        Map<String, DataDictionaryDetailViewDto> dataDictionaryDetailViewDtoMap = getDetailViewDtoMap();


        List<ObjectNode> list = new ArrayList<>(patchManageViewDtoPageInfo.getList().size());
        Map<String, HangerLineViewDto> finalHangerLineViewDtoMap = hangerLineViewDtoMap;
        patchManageViewDtoPageInfo.getList().forEach(i -> {
            if (finalHangerLineViewDtoMap.containsKey(i.getLineId())){
                HangerLineViewDto hangerLineViewDto = finalHangerLineViewDtoMap.get(i.getLineId());
                i.setLineName(hangerLineViewDto.getLineName());
            }
            if (modelMap.containsKey(i.getModelId())){
                Model model = modelMap.get(i.getModelId());
                i.setModelCode(model.getModelCode());
            }
            if (processMap.containsKey(i.getModelAnalysisProcessId())){
                ModelAnalysisProcess modelAnalysisProcess = processMap.get(i.getModelAnalysisProcessId());
                i.setComponentName(modelAnalysisProcess.getComponentName());
                i.setWorkshopNo(modelAnalysisProcess.getWorkshopNo());
                i.setWorkshopName(modelAnalysisProcess.getWorkshopName());
            }

            ObjectNode node = JsonUtils.createJson();
            list.add(node);
            node.put("id",i.getId());
            node.put("tenantId",i.getTenantId());
            node.put("modelId",i.getModelId());
            node.put("lineId",i.getLineId());
            node.put("applicant",i.getApplicant());
            node.put("patchDate",i.getPatchDate().toString());
            node.put("modelAnalysisProcessId",i.getModelAnalysisProcessId());
            node.put("remark",i.getRemark());
            node.put("sort",i.getSort());
            node.put("creator",i.getCreator());
            node.put("createName",i.getCreateName());
            node.put("createTime",i.getCreateTime().toString());
            node.put("updater",i.getUpdater());
            node.put("updateName",i.getUpdateName());
            node.put("updateTime",i.getUpdateTime().toString());
            node.put("lineName",i.getLineName());
            node.put("modelCode",i.getModelCode());
            node.put("componentName",i.getComponentName());
            node.put("workshopNo",i.getWorkshopNo());
            node.put("workshopName",i.getWorkshopName());
            if (StrUtil.isNotBlank(i.getPatchTypeCodes())&&StrUtil.isNotBlank(i.getPatchTypeValues())){
                BigDecimal total = BigDecimal.ZERO;
                String[] typeCodeList = i.getPatchTypeCodes().split(",");
                String[] typeValueList = i.getPatchTypeValues().split(",");
                Map<String, String> typeMap = new HashMap<>();
                if (typeCodeList.length == typeValueList.length){
                    for (int j = 0; j < typeCodeList.length; j++) {
                        node.put(typeCodeList[j],typeValueList[j]);
                        typeMap.put(typeCodeList[j],typeValueList[j]);
                        total = total.add(new BigDecimal(typeValueList[j]));
                    }
                }
                // 借用下vo 返回前端数据
                List<PatchTypesPostVo> patchTypesPostVo =new ArrayList<>();
                dataDictionaryDetailViewDtoMap.forEach((k, v)->{
                    PatchTypesPostVo p = new PatchTypesPostVo();
                    p.setDictCode(v.getDictCode());
                    p.setDictName(v.getDictName());
                    if (typeMap.containsKey(v.getDictCode())){
                        p.setPatchTypeValue(typeMap.get(v.getDictCode()));
                    }
                    patchTypesPostVo.add(p);
                });
                node.putPOJO("patchTypePostVoList",patchTypesPostVo);
                node.putPOJO("total",total);
            }
        });

        Page page = PageMapper.INSTANCE.mapping(patchManageViewDtoPageInfo);
        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("data",list);
        return RestResult.success(returnNode,page);
    }

    private Map<String, DataDictionaryDetailViewDto> getDetailViewDtoMap() {
        Map<String, DataDictionaryDetailViewDto> dataDictionaryDetailViewDtoMap = new HashMap<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient
                .queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.PATCH_TYPE.getCode()).build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)){
             dataDictionaryDetailViewDtoMap = dataDictionaryDetailViewDtos.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, Function.identity()));
        }
        return dataDictionaryDetailViewDtoMap;
    }

    private Map<String, ModelAnalysisProcess> getProcessMap(PageInfo<PatchManageViewDto> patchManageViewDtoPageInfo) {
        Map<String, ModelAnalysisProcess> processMap = new HashMap<>();
        List<String> processIdList = patchManageViewDtoPageInfo.getList().stream().map(PatchManageViewDto::getModelAnalysisProcessId).distinct().toList();
        if (CollUtil.isNotEmpty(processIdList)){
            List<ModelAnalysisProcess> modelAnalysisProcesses = modelAnalysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder().idList(processIdList).build());
            if (CollUtil.isNotEmpty(modelAnalysisProcesses)){
                processMap = modelAnalysisProcesses.stream().collect(Collectors.toMap(ModelAnalysisProcess::getId, item -> item));
            }
        }
        return processMap;
    }

    private Map<String, Model> getModelMap(PageInfo<PatchManageViewDto> patchManageViewDtoPageInfo) {
        Map<String, Model> modelMap = new HashMap<>();
        List<String> modelIdList = patchManageViewDtoPageInfo.getList().stream().map(PatchManageViewDto::getModelId).distinct().toList();
        if (CollUtil.isNotEmpty(modelIdList)){
            List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isNotEmpty(models)){
                modelMap = models.stream().collect(Collectors.toMap(Model::getId, item -> item));
            }
        }
        return modelMap;
    }

    /**
     * 查询补片管理动态表标题
     *
     * @return {@link Object }
     * @author lifuhao
     * @date 2024/09/13 21:24:29
     */
    @Override
    public RestResult<ObjectNode> queryPatchManageTableTitle() {

        List<ObjectNode> columnsList = new ArrayList<>();
        ObjectNode vo = JsonUtils.createJson();
        vo.put("rowKey", IdUtil.getSnowflakeNextIdStr());
        vo.put("isShowIndex",true);
        vo.put("leftFixedColNum",1);
        vo.put("rightFixedColNum",1);
        vo.put("isCanDrawerColVW",true);
        vo.put("operationConfig",JsonUtils.createJson().put("width",100));
        vo.putPOJO("columns",columnsList);

        columnsList.add(JsonUtils.createJson().put("title","款号").put("dataIndex","modelCode"));
        columnsList.add(JsonUtils.createJson().put("title","补片日期").put("dataIndex","patchDate"));
        columnsList.add(JsonUtils.createJson().put("title","申请人").put("dataIndex","applicant"));
        columnsList.add(JsonUtils.createJson().put("title","班组名称").put("dataIndex","lineName"));
        columnsList.add(JsonUtils.createJson().put("title","部件名称").put("dataIndex","componentName"));
        columnsList.add(JsonUtils.createJson().put("title","工序代码").put("dataIndex","workshopNo"));
        columnsList.add(JsonUtils.createJson().put("title","工序名称").put("dataIndex","workshopName"));

        // 数据字典
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient
                .queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.PATCH_TYPE.getCode()).build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)){
            List<String> dictCodes = dataDictionaryDetailViewDtos.stream().sorted(Comparator.comparing(DataDictionaryDetailViewDto::getDictSort)).map(DataDictionaryDetailViewDto::getDictCode).toList();
            List<String> dictNames = dataDictionaryDetailViewDtos.stream().sorted(Comparator.comparing(DataDictionaryDetailViewDto::getDictSort)).map(DataDictionaryDetailViewDto::getDictName).toList();
            if (dictCodes.size() == dictNames.size()){
                for (int i = 0; i < dictNames.size(); i++) {
                    if (dictNames.get(i).length() > 6){
                        columnsList.add(JsonUtils.createJson().put("title",dictNames.get(i)).put("dataIndex",dictCodes.get(i)).put("width",150));
                    }else {
                        columnsList.add(JsonUtils.createJson().put("title",dictNames.get(i)).put("dataIndex",dictCodes.get(i)));
                    }
                }
            }
        }
        columnsList.add(JsonUtils.createJson().put("title","合计").put("dataIndex","total"));
        return RestResult.success(JsonUtils.createJson().putPOJO("tableConfig",vo));
    }
}
