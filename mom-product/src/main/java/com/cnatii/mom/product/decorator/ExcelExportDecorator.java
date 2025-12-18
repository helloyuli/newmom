package com.cnatii.mom.product.decorator;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderColorPriceViewDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.product.biz.ModelSizeBiz;
import com.cnatii.mom.product.entity.ModelSize;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Excel导出装饰器 - 用于生成和填充唯一的尺码列
 *
 * <p>该类解决了在导出Excel时，多个款式可能使用不同尺码类型（但尺码名相同）导致的列冲突和数据错乱问题。</p>
 * <p>核心逻辑：</p>
 * <ol>
 *     <li>为每个尺码生成一个全局唯一的ID（格式：{@code {sizeTypeCode}::{sizeName}}）。</li>
 *     <li>提供一个包含唯一ID和显示名称（尺码名）的尺码列列表，用于创建Excel表头。</li>
 *     <li>在填充数据时，使用这个唯一ID将每个款式的尺码数量精确地映射到正确的列。</li>
 * </ol>
 *
 * @author System
 * @since 2025-08-01
 */
@Component
public class ExcelExportDecorator {

    private static final Logger log = LoggerFactory.getLogger(ExcelExportDecorator.class);

    @Resource
    private ModelSizeBiz modelSizeBiz;
    @Resource
    private DataSizeClient dataSizeClient;
    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;


    /**
     * 添加排序后的尺码数据到数据映射中
     * <p>
     * 此方法将单个款式（由 orderViewDto 代表）的尺码数量，根据其尺码类型，
     * 填充到以唯一尺码ID为键的 data map 中。
     *
     * @param data                     数据映射 (将被此方法修改)
     * @param orderViewDto             当前处理的订单视图DTO
     * @param orderColorPriceViewDto   当前处理的订单颜色价格视图DTO
     * @param sortedSizeColumns        全局排序后的尺码列信息列表
     * @param styleIdToSizeTypeCodeMap 款式ID到尺码类型编码的映射
     */
    public void addSortedSizeData(Map<String, Object> data, OrderViewDto orderViewDto,
                                  OrderColorPriceViewDto orderColorPriceViewDto,
                                  List<SizeColumn> sortedSizeColumns,
                                  Map<String, String> styleIdToSizeTypeCodeMap) {
        if (CollUtil.isEmpty(orderViewDto.getDetailList()) || CollUtil.isEmpty(sortedSizeColumns)) {
            return;
        }

        // 获取当前款式的尺码类型
        String currentSizeTypeCode = styleIdToSizeTypeCodeMap.get(orderViewDto.getStyleId());
        if (StrUtil.isBlank(currentSizeTypeCode)) {
            // 如果当前款式没有尺码类型，则无法填充数据
            return;
        }

        // 筛选出当前货号套装的尺码明细
        List<OrderDetailsViewDto> checkSizeList = orderViewDto.getDetailList().stream()
                .filter(i -> i.getArticleNoSuitJoint().equals(orderColorPriceViewDto.getArticleNoSuitJoint()))
                .distinct()
                .toList();

        if (CollUtil.isEmpty(checkSizeList)) {
            return;
        }

        // 获取排序后的尺码数量映射
        Map<String, Object> sortedQuantityMap = getSortedSizeQuantityMap(checkSizeList, sortedSizeColumns, currentSizeTypeCode);

        // 按排序后的顺序写入数据
        data.putAll(sortedQuantityMap);
    }

    /**
     * 构建导出所需的尺码信息
     * <p>
     * 此方法是核心入口，负责分析所有订单数据，生成一个全局统一且唯一的尺码列结构，
     * 并提供一个从款式ID到其尺码类型的映射。
     *
     * @param exportDataList 待导出的订单数据列表
     * @return ExportSizeInfo 包含尺码列信息和款式尺码类型映射的容器对象
     */
    public ExportSizeInfo buildExportSizeInfo(List<OrderViewDto> exportDataList) {
        if (CollUtil.isEmpty(exportDataList)) {
            return new ExportSizeInfo(List.of(), Map.of());
        }

        try {
            // 1. 查询基础数据
            ExportData exportData = queryExportData(exportDataList);
            if (exportData == null) {
                return new ExportSizeInfo(List.of(), Map.of());
            }

            // 2. 获取按优先级排序的尺码类型
            List<String> sortedSizeTypeCodes = getSortedSizeTypeCodes(exportData.sizeTypeDictionList);
            if (CollUtil.isEmpty(sortedSizeTypeCodes)) {
                return new ExportSizeInfo(List.of(), Map.of());
            }

            // 3. 构建尺码类型到尺码列表的映射（已按尺码类型内部排序）
            Map<String, List<String>> sizeTypeToSortedSizesMap = buildSizeTypeToSortedSizesMap(sortedSizeTypeCodes, exportData.sizeViewDtoList, exportData.sizeNameSet);

            // 4. 构建唯一的尺码列和款式到尺码类型的映射
            return buildSizeColumnsAndTypeMap(sizeTypeToSortedSizesMap, exportData.modelSizeList);
        } catch (Exception e) {
            log.error("分析款式和尺码类型信息失败: {}", e.getMessage(), e);
            return new ExportSizeInfo(List.of(), Map.of());
        }
    }


