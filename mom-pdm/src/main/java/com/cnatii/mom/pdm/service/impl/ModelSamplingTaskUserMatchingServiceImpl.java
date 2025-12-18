package com.cnatii.mom.pdm.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataStyleClassifyClient;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataStyleClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskUserMatchingAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskUserMatchingQueryDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskProocessBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskUserMatchingBiz;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskProocess;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskUserMatching;
import com.cnatii.mom.pdm.service.ModelSamplingTaskUserMatchingService;
import com.cnatii.mom.pdm.vo.poi.EasyModelSamplingTaskUserMatchingVo;
import io.swagger.v3.core.util.Json;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 打版任务用户匹配表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-11-10
 */
@Service
@RequiredArgsConstructor
public class ModelSamplingTaskUserMatchingServiceImpl implements ModelSamplingTaskUserMatchingService {

    @Resource
    private final ModelSamplingTaskUserMatchingBiz biz;
    @Resource
    private final ProductModelClient productModelClient;
    @Resource
    private final AccountUserClient accountUserClient;
    @Resource
    private final ModelSamplingTaskProocessBiz modelSamplingTaskProocessBiz;
    @Resource
    private final DataBrandClient dataBrandClient;
    @Resource
    private final DataDictionaryDetailClient dictionaryDetailClient;
    @Resource
    private final DataStyleClassifyClient dataStyleClassifyClient;


    @Override
    public RestResult<String> importExcel(MultipartFile file) {
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyModelSamplingTaskUserMatchingVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyModelSamplingTaskUserMatchingVo.class, params);
        } catch (Exception e) {
            return RestResult.fail("导入Excel出错");
        }
        if (CollUtil.isEmpty(importList)){
            throw new CheckedException("没有数据");
        }
        List<String> quarterList = importList.stream().map(EasyModelSamplingTaskUserMatchingVo::getQuarterDictionaryDetailCode).distinct().toList();
        List<String> modelCodeList = importList.stream().map(EasyModelSamplingTaskUserMatchingVo::getModelCode).distinct().toList();
//        if (quarterList.size() > 1) {
//            throw new CheckedException("只能导入相同季度的数据");
//        }

        List<ModelSamplingTaskUserMatchingAddDto> addDtoList = new ArrayList<>();
        List<String> messageList = new ArrayList<>();

        // 处理导入数据
        processingImportedData(importList, quarterList, messageList, addDtoList);

//        if (CollUtil.isNotEmpty(messageList)){
//            throw new CheckedException("导入失败：" + String.join("\n", messageList));
//        }




