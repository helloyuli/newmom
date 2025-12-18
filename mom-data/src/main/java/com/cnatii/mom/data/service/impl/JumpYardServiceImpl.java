package com.cnatii.mom.data.service.impl;


import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.JumpYardAddDto;
import com.cnatii.mom.common.data.dto.modify.JumpYardModifyDto;
import com.cnatii.mom.common.data.dto.query.*;
import com.cnatii.mom.common.data.dto.view.*;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.data.biz.*;
import com.cnatii.mom.data.entity.*;
import com.cnatii.mom.data.mapper.JumpYardMapper;
import com.cnatii.mom.data.mapper.JumpYardSizeDetailMapper;
import com.cnatii.mom.data.mapper.JumpYardSizeMapper;
import com.cnatii.mom.data.service.JumpYardService;
import com.cnatii.mom.data.vo.input.JumpYardPutVo;
import com.cnatii.mom.data.vo.input.JumpYardSettingPostVo;
import com.cnatii.mom.data.vo.output.JumpYardGetVo;
import com.cnatii.mom.data.vo.output.JumpYardSettingGetVo;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 跳码配置主表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
@Service
public class JumpYardServiceImpl implements JumpYardService {

    private static final String CLOTHING_TYPE_UNIVERSAL = "3";
    private static final String COLUMN_JUMP_YARD_SIZE_ID = "id";
    private static final String COLUMN_MEASUREMENT_METHOD = "measurementMethhod";
    private static final String COLUMN_PART_CODE = "partCode";
    private static final String COLUMN_CLOTHING_TYPE = "udClothingDictionaryDetailCode";
    private static final String TITLE_MEASUREMENT_METHOD = "度量方法";
    private static final String TITLE_PART_CODE = "部位代码";
    private static final String TITLE_CLOTHING_TYPE = "上下装";
    private static final String VALUE_TYPE_TEXT = "text";
    private static final String VALUE_TYPE_SELECT = "select";