    /**
     * 导出数据容器
     */
    private record ExportData(
            List<DataSizeViewDto> sizeViewDtoList,
            List<DataDictionaryDetailViewDto> sizeTypeDictionList,
            Set<String> sizeNameSet,
            List<ModelSize> modelSizeList
    ) {
    }


    /**
     * 导出尺码列信息
     *
     * @param uniqueId    唯一ID，格式为 {sizeTypeCode}::{sizeName}
     * @param displayName 显示名称，即尺码名称
     */
    public record SizeColumn(String uniqueId, String displayName) {
    }

    /**
     * 导出所需的尺码信息容器
     *
     * @param columns                  尺码列列表
     * @param styleIdToSizeTypeCodeMap 款式ID到尺码类型编码的映射
     */
    public record ExportSizeInfo(List<SizeColumn> columns, Map<String, String> styleIdToSizeTypeCodeMap) {
    }
    
    /**
     * 查询导出所需的基础数据
     */
    private ExportData queryExportData(List<OrderViewDto> exportDataList) {
        Set<String> sizeNameSet = collectSizeNames(exportDataList);
        if (CollUtil.isEmpty(sizeNameSet)) {
            return null;
        }

        List<String> modelIdList = exportDataList.stream().map(OrderViewDto::getStyleId).filter(StrUtil::isNotBlank).distinct().toList();
        if (CollUtil.isEmpty(modelIdList)) {
            return null;
        }

        List<ModelSize> modelSizeList = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(modelSizeList)) {
            return null;
        }

        List<String> modelSizeTypeCodeList = modelSizeList.stream().map(ModelSize::getSizeDictionaryDetailCode).filter(StrUtil::isNotBlank).distinct().toList();
        if (CollUtil.isEmpty(modelSizeTypeCodeList)) {
            return null;
        }

        List<DataSizeViewDto> sizeViewDtoList = dataSizeClient.querySizeList(DataSizeQueryDto.builder()
                .sizeTypeList(modelSizeTypeCodeList)
                .build());
        if (CollUtil.isEmpty(sizeViewDtoList)) {
            return null;
        }

        List<DataDictionaryDetailViewDto> sizeTypeDictionList = dataDictionaryDetailClient.queryList(
                DataDictionaryDetailQueryDto.builder()
                        .dictionaryCode(SelectDataSource.SIZE_TYPE.getCode())
                        .dictCodeList(modelSizeTypeCodeList)
                        .build());
        if (CollUtil.isEmpty(sizeTypeDictionList)) {
            return null;
        }

