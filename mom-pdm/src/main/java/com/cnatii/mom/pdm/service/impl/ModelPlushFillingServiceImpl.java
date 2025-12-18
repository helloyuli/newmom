package com.cnatii.mom.pdm.service.impl;


import cn.afterturn.easypoi.csv.CsvImportUtil;
import cn.afterturn.easypoi.csv.entity.CsvImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.enums.data.FileType;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.product.WorkFileNode;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushFillingAddDto;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushFillingDetailAddDto;
import com.cnatii.mom.common.pdm.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingQueryDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelSizeClient;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.ModelPlushFillingBiz;
import com.cnatii.mom.pdm.biz.ModelPlushFillingDetailBiz;
import com.cnatii.mom.pdm.biz.WorkFileBiz;
import com.cnatii.mom.pdm.entity.ModelPlushFilling;
import com.cnatii.mom.pdm.entity.ModelPlushFillingDetail;
import com.cnatii.mom.pdm.mapper.ModelPlushFillingMapper;
import com.cnatii.mom.pdm.service.ModelPlushFillingService;
import com.cnatii.mom.pdm.utils.ModelPlushFillingQueryUtil;
import com.cnatii.mom.pdm.vo.poi.ExportModelPlushFillingDetailsConverVo;
import com.cnatii.mom.pdm.vo.poi.ExportModelPlushFillingDetailsVo;
import com.cnatii.mom.pdm.vo.query.ModelPlushFillingQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 款式详情充绒表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
@Slf4j
public class ModelPlushFillingServiceImpl implements ModelPlushFillingService {

    private final ModelPlushFillingBiz biz;
    private final ModelPlushFillingDetailBiz modelPlushFillingDetailBiz;
    private final WorkFileBiz workFileBiz;
    @Resource
    private ProductModelSizeClient productModelSizeClient;
    @Resource
    private DataSizeClient dataSizeClient;
    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;
    @Resource
    private ModelPlushFillingQueryUtil modelPlushFillingQueryUtil;

    /**
     * 根据款式id查询充绒表详情
     *
     * @param fillingQueryVo@return
     */
    @Override
    public Object queryDetailByModelId(ModelPlushFillingQueryVo fillingQueryVo) {
        return modelPlushFillingQueryUtil.queryDetailByModelId(fillingQueryVo);
    }


    /**
     * 充绒表新增行或者编辑行
     *
     * @param param
     * @return
     */
    @Override
    public Boolean saveOrUpdate(String param) {
        JSONObject rootObj = JSONUtil.parseObj(param);
        return isSaveBatch(rootObj);
    }

    /**
     * 删除款充绒表详情表
     *
     * @param id
     * @return
     */
    @Override
    public Boolean delete(String id) {
        //删除关联的详情id
        List<ModelPlushFillingDetail> plushFillingDetails = modelPlushFillingDetailBiz.queryList(ModelPlushFillingDetailQueryDto.builder().plushFillingId(id).build());
        if (CollUtil.isNotEmpty(plushFillingDetails)) {
            List<String> plushFillingDetailIdList = plushFillingDetails.stream().map(ModelPlushFillingDetail::getId).toList();
            modelPlushFillingDetailBiz.removeBatchByIds(plushFillingDetailIdList);
        }
        return biz.delete(id);
    }


    /**
     * 批量编辑或者批量保存
     *
     * @param param
     * @return
     */
    @Override
    public Boolean batchSaveOrUpdate(String param) {
        //前端保存的时候会包一层
        JSONObject object = JSONUtil.parseObj(param);
        JSONArray parseArray = object.getJSONArray("tableData");

        for (int i = 0; i < parseArray.size(); i++) {
            JSONObject tmpRootObj = parseArray.getJSONObject(i);
            boolean saveBatch = isSaveBatch(tmpRootObj);
            if (!saveBatch) {
                //只要有一次失败直接返回失败
                return false;
            }
        }
        return true;
    }


