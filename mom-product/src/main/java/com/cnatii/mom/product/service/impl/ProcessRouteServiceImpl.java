package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataCustomerClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.product.StandardCodeEnum;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.ProcessRouteAddDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.ProcessRouteQueryDto;
import com.cnatii.mom.common.product.dto.view.ProcessRouteViewDto;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.sap.ThirdSapProcessRouteDto;
import com.cnatii.mom.common.third.dto.sap.ThirdSapSyncProcessRouteItemParam;
import com.cnatii.mom.common.third.dto.sap.ThirdSapSyncProcessRouteParam;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.ModelColourGroupBiz;
import com.cnatii.mom.product.biz.ProcessRouteBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelColourGroup;
import com.cnatii.mom.product.entity.ProcessRoute;
import com.cnatii.mom.product.mapper.ProcessRouteMapper;
import com.cnatii.mom.product.service.ProcessRouteService;
import com.cnatii.mom.product.vo.output.ProcessRouteImportVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 工艺路线表 服务实现类
 * </p>
 *
 * @author dsj
 * @since 2025-06-11
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ProcessRouteServiceImpl implements ProcessRouteService {
    @Resource
    private ProcessRouteBiz biz;

    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private ThirdSapClient thirdSapClient;

    @Resource
    private DataDictionaryDetailClient detailClient;

    @Resource
    private DataCustomerClient customerClient;

    private static final String MINUTE = "MIN";
    private static final String PIECE = "KUA";

    private static final String MSGTYPE = "S02";

    private static final String OUTCONTROLCODE = "ZP02";

    /**
     * 根据款式id和货号查询工艺路线
     *
     * @param routeQueryDto 查询参数
     * @return
     */
    @Override
    public List<ProcessRouteViewDto> queryDetailsByTypeAndArticle(ProcessRouteQueryDto routeQueryDto) {
        //1、根据条件查询数据
        ProcessRouteQueryDto queryDto = ProcessRouteQueryDto.builder().modelId(routeQueryDto.getModelId())
                .articleNo(routeQueryDto.getArticleNo()).build();
        queryDto.setSortColumn("+processes");
        List<ProcessRoute> list = biz.queryList(queryDto);
        if (CollUtil.isEmpty(list)) {
            return null;
        }
        List<ProcessRouteViewDto> viewDtoList = ProcessRouteMapper.INSTANCE.entityList2ViewDtoList(list);

        // 查询款式信息
        Model model = modelBiz.queryById(routeQueryDto.getModelId());
        if (model == null) {
            return null;
        }

        //2、组装前端逻辑判断key生成
        viewDtoList.forEach(processRoute -> {
            processRoute.setKey(processRoute.getId());
            processRoute.setStyleClassifyName(model.getStyleClassifyName());
            processRoute.setSapSyncStatusName(processRoute.getSapSyncStatus() ? "已同步" : "未同步");
        });


        return viewDtoList;
    }

    /**
     * 批量添加或修改
     *
     * @param param 参数
     * @return {@link Boolean }
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAddOrUpdate(String param) {
        // 获取参数
        JSONObject parsedObject = JSONObject.parseObject(param);

        // 获取款式信息
        String modelId = parsedObject.getString("modelId");
        String articleNo = parsedObject.getString("articleNo");
        if (StrUtil.isBlank(modelId) || StrUtil.isBlank(articleNo)) {
            throw new ServiceException("缺少款号或者货号参数");
        }

        // 获取新增列表
        List<ProcessRouteAddDto> addDtoList = JSONObject.parseArray(parsedObject.getString("data"), ProcessRouteAddDto.class);
        if (CollUtil.isEmpty(addDtoList)) {
            throw new ServiceException("无数据新增");
        }
        List<ProcessRouteAddDto> processRouteAddDtoList = new ArrayList<>();
        List<ProcessRoute> processRouteList = new ArrayList<>();
        // 查询款式主键
        Model model = modelBiz.queryById(modelId);
        if (model == null) {
            throw new ServiceException("无此款式");
        }

        int index = 1;
        List<String> errorMsg = new ArrayList<>();
        // 获取最大编码
        int maxNumber = getMaxNumber(modelId, articleNo);

        // 获取数据字典
        Map<String, String> workCenterCodeMap = getDataDictionarySubMap(SelectDataSource.WORK_CENTER_CODE.getCode());
        Map<String, String> materialGroupMap = getDataDictionarySubMap(SelectDataSource.MATERIAL_GROUP.getCode());
        Map<String, String> costElementMap = getDataDictionarySubMap(SelectDataSource.COST_ELEMENT.getCode());

        // 查询已同步的数据
        List<ProcessRoute> existRouteList = biz.queryList(ProcessRouteQueryDto.builder().modelId(modelId)
                .articleNo(articleNo).sapSyncStatus(true).build());
        Map<String, ProcessRoute> processRouteMap = new HashMap<>();
        if (CollUtil.isNotEmpty(existRouteList)) {
            processRouteMap = existRouteList.stream().collect(Collectors.toMap(ProcessRoute::getId, Function.identity()));
        }
        for (ProcessRouteAddDto routeAddDto : addDtoList) {
            // 校验空值数据
//            checkNullValue(routeAddDto, index, errorMsg);
            // 校验外发净价字段
            validatePriceOut(routeAddDto, index, errorMsg);
            // 校验标准文本码控制码
            batchCheckControlCode(routeAddDto, errorMsg, index);
            routeAddDto.setArticleNo(articleNo);
            routeAddDto.setModelId(modelId);
            // 校验数据字典字段有效性
            checkBatchDataDictionary(routeAddDto, errorMsg, index, workCenterCodeMap, materialGroupMap, costElementMap);
            // 设置默认值
            fillDefaultUnitsAdd(routeAddDto);
            index++;
            if (StrUtil.isBlank(routeAddDto.getId())) {
                routeAddDto.setProcesses(getNumber(maxNumber));
                processRouteAddDtoList.add(routeAddDto);
                maxNumber = maxNumber + 10;
            } else {
                if (processRouteMap.containsKey(routeAddDto.getId())) {
                    continue;
                }
                ProcessRoute processRoute = ProcessRouteMapper.INSTANCE.addDto2Entity(routeAddDto);
                processRouteList.add(processRoute);
            }
        }

        if (CollUtil.isNotEmpty(errorMsg)) {
            throw new ServiceException(StrUtil.join(",", errorMsg));
        }

        Boolean batchAdd = true;
        Boolean batchById = true;
        if (CollUtil.isNotEmpty(processRouteAddDtoList)) {
            batchAdd = biz.batchAdd(processRouteAddDtoList);
        }

        if (CollUtil.isNotEmpty(processRouteList)) {
            batchById = biz.updateBatchById(processRouteList);
        }

        return batchAdd && batchById;
    }

    /**
     * 批量检查数据字典字段有效性
     *
     * @param routeAddDto       添加参数
     * @param errorMsg          错误信息
     * @param index             索引
     * @param workCenterCodeMap 工厂
     * @param materialGroupMap  物料组
     * @param costElementMap    成本要素
     */
    private void checkBatchDataDictionary(ProcessRouteAddDto routeAddDto, List<String> errorMsg, int index,
                                          Map<String, String> workCenterCodeMap, Map<String, String> materialGroupMap,
                                          Map<String, String> costElementMap) {
        if (StrUtil.isNotBlank(routeAddDto.getWorkCenter())) {
            if (!workCenterCodeMap.containsKey(routeAddDto.getWorkCenter())) {
                errorMsg.add("第" + index + "行工作中心不存在");
            }
        }
        if (StrUtil.isNotBlank(routeAddDto.getMaterialsOut())) {
            if (!materialGroupMap.containsKey(routeAddDto.getMaterialsOut())) {
                errorMsg.add("第" + index + "行物料组不存在");
            }
        }
        if (StrUtil.isNotBlank(routeAddDto.getCostElementsOut())) {
            if (!costElementMap.containsKey(routeAddDto.getCostElementsOut())) {
                errorMsg.add("第" + index + "行成本要素不存在");
            }
        }
    }

    /**
     * 批量检查控制码
     *
     * @param routeAddDto 添加参数
     * @param errorMsg    错误信息
     * @param index       索引
     */
    private void batchCheckControlCode(ProcessRouteAddDto routeAddDto, List<String> errorMsg, int index) {
        StandardCodeEnum standardCodeEnum = StandardCodeEnum.getStandardCodeE(routeAddDto.getStandardText());
        if (standardCodeEnum == null) {
            errorMsg.add("第" + index + "行标准文本码枚举项为空");
        } else {
            List<String> splitCodeName = splitCodeName(standardCodeEnum.getCodeName());
            if (!splitCodeName.contains(routeAddDto.getControlCode())) {
                errorMsg.add("第" + index + "行控制码匹配失败");
            }
        }
    }

    /**
     * 检查空值数据
     *
     * @param routeAddDto 添加参数
     * @param index       索引
     * @param errorMsg    错误信息
     */
    private void checkNullValue(ProcessRouteAddDto routeAddDto, int index, List<String> errorMsg) {
        if (routeAddDto.getStandTime() == null) {
            errorMsg.add("第" + index + "行标准工时不能为空");
        }
        if (routeAddDto.getEvaluateTime() == null) {
            errorMsg.add("第" + index + "行评价工时不能为空");
        }
        if (routeAddDto.getPieceRate() == null) {
            errorMsg.add("第" + index + "行计件工价不能为空");
        }
        if (routeAddDto.getManufactureCost() == null) {
            errorMsg.add("第" + index + "行制造费用不能为空");
        }
    }


    /**
     * 校验外发净价字段
     *
     * @param routeAddDto 添加参数
     * @param index       索引
     * @param errorMsg    错误信息列表
     */
    private void validatePriceOut(ProcessRouteAddDto routeAddDto, int index, List<String> errorMsg) {
        // 如果 controlCode 为空，直接返回
        if (StrUtil.isBlank(routeAddDto.getControlCode())) {
            return;
        }

        // 判断是否需要校验外发净价
        boolean isZP02 = OUTCONTROLCODE.equals(routeAddDto.getControlCode());
        if (isZP02 && routeAddDto.getPriceOut() == null) {
            errorMsg.add("第" + index + "行外发净价不能为空");
        } else if (!isZP02) {
            routeAddDto.setPriceOut(null);
        }
    }

    /**
     * 获取工艺路线工序编号
     *
     * @param number 数量
     * @return {@link String }
     */
    private String getNumber(Integer number) {
        if (number == null || number <= 0) {
            return "9990";
        }

        return String.format("%04d", number);
    }

    /**
     * 获取最大编号
     *
     * @param modelId   款号id
     * @param articleNo 款号
     * @return {@link Integer }
     */
    private Integer getMaxNumber(String modelId, String articleNo) {
        List<ProcessRoute> processRouteList = biz.queryList(ProcessRouteQueryDto.builder()
                .modelId(modelId).articleNo(articleNo).build());
        // 如果空就返回0
        if (CollUtil.isEmpty(processRouteList)) {
            return 10;
        }
        // 不是空的话倒序获取第一个编号
        String number = processRouteList.stream().map(ProcessRoute::getProcesses)
                .filter(Objects::nonNull).max(Comparator.naturalOrder()).orElse("");
        if (StrUtil.isBlank(number)) {
            return 0;
        }

        return parseProcessNumber(number);
    }

    /**
     * 工序编号转换成数字
     *
     * @param number 工序编号
     * @return int
     */
    private int parseProcessNumber(String number) {
        try {
            // 去除前缀为0的字符并转换为整数
            String numericPart = StrUtil.removePrefix(number, "0");
            return Integer.parseInt(numericPart) + 10;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /**
     * 封装导入字段
     *
     * @param addDto 导入vo
     */
    private void fillDefaultUnitsAdd(ProcessRouteAddDto addDto) {
        if (StrUtil.isBlank(addDto.getUnitMin())) {
            addDto.setUnitMin(MINUTE);
        }
        if (StrUtil.isBlank(addDto.getEvaluateTimeUnit())) {
            addDto.setEvaluateTimeUnit(MINUTE);
        }
        if (StrUtil.isBlank(addDto.getUnitPiece())) {
            addDto.setUnitPiece(PIECE);
        }
        if (StrUtil.isBlank(addDto.getCostUnit())) {
            addDto.setCostUnit(MINUTE);
        }
        if (StrUtil.isBlank(addDto.getFactoryCode())) {
            addDto.setFactoryCode("1C01");
        }
    }


    /**
     * 新增or更新单个工艺路线
     *
     * @param processRouteAddDto 新增dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean addOrUpdate(ProcessRouteAddDto processRouteAddDto) {
        // 查询数据字典，校验数据有效性
        checkStandardText(processRouteAddDto);
        fillDefaultUnitsAdd(processRouteAddDto);
        // 校验工作中心，物料组， 成本元素
        checkDataDictionary(processRouteAddDto);
        // 校验外发净价
        if (OUTCONTROLCODE.equals(processRouteAddDto.getControlCode()) && processRouteAddDto.getPriceOut() == null) {
            throw new ServiceException("外发净价不能为空");
        } else if (!OUTCONTROLCODE.equals(processRouteAddDto.getControlCode())) {
            processRouteAddDto.setPriceOut(null);
        }

        if (processRouteAddDto.getId() == null) {
            // 获取编码
            Integer maxNumber = getMaxNumber(processRouteAddDto.getModelId(), processRouteAddDto.getArticleNo());
            processRouteAddDto.setProcesses(getNumber(maxNumber));
            return biz.add(processRouteAddDto);
        } else {
            // 查询对应的是否存在同步的数据
            ProcessRoute existProcessRoute = biz.queryById(processRouteAddDto.getId());
            if (existProcessRoute != null && existProcessRoute.getSapSyncStatus()) {
                throw new ServiceException("已同步数据，请勿重复操作");
            }
            ProcessRoute processRoute = ProcessRouteMapper.INSTANCE.addDto2Entity(processRouteAddDto);
            return biz.updateById(processRoute);
        }
    }

    /**
     * 校验数据字典
     *
     * @param processRouteAddDto 新增dto
     */
    private void checkDataDictionary(ProcessRouteAddDto processRouteAddDto) {
        DataDictionaryDetailViewDto workCenterCode = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.WORK_CENTER_CODE.getCode()).dictCode(processRouteAddDto.getWorkCenter()).build());
        if (workCenterCode == null) {
            throw new ServiceException("无此工作中心");
        }
        if (StrUtil.isNotBlank(processRouteAddDto.getMaterialsOut())) {
            DataDictionaryDetailViewDto materialsOutCode = detailClient.queryByModel(DataDictionaryDetailQueryDto.builder()
                    .dictionaryCode(SelectDataSource.MATERIAL_GROUP.getCode()).dictCode(processRouteAddDto.getMaterialsOut()).build());
            if (materialsOutCode == null) {
                throw new ServiceException("无此物料组");
            }
        }

        if (StrUtil.isNotBlank(processRouteAddDto.getCostElementsOut())) {
            DataDictionaryDetailViewDto costElementsOutCode = detailClient.queryByModel(DataDictionaryDetailQueryDto.builder()
                    .dictionaryCode(SelectDataSource.COST_ELEMENT.getCode()).dictCode(processRouteAddDto.getCostElementsOut()).build());
            if (costElementsOutCode == null) {
                throw new ServiceException("无此成本元素");
            }
        }
    }

    /**
     * 校验标准文本码
     *
     * @param addDto 新增dto
     */
    private void checkStandardText(ProcessRouteAddDto addDto) {
        StandardCodeEnum standardCodeEnum = StandardCodeEnum.getStandardCodeE(addDto.getStandardText());
        if (standardCodeEnum == null) {
            throw new ServiceException("标准文本码无枚举数据");
        }
        List<String> splitCodeName = splitCodeName(standardCodeEnum.getCodeName());
        if (CollUtil.isEmpty(splitCodeName)) {
            throw new ServiceException("控制码数据为空！");
        }
        if (!splitCodeName.contains(addDto.getControlCode())) {
            throw new ServiceException("控制码匹配失败");
        }
    }

    /**
     * 获取基础数据信息
     */
    private Map<String, Map<String, String>> getDetailViewDtoMap() {
        // 查询基础数据
        List<DataDictionaryDetailViewDto> detailViewDtoList = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().
                dictionaryCodeList(CollUtil.toList(SelectDataSource.STANDARD_TEXT_CODE.getCode(),
                        SelectDataSource.WORK_CENTER_CODE.getCode(), SelectDataSource.MATERIAL_GROUP.getCode(),
                        SelectDataSource.COST_ELEMENT.getCode())).build());
        if (CollUtil.isEmpty(detailViewDtoList)) {
            throw new ServiceException("数据字段中无标准文本码，工作中心编码，物料组，成本要素，无数据");
        }

        // 根据工作组进行分组
        return detailViewDtoList.stream().collect(Collectors.groupingBy(DataDictionaryDetailViewDto::getDictionaryCode,
                Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName, (k1, k2) -> k1)));
    }


    /**
     * 获取数据字典子映射
     *
     * @param dictionaryCode 数据字典编码
     * @return 子映射
     */
    private Map<String, String> getDataDictionarySubMap(String dictionaryCode) {
        // 获取完整的数据字典映射
        Map<String, Map<String, String>> detailViewDtoMap = getDetailViewDtoMap();
        // 返回指定编码的子映射
        return Optional.ofNullable(detailViewDtoMap.get(dictionaryCode))
                .orElse(new HashMap<>());
    }

    /**
     * 批量删除
     *
     * @param ids 身份
     * @return
     */
    @Override
    public Boolean batchDelete(List<String> ids) {
        // 查询删除的数据
        List<ProcessRoute> processRouteList = biz.queryList(ProcessRouteQueryDto.builder().idList(ids).build());
        if (CollUtil.isEmpty(processRouteList)) {
            throw new ServiceException("查询无数据");
        }
        // 校验是否有同步sap的数据
        String processes = processRouteList.stream().filter(ProcessRoute::getSapSyncStatus)
                .map(ProcessRoute::getProcesses).collect(Collectors.joining(","));
        if (StrUtil.isNotBlank(processes)) {
            throw new ServiceException(processes + "：工序已同步SAP的数据，无法删除！");
        }

        return biz.removeByIds(ids);
    }


    /**
     * 批量导入
     *
     * @param file 文件
     * @return
     */
    @Override
    public Boolean importExcel(MultipartFile file, String modelId) {
        List<ProcessRouteImportVo> importList = getProcessRouteImportVos(file);
        if (CollUtil.isEmpty(importList)) {
            throw new ServiceException("没有可以导入的数据");
        }

        // 查询对应的款式信息
        Model model = modelBiz.queryById(modelId);
        if (Optional.ofNullable(model).isEmpty()) {
            throw new ServiceException("对应的款式信息不存在");
        }

        // 查询货号
        List<ModelColourGroup> modelColourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder()
                .modelId(modelId).build());
        if (CollUtil.isEmpty(modelColourGroupList)) {
            throw new ServiceException("对应的货号信息不存在");
        }
        Map<String, ModelColourGroup> modelColourGroupMap = modelColourGroupList.stream().collect(Collectors.
                toMap(group -> group.getModelId() + "-" + group.getColourArticleNo(), Function.identity(), (old, newOne) -> old));

        Map<String, String> workCenterCodeMap = getDataDictionarySubMap(SelectDataSource.WORK_CENTER_CODE.getCode());
        Map<String, String> materialGroupMap = getDataDictionarySubMap(SelectDataSource.MATERIAL_GROUP.getCode());
        Map<String, String> costElementMap = getDataDictionarySubMap(SelectDataSource.COST_ELEMENT.getCode());
        // 查询供应商
        Map<String, DataCustomerViewDto> suppliersMap = getSuppliersMap(importList);

        // 编辑导入数据
        int count = 1;
        List<String> errorList = new ArrayList<>();
        List<ProcessRouteAddDto> routeAddDtoList = new ArrayList<>();
        // 获取最大编码
        Map<String, Integer> maxNumberMap = getMaxNumberMap(Collections.singletonList(modelId));
        for (ProcessRouteImportVo routeImportVo : importList) {
            if (StrUtil.isBlank(routeImportVo.getArticleNo())) {
                break;
            }
            count++;

            String modelKey = modelId + "-" + routeImportVo.getArticleNo();
            ModelColourGroup colourGroup = modelColourGroupMap.get(modelKey);
            if (colourGroup == null) {
                errorList.add("第" + count + "行货号不存在");
                continue;
            }

            // 信息转换
            ProcessRouteAddDto processRouteAddDto = ProcessRouteMapper.INSTANCE.entity2AddDto(routeImportVo);
            // 校验标准文本码控制码
            batchCheckControlCode(processRouteAddDto, errorList, count);
            // 校验空值字段
//            checkNullValue(processRouteAddDto, count, errorList);
            // 校验外发净价字段
            validatePriceOut(processRouteAddDto, count, errorList);
            // 默认值设置
            fillDefaultUnitsAdd(processRouteAddDto);
            // 校验数据字典字段有效性
            checkBatchDataDictionary(processRouteAddDto, errorList, count, workCenterCodeMap, materialGroupMap, costElementMap);

            processRouteAddDto.setArticleNo(colourGroup.getColourArticleNo());
            processRouteAddDto.setModelId(colourGroup.getModelId());
            // 供应商
            DataCustomerViewDto customerViewDto = suppliersMap.get(routeImportVo.getSuppliersOut());
            if (customerViewDto != null) {
                processRouteAddDto.setSuppliersOut(customerViewDto.getCode());
                processRouteAddDto.setSimpleName(customerViewDto.getSimpleName());
            }

            updateMaxNumber(maxNumberMap, modelKey, processRouteAddDto);
            routeAddDtoList.add(processRouteAddDto);
        }

        if (CollUtil.isNotEmpty(errorList)) {
            throw new ServiceException(String.join(",", errorList));
        }
        return biz.batchAdd(routeAddDtoList);
    }

    /**
     * 获取供应商
     *
     * @param importList 导入数据
     * @return {@link Map }<{@link String }, {@link DataCustomerViewDto }>
     */
    private Map<String, DataCustomerViewDto> getSuppliersMap(List<ProcessRouteImportVo> importList) {
        List<String> suppliersOutList = importList.stream().map(ProcessRouteImportVo::getSuppliersOut).distinct().toList();
        List<DataCustomerViewDto> customerViewDtoList = customerClient.queryList(DataCustomerQueryDto.
                builder().codeList(suppliersOutList).build());
        if (CollUtil.isEmpty(customerViewDtoList)) {
            return new HashMap<>();
        }
        return customerViewDtoList.stream().collect(Collectors.toMap(DataCustomerViewDto::getCode,
                Function.identity(), (old, newOne) -> old));
    }


    /**
     * 更新最大编号
     *
     * @param maxNumberMap       最大编号
     * @param modelKey           模型key
     * @param processRouteAddDto 添加数据
     */
    private void updateMaxNumber(Map<String, Integer> maxNumberMap, String modelKey, ProcessRouteAddDto processRouteAddDto) {
        // 获取当前最大编号，若不存在则默认为 0
        Integer num = maxNumberMap.get(modelKey);
        if (num != null) {
            processRouteAddDto.setProcesses(getNumber(num));
            // 更新最大编号
            num += 10;
            maxNumberMap.put(modelKey, num);
        } else {
            maxNumberMap.put(modelKey, 20);
            processRouteAddDto.setProcesses(getNumber(10));
        }
    }

    /**
     * 导入流
     *
     * @param file 文件
     * @return {@link List }<{@link ProcessRouteImportVo }>
     */
    private List<ProcessRouteImportVo> getProcessRouteImportVos(MultipartFile file) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<ProcessRouteImportVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, ProcessRouteImportVo.class, params);
        } catch (Exception e) {
            log.error("工艺路线导出失败:" + e.getMessage());
            return null;
        }
        return importList;
    }

    /**
     * 通过EXCEL表格批量导出工艺路线表
     *
     * @param file 文件
     * @return {@link Boolean }
     */
    @Override
    public Boolean batchImportExcel(MultipartFile file) {
        List<ProcessRouteImportVo> importList = getProcessRouteImportVos(file);
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }
        // 提取款号
        List<Model> modelList = getModelList(importList);
        if (CollUtil.isEmpty(modelList)) {
            throw new CheckedException("通过款号查询为空");
        }
        Map<String, String> modelMap = modelList.stream()
                .collect(Collectors.toMap(Model::getModelCode, Model::getId, (old, newOne) -> old));

        // 提取款式主键
        List<String> modelIdList = modelList.stream().map(Model::getId).distinct().toList();
        List<ModelColourGroup> modelColourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto
                .builder().modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(modelColourGroupList)) {
            throw new ServiceException("未查询到款式色域信息");
        }
        Map<String, ModelColourGroup> modelColourGroupMap = modelColourGroupList.stream()
                .collect(Collectors.toMap(colour -> colour.getModelId() + "-" + colour.getColourArticleNo(), Function.identity()));
        // 查询供应商
        Map<String, DataCustomerViewDto> suppliersMap = getSuppliersMap(importList);
        int count = 1;
        List<String> errorList = new ArrayList<>();
        Map<String, String> workCenterCodeMap = getDataDictionarySubMap(SelectDataSource.WORK_CENTER_CODE.getCode());
        Map<String, String> materialGroupMap = getDataDictionarySubMap(SelectDataSource.MATERIAL_GROUP.getCode());
        Map<String, String> costElementMap = getDataDictionarySubMap(SelectDataSource.COST_ELEMENT.getCode());
        Map<String, Integer> maxNumberMap = getMaxNumberMap(modelIdList);
        List<ProcessRouteAddDto> routeAddDtoList = new ArrayList<>();
        for (ProcessRouteImportVo importVo : importList) {
            count++;
            if (StrUtil.isBlank(importVo.getModelCode())) {
                break;
            }
            String modelId = modelMap.get(importVo.getModelCode());
            if (StrUtil.isBlank(modelId)) {
                errorList.add("第" + count + "行数据，款号不存在！");
                continue;
            }
            String modelNoKey = modelId + "-" + importVo.getArticleNo();
            ModelColourGroup modelColourGroup = modelColourGroupMap.get(modelNoKey);
            if (modelColourGroup == null) {
                errorList.add("第" + count + "行数据，货号不存在！");
                continue;
            }

            ProcessRouteAddDto processRouteAddDto = ProcessRouteMapper.INSTANCE.entity2AddDto(importVo);
            // 校验标准文本码控制码
            batchCheckControlCode(processRouteAddDto, errorList, count);
            // 校验空值对象
//            checkNullValue(processRouteAddDto, count, errorList);
            // 校验外发净价字段
            validatePriceOut(processRouteAddDto, count, errorList);
            // 默认值设置
            fillDefaultUnitsAdd(processRouteAddDto);
            // 校验数据字典字段有效性
            checkBatchDataDictionary(processRouteAddDto, errorList, count, workCenterCodeMap, materialGroupMap, costElementMap);

            processRouteAddDto.setModelId(modelColourGroup.getModelId());
            processRouteAddDto.setArticleNo(modelColourGroup.getColourArticleNo());
            // 供应商
            DataCustomerViewDto customerViewDto = suppliersMap.get(importVo.getSuppliersOut());
            if (customerViewDto != null) {
                processRouteAddDto.setSuppliersOut(customerViewDto.getCode());
                processRouteAddDto.setSimpleName(customerViewDto.getSimpleName());
            }

            // 工序编码
            updateMaxNumber(maxNumberMap, modelNoKey, processRouteAddDto);
            routeAddDtoList.add(processRouteAddDto);
        }

        if (CollUtil.isNotEmpty(errorList)) {
            throw new ServiceException(String.join(",", errorList));
        }
        return biz.batchAdd(routeAddDtoList);
    }

    /**
     * 批量推送工艺路线
     *
     * @param modelIdList 模型id列表
     * @return {@link Map }<{@link String }, {@link Integer }>
     */
    private Map<String, Integer> getMaxNumberMap(List<String> modelIdList) {
        List<ProcessRoute> processRoutes = biz.queryList(ProcessRouteQueryDto.builder().modelIdList(modelIdList).build());

        // 分组并计算每组的最大工序编号
        return processRoutes.stream().collect(Collectors.groupingBy(route -> route.getModelId() + "-" + route.getArticleNo(),
                Collectors.collectingAndThen(
                        Collectors.maxBy(Comparator.comparing(ProcessRoute::getProcesses)),
                        optionalRoute -> optionalRoute.map(p -> parseProcessNumber(p.getProcesses())).orElse(0))));
    }

    /**
     * 获取款号
     *
     * @param importList 导入数据
     * @return {@link List }<{@link Model }>
     */
    private List<Model> getModelList(List<ProcessRouteImportVo> importList) {
        List<String> modelCodeList = importList.stream().map(ProcessRouteImportVo::getModelCode).distinct().toList();
        if (CollUtil.isEmpty(modelCodeList)) {
            throw new ServiceException("款式编码为空");
        }

        // 查询数据字典
        List<DataDictionaryDetailViewDto> detailViewDtoList = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto
                .builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isEmpty(detailViewDtoList)) {
            throw new ServiceException("未查询到款式阶段");
        }
        List<String> detailCodeList = detailViewDtoList
                .stream()
                .map(DataDictionaryDetailViewDto::getDictCode)
                .distinct()
                .toList();

        return modelBiz.queryList(ModelQueryDto
                .builder().modelCodeList(modelCodeList).notStageDictionaryDetailCodeList(detailCodeList).build());
    }


    /**
     * 推送款式工艺路线
     *
     * @param queryProcessRouteDto 查询dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean pushProcessRout(ProcessRouteQueryDto queryProcessRouteDto) {
        // 查询工艺路线表列表信息
        List<ProcessRoute> processRouteList = biz.queryList(queryProcessRouteDto);
        if (CollUtil.isEmpty(processRouteList)) {
            throw new ServiceException("工艺路线查询为空");
        }

        Map<String, List<ProcessRoute>> processRouteGroup = new HashMap<>();
        Map<String, List<ProcessRoute>> notSyncProcessRouteGroup = new HashMap<>();
        initMapResult(processRouteList, processRouteGroup, notSyncProcessRouteGroup);

        if (CollUtil.isEmpty(notSyncProcessRouteGroup)) {
            throw new ServiceException("查询不到未同步的明细数据");
        }
        List<ProcessRoute> updateProcessRoutes = new ArrayList<>();
        List<ProcessRoute> addProcessRoutes = new ArrayList<>();
        getSyncList(notSyncProcessRouteGroup, processRouteGroup, updateProcessRoutes, addProcessRoutes);

        // 根据同步标识进行分组，Sap的接口只支持一个抬头类型（新增或者更新）
        // 更新
        Set<String> errorList = new HashSet<>();
        if (CollUtil.isNotEmpty(updateProcessRoutes)) {
            List<ThirdSapSyncProcessRouteItemParam> processRouteParamList = getParams(updateProcessRoutes);
            // 校验并设置外发净价字段
            validateAndSetPriceOut(processRouteParamList);
            ThirdSapSyncProcessRouteParam updateParam = new ThirdSapSyncProcessRouteParam();
            updateParam.setCheckBox("U");
            updateParam.setItem(processRouteParamList);
            List<ThirdSapProcessRouteDto> processRouteDtoList = thirdSapClient.pushProcessRoute(updateParam);
            //更新对应的状态
            updateProcessRoute(processRouteDtoList, updateProcessRoutes, errorList);
        }

        // 新增
        if (CollUtil.isNotEmpty(addProcessRoutes)) {
            List<ThirdSapSyncProcessRouteItemParam> itemParams = getParams(addProcessRoutes);
            ThirdSapSyncProcessRouteParam addParam = new ThirdSapSyncProcessRouteParam();
            addParam.setCheckBox("C");
            addParam.setItem(itemParams);
            List<ThirdSapProcessRouteDto> processRouteDtoList = thirdSapClient.pushProcessRoute(addParam);
            //更新对应的状态
            updateProcessRoute(processRouteDtoList, addProcessRoutes, errorList);
        }

        if (CollUtil.isNotEmpty(errorList)) {
            throw new ServiceException("存在同步推送失败的数据：" + String.join("/n", errorList));
        }

        return Boolean.TRUE;
    }

    /**
     * 校验并设置外发净价字段
     *
     * @param processRouteParamList 参数列表
     */
    private void validateAndSetPriceOut(List<ThirdSapSyncProcessRouteItemParam> processRouteParamList) {
        processRouteParamList.forEach(item -> {
            // 如果控制码不是 ZP02 且物料组、成本要素或供应商为空，则将外发净价设为 null
            if (!OUTCONTROLCODE.equals(item.getStreus()) &&
                    (StrUtil.isBlank(item.getMatkl()) || StrUtil.isBlank(item.getSakto()) || StrUtil.isBlank(item.getLifnr()))) {
                item.setPreis("");
            }
        });
    }

    /**
     *  获取同步列表
     *
     * @param notSyncProcessRouteGroup 未同步的明细
     * @param processRouteGroup 同步的明细
     * @param updateProcessRoutes 更新的明细
     * @param addProcessRoutes 新增的明细
     */
    private void getSyncList(Map<String, List<ProcessRoute>> notSyncProcessRouteGroup, Map<String, List<ProcessRoute>> processRouteGroup, List<ProcessRoute> updateProcessRoutes, List<ProcessRoute> addProcessRoutes) {
        for (Map.Entry<String, List<ProcessRoute>> routeEntry : notSyncProcessRouteGroup.entrySet()) {
            List<ProcessRoute> noSyncProuteList = routeEntry.getValue();
            List<ProcessRoute> processRoutes = processRouteGroup.get(routeEntry.getKey());
            if (CollUtil.isEmpty(processRoutes)) {
                continue;
            }
            if (noSyncProuteList.size() != processRoutes.size()) {
                // 这个是更新
                updateProcessRoutes.addAll(noSyncProuteList);
            } else {
                // 数量相等说明是新增
                addProcessRoutes.addAll(processRoutes);
            }
        }
    }

    /**
     *  初始化结果
     *
     * @param processRouteList 工艺路线列表
     * @param processRouteGroup 工艺路线分组
     * @param notSyncProcessRouteGroup 未同步的工艺路线分组
     */
    private void initMapResult(List<ProcessRoute> processRouteList, Map<String, List<ProcessRoute>> processRouteGroup, Map<String, List<ProcessRoute>> notSyncProcessRouteGroup) {
        processRouteList.forEach(route -> {
            String key = route.getModelId() + "-" + route.getArticleNo();
            processRouteGroup.computeIfAbsent(key, k -> new ArrayList<>()).add(route);
            if (Boolean.FALSE.equals(route.getSapSyncStatus())) {
                notSyncProcessRouteGroup.computeIfAbsent(key, k -> new ArrayList<>()).add(route);
            }
        });
    }

    /**
     * 根据控制码查询下拉选项
     *
     * @param queryDto 查询dto
     * @return {@link ObjectNode }
     */
    @Override
    public ObjectNode optionsControlCode(ProcessRouteQueryDto queryDto) {
        // 获取文本码
        if (StrUtil.isBlank(queryDto.getStandardText())) {
            throw new ServiceException("文本码为空");
        }

        // 获取标准文本码下拉选项
        StandardCodeEnum standardCodeEnum = StandardCodeEnum.getStandardCodeE(queryDto.getStandardText());
        if (standardCodeEnum == null) {
            throw new ServiceException("文本码不存在");
        }

        JSONArray controlCodeList = getControlCodeJson(standardCodeEnum);
        JSONObject controlCode = new JSONObject();
        controlCode.put("options", controlCodeList);

        ObjectNode rootObj = JsonUtils.createJson();
        rootObj.put("processDes", standardCodeEnum.getName());
        rootObj.putPOJO("controlCode", "");
        rootObj.putPOJO("controlCode_cellConfig", controlCode);
        return rootObj;
    }

    /**
     * 删除工艺路线表
     *
     * @param id 主键
     * @return {@link Boolean }
     */
    @Override
    public Boolean delete(String id) {
        ProcessRoute processRoute = biz.queryById(id);
        if (processRoute == null) {
            throw new ServiceException("未查询到该数据");
        }
        if (processRoute.getSapSyncStatus()) {
            throw new ServiceException("该数据已同步至SAP，请勿删除");
        }
        return biz.delete(id);
    }

    /**
     * 获取控制码下拉选项
     *
     * @param standardCodeEnum 文本码枚举
     * @return {@link JSONArray}
     */
    private JSONArray getControlCodeJson(StandardCodeEnum standardCodeEnum) {
        String codeName = standardCodeEnum.getCodeName();
        List<String> codeSegments = splitCodeName(codeName);
        if (CollUtil.isEmpty(codeSegments)) {
            return new JSONArray();
        }

        // 构建控制码 JSON 数组
        return codeSegments.stream()
                .map(code -> {
                    JSONObject controlCodeJson = new JSONObject();
                    controlCodeJson.put("name", code);
                    controlCodeJson.put("value", code);
                    return controlCodeJson;
                }).collect(Collectors.toCollection(JSONArray::new));
    }

    /**
     * 分割文本码名称
     *
     * @param codeName 文本码名称
     * @return 分割后的文本码列表
     */
    private List<String> splitCodeName(String codeName) {
        if (codeName.contains("/")) {
            return Arrays.asList(codeName.split("/"));
        }
        return Collections.singletonList(codeName);
    }


    /**
     * 工艺路线表列表参数
     *
     * @param processRouteList 工艺路线表列表
     * @return {@link List }<{@link ThirdSapSyncProcessRouteItemParam }>
     */
    private List<ThirdSapSyncProcessRouteItemParam> getParams(List<ProcessRoute> processRouteList) {
        List<ThirdSapSyncProcessRouteItemParam> processRouteParamList = new ArrayList<>();
        for (ProcessRoute route : processRouteList) {
            ThirdSapSyncProcessRouteItemParam updateItemParam = new ThirdSapSyncProcessRouteItemParam();
            updateItemParam.setWerks(route.getFactoryCode());
            updateItemParam.setMatNr(route.getArticleNo());
            updateItemParam.setVorNr(route.getProcesses());
            updateItemParam.setStreus(route.getControlCode());
            updateItemParam.setArbpl(route.getWorkCenter());
            updateItemParam.setKtSch(route.getStandardText());
            updateItemParam.setLtxa1(route.getProcessDes());
            updateItemParam.setPreis(route.getPriceOut() == null ? "" : String.valueOf(route.getPriceOut()));
            updateItemParam.setBmsch(route.getBasicNumber());
            updateItemParam.setVgw01(route.getStandTime());
            updateItemParam.setVge01(route.getUnitMin());
            updateItemParam.setVgw02(route.getEvaluateTime());
            updateItemParam.setVge02(route.getEvaluateTimeUnit());
            updateItemParam.setVgw03(route.getPieceRate());
            updateItemParam.setVge03(route.getUnitPiece());
            updateItemParam.setVgw04(route.getManufactureCost());
            updateItemParam.setVge04(route.getCostUnit());
            updateItemParam.setMatkl(route.getMaterialsOut());
            updateItemParam.setSakto(route.getCostElementsOut());
            updateItemParam.setLifnr(route.getSuppliersOut());
            processRouteParamList.add(updateItemParam);
        }
        return processRouteParamList;
    }

    /**
     * 更新状态
     *
     * @param processRouteDtoList 工艺路线dto列表
     */
    private void updateProcessRoute(List<ThirdSapProcessRouteDto> processRouteDtoList, List<ProcessRoute> processRoutes, Set<String> errorList) {
        if (CollUtil.isEmpty(processRouteDtoList) || CollUtil.isEmpty(processRoutes)) {
            return;
        }
        Map<String, List<ProcessRoute>> processRouteGroup = processRoutes
                .stream().collect(Collectors.groupingBy(rout -> rout.getFactoryCode() + "-" + rout.getArticleNo()));
        Set<String> modelIds = new HashSet<>();
        List<ProcessRoute> updateProcessRoutes = new ArrayList<>();
        for (ThirdSapProcessRouteDto processRouteDto : processRouteDtoList) {
            boolean sysncStatus = MSGTYPE.equals(processRouteDto.getMsgType());
            if (!sysncStatus) {
                // 失败 返回失败信息
                errorList.add(processRouteDto.getMsgText());
            }
            List<ProcessRoute> processRouteList = processRouteGroup.get(processRouteDto.getWerks() + "-" + processRouteDto.getMatnr());
            if (CollUtil.isEmpty(processRouteList)) {
                continue;
            }

            processRouteList.forEach(processRoute -> {
                if (sysncStatus) {
                    // 成功 更新状态
                    processRoute.setSapSyncStatus(true);
                    modelIds.add(processRoute.getModelId());
                }
                // 失败或成功添加返回信息
                processRoute.setSapSyncReturnMessage(processRouteDto.getWerks() + "-" + processRouteDto.getMatnr() + "-" + processRouteDto.getMsgText());
                updateProcessRoutes.add(processRoute);
            });
        }

        if (CollUtil.isNotEmpty(updateProcessRoutes)) {
            biz.updateBatchById(updateProcessRoutes);
        }

        if (CollUtil.isNotEmpty(modelIds)) {
            List<Model> modelUpdateList = modelIds.stream().map(id -> Model.builder().id(id).processRouteSyncStatus(true)
                    .build()).collect(Collectors.toList());
            modelBiz.updateBatchById(modelUpdateList);
        }
    }
}