        return new ExportData(sizeViewDtoList, sizeTypeDictionList, sizeNameSet, modelSizeList);
    }


    /**
     * 获取按优先级排序的尺码类型代码列表
     * 有排序字段的按排序值排序，无排序字段的放在后面
     */
    private List<String> getSortedSizeTypeCodes(List<DataDictionaryDetailViewDto> sizeTypeDictionList) {
        if (CollUtil.isEmpty(sizeTypeDictionList)) {
            return List.of();
        }

        return sizeTypeDictionList.stream()
                .filter(Objects::nonNull)
                .sorted(Comparator.comparing(DataDictionaryDetailViewDto::getDictSort, Comparator.nullsLast(Comparator.naturalOrder())))
                .map(DataDictionaryDetailViewDto::getDictCode)
                .toList();
    }

    /**
     * 构建尺码类型到尺码名称列表的映射（已按尺码排序值排序）
     * 有排序字段的按排序值排序，无排序字段的放在后面
     */
    private Map<String, List<String>> buildSizeTypeToSortedSizesMap(
            List<String> sortedSizeTypeCodes,
            List<DataSizeViewDto> sizeViewDtoList,
            Set<String> sizeNameSet
    ) {

        Map<String, List<String>> sizeTypeToSortedSizesMap = new LinkedHashMap<>();

        for (String sizeTypeCode : sortedSizeTypeCodes) {
            // 获取该尺码类型的所有尺码
            List<DataSizeViewDto> allSizesForType = sizeViewDtoList.stream()
                    .filter(dto -> sizeTypeCode.equals(dto.getSizeType()))
                    .toList();

            if (CollUtil.isEmpty(allSizesForType)) {
                // 如果该尺码类型没有对应的尺码，放入空列表
                sizeTypeToSortedSizesMap.put(sizeTypeCode, Collections.emptyList());
                continue;
            }

            // 分离有排序字段和无排序字段的尺码
            List<String> sortedSizeList = allSizesForType.stream()
                    .filter(dto -> ObjUtil.isNotNull(dto) && sizeNameSet.contains(dto.getName()))
                    .sorted(Comparator.comparing(DataSizeViewDto::getSort, Comparator.nullsLast(Comparator.naturalOrder())))
                    .map(DataSizeViewDto::getName)
                    .toList();

            sizeTypeToSortedSizesMap.put(sizeTypeCode, sortedSizeList);
        }

        return sizeTypeToSortedSizesMap;
    }

    /**
     * 构建唯一的尺码列和款式ID到尺码类型的映射
     */
    private ExportSizeInfo buildSizeColumnsAndTypeMap(Map<String, List<String>> sizeTypeToSortedSizesMap, List<ModelSize> modelSizeList) {
        // 构建最终的尺码列，使用 LinkedHashSet 保持插入顺序并确保唯一性
        Set<SizeColumn> uniqueColumns = new LinkedHashSet<>();
        for (Map.Entry<String, List<String>> entry : sizeTypeToSortedSizesMap.entrySet()) {
            String sizeTypeCode = entry.getKey();
            List<String> sortedSizes = entry.getValue();
            for (String sizeName : sortedSizes) {
                String uniqueId = sizeTypeCode + "::" + sizeName;
                uniqueColumns.add(new SizeColumn(uniqueId, sizeName));
            }
        }

        // 构建 styleId -> sizeTypeCode 的映射
        Map<String, String> styleIdToSizeTypeCodeMap = modelSizeList.stream()
                .filter(ms -> StrUtil.isNotBlank(ms.getModelId()) && StrUtil.isNotBlank(ms.getSizeDictionaryDetailCode()))
                .collect(Collectors.toMap(
                        ModelSize::getModelId,
                        ModelSize::getSizeDictionaryDetailCode,
                        (existing, replacement) -> existing // 如果一个款式有多个尺码类型，保留第一个
                ));

        return new ExportSizeInfo(new ArrayList<>(uniqueColumns), styleIdToSizeTypeCodeMap);
    }


    /**
     * 获取排序后的尺码数量映射
     * 
     * @param checkSizeList 订单明细列表
     * @param sortedSizeList 排序后的尺码列表
     * @return 按排序后的尺码顺序的数量映射（LinkedHashMap保持顺序）
     */
    /**
     * 获取使用唯一ID作为键的尺码数量映射
     *
     * @param checkSizeList       当前款式的订单明细列表
     * @param sortedSizeColumns   所有排序后的尺码列
     * @param currentSizeTypeCode 当前款式对应的尺码类型编码
     * @return 一个以唯一尺码ID为键，数量为值的映射（LinkedHashMap保持顺序）。
     *         例如：{ "ANTA::M": 100, "XTEP::M": null, ... }
     */
    private Map<String, Object> getSortedSizeQuantityMap(List<OrderDetailsViewDto> checkSizeList, List<SizeColumn> sortedSizeColumns, String currentSizeTypeCode) {
        if (CollUtil.isEmpty(checkSizeList) || CollUtil.isEmpty(sortedSizeColumns) || StrUtil.isBlank(currentSizeTypeCode)) {
            return new LinkedHashMap<>();
        }

        // 构建当前款式尺码的 "唯一ID" 到数量的映射
        Map<String, Double> sizeQuantityMap = checkSizeList.stream()
                .filter(dto -> dto.getMeasures() != null && dto.getNumber() != null)
                .collect(Collectors.toMap(
                        dto -> currentSizeTypeCode + "::" + dto.getMeasures(), // 使用 uniqueId 作为 key
                        dto -> dto.getNumber().doubleValue(), // 转换为 Double
                        (existing, replacement) -> existing
                ));

        // 遍历所有全局尺码列，按顺序构建最终的映射
        Map<String, Object> sortedQuantityMap = new LinkedHashMap<>();
        for (SizeColumn column : sortedSizeColumns) {
            // 从当前款式的尺码数量映射中获取值，如果不存在则为 null
            sortedQuantityMap.put(column.uniqueId(), sizeQuantityMap.get(column.uniqueId()));
        }

        return sortedQuantityMap;
    }

    /**
     * 收集所有尺码名称
     *
     * @param exportDataList 导出数据列表
     * @return 尺码名称集合
     */
    private Set<String> collectSizeNames(List<OrderViewDto> exportDataList) {
        Set<String> sizeNameSet = new HashSet<>();
        for (OrderViewDto orderViewDto : exportDataList) {
            if (CollUtil.isNotEmpty(orderViewDto.getDetailList())) {
                for (OrderDetailsViewDto orderDetailsViewDto : orderViewDto.getDetailList()) {
                    // 修复：确保只添加有实际数量（>0）的尺码
                    if (StrUtil.isNotBlank(orderDetailsViewDto.getMeasures()) && orderDetailsViewDto.getNumber() != null && orderDetailsViewDto.getNumber() > 0) {
                        sizeNameSet.add(orderDetailsViewDto.getMeasures());
                    }
                }
            }
        }
        log.debug("收集到的尺码名称集合: {}", sizeNameSet);
        return sizeNameSet;
    }
}