    @Resource
    private SizeBiz sizeBiz;
    @Resource
    private JumpYardBiz jumpYardBiz;
    @Resource
    private JumpYardSizeBiz jumpYardSizeBiz;
    @Resource
    private JumpYardSizeDetailBiz jumpYardSizeDetailBiz;
    @Resource
    private DataDictionaryDetailBiz dataDictionaryDetailBiz;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean saveYard(JumpYardAddDto yardAddDto) {
        JumpYard exitYard = jumpYardBiz.queryByModel(DataJumpYardQueryDto.builder()
                .brandId(yardAddDto.getBrandId())
                .sexDictionaryDetailCode(yardAddDto.getSexDictionaryDetailCode())
                .udClothingDictionaryDetailCode(yardAddDto.getUdClothingDictionaryDetailCode())
                .baseSizeTypeDictionaryCode(yardAddDto.getBaseSizeTypeDictionaryCode())
                .build());
        if (exitYard != null) {
            throw new ServiceException("跳码配置需保持：品牌/性别/上下装/尺码类型唯一");
        }

        JumpYard jumpYard = JumpYardMapper.INSTANCE.addDto2Entity(yardAddDto);
        jumpYard.setYardCode(IdUtil.fastSimpleUUID());
        jumpYard.setPosStatus(true);
        return jumpYardBiz.save(jumpYard);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteYard(String id) {
        JumpYard jumpYard = jumpYardBiz.queryById(id);
        if (jumpYard == null) {
            throw new ServiceException("跳码配置不存在");
        }

        boolean yardDelFlag = jumpYardBiz.delete(id);
        if (!yardDelFlag) {
            throw new ServiceException("删除跳码配置失败");
        }

        List<JumpYardSize> jumpYardSizeList = jumpYardSizeBiz.queryList(DataJumpYardSizeQueryDto.builder().jumpYardId(id).build());
        if (CollectionUtil.isNotEmpty(jumpYardSizeList)) {
            boolean sizeDelFlag = jumpYardSizeBiz.removeBatchByIds(jumpYardSizeList.stream().map(JumpYardSize::getId).toList());
            if (!sizeDelFlag) {
                throw new ServiceException("删除跳码配置失败");
            }
        }

        List<JumpYardSizeDetail> jumpYardSizeDetailList = jumpYardSizeDetailBiz.queryList(DataJumpYardSizeDetailQueryDto.builder().jumpYardId(id).build());
        if (CollectionUtil.isNotEmpty(jumpYardSizeDetailList)) {
            boolean sizeDetailDelFlag = jumpYardSizeDetailBiz.removeBatchByIds(jumpYardSizeDetailList.stream().map(JumpYardSizeDetail::getId).toList());
            if (!sizeDetailDelFlag) {
                throw new ServiceException("删除跳码配置失败");
            }
        }

        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateYard(JumpYardPutVo putJumpYardVo) {
        JumpYard jumpYard = jumpYardBiz.queryById(putJumpYardVo.getId());
        if (jumpYard == null) {
            throw new ServiceException("跳码配置不存在");
        }

        JumpYard exitYard = jumpYardBiz.queryByModel(DataJumpYardQueryDto.builder()
                .brandId(putJumpYardVo.getBrandId())
                .sexDictionaryDetailCode(putJumpYardVo.getSexDictionaryDetailCode())
                .udClothingDictionaryDetailCode(putJumpYardVo.getUdClothingDictionaryDetailCode())
                .baseSizeTypeDictionaryCode(putJumpYardVo.getBaseSizeTypeDictionaryCode())
                .build());
        if (exitYard != null && !exitYard.getId().equals(putJumpYardVo.getId())) {
            throw new ServiceException("跳码配置需保持：品牌/性别/上下装/尺码类型唯一");
        }

        if (jumpYard.getBaseSizeTypeDictionaryCode().equals(putJumpYardVo.getBaseSizeTypeDictionaryCode())) {
            String baseSizeLabel = sizeBiz.queryById(putJumpYardVo.getBaseSizeId()).getName();
            List<JumpYardSizeDetail> jumpYardSizeDetailList = jumpYardSizeDetailBiz.queryList(DataJumpYardSizeDetailQueryDto.builder().jumpYardId(jumpYard.getId()).build());
            if (CollectionUtil.isNotEmpty(jumpYardSizeDetailList)) {
                jumpYardSizeDetailBiz.updateBatchById(jumpYardSizeDetailList.stream()
                        .map(a -> JumpYardSizeDetail.builder()
                                .id(a.getId())
                                .sizeType(baseSizeLabel.equals(a.getSizeLabel()) ? 2 : 1)
                                .sizeData(baseSizeLabel.equals(a.getSizeLabel()) ? "" : Optional.ofNullable(a.getSizeData()).filter(NumberUtil::isNumber).orElse("0"))
                                .build())
                        .toList());
            }
        } else {
            List<JumpYardSize> jumpYardSizeList = jumpYardSizeBiz.queryList(DataJumpYardSizeQueryDto.builder().jumpYardId(jumpYard.getId()).build());
            List<JumpYardSizeDetail> jumpYardSizeDetailList = jumpYardSizeDetailBiz.queryList(DataJumpYardSizeDetailQueryDto.builder().jumpYardId(jumpYard.getId()).build());
            if (CollectionUtil.isNotEmpty(jumpYardSizeList)) {
                jumpYardSizeBiz.removeBatchByIds(jumpYardSizeList.stream().map(JumpYardSize::getId).toList());
            }
            if (CollectionUtil.isNotEmpty(jumpYardSizeDetailList)) {
                jumpYardSizeDetailBiz.removeBatchByIds(jumpYardSizeDetailList.stream().map(JumpYardSizeDetail::getId).toList());
            }
        }


        JumpYardModifyDto jumpYardModifyDto = JumpYardMapper.INSTANCE.putVo2Dto(putJumpYardVo);
        return jumpYardBiz.update(jumpYardModifyDto);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean settingSave(@Valid JumpYardSettingPostVo settingSaveVo) {
        // 1. 参数验证和数据准备
        JumpYard jumpYard = validateJumpYardExists(settingSaveVo.getJumpYardId());
        Size baseSize = validateSizeExists(jumpYard.getBaseSizeId());
        List<Size> sortedSizeList = getSortedSizeList(baseSize);
        boolean needClothingType = isClothingTypeRequired(jumpYard);

        // 2. 转换前端数据为实体结构
        SettingDataContainer dataContainer = convertToEntityStructure(
                settingSaveVo.getDataRows(), jumpYard, sortedSizeList, needClothingType, settingSaveVo.getBaseSizeLabel());

        // 3. 获取现有数据
        ExistingDataContainer existingData = getExistingData(jumpYard.getId());

        // 4. 计算数据差异（新增、更新、删除）
        DataDiffResult diffResult = calculateDataDiff(dataContainer, existingData);

        // 5. 执行数据库操作
        executeDataOperations(diffResult, existingData);

        // 6. 更新主表统计信息
        updateJumpYardPartCount(jumpYard, dataContainer.sizesToSave.size(), settingSaveVo.getBaseSizeId(), settingSaveVo.getBaseSizeLabel());

        return true;
    }

    @Override
    public JumpYardGetVo queryYardDById(String id) {
        JumpYard jumpYard = jumpYardBiz.queryById(id);
        if (jumpYard == null) {
            throw new ServiceException("跳码配置不存在");
        }

        return JumpYardMapper.INSTANCE.entity2Vo(jumpYard);
    }

    @Override
    public JumpYardSettingGetVo settingQuery(String jumpYardId) {
        // 参数校验
        if (jumpYardId == null || jumpYardId.trim().isEmpty()) {
            throw new ServiceException("跳码配置ID不能为空");
        }

        // 1. 查询所需数据
        QueryResult queryResult = queryRequiredData(jumpYardId);

        // 2. 构建表头结构
        List<DataJumpYardSizeHeaderDto> sizeHeader = buildSizeHeader(queryResult.jumpYard(), queryResult.sizeList());

        // 3. 构建扁平化key-value格式数据行
        List<Map<String, Object>> dataRowsMap = buildSizeDataRowsMap(queryResult);

        // 4. 返回结果
        return JumpYardSettingGetVo.builder()
                .jumpYardId(queryResult.jumpYard().getId())
                .baseSizeId(queryResult.jumpYard().getBaseSizeId())
                .baseSizeLabel(queryResult.jumpYard().getBaseSizeLabel())
                .baseSizeSelectOption(queryResult.sizeList.stream().map(size ->
                        DataJumpYardSelectOptionDto.builder()
                                .code(size.getId())
                                .name(size.getName())
                                .build()
                ).toList())
                .columns(sizeHeader)
                .dataRows(dataRowsMap)
                .build();
    }

    @Override
    public DataJumpYardViewDto matchJumpYard(DataJumpYardQueryDto queryDto) {
        // 4个查询条件非空校验
        if (queryDto.getBrandId() == null || queryDto.getBrandId().trim().isEmpty()) {
            throw new ServiceException("品牌ID不能为空");
        }
        if (queryDto.getSexDictionaryDetailCode() == null || queryDto.getSexDictionaryDetailCode().trim().isEmpty()) {
            throw new ServiceException("性别字典代码不能为空");
        }
        if (queryDto.getUdClothingDictionaryDetailCode() == null || queryDto.getUdClothingDictionaryDetailCode().trim().isEmpty()) {
            throw new ServiceException("上下装字典代码不能为空");
        }
        if (queryDto.getBaseSizeTypeDictionaryCode() == null || queryDto.getBaseSizeTypeDictionaryCode().trim().isEmpty()) {
            throw new ServiceException("基础码类型字典ID不能为空");
        }

        JumpYard jumpYard = jumpYardBiz.queryByModel(DataJumpYardQueryDto.builder()
                .brandId(queryDto.getBrandId())
                .sexDictionaryDetailCode(queryDto.getSexDictionaryDetailCode())
                .udClothingDictionaryDetailCode(queryDto.getUdClothingDictionaryDetailCode())
                .baseSizeTypeDictionaryCode(queryDto.getBaseSizeTypeDictionaryCode())
                .posStatus(true)
                .build());
        if (jumpYard == null) {
            throw new ServiceException("未匹配成功对应的跳码配置");
        }

        DataJumpYardViewDto dataJumpYardViewDto = JumpYardMapper.INSTANCE.entity2ViewDto(jumpYard);
        if (dataJumpYardViewDto == null) {
            throw new ServiceException("数据转换失败");
        }

        List<JumpYardSize> jumpYardSizeList = Optional.ofNullable(
                jumpYardSizeBiz.queryList(DataJumpYardSizeQueryDto.builder()
                        .jumpYardId(jumpYard.getId())
                        .build())
        ).orElse(Collections.emptyList());

        List<DataJumpYardSizeViewDto> dataJumpYardSizeViewDtoList = Optional.ofNullable(
                JumpYardSizeMapper.INSTANCE.entityList2ViewDtoList(jumpYardSizeList)
        ).orElse(Collections.emptyList());

        if (CollectionUtil.isNotEmpty(dataJumpYardSizeViewDtoList)) {
            List<String> sizeIds = jumpYardSizeList.stream()
                    .filter(Objects::nonNull)
                    .map(JumpYardSize::getId)
                    .filter(Objects::nonNull)
                    .distinct()
                    .collect(Collectors.toList());

            List<JumpYardSizeDetail> jumpYardSizeDetailList = Optional.ofNullable(
                    jumpYardSizeDetailBiz.queryList(DataJumpYardSizeDetailQueryDto.builder()
                            .jumpYardId(jumpYard.getId())
                            .jumpYardSizeIdList(sizeIds)
                            .build())
            ).orElse(Collections.emptyList());

            List<DataJumpYardSizeDetailViewDto> dataJumpYardSizeDetailViewDtoList = Optional.ofNullable(
                    JumpYardSizeDetailMapper.INSTANCE.entityList2ViewDtoList(jumpYardSizeDetailList)
            ).orElse(Collections.emptyList());

            Map<String, List<DataJumpYardSizeDetailViewDto>> dataJumpYardSizeDetailViewDtoMap = dataJumpYardSizeDetailViewDtoList.stream()
                    .filter(Objects::nonNull)
                    .filter(dto -> dto.getJumpYardSizeId() != null)
                    .collect(Collectors.groupingBy(DataJumpYardSizeDetailViewDto::getJumpYardSizeId));

            dataJumpYardSizeViewDtoList.forEach(dataJumpYardSizeViewDto -> {
                dataJumpYardSizeViewDto.setJumpYardSizeDetailList(
                        dataJumpYardSizeDetailViewDtoMap.getOrDefault(dataJumpYardSizeViewDto.getId(), Collections.emptyList())
                );
            });
        } else {
            dataJumpYardSizeViewDtoList.forEach(dto -> {
                if (dto != null) {
                    dto.setJumpYardSizeDetailList(Collections.emptyList());
                }
            });
        }

        dataJumpYardViewDto.setJumpYardSizeList(dataJumpYardSizeViewDtoList);
        return dataJumpYardViewDto;
    }

    /**
     * 查询所需数据
     */
    private QueryResult queryRequiredData(String jumpYardId) {
        JumpYard jumpYard = validateJumpYardExists(jumpYardId);
        Size baseSize = validateSizeExists(jumpYard.getBaseSizeId());
        List<Size> sizeList = sizeBiz.queryList(DataSizeQueryDto.builder().sizeType(baseSize.getSizeType()).specialFlag(0).build());
        List<JumpYardSize> yardSizeList = jumpYardSizeBiz.queryList(DataJumpYardSizeQueryDto.builder().jumpYardId(jumpYardId).build());
        List<JumpYardSizeDetail> allDetails = jumpYardSizeDetailBiz.queryList(DataJumpYardSizeDetailQueryDto.builder().jumpYardId(jumpYardId).build());

        return new QueryResult(
                jumpYard,
                sizeList.stream().sorted(Comparator.comparingInt(Size::getSort)).toList(),
                yardSizeList.stream().sorted(Comparator.comparingInt(JumpYardSize::getSortNum)).toList(),
                allDetails
        );
    }

    /**
     * 检查是否需要上下装类型
     */
    private boolean isClothingTypeRequired(JumpYard jumpYard) {
        return !CLOTHING_TYPE_UNIVERSAL.equals(jumpYard.getUdClothingDictionaryDetailCode());
    }

    /**
     * 验证跳码配置是否存在
     */
    private JumpYard validateJumpYardExists(String jumpYardId) {
        JumpYard jumpYard = jumpYardBiz.queryById(jumpYardId);
        if (jumpYard == null) {
            throw new ServiceException("跳码配置不存在");
        }
        return jumpYard;
    }

    /**
     * 验证尺码是否存在
     */
    private Size validateSizeExists(String sizeId) {
        Size size = sizeBiz.queryById(sizeId);
        if (size == null) {
            throw new ServiceException("尺码不存在");
        }
        return size;
    }


    /**
     * 构建表头结构
     */
    private List<DataJumpYardSizeHeaderDto> buildSizeHeader(JumpYard jumpYard, List<Size> sizeList) {
        List<DataJumpYardSizeHeaderDto> sizeHeader = new ArrayList<>();

        // 固定列：度量方法
        sizeHeader.add(DataJumpYardSizeHeaderDto.builder()
                .title(TITLE_MEASUREMENT_METHOD)
                .dataIndex(COLUMN_MEASUREMENT_METHOD)
                .valueType(VALUE_TYPE_TEXT)
                .build());

        // 固定列：部位代码
        sizeHeader.add(DataJumpYardSizeHeaderDto.builder()
                .title(TITLE_PART_CODE)
                .dataIndex(COLUMN_PART_CODE)
                .valueType(VALUE_TYPE_TEXT)
                .build());

        // 条件列：上下装
        if (isClothingTypeRequired(jumpYard)) {
            List<DictionaryDetail> dataDictionaryDetailList = dataDictionaryDetailBiz.queryList(
                    DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.CLOTHING_TYPE.getCode()).build()
            );
            sizeHeader.add(DataJumpYardSizeHeaderDto.builder()
                    .title(TITLE_CLOTHING_TYPE)
                    .dataIndex(COLUMN_CLOTHING_TYPE)
                    .valueType(VALUE_TYPE_SELECT)
                    .selectOptions(dataDictionaryDetailList.stream()
                            .filter(f -> !f.getDictCode().equals(CLOTHING_TYPE_UNIVERSAL))
                            .map(m -> DataJumpYardSelectOptionDto.builder()
                                    .name(m.getDictName())
                                    .code(m.getDictCode())
                                    .build()
                            ).toList()).build());
        }

        // 动态列：尺码数据（使用预查询的尺码列表）
        if (CollectionUtil.isNotEmpty(sizeList)) {
            for (Size s : sizeList) {
                sizeHeader.add(DataJumpYardSizeHeaderDto.builder()
                        .title(s.getName())
                        .dataIndex(s.getName())
                        .valueType(VALUE_TYPE_TEXT)
                        .build());
            }
        }

        return sizeHeader;
    }

    /**
     * 构建扁平化key-value格式数据行
     */
    private List<Map<String, Object>> buildSizeDataRowsMap(QueryResult queryResult) {
        List<Map<String, Object>> sizeDataRowsMap = new ArrayList<>();

        if (CollectionUtil.isEmpty(queryResult.yardSizeList())) {
            return sizeDataRowsMap;
        }

        boolean needClothingType = isClothingTypeRequired(queryResult.jumpYard());
        // 按基础码ID分组详情数据
        Map<String, List<JumpYardSizeDetail>> detailsBySizeId = queryResult.allDetails().stream()
                .collect(Collectors.groupingBy(JumpYardSizeDetail::getJumpYardSizeId));

        for (JumpYardSize yardSize : queryResult.yardSizeList()) {
            Map<String, Object> rowMap = new LinkedHashMap<>();

            // 添加固定字段
            rowMap.put(COLUMN_JUMP_YARD_SIZE_ID, yardSize.getId());
            rowMap.put(COLUMN_MEASUREMENT_METHOD, yardSize.getMeasurementMethhod());
            rowMap.put(COLUMN_PART_CODE, yardSize.getPartCode());

            // 根据配置决定是否添加上下装数据
            if (needClothingType) {
                rowMap.put(COLUMN_CLOTHING_TYPE, yardSize.getUdClothingDictionaryDetailCode());
            }

            // 添加尺码详情数据
            List<JumpYardSizeDetail> yardSizeDetails = detailsBySizeId.get(yardSize.getId());
            if (CollectionUtil.isNotEmpty(yardSizeDetails)) {
                List<Size> sortedSizeList = queryResult.sizeList;
                Map<String, JumpYardSizeDetail> sizeLabelMap = yardSizeDetails.stream()
                        .collect(Collectors.toMap(JumpYardSizeDetail::getSizeLabel, v -> v));

                for (Size size : sortedSizeList) {
                    JumpYardSizeDetail sizeDetail = sizeLabelMap.getOrDefault(size.getName(), new JumpYardSizeDetail());
                    // 使用尺码名称作为key，对应header的dataIndex
                    rowMap.put(size.getName(), Optional.ofNullable(sizeDetail.getSizeData()).orElse("0"));
                }
            }

            sizeDataRowsMap.add(rowMap);
        }

        return sizeDataRowsMap;
    }

    /**
     * 查询结果数据传输对象
     */
    private record QueryResult(
            JumpYard jumpYard,
            List<Size> sizeList,
            List<JumpYardSize> yardSizeList,
            List<JumpYardSizeDetail> allDetails
    ) {
    }

    /**
     * 获取排序后的尺码列表
     */
    private List<Size> getSortedSizeList(Size baseSize) {
        return sizeBiz.queryList(DataSizeQueryDto.builder()
                        .sizeType(baseSize.getSizeType())
                        .specialFlag(0)
                        .build())
                .stream()
                .sorted(Comparator.comparingInt(Size::getSort))
                .toList();
    }

    /**
     * 转换前端数据为实体结构
     */
    private SettingDataContainer convertToEntityStructure(
            List<Map<String, Object>> dataRows, JumpYard jumpYard,
            List<Size> sortedSizeList, boolean needClothingType, String baseSizeLabel) {

        List<JumpYardSize> sizesToSave = new ArrayList<>();
        Map<Integer, List<JumpYardSizeDetail>> indexToDetailsMap = new HashMap<>();
        Set<String> allFrontendIds = new HashSet<>();

        int sizeIndex = 0;
        for (Map<String, Object> row : dataRows) {
            String jumpYardSizeId = (String) row.get(COLUMN_JUMP_YARD_SIZE_ID);
            String measurementMethhod = (String) row.get(COLUMN_MEASUREMENT_METHOD);
            if (StrUtil.isBlank(measurementMethhod)) {
                throw new ServiceException(StrUtil.format("第【{}】测量方法为空", sizeIndex + 1));
            }

            // 创建 JumpYardSize 实体
            JumpYardSize jumpYardSize = new JumpYardSize();
            jumpYardSize.setJumpYardId(jumpYard.getId());
            jumpYardSize.setMeasurementMethhod(measurementMethhod);
            jumpYardSize.setPartCode((String) row.get(COLUMN_PART_CODE));

            if (needClothingType) {
                jumpYardSize.setUdClothingDictionaryDetailCode((String) row.get(COLUMN_CLOTHING_TYPE));
            }

            jumpYardSize.setSortNum(sizeIndex + 1);

            // 如果有真实ID，设置到实体中
            if (StrUtil.isNotBlank(jumpYardSizeId)) {
                jumpYardSize.setId(jumpYardSizeId);
                allFrontendIds.add(jumpYardSizeId);
            }

            // 创建对应的详情数据
            List<JumpYardSizeDetail> currentSizeDetails = new ArrayList<>();
            if (CollectionUtil.isNotEmpty(sortedSizeList)) {
                int sizeDetailIndex = 1;
                for (Size size : sortedSizeList) {
                    String sizeValue = Optional.ofNullable((String) row.get(size.getName())).filter(NumberUtil::isNumber).orElse("0");
                    JumpYardSizeDetail.JumpYardSizeDetailBuilder builder = JumpYardSizeDetail.builder()
                            .jumpYardId(jumpYard.getId())
                            .sizeLabel(size.getName())
                            .sizeType(baseSizeLabel.equals(size.getName()) ? 2 : 1)
                            .sizeData(baseSizeLabel.equals(size.getName()) ? "" : sizeValue)
                            .sortNum(sizeDetailIndex++);

                    // 如果有 jumpYardSizeId，直接设置；否则留空，后续再设置
                    if (StrUtil.isNotBlank(jumpYardSizeId)) {
                        builder.jumpYardSizeId(jumpYardSizeId);
                    }

                    JumpYardSizeDetail detail = builder.build();
                    currentSizeDetails.add(detail);
                }
            }

            // 建立索引与详情数据的映射关系
            indexToDetailsMap.put(sizeIndex, currentSizeDetails);
            sizesToSave.add(jumpYardSize);
            sizeIndex++;
        }

        return new SettingDataContainer(sizesToSave, indexToDetailsMap, allFrontendIds);
    }

    /**
     * 获取现有数据
     */
    private ExistingDataContainer getExistingData(String jumpYardId) {
        List<JumpYardSize> existingSizes = jumpYardSizeBiz.queryList(
                DataJumpYardSizeQueryDto.builder().jumpYardId(jumpYardId).build());
        List<JumpYardSizeDetail> existingDetails = jumpYardSizeDetailBiz.queryList(
                DataJumpYardSizeDetailQueryDto.builder().jumpYardId(jumpYardId).build());

        Map<String, List<JumpYardSizeDetail>> existingDetailsMap = existingDetails.stream()
                .collect(Collectors.groupingBy(JumpYardSizeDetail::getJumpYardSizeId));

        return new ExistingDataContainer(existingSizes, existingDetails, existingDetailsMap);
    }

    /**
     * 计算数据差异
     */
    private DataDiffResult calculateDataDiff(SettingDataContainer dataContainer, ExistingDataContainer existingData) {
        List<JumpYardSize> sizesToSave = new ArrayList<>();
        List<JumpYardSizeDetail> detailsToSave = new ArrayList<>();

        for (int i = 0; i < dataContainer.sizesToSave().size(); i++) {
            JumpYardSize newSize = dataContainer.sizesToSave().get(i);
            String jumpYardSizeId = newSize.getId();

            if (StrUtil.isNotBlank(jumpYardSizeId)) {
                // 使用ID直接匹配
                JumpYardSize existingSize = existingData.existingSizes.stream()
                        .filter(size -> jumpYardSizeId.equals(size.getId()))
                        .findFirst()
                        .orElse(null);

                if (existingSize != null) {
                    // 更新现有记录
                    sizesToSave.add(newSize);

                    // 处理对应的详情数据 - 从Map中获取
                    List<JumpYardSizeDetail> newDetails = dataContainer.indexToDetailsMap().get(i);
                    processDetailsForSave(newDetails, existingSize, existingData.existingDetailsMap, detailsToSave);
                } else {
                    // ID存在但记录不存在，按新增处理
                    newSize.setId(null); // 清除无效ID
                    sizesToSave.add(newSize);
                }
            } else {
                // 没有ID，绝对是新增记录
                sizesToSave.add(newSize);
            }
        }

        // 计算需要删除的记录：现有记录中不在前端ID列表中的记录
        List<JumpYardSize> sizesToDelete = existingData.existingSizes.stream()
                .filter(size -> !dataContainer.allFrontendIds().contains(size.getId()))
                .collect(Collectors.toList());

        return new DataDiffResult(sizesToSave, detailsToSave, sizesToDelete, dataContainer.indexToDetailsMap());
    }


    /**
     * 处理详情数据保存（合并更新和新增）
     */
    private void processDetailsForSave(List<JumpYardSizeDetail> newDetails, JumpYardSize existingSize,
                                       Map<String, List<JumpYardSizeDetail>> existingDetailsMap,
                                       List<JumpYardSizeDetail> detailsToSave) {

        if (CollectionUtil.isEmpty(newDetails)) {
            return;
        }

        Map<String, JumpYardSizeDetail> existingDetailMap = existingDetailsMap
                .getOrDefault(existingSize.getId(), new ArrayList<>())
                .stream()
                .collect(Collectors.toMap(JumpYardSizeDetail::getSizeLabel, detail -> detail));

        for (JumpYardSizeDetail newDetail : newDetails) {
            JumpYardSizeDetail existingDetail = existingDetailMap.get(newDetail.getSizeLabel());
            if (existingDetail != null) {
                // 更新现有详情
                newDetail.setId(existingDetail.getId());
                newDetail.setJumpYardSizeId(existingSize.getId());
            } else {
                // 新增详情
                newDetail.setJumpYardSizeId(existingSize.getId());
            }
            detailsToSave.add(newDetail);
        }
    }

    /**
     * 执行数据库操作
     */
    private void executeDataOperations(DataDiffResult diffResult, ExistingDataContainer existingData) {
        // 识别新增记录及其索引
        Map<Integer, JumpYardSize> newSizeIndexMap = new HashMap<>();
        for (int i = 0; i < diffResult.sizesToSave().size(); i++) {
            JumpYardSize size = diffResult.sizesToSave().get(i);
            if (size.getId() == null) {
                newSizeIndexMap.put(i, size);
            }
        }

        // 保存基础码（包含更新和新增）
        if (CollectionUtil.isNotEmpty(diffResult.sizesToSave())) {
            if (!jumpYardSizeBiz.saveOrUpdateBatch(diffResult.sizesToSave())) {
                throw new ServiceException("基础码批量保存失败");
            }
        }

        // 为新增的基础码设置详情关联关系
        List<JumpYardSizeDetail> allDetailsToSave = new ArrayList<>(diffResult.detailsToSave());

        // 处理新增记录的详情数据 - 从Map中获取
        for (Map.Entry<Integer, JumpYardSize> entry : newSizeIndexMap.entrySet()) {
            Integer index = entry.getKey();
            JumpYardSize newSize = entry.getValue();
            List<JumpYardSizeDetail> newDetails = diffResult.indexToDetailsMap().get(index);
            if (CollectionUtil.isNotEmpty(newDetails)) {
                for (JumpYardSizeDetail detail : newDetails) {
                    detail.setJumpYardSizeId(newSize.getId());
                    allDetailsToSave.add(detail);
                }
            }
        }

        // 保存详情数据（包含更新和新增）
        if (CollectionUtil.isNotEmpty(allDetailsToSave)) {
            if (!jumpYardSizeDetailBiz.saveOrUpdateBatch(allDetailsToSave)) {
                throw new ServiceException("基础码详情批量保存失败");
            }
        }

        // 删除多余记录
        if (CollectionUtil.isNotEmpty(diffResult.sizesToDelete())) {
            List<String> sizeIdsToDelete = diffResult.sizesToDelete().stream()
                    .map(JumpYardSize::getId)
                    .toList();

            List<JumpYardSizeDetail> detailsToDelete = existingData.existingDetails.stream()
                    .filter(detail -> sizeIdsToDelete.contains(detail.getJumpYardSizeId()))
                    .toList();

            if (CollectionUtil.isNotEmpty(detailsToDelete)) {
                if (!jumpYardSizeDetailBiz.removeBatchByIds(
                        detailsToDelete.stream().map(JumpYardSizeDetail::getId).toList())) {
                    throw new ServiceException("删除多余基础码详情失败");
                }
            }

            if (!jumpYardSizeBiz.removeBatchByIds(sizeIdsToDelete)) {
                throw new ServiceException("删除多余基础码失败");
            }
        }
    }

    /**
     * 更新跳码配置主表的部位数量
     */
    private void updateJumpYardPartCount(JumpYard jumpYard, int partCount, String baseSizeId, String baseSizeLabel) {
        jumpYardBiz.updateById(JumpYard.builder()
                .id(jumpYard.getId())
                .partCount(partCount)
                .baseSizeId(baseSizeId)
                .baseSizeLabel(baseSizeLabel)
                .build());
    }

    /**
     * 设置数据容器
     */
    private record SettingDataContainer(
            List<JumpYardSize> sizesToSave,
            Map<Integer, List<JumpYardSizeDetail>> indexToDetailsMap,
            Set<String> allFrontendIds
    ) {
    }

    /**
     * 现有数据容器
     */
    private record ExistingDataContainer(
            List<JumpYardSize> existingSizes,
            List<JumpYardSizeDetail> existingDetails,
            Map<String, List<JumpYardSizeDetail>> existingDetailsMap
    ) {
    }

    /**
     * 数据差异结果
     */
    private record DataDiffResult(
            List<JumpYardSize> sizesToSave,
            List<JumpYardSizeDetail> detailsToSave,
            List<JumpYardSize> sizesToDelete,
            Map<Integer, List<JumpYardSizeDetail>> indexToDetailsMap
    ) {
    }
}
