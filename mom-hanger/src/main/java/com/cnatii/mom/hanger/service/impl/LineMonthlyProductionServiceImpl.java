package com.cnatii.mom.hanger.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.hanger.dto.add.LineMonthlyProductionAddDto;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.query.LineMonthlyProductionQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.LineMonthlyProductionViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.hanger.biz.LineMonthlyProductionBiz;
import com.cnatii.mom.hanger.entity.LineMonthlyProduction;
import com.cnatii.mom.hanger.service.LineMonthlyProductionService;
import com.cnatii.mom.hanger.service.LineService;
import com.cnatii.mom.hanger.vo.input.LineMonthlyProductionImportVo;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 吊挂产线月计划产值表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-03-20
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class LineMonthlyProductionServiceImpl implements LineMonthlyProductionService {

    private final LineMonthlyProductionBiz biz;
    private final AccountDeptClient deptClient;
    private final DataDictionaryDetailClient dataDictionaryDetailClient;

    private final ProductModelClient modelClient;

    private final LineService service;

    @Override
    public PageInfo<LineMonthlyProductionViewDto> queryLineMonthlyProductionPage(LineMonthlyProductionQueryDto queryLineMonthlyProductionDto) {

        List<AccountDeptViewDto> accountDeptViewDtos = deptClient.queryListByLineId(AccountDeptQueryDto.builder().build());
        Map<String, List<AccountDeptViewDto>> accountDeptViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(accountDeptViewDtos)){
            accountDeptViewDtoMap = accountDeptViewDtos.stream().collect(Collectors.groupingBy(AccountDeptViewDto::getId));
        }

        PageInfo<LineMonthlyProductionViewDto> lineMonthlyProductionViewDtoPageInfo = biz.queryLineMonthlyProductionPage(queryLineMonthlyProductionDto);
        if (lineMonthlyProductionViewDtoPageInfo == null){
            return null;
        }
        List<HangerLineViewDto> hangerLineViewDtos = service.queryList(HangerLineQueryDto.builder().build());
        Map<String, HangerLineViewDto> hangerLineViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(hangerLineViewDtos)){
            hangerLineViewDtoMap = hangerLineViewDtos.stream().collect(Collectors.toMap(HangerLineViewDto::getId, Function.identity()));
        }

        for (LineMonthlyProductionViewDto lineMonthlyProductionViewDto : lineMonthlyProductionViewDtoPageInfo.getList()) {
            if (hangerLineViewDtoMap.containsKey(lineMonthlyProductionViewDto.getLineId())){
                HangerLineViewDto hangerLineViewDto = hangerLineViewDtoMap.get(lineMonthlyProductionViewDto.getLineId());
                lineMonthlyProductionViewDto.setLineName(hangerLineViewDto.getLineName());
            }
            if (accountDeptViewDtoMap.containsKey(lineMonthlyProductionViewDto.getDeptId())){
                List<AccountDeptViewDto> accountDeptViewDtoList = accountDeptViewDtoMap.get(lineMonthlyProductionViewDto.getDeptId());
                if (CollUtil.isNotEmpty(accountDeptViewDtoList)){
                    lineMonthlyProductionViewDto.setDeptName(accountDeptViewDtoList.get(0).getName());
                }
            }
        }
        return lineMonthlyProductionViewDtoPageInfo;
    }

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/03/22 10:18:22
     */
    @Override
    public Boolean add(LineMonthlyProductionAddDto addDto) {

        ModelViewDto modelViewDto = modelClient.queryById(addDto.getModelId());
        if (modelViewDto == null){
            throw new IllegalArgumentException("款号不存在");
        }
        addDto.setModelCode(modelViewDto.getModelCode());

        // 校验年份 月份是否存在
        List<LineMonthlyProduction> lineMonthlyProductions = biz.queryList(LineMonthlyProductionQueryDto.builder()
                .yearName(addDto.getYearName())
                .modelId(addDto.getModelId())
                .deptId(addDto.getDeptId())
                .monthName(addDto.getMonthName())
                .build());

        if (CollUtil.isNotEmpty(lineMonthlyProductions)){
            throw new IllegalArgumentException("当前班组当前款年份月份已存在");
        }
        return biz.add(addDto);
    }

    /**
     * 导入数据
     *
     * @param file 文件
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/03/24 14:55:00
     */
    @Override
    public Boolean importValue(MultipartFile file) {

        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<LineMonthlyProductionImportVo> thisMonthProductionList = null;
        try {
            thisMonthProductionList = ExcelImportUtil.importExcel(fileStream, LineMonthlyProductionImportVo.class, params);
        } catch (Exception e) {
            log.error("料率导入失败:{}", e.getMessage());
            return false;
        }
        //1. 校验导入数据
        if (CollUtil.isEmpty(thisMonthProductionList)) {
            throw new CheckedException("表格为空，无可导入的数据");
        }

        // 处理导入数据
        processingImportedData(thisMonthProductionList);

        return Boolean.TRUE;
    }

    /**
     * 处理导入数据
     *
     * @param thisMonthProductionList 本月生产清单
     * @author lifuhao
     * @date 2025/04/10 19:21:44
     */
    private void processingImportedData(List<LineMonthlyProductionImportVo> thisMonthProductionList) {
        // thisMonthProductionList 根据班组,款号,年份,月份 分组过滤出 重复的
        checkDistinct(thisMonthProductionList);

        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉  一选 头版,首样,二选 销样 大货样衣等等
        List<String> dictCodeList = getDictCodeList();

        Map<String, List<ModelViewDto>> modelViewDtoMap = getModelViewDtoMap(thisMonthProductionList, dictCodeList);

        Map<String, List<AccountDeptViewDto>> accountNameMap = getAccountNameMap(thisMonthProductionList);

        // 查询现有的数据
        Map<String, List<LineMonthlyProduction>> lineMonthlyProductionMap = getLineMonthlyProductionMap();

        List<LineMonthlyProduction> updateList = new ArrayList<>();
        List<LineMonthlyProduction> addList = new ArrayList<>();
        for (LineMonthlyProductionImportVo l : thisMonthProductionList) {
            if (!accountNameMap.containsKey(l.getDeptName())){
                continue;
            }
            AccountDeptViewDto accountDeptViewDto = accountNameMap.get(l.getDeptName()).get(0);

            String key = l.getDeptName() + "-" + l.getModelCode()+ "-" + l.getYearName() + "-" + l.getMonthName();
            if (lineMonthlyProductionMap.containsKey(key)){
                // 存在则修改
                List<LineMonthlyProduction> lineMonthlyProductionList = lineMonthlyProductionMap.get(key);
                for (LineMonthlyProduction lineMonthlyProduction : lineMonthlyProductionList) {
                    lineMonthlyProduction.setPlannedProduction(l.getPlannedProduction());
                }
                updateList.addAll(lineMonthlyProductionList);
            }else {
                // 不存在则新增
                LineMonthlyProduction lineMonthlyProduction = new LineMonthlyProduction();
                lineMonthlyProduction.setDeptId(accountDeptViewDto.getId());
                lineMonthlyProduction.setModelCode(l.getModelCode());
                if (modelViewDtoMap.containsKey(l.getModelCode())){
                    lineMonthlyProduction.setModelId(modelViewDtoMap.get(l.getModelCode()).get(0).getId());
                }
                lineMonthlyProduction.setYearName(l.getYearName());
                lineMonthlyProduction.setMonthName(l.getMonthName());
                lineMonthlyProduction.setPlannedProduction(l.getPlannedProduction());
                addList.add(lineMonthlyProduction);
            }

        }
        if (CollUtil.isNotEmpty(updateList)){
            biz.updateBatchById(updateList);
        }
        if (CollUtil.isNotEmpty(addList)){
            biz.saveBatch(addList);
        }
    }

    private Map<String, List<LineMonthlyProduction>> getLineMonthlyProductionMap() {
        List<LineMonthlyProduction> lineMonthlyProductions = biz.queryList(LineMonthlyProductionQueryDto.builder().build());
        Map<String, List<LineMonthlyProduction>> lineMonthlyProductionMap = new HashMap<>();
        if (CollUtil.isNotEmpty(lineMonthlyProductions)){
            lineMonthlyProductionMap = lineMonthlyProductions.stream().collect(Collectors.groupingBy(s -> s.getDeptId() + "-"+ s.getModelCode() + "-" + s.getYearName() + "-" + s.getMonthName()));
        }
        return lineMonthlyProductionMap;
    }

    private List<String> getDictCodeList() {
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)){
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }
        return dictCodeList;
    }

    private Map<String, List<AccountDeptViewDto>> getAccountNameMap(List<LineMonthlyProductionImportVo> thisMonthProductionList) {
        List<String> deptNameList = thisMonthProductionList.stream().map(LineMonthlyProductionImportVo::getDeptName).distinct().toList();
        Map<String, List<AccountDeptViewDto>> accountNameMap = new HashMap<>();
        List<AccountDeptViewDto> accountDeptViewDtos = deptClient.queryListByLineId(AccountDeptQueryDto.builder().build());
        if (CollUtil.isNotEmpty(accountDeptViewDtos)){
            List<String> accountNameList = accountDeptViewDtos.stream().map(AccountDeptViewDto::getName).distinct().toList();
            List<String> noDeptNameList = deptNameList.stream().filter(s -> !accountNameList.contains(s)).toList();
            if (CollUtil.isNotEmpty(noDeptNameList)){
                throw new CheckedException("导入的班组不存在:" + StringUtils.join(noDeptNameList, ","));
            }
            accountNameMap = accountDeptViewDtos.stream().collect(Collectors.groupingBy(AccountDeptViewDto::getName));
        }
        return accountNameMap;
    }

    private Map<String, List<ModelViewDto>> getModelViewDtoMap(List<LineMonthlyProductionImportVo> thisMonthProductionList, List<String> dictCodeList) {
        Map<String, List<ModelViewDto>> modelViewDtoMap = new HashMap<>();
        List<String> modelCodeList = thisMonthProductionList.stream().map(LineMonthlyProductionImportVo::getModelCode).distinct().toList();
        if (CollUtil.isNotEmpty(modelCodeList)){
            List<ModelViewDto> modelViewDtos = modelClient.queryList(ModelQueryDto.builder().modelCodeList(modelCodeList).notStageDictionaryDetailCodeList(dictCodeList).build());
            if (CollUtil.isEmpty(modelViewDtos)){
                throw new CheckedException("导入的款号不存在");
            }
            List<String> proModelCodeList = modelViewDtos.stream().map(ModelViewDto::getModelCode).distinct().toList();
            List<String> noModelCodeList = modelCodeList.stream().filter(s -> !proModelCodeList.contains(s)).toList();
            if (CollUtil.isNotEmpty(noModelCodeList)){
                throw new CheckedException("导入的款号不存在:" + StringUtils.join(noModelCodeList, ","));
            }
            modelViewDtoMap = modelViewDtos.stream().collect(Collectors.groupingBy(ModelViewDto::getModelCode));
        }
        return modelViewDtoMap;
    }

    private static void checkDistinct(List<LineMonthlyProductionImportVo> thisMonthProductionList) {
        Map<String, List<LineMonthlyProductionImportVo>> distinctMap = thisMonthProductionList.stream().collect(Collectors.groupingBy(s -> s.getDeptName() + "-" + s.getModelCode() + "-" + s.getYearName() + "-" + s.getMonthName()));
        // 过滤出value 大于1的
        List<String> messageList = new ArrayList<>();
        distinctMap.forEach((k, v) -> {
            List<LineMonthlyProductionImportVo> list = distinctMap.get(k);
            if (list.size() > 1){
                messageList.add(k);
            }
        });

        if (CollUtil.isNotEmpty(messageList)) {
            throw new CheckedException(StringUtils.join(messageList, ",") + "存在重复数据，请检查");
        }
    }
}