//        List<ModelSamplingTaskUserMatching> modelSamplingTaskUserMatchings = biz.queryList(ModelSamplingTaskUserMatchingQueryDto.builder()
//                .quarterDictionaryDetailName(quarterList.get(0))
//                .build());
//        if (CollUtil.isNotEmpty(modelSamplingTaskUserMatchings)){
//            biz.removeBatchByIds(modelSamplingTaskUserMatchings);
//        }
        
        if (CollUtil.isNotEmpty(addDtoList)){

            // 当前季度数据存在 则先删除后新增
            QueryWrapper<ModelSamplingTaskUserMatching> matchingQueryWrapper = new QueryWrapper<>();
            matchingQueryWrapper.in("quarter_dictionary_detail_code",quarterList);
            matchingQueryWrapper.in("model_code",modelCodeList);
            biz.remove(matchingQueryWrapper);

            biz.batchAdd(addDtoList);
        }

        //导入匹配返回校验
        String resultStr = "导入成功";
        if (CollUtil.isNotEmpty(messageList)){
            resultStr = JSONObject.toJSONString(messageList);
        }

        return RestResult.success(resultStr);
    }

    /**
     * 根据条件筛选进行匹配纸样师
     * @param queryDto
     * @return
     */
    @Override
    public Boolean match(ModelSamplingTaskUserMatchingQueryDto queryDto) {

        if (StrUtil.isBlank(queryDto.getQuarterDictionaryDetailCode())
                || StrUtil.isBlank(queryDto.getBrandId())) {
            throw new CheckedException("请选择季度和品牌");
        }

        List<ModelSamplingTaskUserMatching> modelSamplingTaskUserMatchings = biz.queryList(queryDto);
        if (CollUtil.isEmpty(modelSamplingTaskUserMatchings)){
            throw new CheckedException("没有匹配的数据");
        }

        // 按照款式编码+季度+品牌进行分组
        Map<String, List<ModelSamplingTaskUserMatching>> modelSamplingTaskUserMatchingMap = modelSamplingTaskUserMatchings.stream().collect(Collectors.groupingBy(s -> s.getModelCode() + s.getQuarterDictionaryDetailCode() + s.getBrandId()));

        // 获取符合匹配条件的所有款式
        List<ModelSamplingTaskProocess> modelSamplingTaskProocesses = new ArrayList<>();
        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        List<ModelViewDto> modelViewDtos = getModelViewDtos(modelSamplingTaskUserMatchings);
        if (CollUtil.isNotEmpty(modelViewDtos)) {
            modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
            modelSamplingTaskProocesses = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder()
                    .modelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList()).build());
        }

        List<ModelSamplingTaskProocess> updateList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelSamplingTaskProocesses)) {
            // 只保留责任人为空的 去做匹配
            Map<String, List<ModelSamplingTaskProocess>> modelSamplingTaskProcessMap = modelSamplingTaskProocesses.stream()
                    .filter(s -> StrUtil.isBlank(s.getDefaultResponsibilityPersonId()))
                    .collect(Collectors.groupingBy(ModelSamplingTaskProocess::getModelId));

            Map<String, List<ModelSamplingTaskUserMatching>> finalModelSamplingTaskUserMatchingMap = modelSamplingTaskUserMatchingMap;
            Map<String, ModelViewDto> finalModelViewDtoMap = modelViewDtoMap;
            modelSamplingTaskProcessMap.forEach((modelId, modelSamplingTaskProocessList) -> {

                if (!finalModelViewDtoMap.containsKey(modelId)) {
                    return;
                }

                // 根据款+季度+品牌 拿到对应导入纸样师的数据
                ModelViewDto modelViewDto = finalModelViewDtoMap.get(modelId);
                String key = modelViewDto.getModelCode() + modelViewDto.getQuarterDictionaryDetailCode() + modelViewDto.getBrandId();
                if (!finalModelSamplingTaskUserMatchingMap.containsKey(key)) {
                    return;
                }

                Set<String> userIdSet = new HashSet<>();
                Set<String> userNameSet = new HashSet<>();
                finalModelSamplingTaskUserMatchingMap.get(key).forEach(modelSamplingTaskUserMatching -> {
                    userIdSet.add(modelSamplingTaskUserMatching.getUserId());
                    userNameSet.add(modelSamplingTaskUserMatching.getUserName());
                });
                // 赋值
                modelSamplingTaskProocessList.forEach(modelSamplingTaskProocess -> {
                    modelSamplingTaskProocess.setDefaultResponsibilityPersonId(userIdSet.stream().collect(Collectors.joining(",")));
                    modelSamplingTaskProocess.setDefaultResponsibilityPersonName(userNameSet.stream().collect(Collectors.joining(",")));
                });
                updateList.addAll(modelSamplingTaskProocessList);
            });
        }

        if (CollUtil.isNotEmpty(updateList)) {
            modelSamplingTaskProocessBiz.updateBatchById(updateList);
        }

        return Boolean.TRUE;
    }

    /**
     * 获取款式信息
     * @param modelSamplingTaskUserMatchings
     * @return
     */
    private List<ModelViewDto> getModelViewDtos(List<ModelSamplingTaskUserMatching> modelSamplingTaskUserMatchings) {
        List<String> modelCodeList = modelSamplingTaskUserMatchings.stream().map(ModelSamplingTaskUserMatching::getModelCode).distinct().toList();
        List<String> quarterList = modelSamplingTaskUserMatchings.stream().map(ModelSamplingTaskUserMatching::getQuarterDictionaryDetailCode).distinct().toList();
        List<String> brandIdList = modelSamplingTaskUserMatchings.stream().map(ModelSamplingTaskUserMatching::getBrandId).distinct().toList();

        List<ModelViewDto> modelViewDtos = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelCodeList) || CollUtil.isNotEmpty(quarterList) || CollUtil.isNotEmpty(brandIdList)){
            modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().modelCodeList(modelCodeList)
                    .brandIdList(brandIdList).quarterDictionaryDetailCodeList(quarterList).build());
        }
        return modelViewDtos;
    }

    /**
     * 处理导入的数据
     * @param importList
     * @param quarterList
     * @param messageList
     * @param addDtoList
     */
    private void processingImportedData(List<EasyModelSamplingTaskUserMatchingVo> importList, List<String> quarterList,
                                        List<String> messageList, List<ModelSamplingTaskUserMatchingAddDto> addDtoList) {
        // 获取纸样师信息
        Map<String, List<AccountUserViewDto>> userMap = getUserMap(importList);
        // 获取款式信息
        Map<String, List<ModelViewDto>> modelCodeMap = getModelCodeMap(importList, quarterList);
        // 查询季度信息
        Map<String, String> quarterMap = getQuarter(quarterList);
        // 查询品牌信息
        Map<String, List<DataBrandViewDto>> brandNameMap = getBrandNameMap(importList);
        // 获取品名
        Map<String, List<DataStyleClassifyViewDto>> styleClassifyNameMap = getStyleClassifyNameMap(importList);

        //行数提示，去除表头实际从第二行开始
        int line = 2;
        for (EasyModelSamplingTaskUserMatchingVo importVo : importList) {

            if (StrUtil.isBlank(importVo.getModelCode())){
                messageList.add("第" + line + "行，款号为空");
                continue;
            }
            if (StrUtil.isBlank(importVo.getQuarterDictionaryDetailCode())){
                messageList.add("第" + line + "行，季度为空");
                continue;
            }
            if (StrUtil.isBlank(importVo.getBrandName()) || !brandNameMap.containsKey(importVo.getBrandName())){
                messageList.add("第" + line + "行，品牌为空或不存在 请核对");
                continue;
            }
            if (StrUtil.isBlank(importVo.getUserName())){
                messageList.add("第" + line + "行，纸样师为空");
                continue;
            }

            if (!quarterMap.containsKey(importVo.getQuarterDictionaryDetailCode())){
                messageList.add("第" + line + "行，季度未维护");
                continue;
            }

            List<ModelViewDto> modelViewDtos = modelCodeMap.get(importVo.getModelCode() + "," + importVo.getQuarterDictionaryDetailCode());
            if (CollUtil.isEmpty(modelViewDtos)){
                messageList.add("第" + line + "行，款号不存在,请确认后重新导入");
                continue;
            }


            if (!userMap.containsKey(importVo.getUserName())){
                messageList.add("第" + line + "行，纸样师不存在,请确认后重新导入");
                continue;
            }
            if (StrUtil.isNotBlank(importVo.getStyleClassifyName()) && !styleClassifyNameMap.containsKey(importVo.getStyleClassifyName())){
                messageList.add("第" + line + "行，品名不存在 请核对");
                continue;
            }

            DataBrandViewDto brandViewDto = brandNameMap.get(importVo.getBrandName()).get(0);
            DataStyleClassifyViewDto dataStyleClassifyViewDto = styleClassifyNameMap.get(importVo.getStyleClassifyName()).get(0);
            addDtoList.add(ModelSamplingTaskUserMatchingAddDto.builder()
                    .modelCode(importVo.getModelCode())
                    .quarterDictionaryDetailCode(importVo.getQuarterDictionaryDetailCode())
                    .quarterDictionaryDetailName(quarterMap.get(importVo.getQuarterDictionaryDetailCode()))
                    .brandId(brandViewDto.getId())
                    .brandName(brandViewDto.getBrandName())
                    .styleClassifyName(dataStyleClassifyViewDto.getName())
                    .styleClassifyId(dataStyleClassifyViewDto.getId())
                    .userName(importVo.getUserName())
                    .userId(userMap.get(importVo.getUserName()).get(0).getId()).build());
            
            line++;
        }
    }

    /**
     * 获取款式信息
     * @param importList
     * @return
     */
    private Map<String, List<DataStyleClassifyViewDto>> getStyleClassifyNameMap(List<EasyModelSamplingTaskUserMatchingVo> importList) {
        List<String> styleClassifyNameList = importList.stream().map(EasyModelSamplingTaskUserMatchingVo::getStyleClassifyName).distinct().filter(StrUtil::isNotBlank).toList();
        Map<String, List<DataStyleClassifyViewDto>> dataStyleClassifyMap = new HashMap<>();
        if (CollUtil.isNotEmpty(styleClassifyNameList)) {
            List<DataStyleClassifyViewDto> styleClassifyList = dataStyleClassifyClient.queryList(DataStyleClassifyQueryDto.builder()
                    .nameList(styleClassifyNameList).build());
            if (CollUtil.isNotEmpty(styleClassifyList)) {
                dataStyleClassifyMap = styleClassifyList.stream().collect(Collectors.groupingBy(DataStyleClassifyViewDto::getName));
            }
        }
        return dataStyleClassifyMap;
    }

    /**
     * 获取季度数据
     * @param quarterList
     * @return
     */
    private Map<String, String> getQuarter(List<String> quarterList) {
        if (CollUtil.isEmpty(quarterList)) {
            throw new ServiceException("季度不能为空");
        }
        List<DataDictionaryDetailViewDto> quarterDtoList = dictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictCodeList(quarterList)
                .dictionaryCode(SelectDataSource.QUARTER.getCode()).build());
        if (CollUtil.isEmpty(quarterDtoList)){
            throw new ServiceException("导入季度不存在");
        }

        Map<String, String> quarterMap = quarterDtoList.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName));
        return quarterMap;
    }

    /**
     * 获取品牌信息
     * @param importList
     * @return
     */
    private Map<String, List<DataBrandViewDto>> getBrandNameMap(List<EasyModelSamplingTaskUserMatchingVo> importList) {
        Map<String, List<DataBrandViewDto>> brandNameMap = new HashMap<>();
        List<String> brandNameList = importList.stream().map(EasyModelSamplingTaskUserMatchingVo::getBrandName).distinct().toList();
        List<DataBrandViewDto> dataBrandViewDtos = dataBrandClient.queryList(DataBrandQueryDto.builder().brandNameList(brandNameList).build());
        if (CollUtil.isNotEmpty(dataBrandViewDtos)){
            brandNameMap = dataBrandViewDtos.stream().collect(Collectors.groupingBy(DataBrandViewDto::getBrandName));
        }
        return brandNameMap;
    }

    /**
     * 获取纸样师信息
     * @param importList
     * @return
     */
    private Map<String, List<AccountUserViewDto>> getUserMap(List<EasyModelSamplingTaskUserMatchingVo> importList) {
        List<String> userList = importList.stream().map(EasyModelSamplingTaskUserMatchingVo::getUserName).distinct().toList();
        List<AccountUserViewDto> userViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().nameList(userList).build());
        Map<String, List<AccountUserViewDto>> accountUserMap = new HashMap<>();
        if (CollUtil.isNotEmpty(userViewDtos)){
            accountUserMap = userViewDtos.stream().collect(Collectors.groupingBy(AccountUserViewDto::getName));
        }
        return accountUserMap;
    }

    /**
     * 获取款式信息
     * @param importList
     * @param quarterList
     * @return
     */
    private Map<String, List<ModelViewDto>> getModelCodeMap(List<EasyModelSamplingTaskUserMatchingVo> importList, List<String> quarterList) {
        List<String> modelList = importList.stream().map(EasyModelSamplingTaskUserMatchingVo::getModelCode).filter(StrUtil::isNotBlank).distinct().toList();
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder()
//                .quarterDictionaryDetailCode(quarterList.get(0))
                .quarterDictionaryDetailCodeList(quarterList)
                .modelCodeList(modelList)
                .build());
        // 按照款号进行分组
        Map<String, List<ModelViewDto>> modelCodeMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelViewDtos)){
            modelCodeMap = modelViewDtos.stream().collect(Collectors.groupingBy(g -> g.getModelCode() +","+ g.getQuarterDictionaryDetailCode()));
        }
        return modelCodeMap;
    }
}
