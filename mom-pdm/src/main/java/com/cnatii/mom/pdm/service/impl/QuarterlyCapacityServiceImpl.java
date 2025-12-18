package com.cnatii.mom.pdm.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.pdm.dto.add.QuarterlyCapacityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.QuarterlyCapacityModifyDto;
import com.cnatii.mom.common.pdm.dto.query.QuarterlyCapacityQueryDto;
import com.cnatii.mom.pdm.biz.QuarterlyCapacityBiz;
import com.cnatii.mom.pdm.entity.QuarterlyCapacity;
import com.cnatii.mom.pdm.service.QuarterlyCapacityService;
import com.cnatii.mom.pdm.vo.poi.EasyQuarterlyCapacityVo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * <p>
 * 开发季度产能表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-10-17
 */
@Service
public class QuarterlyCapacityServiceImpl implements QuarterlyCapacityService {
    @Resource
    private QuarterlyCapacityBiz biz;

    @Resource
    private DataDictionaryDetailClient detailClient;


    /**
     * 生成开发季度产能表
     *
     * @param addDto 新增参数
     * @return {@link Boolean }
     */
    @Override
    public Boolean add(QuarterlyCapacityAddDto addDto) {
        // 校验
        QuarterlyCapacity quarterlyCapacity = biz.queryByModel(QuarterlyCapacityQueryDto.builder()
                .quarterDictionaryDetailCode(addDto.getQuarterDictionaryDetailCode())
                .stageDictionaryDetailCode(addDto.getStageDictionaryDetailCode())
                .styleCategoryCode(addDto.getStyleCategoryCode()).build());
        if (quarterlyCapacity != null) {
            throw new ServiceException("季度产能存在重复值，请检查！");
        }

        // 1、处理字典数据
        addDto.setQuarterDictionaryDetailName(getDictionaryName(SelectDataSource.QUARTER.getCode(),
                addDto.getQuarterDictionaryDetailCode()));
        addDto.setStageDictionaryDetailName(getDictionaryName(SelectDataSource.DEVELOPMENT_PHASE.getCode(),
                addDto.getStageDictionaryDetailCode()));
        addDto.setStyleCategoryName(getDictionaryName(SelectDataSource.STYLE_CATEGORY.getCode(), addDto.getStyleCategoryCode()));

        return biz.add(addDto);
    }


    /**
     * 处理字典数据
     *
     * @param dictionaryCode 字典code
     * @param dictCode       字典编码
     * @return {@link String }
     */
    private String getDictionaryName(String dictionaryCode, String dictCode) {
        DataDictionaryDetailViewDto detailViewDto = detailClient.queryByModel(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(dictionaryCode).dictCode(dictCode).build());
        if (detailViewDto == null) {
            return null;
        }
        return detailViewDto.getDictName();
    }


    /**
     * 修改开发季度产能表
     *
     * @param modifyDto 修改参数
     * @return {@link Boolean }
     */
    @Override
    public Boolean update(QuarterlyCapacityModifyDto modifyDto) {
        QuarterlyCapacity quarterlyCapacity = biz.queryByModel(QuarterlyCapacityQueryDto.builder()
                .neId(modifyDto.getId())
                .quarterDictionaryDetailCode(modifyDto.getQuarterDictionaryDetailCode())
                .stageDictionaryDetailCode(modifyDto.getStageDictionaryDetailCode())
                .styleCategoryCode(modifyDto.getStyleCategoryCode()).build());
        if (quarterlyCapacity != null) {
            throw new ServiceException("季度产能存在重复值，请检查！");
        }
        modifyDto.setQuarterDictionaryDetailName(getDictionaryName(SelectDataSource.QUARTER.getCode(), modifyDto.getQuarterDictionaryDetailCode()));
        modifyDto.setStageDictionaryDetailName(getDictionaryName(SelectDataSource.DEVELOPMENT_PHASE.getCode(), modifyDto.getStageDictionaryDetailCode()));
        modifyDto.setStyleCategoryName(getDictionaryName(SelectDataSource.STYLE_CATEGORY.getCode(), modifyDto.getStyleCategoryCode()));
        return biz.update(modifyDto);
    }

