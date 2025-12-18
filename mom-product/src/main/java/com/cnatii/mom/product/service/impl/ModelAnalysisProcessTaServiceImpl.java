package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.*;
import com.cnatii.mom.common.data.dto.add.DataProcessLibAddDto;
import com.cnatii.mom.common.data.dto.query.*;
import com.cnatii.mom.common.data.dto.view.*;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisProcessAddDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.product.biz.ModelAnalysisBiz;
import com.cnatii.mom.product.biz.ModelAnalysisProcessBiz;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelAnalysis;
import com.cnatii.mom.product.entity.ModelAnalysisProcess;
import com.cnatii.mom.product.mapper.ModelAnalysisProcessMapper;
import com.cnatii.mom.product.service.ModelAnalysisProcessTaService;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellAddress;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xddf.usermodel.chart.*;
import org.apache.poi.xssf.usermodel.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 款式工序法分析工序表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Service
@Slf4j
public class ModelAnalysisProcessTaServiceImpl implements ModelAnalysisProcessTaService {
    @Resource
    private ModelAnalysisProcessBiz analysisProcessBiz;

    @Resource
    private DataProcessLibClient libClient;

    @Resource
    private DataDeviceTypeClient typeClient;

    @Resource
    private DataProcessLevelClient levelClient;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private ModelAnalysisBiz modelAnalysisBiz;

    @Resource
    private DataComponentClient dataComponentClient;

    @Resource
    private ClothingTypeClient clothingTypeClient;

    @Resource
    private DataWorkshopClient workshopClient;

    @Resource
    private DataDictionaryDetailClient detailClient;

    @Resource
    private DataStyleClassifyClient classifyClient;

    /**
     *  批量导入
     *
     * @param file excel文件
     * @param analysisId 工序分析主键
     * @param versionNumber 版本号
     */
    @Override
    public void taImportExcel(MultipartFile file, String analysisId, Integer versionNumber) {
        // 查询工序分析主表
        ModelAnalysis analysis = modelAnalysisBiz.queryById(analysisId);
        if (analysis == null) {
            throw new ServiceException("工序主表数据不存在");
        }
        // 查询款式信息
        Model model = modelBiz.queryById(analysis.getModelId());
        if (model == null) {
            throw new ServiceException("款式数据不存在");
        }

        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }
        try {
            Workbook workbook = WorkbookFactory.create(fileStream);
            Sheet sheet = workbook.getSheetAt(0);
            // 查询工序等级列表
            Map<String, String> processLeveMap = getProcessLeveMap();
            // 针布类别
            ClothingTypeViewDto typeViewDto = clothingTypeClient.queryModel(ClothingTypeQueryDto.builder().build());
            if (typeViewDto == null) {
                throw new ServiceException("针布类别不存在");
            }
            // 获取工段
            Map<String, DataWorkshopViewDto> workshopViewMap = getWorkshopViewDtoMap();
            // 查询工序类别
            Map<String, String> categoryMap = getCategoryMap();
            // 获取部件
            Map<String, DataComponentViewDto> componentMap = getComponentMap();
            // 获取机种
            Map<String, DataDeviceTypeViewDto> deviceTypeMap = getDeviceTypeMap();
            List<ModelAnalysisProcessAddDto> processAddDtoList = new ArrayList<>();
            // 从第10行开始解析数据
            DataWorkshopViewDto workshopViewDto = DataWorkshopViewDto.builder().build();
            DataComponentViewDto componentViewDto = DataComponentViewDto.builder().build();
            List<String> errorList = new ArrayList<>();

            String componentName;
            String workshopName = null;
            for (int i = 9; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    continue;
                }
                int colNum = i + 1;

                // 计件代码
                String processCode = Convert.toStr(row.getCell(1));
                if ("公仔图".equals(Convert.toStr(row.getCell(0)))) {
                    break;
                }
                // 如果计件代码内容为三位数字 则默认工序编码为：AB0+三位数字
                if(isThreeDigitNumber(processCode)){
                    processCode = "AB0" + processCode;
                }
                String machineTypeName = Convert.toStr(row.getCell(2));
                String processDescribe = Convert.toStr(row.getCell(3));

                // 工序等级
                String processLeveName = Convert.toStr(row.getCell(4));
                // 标准时间
                Integer standTime = Convert.toInt(getCellValue(row.getCell(5)));
                // 标准工价
                BigDecimal secondStandPrice = Convert.toBigDecimal(row.getCell(15));

                // 工序等级主键
                String processLevelId = processLeveMap.get(processLeveName);
                // 款放时间：标准时间*0.15
                BigDecimal timeAllowance =  standTime == null ? null :  Convert.toBigDecimal(standTime * 1.15);

                //三个单元格为空表明第四个单元格为工段信息
                if (StrUtil.isBlank(processDescribe)) {
                    continue;
                }

                if (StrUtil.isBlank(processCode) && StrUtil.isBlank(processLeveName) && StrUtil.isBlank(machineTypeName)) {

                    // 如果工段包含"*" 则跳过 不提示异常
                    if (processDescribe.contains("*")) {
                        // 这个做个标记 工段下面的工序同样要忽略不导入
                        workshopName = "*";
                        continue;
                    }

                    // 获取工段字段信息
                    workshopName = processDescribe;
                    String workshopNameAlias = getWorkshopName(workshopName);
                    workshopViewDto = workshopViewMap.get(workshopNameAlias);
                    if (workshopViewDto == null) {
                        errorList.add("第" + colNum + "行工段信息有误");
                        continue;
                    }
                    componentName = getComponentName(processDescribe);
                    if (StrUtil.isBlank(componentName)) {
                        errorList.add("第" + colNum + "行解析不到部件名称");
                        continue;
                    }
                    componentViewDto = componentMap.get(componentName);
                    if (componentViewDto == null) {
                        errorList.add("第" + colNum + "行" + componentName+ "部件不存在");
                        continue;
                    }
                    continue;
                }
                // 如果工段等于* 则跳过
                if ("*".equals(workshopName)) {
                    continue;
                }
                // 工序顺序号
                Integer costSortNumber = Convert.toInt(row.getCell(0));
                if (costSortNumber == null) {
                    errorList.add("第" + colNum + "吊挂系统序号不能为空");
                    continue;
                }

                // 工序类别
                String categoryCode = getCategoryCode(processCode);
                String categoryName = categoryMap.get(categoryCode);
                if (StrUtil.isBlank(categoryName)) {
                    errorList.add("第" + colNum + "行工序编码信息有误");
                    continue;
                }

                // 机种信息
                DataDeviceTypeViewDto deviceType = deviceTypeMap.get(machineTypeName);
                if (deviceType == null) {
                    errorList.add("第" + colNum + "行机种信息有误");
                    continue;
                }
                // 数据封装
                ModelAnalysisProcessAddDto addDto = new ModelAnalysisProcessAddDto();
                addDto.setModelId(model.getId())
                        .setAnalysisId(analysis.getId())
                        .setVersionNumber(versionNumber)
                        .setProcessCode(processCode)
                        .setProcessDescribe(processDescribe)
                        .setProcessLevel(processLevelId)
                        .setProcessLevelName(processLeveName)
                        .setCategoryCode(categoryCode)
                        .setCategoryName(categoryName)
                        .setKnittingCode(model.getKnitWovenDictionaryDetailCode())
                        .setKnittingName(model.getKnitWovenDictionaryDetailName())
                        .setMachineType(deviceType.getId())
                        .setMachineTypeName(deviceType.getTypeName())
                        .setClothingTypeCode(typeViewDto.getId())
                        .setClothingTypeName(typeViewDto.getName())
                        .setClothingType(typeViewDto.getCode())
                        .setStandTime(standTime)
                        .setTimeAllowance(timeAllowance)
                        .setSecondStandPrice(secondStandPrice)
                        .setStyleType(model.getStyleClassifyId())
                        .setCostSortNumber(costSortNumber)
                        .setSortNumber(costSortNumber);
                if (componentViewDto != null) {
                    addDto.setComponent(componentViewDto.getId());
                    addDto.setComponentName(componentViewDto.getName());
                    addDto.setComponentCode(componentViewDto.getCode());
                }
                if (workshopViewDto != null) {
                    addDto.setWorkshop(workshopViewDto.getId());
                    addDto.setWorkshopNo(workshopViewDto.getCode());
                    addDto.setWorkshopName(workshopViewDto.getName());
                }

                processAddDtoList.add(addDto);
            }
            if (CollUtil.isNotEmpty(errorList)) {
                throw new ServiceException(CollUtil.join(errorList, "\n"));
            }
            // 数据校验
            checkData(processAddDtoList);
            // 查询对应的款式工序代码
            Map<String, ModelAnalysisProcess> modelAnalyProcessMap = getModelAnalyProcessMap(analysisId, versionNumber);
            // 数据处理
            dataHandling(processAddDtoList, modelAnalyProcessMap, componentMap, model);
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }
    }


    /**
     *  判断是否为三位数字
     * @param processCode 导入工序编码
     * @return 结果
     */
    public boolean isThreeDigitNumber(String processCode) {
        if (processCode == null) {
            return false;
        }
        return processCode.matches("\\d{3}");
    }

    /**
     *  数据处理
     *
     * @param processAddDtoList 工序数据
     */
    private void checkData(List<ModelAnalysisProcessAddDto> processAddDtoList) {
        if (CollUtil.isEmpty(processAddDtoList)) {
            return;
        }
        // 用于存储重复的工序编码和工序名称
        List<String> duplicateErrors = new ArrayList<>();

        // 校验工序编码是否重复，并去除前后空格
        Map<String, Long> processCodeCountMap = processAddDtoList.stream()
                .peek(dto -> dto.setProcessCode(StrUtil.trim(dto.getProcessCode())))
                .filter(dto -> StrUtil.isNotBlank(dto.getProcessCode()))
                .collect(Collectors.groupingBy(ModelAnalysisProcessAddDto::getProcessCode, Collectors.counting()));
        processCodeCountMap.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .forEach(entry -> duplicateErrors.add("工序编码重复: " + entry.getKey()));

        // 校验工序名称是否重复，并去除前后空格
        Map<String, Long> processNameCountMap = processAddDtoList.stream()
                .peek(dto -> dto.setProcessDescribe(StrUtil.trim(dto.getProcessDescribe())))
                .filter(dto -> StrUtil.isNotBlank(dto.getProcessDescribe()))
                .collect(Collectors.groupingBy(ModelAnalysisProcessAddDto::getProcessDescribe, Collectors.counting()));
        processNameCountMap.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .forEach(entry -> duplicateErrors.add("工序名称重复: " + entry.getKey()));

        // 如果存在重复项，抛出异常
        if (CollUtil.isNotEmpty(duplicateErrors)) {
            throw new ServiceException("数据校验失败: \n" + String.join("\n", duplicateErrors));
        }
    }

    /**
     * 数据处理
     *
     * @param processAddDtoList    模型过程数据
     * @param modelAnalyProcessMap 模型映射数据
     */
    private void dataHandling(List<ModelAnalysisProcessAddDto> processAddDtoList, Map<String, ModelAnalysisProcess> modelAnalyProcessMap, Map<String, DataComponentViewDto> componentMap, Model model) {
        List<String> processCodeList = processAddDtoList.stream().map(ModelAnalysisProcessAddDto::getProcessCode).distinct().toList();
        // 查询基础数据
        List<DataProcessLibViewDto> processLibViewDtoList = libClient.queryList(DataProcessLibQueryDto.builder().processCodeList(processCodeList).build());
        Map<String, DataProcessLibViewDto> processLibViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(processLibViewDtoList)) {
            processLibViewDtoMap = processLibViewDtoList.stream().collect(Collectors.toMap(DataProcessLibViewDto::getProcessCode, Function.identity()));
        }

        // 查询款式类型
        DataStyleClassifyViewDto classifyViewDto = classifyClient.queryById(model.getStyleClassifyId());
        if (classifyViewDto == null) {
            throw new ServiceException("款式类型不存在");
        }

        List<ModelAnalysisProcess> reModelAnalysisProcessList = new ArrayList<>();
        List<DataProcessLibAddDto> processLibAddDtoList = new ArrayList<>();