    /**
     * 导出充绒表详情
     *
     * @param fillingQueryVo
     * @param response
     */
    @Override
    public void export(ModelPlushFillingQueryVo fillingQueryVo, HttpServletResponse response) {
        modelPlushFillingQueryUtil.export(fillingQueryVo, response);
    }

    /**
     * 样片尺码导入-博格导入
     *
     * @param file    文件
     * @param modelId 型号id
     * @author lifuhao
     * @date 2025/01/03 15:11:19
     */
    @Override
    public void sizeSampleAreaImport(MultipartFile file, String modelId) {
        // 校验款式信息
        verification(modelId);

        CsvImportParams params = new CsvImportParams();
        params.setEncoding("GBK");
        params.setTitleRows(0);
        params.setHeadRows(1);
        List<ExportModelPlushFillingDetailsVo> importList;
        try {
            //获取比特流
            byte[] bytes = file.getBytes();
            if (ArrayUtil.isEmpty(bytes)) {
                throw new ServiceException("文件为空，无法导入");
            }
            //将比特流重新写入文件输入流
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            // 导入转换
            importList = CsvImportUtil.importCsv(byteArrayInputStream, ExportModelPlushFillingDetailsVo.class, params);
            importList = importList.stream().filter(i -> StrUtil.isNotBlank(i.getSize())).toList();
            if (CollUtil.isEmpty(importList)) {
                byteArrayInputStream.reset();
                List<ExportModelPlushFillingDetailsConverVo> converVoList = CsvImportUtil.importCsv(byteArrayInputStream, ExportModelPlushFillingDetailsConverVo.class, params);
                if (CollUtil.isNotEmpty(converVoList)) {
                    importList = ModelPlushFillingMapper.INSTANCE.converList2VoList(converVoList);
                }
            }
        } catch (Exception e) {
            log.error("款式尺码导入失败：" + e.getMessage());
            throw new CheckedException("款式尺码导入失败:" + e.getMessage());
        }
        AtomicInteger sort = new AtomicInteger(0);
        importList = importList.stream().filter(i -> StrUtil.isNotBlank(i.getSize())).toList();
        // 默认给顺序号
        importList.stream().forEach(i -> i.setSort(sort.getAndAdd(1)));
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }

        // 处理数据
        plushFillingSizeData(importList, modelId, Boolean.FALSE);
    }

    /**
     * et样片尺码充绒面积导入
     *
     * @param file    文件
     * @param modelId 型号id
     * @author lifuhao
     * @date 2025/01/03 20:26:54
     */
    @Override
    public void etSizeSampleAreaImport(MultipartFile file, String modelId) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }

        // 款式校验
        verification(modelId);

        List<ExportModelPlushFillingDetailsVo> importList = new ArrayList<>();

        // 处理导入数据
        processImportedData(fileStream, importList);

        importList = importList.stream().filter(i -> StrUtil.isNotBlank(i.getSize())).toList();
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }

        // 处理数据保存
        plushFillingSizeData(importList, modelId, Boolean.TRUE);
    }

    /**
     * 尺寸和毛绒使用预览
     *
     * @param fillingQueryVo 填写查询vo
     * @return {@link RestResult }<{@link ObjectNode }>
     * @author lifuhao
     * @date 2025/01/06 14:43:05
     */
    @Override
    public RestResult<ObjectNode> sizeAndPlushUsagePreview(ModelPlushFillingQueryVo fillingQueryVo) {
        return modelPlushFillingQueryUtil.sizeAndPlushUsagePreview(fillingQueryVo);
    }

    /**
     * 尺码充绒用量预览导出
     *
     * @param fillingQueryVo 填写查询vo
     * @author lifuhao
     * @date 2025/01/06 14:46:26
     */
    @Override
    public void sizeAndPlushUsagePreviewExport(ModelPlushFillingQueryVo fillingQueryVo, HttpServletResponse response) {
        modelPlushFillingQueryUtil.sizeAndPlushUsagePreviewExport(fillingQueryVo, response);

    }

    /**
     * 重新计算
     *
     * @param fillingQueryVo 填写查询vo
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/01/15 11:06:55
     */
    @Override
    public Boolean recalculate(ModelPlushFillingQueryVo fillingQueryVo) {

        if (StrUtil.isBlank(fillingQueryVo.getModelId())) {
            throw new ServiceException("款式id为空");
        }
        // 查询充绒样片主表信息
        List<ModelPlushFilling> modelPlushFillings = biz.queryList(ModelPlushFillingQueryDto.builder().modelId(fillingQueryVo.getModelId()).build());
        if (CollUtil.isEmpty(modelPlushFillings)) {
            throw new ServiceException("没有找到对应的充绒样片主表数据,无法重新计算");
        }
        // 根据主键分组
        Map<String, ModelPlushFilling> modelPlushFillingMap = modelPlushFillings.stream().collect(Collectors.toMap(ModelPlushFilling::getId, Function.identity(), (k, v) -> v));

        //查询充绒明细表数据
        List<ModelPlushFillingDetail> modelPlushFillingDetails = modelPlushFillingDetailBiz.queryList(ModelPlushFillingDetailQueryDto.builder().modelId(fillingQueryVo.getModelId()).build());
        if (CollUtil.isEmpty(modelPlushFillingDetails)) {
            throw new ServiceException("没有找到对应的充绒明细数据,无法重新计算");
        }
        // 按照尺码分组
        Map<String, List<ModelPlushFillingDetail>> sizeMap = modelPlushFillingDetails.stream().collect(Collectors.groupingBy(ModelPlushFillingDetail::getMeasure));
        // 遍历每个尺码 进行重新计算
        // 计算公式：
        // b = SUM(（ 样片面积总表的裁片数量）* （样片面积总表的充绒比例）*（样片面积总表的基码【XS】的面积）
        // 【XS】每平方厘米充绒量   = 充绒量/ b  -- 取小数点4位
        // 充绒用量= 充绒比例*面积*【XS】每平方厘米充绒量
        List<ModelPlushFillingDetail> updateList = new ArrayList<>();
        //计算获取更新数据
        handleGetUpdateList(sizeMap, modelPlushFillingMap, updateList);

        // 更新充绒明细表数据
        if (CollUtil.isNotEmpty(updateList)) {
            modelPlushFillingDetailBiz.updateBatchById(updateList);
        }
        return Boolean.TRUE;
    }

    private static void handleGetUpdateList(Map<String, List<ModelPlushFillingDetail>> sizeMap, Map<String, ModelPlushFilling> modelPlushFillingMap, List<ModelPlushFillingDetail> updateList) {
        sizeMap.forEach((k, v) -> {
            // SUM(（ 样片面积总表的裁片数量）* （样片面积总表的充绒比例）*（样片面积总表的面积）
            BigDecimal totalSizeFillingAmount = BigDecimal.ZERO;
            for (ModelPlushFillingDetail i : v) {
                // 获取充绒样片主表的 裁片数量和充绒比例
                if (modelPlushFillingMap.containsKey(i.getPlushFillingId())) {
                    ModelPlushFilling modelPlushFilling = modelPlushFillingMap.get(i.getPlushFillingId());
                    if (i.getSizeTotalArea() != null && modelPlushFilling.getRatio() != null) {
                        totalSizeFillingAmount = totalSizeFillingAmount.add(i.getSizeTotalArea().multiply(modelPlushFilling.getRatio())
                                .multiply(StrUtil.isNotBlank(modelPlushFilling.getNumber()) ? new BigDecimal(modelPlushFilling.getNumber()) : BigDecimal.ZERO));
                    }
                }
            }
            // 充绒量
            BigDecimal fillingAmount = BigDecimal.ZERO;
            List<ModelPlushFillingDetail> modelPlushFillingDetailList = v.stream().filter(i -> i.getSizeFillingAmount() != null).toList();
            if (CollUtil.isNotEmpty(modelPlushFillingDetailList)) {
                fillingAmount = modelPlushFillingDetailList.get(0).getSizeFillingAmount();
            }

            // 计算当前尺码的每平方厘米充绒量  每平方厘米充绒量 = 充绒量/ SUM(（ 样片面积总表的裁片数量）* （样片面积总表的充绒比例）*（样片面积总表的面积）  -- 取小数点4位
            BigDecimal unitVelvetQuantity = BigDecimal.ZERO;
            if (totalSizeFillingAmount.compareTo(BigDecimal.ZERO) > 0 && fillingAmount.compareTo(BigDecimal.ZERO) > 0) {
                unitVelvetQuantity = unitVelvetQuantity.add(fillingAmount.divide(totalSizeFillingAmount, 4, BigDecimal.ROUND_HALF_UP));
            }

            // 再次遍历 计算每个尺码的充绒用量  充绒用量= 充绒比例*面积*【XS】每平方厘米充绒量
            for (ModelPlushFillingDetail m : v) {
                BigDecimal sizeFillingAmount = BigDecimal.ZERO;
                if (modelPlushFillingMap.containsKey(m.getPlushFillingId())) {
                    ModelPlushFilling modelPlushFilling = modelPlushFillingMap.get(m.getPlushFillingId());
                    if (modelPlushFilling.getRatio() != null && m.getSizeTotalArea() != null) {
                        sizeFillingAmount = sizeFillingAmount.add(modelPlushFilling.getRatio().multiply(m.getSizeTotalArea()).multiply(unitVelvetQuantity));
                    }
                }
                m.setSizeFillingAmountUsage(sizeFillingAmount);
                updateList.add(m);
            }
        });
    }

    private void verification(String modelId) {
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);
        if (modelViewDto == null) {
            throw new CheckedException("没有找到对应的款式信息");
        }

        List<ModelSizeViewDto> modelSizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(modelSizeViewDtos)) {
            throw new ServiceException("款没有维护尺码数据");
        }
    }

    /**
     * 处理导入数据
     *
     * @param fileStream 文件流
     * @param importList 进口清单
     * @author lifuhao
     * @date 2025/01/03 20:29:12
     */
    private static void processImportedData(InputStream fileStream, List<ExportModelPlushFillingDetailsVo> importList) {
        //导入转换
        XSSFWorkbook xssfWorkbook = null;
        try {
            xssfWorkbook = new XSSFWorkbook(fileStream);
            // 获取工作表总数
            int numberOfSheets = xssfWorkbook.getNumberOfSheets();
            //排序
            int sort = 0;
            // 遍历所有工作表
            for (int sheetIndex = 0; sheetIndex < numberOfSheets; sheetIndex++) {
                XSSFSheet xssfSheet = xssfWorkbook.getSheetAt(sheetIndex);
                //最大行
                int endRow = xssfSheet.getLastRowNum();
                List<String> sizeList = new ArrayList<>();
                for (int row = 0; row <= endRow; row++) {
                    XSSFRow rowData = xssfSheet.getRow(row);
                    if (rowData == null) {
                        continue;
                    }
                    //rowData.getCell(0) != null && rowData.getCell(0).getStringCellValue().startsWith("[")
                    //                            && rowData.getCell(0).getStringCellValue().endsWith("]")
                    // 判断第一列如果不是 “[前-1]” 或 裁片充绒表，合计 这种格式的直接跳过
                    if (isValidRow(rowData)) {
                        sort = handleRow(importList, rowData, sizeList, sort);
                    }
                }
            }
        } catch (Exception e) {
            throw new ServiceException("导入Excel出错");
        }
    }

    private static int handleRow(List<ExportModelPlushFillingDetailsVo> importList, XSSFRow rowData, List<String> sizeList, int sort) {
        // 只获取“充绒系数” 前的列
        int lastCellNum = rowData.getLastCellNum();
        String cutPiecesName = rowData.getCell(0).getStringCellValue();
        if (cutPiecesName.equals("裁片充绒表")) {
            // 当前是尺码行 获取所有尺码行 并保存
            for (int i = 1; i < lastCellNum; i++) {
                if (!Objects.isNull(rowData.getCell(i))) {
                    String value = rowData.getCell(i).getStringCellValue();
                    if (value.equals("充绒系数") || StrUtil.isBlank(value)) {
                        continue;
                    }
                    sizeList.add(value);
                }
            }
        } else if (cutPiecesName.startsWith("[") && cutPiecesName.endsWith("]")) {
            // 去除前后方括号  得到裁片名称
            cutPiecesName = cutPiecesName.substring(1, cutPiecesName.length() - 1);

            // 按照获取尺码的长度 去遍历每个尺码的数据
            for (int i = 1; i < sizeList.size() + 1; i++) {
                if (!Objects.isNull(rowData.getCell(i))) {
                    ExportModelPlushFillingDetailsVo vo = new ExportModelPlushFillingDetailsVo();
                    vo.setCutPiecesName(cutPiecesName);
                    vo.setSize(sizeList.get(i - 1));
                    vo.setTotalArea(new BigDecimal(rowData.getCell(i).getNumericCellValue()));
                    vo.setSort(sort++);
                    importList.add(vo);
                }
            }
        } else if (cutPiecesName.equals("合计")) {
            // 清除尺码信息 并跳过
            sizeList.clear();
        }
        return sort;
    }

    private static boolean isValidRow(XSSFRow rowData) {
        boolean b = (rowData.getCell(0) != null
                && (rowData.getCell(0).getStringCellValue().contains("-") ||
                rowData.getCell(0).getStringCellValue().contains("裁片充绒表") ||
                rowData.getCell(0).getStringCellValue().equals("合计")));
        return b;
    }

    /**
     * 处理导入的充绒尺码数据
     *
     * @param importList 进口清单
     * @author lifuhao
     * @date 2025/01/03 15:52:48
     */
    private void plushFillingSizeData(List<ExportModelPlushFillingDetailsVo> importList, String modelId, Boolean isEt) {
        // 查询款式信息
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);
        List<ModelSizeViewDto> modelSizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(modelId).build());
        List<String> dataSizeNameList = modelSizeViewDtos.stream().map(ModelSizeViewDto::getDataSizeName).distinct().toList();

        // 校验参数是否存在重复   样片+尺码 确认唯一性
        Set<String> sizeSet = new HashSet<>();
        List<String> errorList = new ArrayList<>();
        importList.stream().forEach(i -> {
            if (!sizeSet.add(i.getCutPiecesName() + "-" + i.getSize())) {
                errorList.add(i.getCutPiecesName() + "-" + i.getSize());
            }
        });
        if (CollUtil.isNotEmpty(errorList)) {
            throw new CheckedException("样片+尺码存在重复数据：" + CollUtil.join(errorList, ","));
        }

        //处理样片初始化
        handleCutPiecesName(importList, isEt);

        // 获取数据字典中的部位充绒比例数据
        Map<String, List<DataDictionaryDetailViewDto>> dictMap = new HashMap<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.FILLING_RATIO.getCode()).build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictMap = dataDictionaryDetailViewDtos.stream().collect(Collectors.groupingBy(DataDictionaryDetailViewDto::getDictName));
        }

        // 排序
        importList = importList.stream().sorted(Comparator.comparing(s -> s.getSort())).toList();

        // 根据样片进行分组
        LinkedHashMap<String, List<ExportModelPlushFillingDetailsVo>> exportMap = importList.stream().filter(i -> dataSizeNameList.contains(i.getSize()))
                .collect(Collectors.groupingBy(ExportModelPlushFillingDetailsVo::getCutPiecesName, LinkedHashMap::new, Collectors.toList()));

        AtomicInteger sort = new AtomicInteger(0);
        Map<String, List<DataDictionaryDetailViewDto>> finalDictMap = dictMap;
        List<ModelPlushFillingAddDto> addModelPlushFillingList = new ArrayList<>();
        List<ModelPlushFillingDetailAddDto> addModelPlushFillingDetailsList = new ArrayList<>();
        exportMap.forEach((k, v) -> {
            ModelPlushFillingAddDto m = new ModelPlushFillingAddDto();
            m.setId(IdUtil.getSnowflakeNextIdStr());
            m.setModelId(modelViewDto.getId());
            m.setModelCode(modelViewDto.getModelCode());
            m.setPartName(k);
            m.setSort(sort.getAndAdd(1));
            //  样片名称包含“前”、“袖”、“帽侧”、“后侧”这些汉字则裁片数量为2，否则为1
            m.setNumber(getNumber(k));
            m.setRatio(new BigDecimal(1));
            finalDictMap.forEach((k1, v1) -> {
                if (k.contains(k1)) {
                    m.setRatio(new BigDecimal(v1.get(0).getMemo()));
                }
            });
            addModelPlushFillingList.add(m);

            v.forEach(i -> {
                if (dataSizeNameList.contains(i.getSize())) {
                    ModelPlushFillingDetailAddDto md = new ModelPlushFillingDetailAddDto();
                    md.setPlushFillingId(m.getId());
                    md.setModelId(modelViewDto.getId());
                    md.setModelCode(modelViewDto.getModelCode());
                    md.setMeasure(i.getSize());
                    md.setSizeTotalArea(i.getTotalArea().setScale(2, RoundingMode.HALF_UP));
                    addModelPlushFillingDetailsList.add(md);
                }
            });
        });


        //处理新增数据
        handleSaveBatch(modelId, addModelPlushFillingList, addModelPlushFillingDetailsList);

    }

    private void handleSaveBatch(String modelId, List<ModelPlushFillingAddDto> addModelPlushFillingList, List<ModelPlushFillingDetailAddDto> addModelPlushFillingDetailsList) {
        // 新增之前 先删除之前的历史数据
        List<ModelPlushFilling> modelPlushFillings = biz.queryList(ModelPlushFillingQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isNotEmpty(modelPlushFillings)) {
            List<String> modelPlushFillingIdList = modelPlushFillings.stream().map(ModelPlushFilling::getId).toList();
            biz.removeBatchByIds(modelPlushFillingIdList);
        }
        List<ModelPlushFillingDetail> plushFillingDetails = modelPlushFillingDetailBiz.queryList(ModelPlushFillingDetailQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isNotEmpty(plushFillingDetails)) {
            List<String> modelPlushFillingDetailIdList = plushFillingDetails.stream().map(ModelPlushFillingDetail::getId).toList();
            modelPlushFillingDetailBiz.removeBatchByIds(modelPlushFillingDetailIdList);
        }

        if (CollUtil.isNotEmpty(addModelPlushFillingList)) {
            biz.batchAdd(addModelPlushFillingList);
        }
        if (CollUtil.isNotEmpty(addModelPlushFillingDetailsList)) {
            modelPlushFillingDetailBiz.batchAdd(addModelPlushFillingDetailsList);
        }
    }

    private static void handleCutPiecesName(List<ExportModelPlushFillingDetailsVo> importList, Boolean isEt) {
        if (!isEt) {
            // 处理样片名称  例：152040926-大袖胆1  只保留 “大袖胆1”
            importList.stream().forEach(i -> {
                String cutPiecesName = i.getCutPiecesName();
                if (StrUtil.isNotBlank(cutPiecesName)) {
                    String[] split = cutPiecesName.split("-");
                    if (split.length <= 1) {
                        split = cutPiecesName.split("_");
                    }
                    i.setCutPiecesName(split[1].trim());
                }
            });
        }
    }

    /**
     * 裁片数量转换
     *
     * @param k
     * @return
     */
    private String getNumber(String k) {
        // 样片名称包含“前”、“袖”、“帽侧”、“后侧”这些汉字则裁片数量为2，但以上样片名包含“左”或“右”字符，系统则默认为1，除此以外的样片系统默认为1.
        if (k.contains("前") || k.contains("袖") || k.contains("帽侧") || k.contains("后侧")) {
            if (k.contains("左") || k.contains("右")) {
                return "1";
            } else {
                return "2";
            }
        } else {
            return "1";
        }
    }


    /**
     * 新增或者修改充绒表数据
     *
     * @param rootObj
     * @return
     */
    private boolean isSaveBatch(JSONObject rootObj) {

        String modelId = rootObj.getStr("modelId");
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);

        ModelPlushFilling modelPlushFilling = ModelPlushFilling.builder().build();
        String id = rootObj.getStr("id");
        String partName = rootObj.getStr("partName");
        String number = rootObj.getStr("number");
        String source = rootObj.getStr("source");
        BigDecimal ratio = rootObj.getBigDecimal("ratio");
        if (StrUtil.isBlank(partName) || StrUtil.isBlank(number) || ratio == null) {
            throw new ServiceException("请填写完整");
        }

        modelPlushFilling.setId(id);
        modelPlushFilling.setModelId(modelId);
        modelPlushFilling.setModelCode(modelViewDto.getModelCode());
        modelPlushFilling.setPartName(partName);
        modelPlushFilling.setNumber(number);
        modelPlushFilling.setRatio(ratio);

        if (StrUtil.isBlank(id)) {
            biz.save(modelPlushFilling);
        } else {
            //更新
            biz.updateById(modelPlushFilling);
        }

        // 查询充绒明细数据
        Map<String, List<ModelPlushFillingDetail>> modelPlushFillingDetailMap = new HashMap<>();
        List<ModelPlushFillingDetail> plushFillingDetails = modelPlushFillingDetailBiz.queryList(ModelPlushFillingDetailQueryDto.builder().plushFillingId(id).build());
        if (CollUtil.isNotEmpty(plushFillingDetails)) {
            modelPlushFillingDetailMap = plushFillingDetails.stream().collect(Collectors.groupingBy(ModelPlushFillingDetail::getMeasure));
        }

        //全量新增尺寸库尺寸详情数据
        //尺码排序
        //查询款式尺码信息
        List<ModelSizeViewDto> sizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(sizeViewDtos)) {
            throw new ServiceException("款没有维护尺码数据");
        }
        List<String> sizeIdList = sizeViewDtos.stream().map(ModelSizeViewDto::getDataSizeId).toList();
        List<DataSizeViewDto> dataSizeViewDtos = dataSizeClient.querySizeList(DataSizeQueryDto.builder().idList(sizeIdList).build());
        List<String> measureList = dataSizeViewDtos.stream().map(DataSizeViewDto::getName).toList();

        List<ModelPlushFillingDetail> updateModelPlushFillingDetails = new ArrayList<>();
        for (String measure : measureList) {
            String measureData = rootObj.getStr(measure);
            if (modelPlushFillingDetailMap.containsKey(measure)) {
                ModelPlushFillingDetail modelPlushFillingDetail = modelPlushFillingDetailMap.get(measure).get(0);
                if ("1".equals(source)) {
                    if (StrUtil.isBlank(measureData)) {
                        modelPlushFillingDetail.setSizeTotalArea(null);
                    } else {
                        modelPlushFillingDetail.setSizeTotalArea(new BigDecimal(measureData));
                    }
//                    modelPlushFillingDetail.setSizeTotalArea(StrUtil.isNotBlank(measureData)? new BigDecimal(measureData) : BigDecimal.ZERO);
                } else if ("2".equals(source)) {
                    modelPlushFillingDetail.setSizeFillingAmountUsage(StrUtil.isNotBlank(measureData) ? new BigDecimal(measureData) : BigDecimal.ZERO);
                }
                updateModelPlushFillingDetails.add(modelPlushFillingDetail);
            }
        }
        if (CollUtil.isNotEmpty(updateModelPlushFillingDetails)) {
            modelPlushFillingDetailBiz.updateBatchById(updateModelPlushFillingDetails);
        }


        return Boolean.TRUE;
    }


    /**
     * 上传充绒工艺图片
     *
     * @param param 参数
     * @return {@link Boolean }
     */
    @Override
    public Boolean uploadPlushFillingImage(String param) {
        // 解析参数
        JSONObject rootObj = JSONUtil.parseObj(param);
        String modelId = rootObj.getStr("modelId");
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);
        if (modelViewDto == null) {
            throw new ServiceException("款式信息查询不到");
        }

        // 查看图片是否为空
        JSONArray imageUrlList = rootObj.getJSONArray("imageUrlList");
        if (CollUtil.isEmpty(imageUrlList)) {
            throw new ServiceException("请上传图片");
        }

        List<WorkFileAddDto> workFileAddDtoList = new ArrayList<>();
        for (Object imageUrl : imageUrlList) {
            WorkFileAddDto workFileAddDto = WorkFileAddDto
                    .builder()
                    .linkId(modelId)
                    .url(imageUrl.toString())
                    .fileNode(WorkFileNode.PROCESS_DRAWING.getCode())
                    .fileType(FileType.IMAGE.getCode())
                    .build();
            workFileAddDtoList.add(workFileAddDto);
        }
        return workFileBiz.batchAdd(workFileAddDtoList);
    }

    /**
     * 充绒工艺表导出
     *
     * @param queryDto 查询参数
     * @param response 响应
     */
    @Override
    public void exportPlushFilling(ModelPlushFillingQueryDto queryDto, HttpServletResponse response) {
        modelPlushFillingQueryUtil.exportPlushFilling(queryDto, response);
    }


    /**
     *  编辑充绒量
     *
     * @param param 参数
     * @return {@link Boolean }
     */
    @Override
    public Boolean editPlushFilling(String param) {
        if (StrUtil.isBlank(param)) {
            throw new ServiceException("参数为空");
        }
        JSONObject rootObj = JSONUtil.parseObj(param);
        // 获取参数信息
        String modelId = rootObj.getStr("modelId");
        if (StrUtil.isBlank(modelId)) {
            throw new ServiceException("款式主键信息为空");
        }
        // 查询对应的款式详情充绒明细表
        List<ModelPlushFillingDetail> plushFillingDetails = modelPlushFillingDetailBiz.queryList(ModelPlushFillingDetailQueryDto
                .builder().modelId(modelId).build());
        if (CollUtil.isEmpty(plushFillingDetails)) {
            throw new ServiceException("没有充绒量数据");
        }
        // 分组
        List<ModelPlushFillingDetail> updateList = new ArrayList<>();
        Map<String, List<ModelPlushFillingDetail>> plushFillingGroup = plushFillingDetails.stream().collect(Collectors
                .groupingBy(ModelPlushFillingDetail::getMeasure));
        for (Map.Entry<String, List<ModelPlushFillingDetail>> entry : plushFillingGroup.entrySet()) {
            String measure = entry.getKey();
            // 获取对应的尺码信息
            Integer rootObjInt = rootObj.getInt(measure);
            if (rootObjInt == null) {
                continue;
            }
            // 获取对应的数据
            List<ModelPlushFillingDetail> modelPlushFillingDetails = entry.getValue();
            for (ModelPlushFillingDetail modelPlushFillingDetail : modelPlushFillingDetails) {
                modelPlushFillingDetail.setSizeFillingAmount(new BigDecimal(rootObjInt));
            }
            updateList.addAll(modelPlushFillingDetails);
        }
        if (CollUtil.isEmpty(updateList)) {
            throw new ServiceException("无数据更新");
        }
        return modelPlushFillingDetailBiz.updateBatchById(updateList);
    }


}