    /**
     * 导入开发季度产能表
     *
     * @param file 文件
     * @return {@link Boolean }
     */
    @Override
    public Boolean importExcel(MultipartFile file) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }

        ImportParams params = new ImportParams();
        List<EasyQuarterlyCapacityVo> importMapList;
        try {
            importMapList = ExcelImportUtil.importExcel(fileStream, EasyQuarterlyCapacityVo.class, params);
        } catch (Exception e) {
            throw new ServiceException("导入Excel出错");
        }
        if (CollUtil.isEmpty(importMapList)) {
            throw new ServiceException("导入数据为空");
        }

        // 1、处理字典数据(批量)
        List<DataDictionaryDetailViewDto> detailViewDtoList = detailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCodeList(CollUtil
                .toList(SelectDataSource.DEVELOPMENT_PHASE.getCode(), SelectDataSource.STYLE_CATEGORY.getCode(),
                        SelectDataSource.QUARTER.getCode())).build());
        Map<String, Map<String, String>> dataDictionaryDetailMap = new HashMap<>();
        if (CollUtil.isNotEmpty(detailViewDtoList)) {
            dataDictionaryDetailMap = detailViewDtoList.stream().collect(Collectors.groupingBy(DataDictionaryDetailViewDto::getDictionaryCode,
                    Collectors.toMap(DataDictionaryDetailViewDto::getDictName, DataDictionaryDetailViewDto::getDictCode, (k1, k2) -> k1)));
        }
        Map<String, String> quarterMap = dataDictionaryDetailMap.getOrDefault(SelectDataSource.QUARTER.getCode(), new HashMap<>());
        Map<String, String> styleCategoryMap = dataDictionaryDetailMap.getOrDefault(SelectDataSource.STYLE_CATEGORY.getCode(), new HashMap<>());
        Map<String, String> stageMap = dataDictionaryDetailMap.getOrDefault(SelectDataSource.DEVELOPMENT_PHASE.getCode(), new HashMap<>());

        // 2、处理数据
        Set<String> quarterlyCapacitySet = quarterlyCapacitySet(importMapList);

        List<QuarterlyCapacityAddDto> addDtoList = new ArrayList<>();
        int index = 2;
        List<String> errorList = new ArrayList<>();
        for (EasyQuarterlyCapacityVo capacityVo : importMapList) {
            if (StrUtil.isBlank(capacityVo.getQuarterDictionaryDetailName())) {
                break;
            }
            checkNullValue(capacityVo, index, errorList);
            QuarterlyCapacityAddDto addDto = QuarterlyCapacityAddDto.builder().build();
            addDto.setQuarterDictionaryDetailCode(quarterMap.getOrDefault(capacityVo.getQuarterDictionaryDetailName(), ""));
            addDto.setQuarterDictionaryDetailName(capacityVo.getQuarterDictionaryDetailName());
            addDto.setStageDictionaryDetailCode(stageMap.getOrDefault(capacityVo.getStageDictionaryDetailName(), ""));
            addDto.setStageDictionaryDetailName(capacityVo.getStageDictionaryDetailName());
            addDto.setStyleCategoryCode(styleCategoryMap.getOrDefault(capacityVo.getStyleCategoryName(), ""));
            addDto.setStyleCategoryName(capacityVo.getStyleCategoryName());
            addDto.setEstimatedCapacity(capacityVo.getEstimatedCapacity());
            addDto.setMemo(capacityVo.getMemo());

            if (StrUtil.isBlank(addDto.getQuarterDictionaryDetailCode())) {
                errorList.add("第" + index + "行，" + addDto.getQuarterDictionaryDetailName() +  " 请选择正确的季度");
            }
            if (StrUtil.isBlank(addDto.getStageDictionaryDetailCode())) {
                errorList.add("第" + index + "行，" + addDto.getStageDictionaryDetailName() +  " 请选择正确的阶段");
            }
            if (StrUtil.isBlank(addDto.getStyleCategoryCode())) {
                errorList.add("第" + index + "行，" + addDto.getStyleCategoryName() +  " 请选择正确的款式属性");
            }

            String key = addDto.getQuarterDictionaryDetailCode() + "-" + addDto.getStageDictionaryDetailCode() + "-" + addDto.getStyleCategoryCode();
            if (quarterlyCapacitySet.contains(key)) {
                continue;
            }

            addDtoList.add(addDto);
        }

        if (CollUtil.isNotEmpty(errorList)) {
            throw new ServiceException(StrUtil.join("\n", errorList));
        }

        if (CollUtil.isEmpty(addDtoList)) {
            throw new ServiceException("导入数据为空");
        }

        return biz.batchAdd(addDtoList);
    }

    /**
     *  获取开发季度产能表
     *
     * @param importMapList 导入数据
     * @return {@link Set }<{@link String }>
     */
    private Set<String> quarterlyCapacitySet(List<EasyQuarterlyCapacityVo> importMapList) {
        // 修正：应该过滤非空白字符串
        List<String> quarterDictionaryList = importMapList.stream()
                .map(EasyQuarterlyCapacityVo::getQuarterDictionaryDetailName)
                .filter(StrUtil::isNotBlank).distinct().toList();

        if (CollUtil.isEmpty(quarterDictionaryList)) {
            return Collections.emptySet();
        }

        List<QuarterlyCapacity> quarterlyCapacities = biz.queryList(QuarterlyCapacityQueryDto.builder()
                .quarterDictionaryDetailNameList(quarterDictionaryList)
                .build());

        if (CollUtil.isEmpty(quarterlyCapacities)) {
            return Collections.emptySet();
        }

        return quarterlyCapacities.stream()
                .map(q -> q.getQuarterDictionaryDetailCode() + "-" +
                        q.getStageDictionaryDetailCode() + "-" +
                        q.getStyleCategoryCode())
                .collect(Collectors.toSet());
    }

    /**
     * 检查数据
     *
     * @param capacityVo 导入数据
     * @param index      行数
     */
    private static void checkNullValue(EasyQuarterlyCapacityVo capacityVo, int index, List<String> errorList) {
        if (StrUtil.isBlank(capacityVo.getStageDictionaryDetailName())) {
            errorList.add("第" + index + "行阶段为空");
        }
        if (StrUtil.isBlank(capacityVo.getStyleCategoryName())) {
            errorList.add("第" + index + "行款式类型为空");
        }
        if (capacityVo.getEstimatedCapacity() == null) {
            errorList.add("第" + index + "行预估产能为空");
        }
    }
}