//        List<DataProcessLibModifyDto> libModifyDtoList = new ArrayList<>();
//        int size = modelAnalyProcessMap.size() + 1;
        for (ModelAnalysisProcessAddDto processAddDto : processAddDtoList) {
            ModelAnalysisProcess analysisProcess = modelAnalyProcessMap.get(processAddDto.getProcessCode());
            if (analysisProcess != null) {
                reModelAnalysisProcessList.add(analysisProcess);
//                processAddDto.setSortNumber(analysisProcess.getSortNumber());
//                processAddDto.setCostSortNumber(analysisProcess.getCostSortNumber());
            }
//            else {
//                processAddDto.setSortNumber(size);
//                processAddDto.setCostSortNumber(size);
//                size++;
//            }

            DataProcessLibViewDto processLibViewDto = processLibViewDtoMap.get(processAddDto.getProcessCode());
            if (processLibViewDto != null) {
                processAddDto.setProcessId(processLibViewDto.getId());
                processAddDto.setProcessName(processLibViewDto.getProcessName());
//                if (StrUtil.isBlank(processAddDto.getComponentName()) || StrUtil.isBlank(processAddDto.getComponent())) {
//                    processAddDto.setComponent(processLibViewDto.getComponent());
//                    processAddDto.setComponentName(processLibViewDto.getComponentName());
//                }
//                else {
//                    processLibViewDto.setComponent(processAddDto.getComponent());
//                    processLibViewDto.setComponentName(processAddDto.getComponentName());
//                }
//                DataProcessLibModifyDto libModifyDto = DataProcessLibModifyDto.builder().id(processLibViewDto.getId())
//                        .component(processAddDto.getComponent())
//                        .componentName(processAddDto.getComponentName())
//                        .processLevel(processAddDto.getProcessLevel())
//                        .standTime(processAddDto.getStandTime())
//                        .timeAllowance(processAddDto.getTimeAllowance())
//                        .processName(processAddDto.getProcessName())
//                        .build();
//                libModifyDtoList.add(libModifyDto);

            } else {
                DataProcessLibAddDto processLibAddDto = ModelAnalysisProcessMapper.INSTANCE.addDtoVo2dataVo(processAddDto);
//                if (StrUtil.isBlank(processAddDto.getComponentName()) || StrUtil.isBlank(processAddDto.getComponent())) {
//                    DataComponentViewDto componentViewDto = componentMap.values().iterator().next();
//                    processAddDto.setComponent(componentViewDto.getId());
//                    processAddDto.setComponentName(componentViewDto.getName());
//                    processLibAddDto.setComponentCode(componentViewDto.getCode());
//                }
                processAddDto.setProcessName(processAddDto.getProcessDescribe());

                processLibAddDto.setProcessName(processAddDto.getProcessDescribe());
                processLibAddDto.setComponent(processAddDto.getComponent());
                processLibAddDto.setComponentName(processAddDto.getComponentName());
                processLibAddDto.setMachineName(processAddDto.getMachineTypeName());
                processLibAddDto.setStyleType(classifyViewDto.getId());
                processLibAddDto.setStyleName(classifyViewDto.getName());
                processLibAddDto.setCode(model.getKnitWovenDictionaryDetailCode() + classifyViewDto.getCode() + processAddDto.getComponentCode() + processAddDto.getClothingType());
                String id = IdUtil.getSnowflakeNextIdStr();
                processLibAddDto.setId(id);
                processAddDto.setProcessId(id);
                processLibAddDtoList.add(processLibAddDto);
            }
        }

        if (CollUtil.isNotEmpty(reModelAnalysisProcessList)) {
            analysisProcessBiz.removeBatchByIds(reModelAnalysisProcessList);
        }
        if (CollUtil.isNotEmpty(processLibAddDtoList)) {
            libClient.batchAddProcessLib(processLibAddDtoList);
        }

        if (CollUtil.isNotEmpty(processAddDtoList)) {
            analysisProcessBiz.batchAdd(processAddDtoList);
        }
    }

    /**
     *  获取机种信息
     *
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, DataDeviceTypeViewDto> getDeviceTypeMap() {
        List<DataDeviceTypeViewDto> deviceTypeViewDtoList = typeClient.queryDeviceTypeList(DataDeviceTypeQueryDto.builder().build());
        if (CollUtil.isEmpty(deviceTypeViewDtoList)) {
            throw new ServiceException("机种信息查询不到");
        }
        return deviceTypeViewDtoList.stream().filter(type -> StrUtil.isNotBlank(type.getSymbolType())).
                collect(Collectors.toMap(DataDeviceTypeViewDto::getSymbolType, Function.identity(), (k1, k2) -> k1));
    }


    /**
     * 获取工序类类别名称
     *
     * @param processCode 工序编号
     * @return {@link String }
     */
    private String getCategoryCode(String processCode) {
        if (StrUtil.isBlank(processCode)) {
            return "";
        }

        // 截取前两个字符
        if (processCode.length() >= 2) {
            return processCode.substring(0, 2);
        } else {
            return processCode;
        }
    }


    /**
     * 获取工段
     *
     * @param workshopName 获取工段
     * @return {@link String }
     */
    private String getWorkshopName(String workshopName) {
        if (StrUtil.isBlank(workshopName)) {
            workshopName = "";
        }
        if (!workshopName.contains("-")) {
            return workshopName;
        }

        String[] parts = workshopName.split("-", 2);
        if (parts.length < 2) {
            return "";
        }

        // 返回分隔符后面的部分
        return parts[0].trim();
    }

    /**
     * @param workshopName 工段
     * @return {@link String }
     */
    private String getComponentName(String workshopName) {
        if (StrUtil.isBlank(workshopName)) {
            return  "";
        }

        if (!workshopName.contains("-")) {
            return "";
        }

        // 使用 "-" 分割字符串
        String[] parts = workshopName.split("-", 2);
        if (parts.length < 2) {
            return "";
        }

        // 返回分隔符后面的部分
        return parts[1].trim();
    }

    /**
     *  获取设备类型
     *
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, DataComponentViewDto> getComponentMap() {
        List<DataComponentViewDto> componentViewDtoList = dataComponentClient.queryList(DataComponentQueryDto.builder().build());
        if (CollUtil.isEmpty(componentViewDtoList)) {
            throw new ServiceException("查询不到部件");
        }
        return componentViewDtoList.stream().collect(Collectors.toMap(DataComponentViewDto::getName, Function.identity(), (k1, k2) -> k1));
    }

    /**
     *  获取模型分析流程
     *
     * @param id 主键
     * @param versionNumber 版本号
     * @return {@link Map }<{@link String }, {@link ModelAnalysisProcess }>
     */
    private Map<String, ModelAnalysisProcess>  getModelAnalyProcessMap(String id, Integer versionNumber) {
        List<ModelAnalysisProcess> processList = analysisProcessBiz
                .queryList(ModelAnalysisProcessQueryDto.builder().analysisId(id).versionNumber(versionNumber).build());
        if (CollUtil.isEmpty(processList)) {
            return new HashMap<>();
        }
        return processList.stream().collect(Collectors.toMap(ModelAnalysisProcess::getProcessCode, Function.identity()));
    }

    /**
     * 获取工序等级
     *
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getProcessLeveMap() {
        List<DataProcessLevelViewDto> levelViewDtoList = levelClient.queryList(DataProcessLevelQueryDto.builder().build());
        if (CollUtil.isEmpty(levelViewDtoList)) {
            throw new ServiceException("工序等级查询为空");
        }
        return levelViewDtoList.stream()
                .collect(Collectors.toMap(DataProcessLevelViewDto::getName, DataProcessLevelViewDto::getId, (k1, k2) -> k1));
    }

    /**
     * 获取工段
     *
     * @return {@link Map }<{@link String }, {@link DataWorkshopViewDto }>
     */
    private Map<String, DataWorkshopViewDto> getWorkshopViewDtoMap() {
        List<DataWorkshopViewDto> workshopViewDtoList = workshopClient.queryList(DataWorkshopQueryDto.builder().build());
        if (CollUtil.isEmpty(workshopViewDtoList)) {
            throw new ServiceException("工段查询为空");
        }
        return workshopViewDtoList.stream()
                .collect(Collectors.toMap(DataWorkshopViewDto::getName, Function.identity(), (key1, key2) -> key1));
    }

    /**
     * 获取工序类别
     *
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getCategoryMap() {
        List<DataDictionaryDetailViewDto> detailViewDtoList = detailClient.queryList(DataDictionaryDetailQueryDto
                .builder().dictionaryCode(SelectDataSource.PROCESS_CATEGORY.getCode()).build());
        if (CollUtil.isEmpty(detailViewDtoList)) {
            throw new ServiceException("工序类别查询为空");
        }
        return detailViewDtoList.stream().collect(Collectors
                .toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName));

    }


    /**
     *  获取单元格的值
     *
     * @param cell 单元格
     * @return {@link Object }
     */
    private Object getCellValue(Cell cell) {
        if (cell == null) {
            return null;
        }

        // 获取公式计算器（避免重复创建）
        FormulaEvaluator evaluator = null;
        if (cell.getCellType() == CellType.FORMULA) {
            evaluator = cell.getSheet().getWorkbook().getCreationHelper().createFormulaEvaluator();
        }

        return getCellValueImpl(cell, evaluator);
    }

    /**
     *  解析单元格类型
     *
     * @param cell 单元格
     * @param evaluator 公式计算器
     * @return {@link Object }
     */
    private Object getCellValueImpl(Cell cell, FormulaEvaluator evaluator) {
        CellType cellType = cell.getCellType();

        // 处理公式单元格
        if (cellType == CellType.FORMULA && evaluator != null) {
            CellValue cellValue = evaluator.evaluate(cell);
            return switch (cellValue.getCellType()) {
                case STRING -> cellValue.getStringValue().replaceAll("[\n\r]", "");
                case NUMERIC -> handleNumericValue(cellValue.getNumberValue(), cell);
                case BOOLEAN -> cellValue.getBooleanValue();
                case ERROR -> "ERROR_" + cellValue.getErrorValue();
                default -> null;
            };
        }

        // 处理普通单元格
        return switch (cellType) {
            case STRING -> cell.getStringCellValue().replaceAll("[\n\r]", "");
            case NUMERIC -> handleNumericValue(cell.getNumericCellValue(), cell);
            case BOOLEAN -> cell.getBooleanCellValue();
            case BLANK -> null;
            case ERROR -> "ERROR_" + cell.getErrorCellValue();
            default -> null;
        };
    }

    /**
     *  处理数字类型的值
     *
     * @param numericValue 数值
     * @param cell 列
     * @return {@link Object }
     */
    private Object handleNumericValue(double numericValue, Cell cell) {
        // 日期类型处理
        if (DateUtil.isCellDateFormatted(cell)) {
            // 直接获取 LocalDate
            return cell.getLocalDateTimeCellValue().toLocalDate();
        }

        // 数值类型处理
        return isInteger(numericValue) ?
                toExactNumber(numericValue) :
                numericValue;
    }

    /**
     *  获取单元格值
     *
     * @param value 数值
     * @return {@link Number }
     */
    private Number toExactNumber(double value) {
        long longValue = (long) value;
        if (longValue >= Integer.MIN_VALUE && longValue <= Integer.MAX_VALUE) {
            return (int) longValue;
        }
        return longValue;
    }

    /**
     *  判断是否为数字
     *
     * @param value 数值
     * @return boolean
     */
    private boolean isInteger(double value) {
        return !Double.isNaN(value) &&
                !Double.isInfinite(value) &&
                Math.abs(value - Math.rint(value)) < 1e-10;
    }


    /**
     * 导出模型分析过程数据
     *
     * @param analysisQueryDto 查询参数
     * @param response         响应
     */
    @Override
    public void taProcessExportExcel(ModelAnalysisQueryDto analysisQueryDto, HttpServletResponse response) {
        // 查询对应的款式工序分析
        ModelAnalysis analysis = modelAnalysisBiz.queryById(analysisQueryDto.getAnalysisId());
        List<ModelAnalysisProcess> processList = analysisProcessBiz.queryList(ModelAnalysisProcessQueryDto
                .builder().analysisId(analysisQueryDto.getAnalysisId()).versionNumber(analysisQueryDto.getVersionNumber()).build());
        if (analysis == null || CollUtil.isEmpty(processList)) {
            throw new ServiceException("未找到对应的款式工序分析");
        }

        // 按照 sortNumber 字段正序排序
        processList.sort(Comparator.comparingInt(ModelAnalysisProcess::getCostSortNumber));

        List<DataDeviceTypeViewDto> deviceTypeViewDtoList = typeClient.queryDeviceTypeList(DataDeviceTypeQueryDto.builder().build());
        Map<String, String> deviceTypeMap = new HashMap<>();
        if (CollUtil.isNotEmpty(deviceTypeViewDtoList)) {
            deviceTypeMap = deviceTypeViewDtoList.stream().filter(type -> StrUtil.isNotBlank(type.getSymbolType())).collect(Collectors.toMap(DataDeviceTypeViewDto::getId, DataDeviceTypeViewDto::getSymbolType));
        }

        // 查询款式信息
        Model model = modelBiz.queryById(analysis.getModelId());
        if (model == null) {
            throw new ServiceException("未找到对应的款式信息");
        }

        // 创建workbook，XSSFWorkbook创建的是.xlsx后缀文件，HSSFWorkbook创建的是.xls后缀文件
        XSSFWorkbook workbook = new XSSFWorkbook();
        // 创建sheet，并命名
        XSSFSheet sheet = workbook.createSheet("平衡表");
        // 表头
        Map<String, XSSFCellStyle> xssfCellStyleMap = initStyleCache(workbook);
        generateHeader(sheet, xssfCellStyleMap, model);

        // 工序赋值 ==>从第10行开始
        int rowNum = 9;
        // 吊挂系统序号
        int hangSystemNum = 1;
        Map<String, Map<String, List<ModelAnalysisProcess>>> processGroup = processList.stream()
                .collect(Collectors.groupingBy(
                        ModelAnalysisProcess::getWorkshopName, LinkedHashMap::new,
                        Collectors.groupingBy(pro -> pro.getWorkshopName() + "-" + pro.getComponentName(), LinkedHashMap::new,
                                Collectors.toList())));

        // 循环的单元格样式
        Map<String, XSSFCellStyle> processStyleCacheMap = initProcessStyleCache(workbook);
        // 循环单元格样式 ==》 加粗居中
        XSSFCellStyle boldCenter = processStyleCacheMap.get("boldCenter");
        // 循环单元格样式 == 》 居中
        XSSFCellStyle processStyle = processStyleCacheMap.get("center");
        // 换行居中
        XSSFCellStyle newlineCenter = processStyleCacheMap.get("newlineCenter");
        // 黄色背景
        XSSFCellStyle yellowCenter = processStyleCacheMap.get("yellowLineStyle");
       // 记录需要回填公式的单元格位置
        List<CellAddress> planPersonCells = new ArrayList<>();
        List<CellAddress> highestOutputCells = new ArrayList<>();


        // 车缝行号
        Integer stitchNum =  null;

        for (Map.Entry<String, Map<String, List<ModelAnalysisProcess>>> workShopMapEntry : processGroup.entrySet()) {
            // 工段
            String workshopName = workShopMapEntry.getKey();
            XSSFRow row = sheet.createRow(rowNum);
            createStyledCell(row, 3, workShopMapEntry.getKey(), boldCenter);
            rowNum++;

            Map<String, List<ModelAnalysisProcess>> workShopProessMap = workShopMapEntry.getValue();
            int startRow = rowNum + 1;
            for (Map.Entry<String, List<ModelAnalysisProcess>> entry : workShopProessMap.entrySet()) {
                // 工段 -部件
                XSSFRow workShopPartRow = sheet.createRow(rowNum);
                createStyledCell(workShopPartRow, 3, entry.getKey(), boldCenter);
                rowNum++;
                // 记录起始行

                List<ModelAnalysisProcess> modelAnalysisProcesses = entry.getValue();
                // 工序
                for (ModelAnalysisProcess analysisProcess : modelAnalysisProcesses) {
                    XSSFRow processRow = sheet.createRow(rowNum);
                    // 吊挂系统序号
                    createStyledCell(processRow, 0, hangSystemNum++, processStyle);
                    // 计件代码
                    createStyledCell(processRow, 1, analysisProcess.getProcessCode(), processStyle);
                    // 机种符号
                    createStyledCell(processRow, 2, deviceTypeMap.getOrDefault(analysisProcess.getMachineType(), ""), processStyle);
                    // 工序名称及工序描述
                    processRow.createCell(3).setCellValue(analysisProcess.getProcessName()+(StrUtil.isNotBlank(analysisProcess.getProcessDescribe())? "-"+analysisProcess.getProcessDescribe():""));
                    // 工序等级
                    createStyledCell(processRow, 4, analysisProcess.getProcessLevelName(), processStyle);
                    // 标准工时-计划时间
                    createStyledCell(processRow, 5, analysisProcess.getStandTime(), processStyle);
                    // 行号
                    int processNum = rowNum + 1;
                    // 宽放-计划时间加15%宽放后时间（插入公式）
                    String formula = "F" + processNum + "*1.15";
                    createFormulaCell(processRow, 11, processStyle, formula);
                    // G列吊挂转换时间 ==》 当前行的L列/60
                    String conversionTime = "L" + processNum + "/60";
                    createFormulaCell(processRow, 6, processStyle, conversionTime);
                    // 工序计划人数：先占位，记录需要回填的单元格位置
                    CellAddress planPersonCellAddress = new CellAddress(processRow.getRowNum(), 12);
                    planPersonCells.add(planPersonCellAddress);
                    processRow.createCell(12);
                    // 工序平衡后最高产量：先占位，记录需要回填的单元格位置
                    CellAddress highestOutputCellAddress = new CellAddress(processRow.getRowNum(), 14);
                    highestOutputCells.add(highestOutputCellAddress);
                    processRow.createCell(14);
                    // 工序平衡后CT时间 = =L（rowNum + 1）/M（rowNum + 1）
                    String processPlanPerson = "L" + processNum + "/M" + processNum;
                    createFormulaCell(processRow, 13, processStyle, processPlanPerson);
                    // 计划分公式
                    String planDivision = generatePColumnFormula(processNum);
                    createFormulaCell(processRow, 15, processStyle, planDivision);
                    rowNum++;
                }
            }
            XSSFRow totalLine = sheet.createRow(rowNum);
            // 计划时间加15%宽放后时间合计
            String sumFormula = "SUM(M" + (startRow) + ":M" + rowNum + ")";
            createFormulaCell(totalLine, 12, processStyle, sumFormula);

            // 工段名称列
            createStyledCell(totalLine, 13, workshopName + "合计：", boldCenter);
            mergeCells(sheet, rowNum, rowNum, 13, 15);
            // 计划分合计
            String plannedTotal = "SUM(P" + startRow + ":P" + rowNum + ")";
            createFormulaCell(totalLine, 15, processStyle, plannedTotal);
            // 确认单价合计
            String confirmedTotal = "SUM(Q" + startRow + ":Q" + rowNum + ")";
            createFormulaCell(totalLine, 16, processStyle, confirmedTotal);

            // 记录车缝工段对应的行号
            if ("车缝".equals(workshopName)) {
                stitchNum = rowNum;
            }
            rowNum++;
        }

        int afterCycleNum = rowNum;
        int startMachineNum = afterCycleNum + 1;
        int endMachineNum = afterCycleNum + 15;
        // 公仔图行
        createHeaderCell(sheet, afterCycleNum, 0, 3, "公仔图", boldCenter, 440);
        createHeaderCell(sheet, afterCycleNum, 4, 14, "车种数量、时间计划，标准WIP", processStyle, 440);
        createHeaderCell(sheet, afterCycleNum, 15, 16, "产量计划", processStyle, 440);
        // 照片行
        createHeaderCell(sheet, startMachineNum, 4, 4, "车种名称", newlineCenter, 500);
        createHeaderCell(sheet, startMachineNum, 5, 5, "车种符号", newlineCenter, 500);
        createHeaderCell(sheet, startMachineNum, 6, 6, "计划时间", newlineCenter, 500);
        createHeaderCell(sheet, startMachineNum, 7, 7, "预计车种数量", newlineCenter, 500);
        createHeaderCell(sheet, startMachineNum, 8, 8, "WIP", newlineCenter, 500);
        createHeaderCell(sheet, startMachineNum, 9, 9, "实际用车参照排车图", newlineCenter, 500);
        mergeCells(sheet, startMachineNum, endMachineNum, 9, 9);
        createHeaderCell(sheet, startMachineNum, 10, 10, "车种名称", newlineCenter, 500);
        createHeaderCell(sheet, startMachineNum, 11, 11, "车种符号", newlineCenter, 500);
        createHeaderCell(sheet, startMachineNum, 12, 12, "计划时间", newlineCenter, 500);
        createHeaderCell(sheet, startMachineNum, 13, 13, "预计车种数量", newlineCenter, 500);
        createHeaderCell(sheet, startMachineNum, 14, 14, "WIP", newlineCenter, 500);
        mergeCells(sheet, startMachineNum, endMachineNum, 0, 3);
        // 一天可用时间
        createHeaderCell(sheet, startMachineNum, 15, 15, "一天可用时间", yellowCenter, 500);
        mergeCells(sheet, startMachineNum, startMachineNum + 1, 15, 15);
        createStyledCell(sheet.getRow(startMachineNum), 16, 36000, yellowCenter);
        mergeCells(sheet, startMachineNum, startMachineNum + 1, 16, 16);

        // 遍历车种
        String[][] leftMachine = getLeftMachine();
        String[][] rightMachine = getRightMachine();

        // 复制指定单元格
        int ttNum = startMachineNum + 2;
        createStyledCell(sheet.createRow(ttNum), 15, "TT", yellowCenter);
        // 公式：=Q70/Q82
        int tctNum = startMachineNum + 3;
        createStyledCell(sheet.createRow(tctNum), 15, "TCT", yellowCenter);
        if (stitchNum != null) {
            createFormulaCell(sheet.getRow(tctNum), 16, processStyle, "L" + stitchNum);
        }

        // 理想人数
        int idealNum = startMachineNum + 4;
        createStyledCell(sheet.createRow(idealNum), 15, "理想人数", yellowCenter);
        mergeCells(sheet, idealNum, idealNum + 1, 15, 15);
        mergeCells(sheet, idealNum, idealNum + 1, 16, 16);

        // 计划人数
        int planNum = startMachineNum + 6;
        createStyledCell(sheet.createRow(planNum), 15, "计划人数", yellowCenter);
        mergeCells(sheet, planNum, planNum + 2, 15, 15);
        mergeCells(sheet, planNum, planNum + 2, 16, 16);
        createStyledCell(sheet.getRow(planNum), 16, "", yellowCenter);
        // 人均小时产量
        int perHourOutput = startMachineNum + 9;
        createStyledCell(sheet.createRow(perHourOutput), 15, "人均小时产量", yellowCenter);
        mergeCells(sheet, perHourOutput, perHourOutput + 2, 15, 15);
        mergeCells(sheet, perHourOutput, perHourOutput + 2, 16, 16);
        // 公式
        String perHourOutputFormula = "Q" + (startMachineNum + 1) + "/" + "Q" + (tctNum + 1) + "/" + 10;
        createFormulaCell(sheet.getRow(perHourOutput), 16, yellowCenter, perHourOutputFormula);

        // 10小时目标产量
        int tenHourOutput = startMachineNum + 12;
        createStyledCell(sheet.createRow(tenHourOutput), 15, "10小时目标产量", yellowCenter);
        mergeCells(sheet, tenHourOutput, tenHourOutput + 2, 15, 15);
        mergeCells(sheet, tenHourOutput, tenHourOutput + 2, 16, 16);
        // 10小时目标产量值公式：=Q70/Q73*Q76
        String tenHourOutputValue = "Q" + (startMachineNum + 1) + "/Q" + (tctNum + 1) + "*Q" + (planNum + 1);
        createFormulaCell(sheet.getRow(tenHourOutput), 16, yellowCenter, tenHourOutputValue);

        // tt公式
        String ttFormula = "Q" + (startMachineNum + 1) + "/" + "Q" + (tenHourOutput + 1);
        createFormulaCell(sheet.getRow(ttNum), 16, yellowCenter, ttFormula);

        // 回填数据
        backfillData(planPersonCells, ttNum, sheet, highestOutputCells, startMachineNum);

        int machineNum = 0;
        traverseMachineNum(startMachineNum, endMachineNum, sheet, leftMachine, machineNum, processStyle, rowNum, ttNum, rightMachine);
        // 总计单元格
        createHeaderCell(sheet, endMachineNum, 10, 11, "总计→", processStyle, 500);
        // 公式：=SUM(G71:G84)+SUM(M71:M83)
        String totalFormula = "SUM(G" + (startMachineNum + 1) + ":G" + (endMachineNum + 1) + ")+SUM(M" + (startMachineNum + 1) + ":M" + endMachineNum + ")";
        createFormulaCell(sheet.getRow(endMachineNum), 12, processStyle, totalFormula);

        // 车种数量公式
        String totalCarNumFormula = "SUM(H" + (startMachineNum + 1) + ":H" + (endMachineNum + 1) + ")+SUM(N" + (startMachineNum + 1) + ":N" + endMachineNum + ")";
        createFormulaCell(sheet.getRow(endMachineNum), 13, processStyle, totalCarNumFormula);

        // 公式=ROUNDUP(N84,0)*$E$85
        String wipTotalFormula = "ROUNDUP(" + "N" + (endMachineNum + 1) + ", " + 0 + ")" + "*$E$" + (endMachineNum + 2);
        createFormulaCell(sheet.getRow(endMachineNum), 14, processStyle, wipTotalFormula);


        // 创建倒数第二行
        int productNum = endMachineNum + 1;
        createHeaderCell(sheet, productNum, 0, 3, "工作站之间的标准在制品数量：", processStyle, 500);
        // 对应公式：=IF(Q79>=5.5,20,IF(AND(5.5>Q79,Q79>1.5),15,IF(1.5>=Q79,8)))
        String standardInProcess = "IF(Q" + (perHourOutput + 1) + ">=5.5,20,IF(AND(5.5>Q" + (perHourOutput + 1) + ",Q" + (perHourOutput + 1) + ">1.5),15,IF(1.5>=Q" + (perHourOutput + 1) + ",8)))";
        XSSFRow productRow = sheet.getRow(productNum);
        createFormulaCell(productRow, 4, processStyle, standardInProcess);
        mergeCells(sheet, productNum, productNum , 4, 5);

        //生产前置时间
        createHeaderCell(sheet, productNum, 6, 8, "件以下", processStyle, 500);
        createHeaderCell(sheet, productNum, 10, 14, "生产前置时间：", processStyle, 500);
        // 公式：=O84/(Q82/10)
        String productionPreTime = "O" + productNum + "/" + "Q" + (tenHourOutput + 1) + "/10";
        createFormulaCell(productRow, 15, processStyle, productionPreTime);
        createHeaderCell(sheet, productNum, 16, 16, "小时：", processStyle, 500);
        // 最后一行审批
        createHeaderCell(sheet, productNum + 1, 0, 16, "制作：                  审核：          审批：", xssfCellStyleMap.get("left"), 500);

        // 遍历从第0行到第productNum行，从第A列到第Q列
        traverseRowData(productNum, sheet, workbook);
        sheet.setColumnWidth(3, 50 * 256);

        // 第二个sheet页针织吊挂派车图
        XSSFSheet sheet2 = workbook.createSheet("针织吊挂派车图");
        // 插入本文框
        // 创建绘图对象
        XSSFDrawing drawing = sheet2.createDrawingPatriarch();

        // 创建锚点，固定在F列到V列，1-3行
        XSSFClientAnchor anchor = new XSSFClientAnchor();
        anchor.setCol1(5);
        anchor.setCol2(21);
        anchor.setRow1(0);
        anchor.setRow2(3);

        // 插入文本框
        XSSFTextBox textBox = drawing.createTextbox(anchor);

        // 设置文本框内容
        textBox.setText("针织吊挂派车图");

        // 设置文本框样式
        textBox.setLineWidth(1);
        textBox.setLineStyle(1);

        // 获取文本框中的富文本字符串并设置字体
        XSSFRichTextString richTextString = new XSSFRichTextString("厦门安踏实业有限公司");
        XSSFFont font = workbook.createFont();
        font.setFontHeightInPoints((short) 24);
        font.setBold(true);
        richTextString.applyFont(font);

        // 应用富文本到文本框
        textBox.setText(richTextString);


        // 定义图表位置与尺寸
        XSSFDrawing drawingC = sheet2.createDrawingPatriarch();
        XSSFClientAnchor anchorC = new XSSFClientAnchor(0, 0, 0, 0, 57, 0, 67, 15);
        // 创建图表对象
        XSSFChart chart = drawingC.createChart(anchorC);
        chart.setTitleText("节拍时间与排车图员工工序分配时间对比走势图");
        XDDFDataSource<String> xValues = XDDFDataSourcesFactory.fromStringCellRange(
                sheet2,
                new CellRangeAddress(0, 15, 57, 57)
        );

        // 定义 Y 轴数据（BT列，0~15行）
        XDDFNumericalDataSource<Double> yValues = XDDFDataSourcesFactory.fromNumericCellRange(
                sheet2,
                new CellRangeAddress(0, 15, 89, 89)
        );

        // 创建坐标轴
        XDDFCategoryAxis xAxis = chart.createCategoryAxis(AxisPosition.BOTTOM);
        XDDFValueAxis yAxis = chart.createValueAxis(AxisPosition.LEFT);

       // 创建数据集
        XDDFLineChartData data = (XDDFLineChartData) chart.createData(ChartTypes.LINE, xAxis, yAxis);

       // 添加数据系列
        XDDFLineChartData.Series series = (XDDFLineChartData.Series) data.addSeries(xValues, yValues);
        series.setTitle("每个员工工序分配时间", null);

        // 上限时间（假设在 BB列）
        XDDFNumericalDataSource<Double> upperLimit = XDDFDataSourcesFactory.fromNumericCellRange(sheet2, new CellRangeAddress(0, 15, 58, 58));
        XDDFLineChartData.Series upperSeries = (XDDFLineChartData.Series) data.addSeries(xValues, upperLimit);
        upperSeries.setTitle("上限时间", null);

        // 下限时间（假设在 BC列）
        XDDFNumericalDataSource<Double> lowerLimit = XDDFDataSourcesFactory.fromNumericCellRange(sheet2, new CellRangeAddress(0, 15, 59, 59));
        XDDFLineChartData.Series lowerSeries = (XDDFLineChartData.Series) data.addSeries(xValues, lowerLimit);
        lowerSeries.setTitle("下限时间", null);

        // 下限时间（假设在 BC列）
        XDDFNumericalDataSource<Double> lowerLimit1 = XDDFDataSourcesFactory.fromNumericCellRange(sheet2, new CellRangeAddress(0, 15, 59, 59));
        XDDFLineChartData.Series lowerSeries1 = (XDDFLineChartData.Series) data.addSeries(xValues, lowerLimit);
        lowerSeries1.setTitle("下限时间", null);

       // 绘制图表
        chart.plot(data);


        try {
            // 设置响应头
            String fileName = "工序导出" + model.getModelCode() + ".xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "utf-8"));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            try {
                response.setHeader("Content-type", "text/html;charset=UTF-8");
                response.setCharacterEncoding("UTF-8");
                PrintWriter pw = response.getWriter();
                pw.write("导出文件异常！");
            } catch (IOException ignored) {
            }
        }
    }

    private void traverseMachineNum(int startMachineNum, int endMachineNum, XSSFSheet sheet, String[][] leftMachine, int machineNum, XSSFCellStyle processStyle, int rowNum, int ttNum, String[][] rightMachine) {
        for (int i = startMachineNum + 1; i <= endMachineNum; i++) {
            XSSFRow startMachine = sheet.getRow(i);
            if (startMachine == null) {
                startMachine = sheet.createRow(i);
            }
            // 左车种名称
            createStyledCell(startMachine, 4, leftMachine[machineNum][0], processStyle);
            // 左车种符号
            createStyledCell(startMachine, 5, leftMachine[machineNum][1], processStyle);
            // 左计划时间
            String summitFormula = "SUMIF($C$" + 11 + ":$C$" + rowNum + ", F" + (i + 1) + ", $L$" + 11 + ":$L$" + rowNum + ")";
            createFormulaCell(startMachine, 6, processStyle, summitFormula);
            // 左预计车种数量 ==》公式：当前行的H列 /ttnum行
            String expectedLeftFormula = "G" + (i + 1) + "/$Q$" + (ttNum + 1);
            createFormulaCell(startMachine, 7, processStyle, expectedLeftFormula);
            // 左WIP =ROUNDUP(H71,0)*$E$85
            String leftWipFormula = "ROUNDUP(" + "H" +(i + 1) + ", " + 0 + ")" + "*$E$" + (endMachineNum + 2);
            createFormulaCell(startMachine, 8, processStyle, leftWipFormula);

            // 右车种名称
            if (machineNum >= rightMachine.length || rightMachine[machineNum] == null || rightMachine[machineNum][0] == null) {
                break;
            }
            createStyledCell(startMachine, 10, rightMachine[machineNum][0], processStyle);
            // 右车种符号
            createStyledCell(startMachine, 11, rightMachine[machineNum][1], processStyle);
            // 右计划时间
            createFormulaCell(startMachine, 12, processStyle, summitFormula);
            // 右预计车种数量
            createFormulaCell(startMachine, 13, processStyle, expectedLeftFormula);
            // 右WIP
            createFormulaCell(startMachine, 14, processStyle, leftWipFormula);
            machineNum++;
        }
    }

    /**
     * 回填数据
     * @param planPersonCells
     * @param ttNum
     * @param sheet
     * @param highestOutputCells
     * @param startMachineNum
     */
    private static void backfillData(List<CellAddress> planPersonCells, int ttNum, XSSFSheet sheet, List<CellAddress> highestOutputCells, int startMachineNum) {
        // 回填工序计划人数公式
        for (CellAddress cellAddress : planPersonCells) {
            int currentRow = cellAddress.getRow();
            String formula = "L" + (currentRow + 1) + "/$Q$" + (ttNum + 1);
            sheet.getRow(currentRow).getCell(cellAddress.getColumn()).setCellFormula(formula);
        }

        // 回填工序平衡后最高产量公式
        for (CellAddress cellAddress : highestOutputCells) {
            int currentRow = cellAddress.getRow();
            String formula = "$Q$" + (startMachineNum + 1) + "/N" + (currentRow + 1);
            sheet.getRow(currentRow).getCell(cellAddress.getColumn()).setCellFormula(formula);
        }
    }

    /**
     * 遍历从第0行到第productNum行，从第A列到第Q列
     * @param productNum
     * @param sheet
     * @param workbook
     */
    private void traverseRowData(int productNum, XSSFSheet sheet, XSSFWorkbook workbook) {
        for (int rowIndex = 0; rowIndex <= productNum + 1; rowIndex++) {
            XSSFRow row = sheet.getRow(rowIndex);
            if (row == null) {
                row = sheet.createRow(rowIndex);
            }

            for (int colIndex = 0; colIndex <= 16; colIndex++) {
                XSSFCell cell = row.getCell(colIndex);
                if (cell == null) {
                    cell = row.createCell(colIndex);
                }

                // 获取原有样式
                CellStyle originalStyle = cell.getCellStyle();
                if (originalStyle == null) {
                    originalStyle = workbook.createCellStyle();
                }

                // 克隆原有样式并添加边框
                XSSFCellStyle newStyle = workbook.createCellStyle();
                newStyle.cloneStyleFrom(originalStyle);
                newStyle.setBorderTop(BorderStyle.THIN);
                newStyle.setBorderBottom(BorderStyle.THIN);
                newStyle.setBorderLeft(BorderStyle.THIN);
                newStyle.setBorderRight(BorderStyle.THIN);

                // 应用新样式
                cell.setCellStyle(newStyle);
            }
        }
    }


    /**
     * 计划分公式
     *
     * @param rowNum 行号
     * @return {@link String }
     */
    private String generatePColumnFormula(int rowNum) {
        return "ROUNDUP(IF(E" + rowNum + "=\"A\",L" + rowNum + "*0.00438," +
                "IF(E" + rowNum + "=\"B\",L" + rowNum + "*0.0039," +
                "IF(E" + rowNum + "=\"C\",L" + rowNum + "*0.00347," +
                "IF(E" + rowNum + "=\"D\",L" + rowNum + "*0.0031," +
                "IF(E" + rowNum + "=\"E\",L" + rowNum + "*0.00267,0))))),3)";
    }


    /**
     *  获取左工位
     *
     * @return {@link String[][] }
     */
    private String[][] getLeftMachine() {
        return new String[][]{
                {"平车", "○"},
                {"胶板", "胶"},
                {"平刀车", "¤"},
                {"双针", "≒"},
                {"十三针", "≌"},
                {"电脑冚", "§"},
                {"平冚", "ξ"},
                {"弯冚", "∽"},
                {"刀冚", "♀"},
                {"四针冚车", "卌"},
                {"链式车", "≈"},
                {"鸡眼", "⊙"},
                {"订扣机", "∷"},
                {"三合一", "￡"}
        };
    }


    /**
     *  获取右工位
     *
     * @return {@link String[][] }
     */
    private String[][] getRightMachine() {
        return new String[][]{
                {"三线", "○"},
                {"四线", "胶"},
                {"五线", "¤"},
                {"打枣", "≒"},
                {"钮门", "≌"},
                {"带刀四针六线", "§"},
                {"人字车", "ξ"},
                {"花样机", "∽"},
                {"手工", "♀"},
                {"品", "卌"},
                {"整烫", "卌"},
                {"装箱", "≈"},
                {"上领机", "⊙"}
        };
    }


    /**
     *  创建公式单元格
     *
     * @param colNum 列号
     * @param processRow  行
     * @param processStyle 样式
     * @param formula 公式
     */
    private void createFormulaCell(XSSFRow processRow, int colNum,  XSSFCellStyle processStyle, String formula) {
        XSSFCell processPlanPersonCell = processRow.createCell(colNum);
        processPlanPersonCell.setCellFormula(formula);
        processPlanPersonCell.setCellStyle(processStyle);
    }


    /**
     * 创建单元格
     *
     * @param row         行
     * @param columnIndex 列索引
     * @param value       值
     * @param style       样式
     */
    private void createStyledCell(XSSFRow row, int columnIndex, Object value, XSSFCellStyle style) {
        XSSFCell cell = row.createCell(columnIndex);
        if (value instanceof String) {
            cell.setCellValue((String) value);
        } else if (value instanceof Integer) {
            cell.setCellValue((Integer) value);
        } else if (value instanceof Double) {
            cell.setCellValue((Double) value);
        }
        cell.setCellStyle(style);
    }


    /**
     * 生成单元格样式
     *
     * @param workbook 工作薄
     * @return {@link Map }<{@link String }, {@link XSSFCellStyle }>
     */// 初始化样式缓存
    private Map<String, XSSFCellStyle> initProcessStyleCache(XSSFWorkbook workbook) {
        Map<String, XSSFCellStyle> styleCache = new HashMap<>();

        // 居中样式（字体大小 11）
        XSSFFont centerFont = workbook.createFont();
        centerFont.setFontHeightInPoints((short) 11);
        centerFont.setFontName("宋体");
        XSSFCellStyle centerStyle = workbook.createCellStyle();
        centerStyle.setFont(centerFont);
        centerStyle.setAlignment(HorizontalAlignment.CENTER);
        centerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        styleCache.put("center", centerStyle);

        XSSFFont boldFont = workbook.createFont();
        boldFont.setFontHeightInPoints((short) 11);
        boldFont.setBold(true);
        boldFont.setFontName("宋体");
        XSSFCellStyle boldCenterStyle = workbook.createCellStyle();
        boldCenterStyle.setFont(centerFont);
        boldCenterStyle.setAlignment(HorizontalAlignment.CENTER);
        boldCenterStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        styleCache.put("boldCenter", boldCenterStyle);

        XSSFFont newlineFont = workbook.createFont();
        newlineFont.setFontHeightInPoints((short) 6);
        newlineFont.setFontName("宋体");
        XSSFCellStyle newlineStyle = workbook.createCellStyle();
        newlineStyle.setFont(newlineFont);
        newlineStyle.setAlignment(HorizontalAlignment.CENTER);
        newlineStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        // 换行
        newlineStyle.setWrapText(true);
        styleCache.put("newlineCenter", newlineStyle);

        XSSFCellStyle yellowLineStyle = workbook.createCellStyle();
        yellowLineStyle.setFont(newlineFont);
        yellowLineStyle.setAlignment(HorizontalAlignment.CENTER);
        yellowLineStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        yellowLineStyle.setWrapText(true);
        yellowLineStyle.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
        yellowLineStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        styleCache.put("yellowLineStyle", yellowLineStyle);

        return styleCache;
    }




    /**
     * 动态生成表头
     *
     * @param sheet      表单
     * @param styleCache 样式缓存
     * @param model      款式信息
     */
    private void generateHeader(XSSFSheet sheet,  Map<String, XSSFCellStyle> styleCache, Model model) {
        XSSFCellStyle center = styleCache.get("center");
        XSSFCellStyle right = styleCache.get("right");
        XSSFCellStyle yellowCenter = styleCache.get("yellowCenter");


        // 第一行
        createHeaderCell(sheet, 0, 0, 0, "厦门安踏实业有限公司", center, 600);
        mergeCells(sheet, 0, 0, 0, 16);

        // 第二行
        createHeaderCell(sheet, 1, 0, 0, "生产平衡计算表（Line Balancing）", center, 600);
        mergeCells(sheet, 1, 1, 0, 16);

        // 第三行
        createHeaderCell(sheet, 2, 0, 0, "编号：ANTA-WI-Q-B405", right, 600);
        mergeCells(sheet, 2, 2, 0, 16);

        // 第四行
        String centerHeader = "款号：" + model.getModelCode() + model.getStyleClassifyName() +
                "（" + model.getStageDictionaryDetailName() + "）平衡图";
        createHeaderCell(sheet, 3, 2, 8, centerHeader, center, 440);
        createHeaderCell(sheet, 3, 9, 11, "生产组别", yellowCenter, 440);
        createHeaderCell(sheet, 3, 12, 14, "", yellowCenter, 440);
        createHeaderCell(sheet, 3, 15, 16, "组", yellowCenter, 440);

        // 第五行
        createHeaderCell(sheet, 4, 2, 3, "完成时间 :", yellowCenter, 440);
        mergeCells(sheet, 4, 4, 4, 8);
        createHeaderCell(sheet, 4, 9, 11,  "订单数:",yellowCenter, 440);
        createHeaderCell(sheet, 4, 12, 14,  "", yellowCenter, 440);
        createHeaderCell(sheet, 4, 15, 16,  "件", yellowCenter, 440);

        // 第六行
        createHeaderCell(sheet, 5, 0, 0,  "吊挂系统序号", yellowCenter, 440);
        mergeCells(sheet, 5, 8, 0, 0);
        createHeaderCell(sheet, 5, 1, 1,  "计件代码", yellowCenter, 440);
        mergeCells(sheet, 5, 8, 1, 1);
        createHeaderCell(sheet, 5, 2, 2,  "车种符号", yellowCenter, 440);
        mergeCells(sheet, 5, 8, 2, 2);
        createHeaderCell(sheet, 5, 3, 3,  "实际可用时间（以秒计）：3600*10*0.9", center, 440);
        mergeCells(sheet, 5, 6, 3, 3);
        createHeaderCell(sheet, 5, 4, 4,  "工序等级", yellowCenter, 440);
        mergeCells(sheet, 5, 8, 4, 4);
        createHeaderCell(sheet, 5, 5, 5,  "计划时间", yellowCenter, 440);
        mergeCells(sheet, 5, 8, 5, 5);
        createHeaderCell(sheet, 5, 6, 6, "吊挂系统时间转换", yellowCenter, 440);
        mergeCells(sheet, 5, 8, 6, 7);
        createHeaderCell(sheet, 5, 9, 11,  "转款时间", yellowCenter, 440);
        createHeaderCell(sheet, 5, 12, 14,  "", yellowCenter, 440);
        createHeaderCell(sheet, 5, 15, 16,  "分钟", yellowCenter, 440);

        // 第七行
        createHeaderCell(sheet, 6, 8, 8,  "实测时间(秒)", center, 440);
        mergeCells(sheet, 6, 8, 8, 9);
        createHeaderCell(sheet, 6, 10, 10,  "分钟单价测试", center, 440);
        mergeCells(sheet, 6, 8, 10, 10);
        createHeaderCell(sheet, 6, 11, 11, "计划时间加15%宽放后时间", yellowCenter, 440);
        mergeCells(sheet, 6, 8, 11, 11);
        createHeaderCell(sheet, 6, 12, 12, "工序计划生产人数", yellowCenter, 440);
        mergeCells(sheet, 6, 8, 12, 12);
        createHeaderCell(sheet, 6, 13, 13, "工序平衡后CT时间", yellowCenter, 440);
        mergeCells(sheet, 6, 8, 13, 13);
        createHeaderCell(sheet, 6, 14, 14,  "工序平衡后最高产量", yellowCenter, 440);
        mergeCells(sheet, 6, 8, 14, 14);
        createHeaderCell(sheet, 6, 15, 15,  "计划分", center, 440);
        mergeCells(sheet, 6, 8, 15, 15);
        createHeaderCell(sheet, 6, 16, 16,  "确认单价", center, 440);
        mergeCells(sheet, 6, 8, 16, 16);

        // 第八行
        createHeaderCell(sheet, 7, 3, 3,  "工序名称及工序描述", styleCache.get("boldCenter"), 440);
        mergeCells(sheet, 7, 8, 3, 3);
    }


    /**
     * 创建表头单元格
     *
     * @param sheet      表单
     * @param rowIndex   行索引
     * @param startCol   起始列索引
     * @param endCol     结束列索引
     * @param value      单元格值
     * @param style      单元格样式
     * @param rowHeight  行高
     */
    private void createHeaderCell(XSSFSheet sheet, int rowIndex, int startCol, int endCol,
                                  String value, XSSFCellStyle style, int rowHeight) {
        XSSFRow row = sheet.getRow(rowIndex);
        if (row == null) {
            row = sheet.createRow(rowIndex);
            row.setHeight((short) rowHeight);
        }

        XSSFCell cell = row.createCell(startCol);
        cell.setCellValue(value);
        cell.setCellStyle(style);

        if (startCol != endCol) {
            mergeCells(sheet, rowIndex, rowIndex, startCol, endCol);
        }
    }


    /**
     * 初始化样式缓存
     *
     * @param workbook 工作簿
     * @return 样式缓存
     */
    private Map<String, XSSFCellStyle> initStyleCache(XSSFWorkbook workbook) {
        Map<String, XSSFCellStyle> styleCache = new HashMap<>();
        styleCache.put("center", createCellStyle(workbook, 11, HorizontalAlignment.CENTER, false));
        styleCache.put("right", createCellStyle(workbook, 11, HorizontalAlignment.RIGHT, false));
        styleCache.put("yellowCenter", createCellStyle(workbook, 11, HorizontalAlignment.CENTER, true));
        styleCache.put("boldCenter", createCellStyle(workbook, 16, HorizontalAlignment.CENTER, true));
        styleCache.put("left", createCellStyle(workbook, 18, HorizontalAlignment.LEFT, false));
        return styleCache;
    }


    /**
     * 创建单元格样式
     *
     * @param workbook   工作簿
     * @param fontSize   字体大小
     * @param align      水平对齐方式
     * @param fillYellow 是否填充黄色背景
     * @return 单元格样式
     */
    private XSSFCellStyle createCellStyle(XSSFWorkbook workbook, int fontSize, HorizontalAlignment align, boolean fillYellow) {
        XSSFFont font = workbook.createFont();
        font.setFontHeightInPoints((short) fontSize);
        font.setBold(true);
        font.setFontName("宋体");

        XSSFCellStyle cellStyle = workbook.createCellStyle();
        cellStyle.setFont(font);
        cellStyle.setAlignment(align);
        cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        // 单元格换行
        cellStyle.setWrapText(true);

        if (fillYellow) {
            cellStyle.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
            cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        }

        return cellStyle;
    }


    /**
     * 合并单元格
     *
     * @param sheet    表格
     * @param startRow 开始行
     * @param endRow   结束行
     * @param startCol 列开始
     * @param endCol   列结束
     */
    private void mergeCells(XSSFSheet sheet, int startRow, int endRow, int startCol, int endCol) {
        if (startRow == endRow && startCol == endCol) {
            // 单元格不需要合并，直接返回
            return;
        }
        sheet.addMergedRegion(new CellRangeAddress(startRow, endRow, startCol, endCol));
    }


}
