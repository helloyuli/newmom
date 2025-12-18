package com.cnatii.mom.pdm.service.impl;


import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.dto.add.*;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelSizeClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.service.ModelJumpYardService;
import com.cnatii.mom.pdm.service.ModelSizeGroupService;
import com.cnatii.mom.pdm.vo.output.ModelSizeGroupCountryVo;
import com.cnatii.mom.pdm.vo.query.ModelSizeGroupCountryQueryVo;
import com.cnatii.mom.pdm.vo.query.ModelSizeGroupQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式尺寸表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
@Slf4j
public class ModelSizeGroupServiceImpl implements ModelSizeGroupService {

    private final ModelSizeGroupBiz modelSizeGroupBiz;
    private final ModelSizeGroupDetailBiz modelSizeGroupDetailBiz;
    private final ProductModelSizeClient productModelSizeClient;
    private final DataSizeClient dataSizeClient;
    private final ProductModelClient productModelClient;

    private final SizeGroupBiz sizeGroupBiz;
    private final SizeGroupDetailBiz sizeGroupDetailBiz;
    private final SizeGroupDetailDataBiz sizeGroupDetailDataBiz;
    private final SizeGroupMeasureBiz sizeGroupMeasureBiz;

    private final ModelConfirmBiz modelConfirmBiz;

    @Resource
    private ModelJumpYardService modelJumpYardService;

    /**
     * 根据尺寸库id查询尺寸库详情
     *
     * @param modelId
     * @return
     */
    @Override
    public RestResult<ObjectNode> queryDetailByModelId(String modelId) {
        return queryDetail(ModelSizeGroupQueryDto.builder().modelId(modelId).build());
    }

    @Override
    public RestResult<ObjectNode> queryDetail(ModelSizeGroupQueryDto queryModelSizeGroupVo) {
        String modelId = queryModelSizeGroupVo.getModelId();
        //查询款式尺码信息
        List<ModelSizeViewDto> sizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(sizeViewDtos)) {
            throw new ServiceException("款没有维护尺码数据");
        }

        // 获取排序后的 dataSizeId 列表
        List<String> sizeIdList = sizeViewDtos.stream()
                .map(ModelSizeViewDto::getDataSizeId)
                .distinct()
                .toList();

        List<DataSizeViewDto> dataSizeViewDtos = dataSizeClient.querySizeList(DataSizeQueryDto.builder().idList(sizeIdList).build())
                .stream().sorted(Comparator.comparingInt(DataSizeViewDto::getSort)).toList();

        // 按照 sizeIdList 的顺序组装 measureList
        List<String> measureList = new ArrayList<>();
        for (DataSizeViewDto dto : dataSizeViewDtos) {
            if (dto != null) {
                measureList.add(dto.getName());
            }
        }

        ObjectNode formItemPropsNode = JsonUtils.createJson()
                .putPOJO("rules", JsonUtils.createArrayJson().add(JsonUtils.createJson()
                        .put("required", true)
                        .put("message", "必填")));

        //组装表头(标题)数据
        List<ObjectNode> columnsArray = new ArrayList<>(1);
        ObjectNode columns = JsonUtils.createJson();
//        columns.put("dataIndex","sn");
//        columns.put("title","序号");
//        columns.put("readonly",true);
//        columns.put("width",80);
//        columnsArray.add(columns);
//        columns = JsonUtils.createJson();
        columns.put("dataIndex", "detailNo");
        columns.put("title", "编号");
        columns.put("valueType", "text");
        columns.putPOJO("formItemProps", formItemPropsNode);
        columns.put("width", 80);
        columnsArray.add(columns);
        columns = JsonUtils.createJson();
        columns.put("dataIndex", "country");
        columns.put("title", "国家");
        columns.put("valueType", "text");
        columns.putPOJO("formItemProps", formItemPropsNode);
        columns.put("width", 80);
        columnsArray.add(columns);
        columns = JsonUtils.createJson();
        columns.put("dataIndex", "partName");
        columns.put("title", "部位");
        columns.put("valueType", "text");
        columns.putPOJO("formItemProps", formItemPropsNode);
        columns.put("width", 80);
//        columns.put("width",100);
        columnsArray.add(columns);

        // 长汀主要是以编码为主，同安是以编码+名称为主，显示加个冗余字段做兼容
        columns = JsonUtils.createJson();
        columns.put("dataIndex", "partAliaName");
        columns.put("title", "部位名称");
        columns.put("valueType", "text");
        columns.put("width", 160);
        columnsArray.add(columns);

        columns = JsonUtils.createJson();
        columns.put("dataIndex", "measurementMethhod");
        columns.put("title", "度量方法");
        columns.put("valueType", "text");
        columns.putPOJO("formItemProps", formItemPropsNode);
        columns.put("width", 160);
        columnsArray.add(columns);
        columns = JsonUtils.createJson();
        columns.put("dataIndex", "specificationUnit");
        columns.put("title", "规格单位");
        columns.put("valueType", "text");
        columns.putPOJO("formItemProps", formItemPropsNode);
        columns.put("width", 160);
        columnsArray.add(columns);
        columns = JsonUtils.createJson();
        columns.put("dataIndex", "tolerance");
        columns.put("title", "正/负公差");
        columns.put("valueType", "text");
        columns.putPOJO("formItemProps", formItemPropsNode);
        columns.put("width", 200);

        columnsArray.add(columns);


        //可变尺码数据(组装表头)
        for (String measure : measureList) {
            columns = JsonUtils.createJson();
            columns.put("dataIndex", measure);
            columns.put("title", measure);
            columns.putPOJO("formItemProps", formItemPropsNode);
            columns.put("width", 80);
//                columns.put("valueType","text");
            columnsArray.add(columns);
        }


        //数据源设置
        List<ObjectNode> dataSourceArray = new ArrayList<>();
        List<ModelSizeGroup> modelSizeGroups = modelSizeGroupBiz.queryList(queryModelSizeGroupVo);
        // 二次排序，确保 detailNo 按数值顺序排序
        modelSizeGroups.sort(Comparator.comparing(group -> {
            String detailNo = group.getDetailNo();
            if (StrUtil.isBlank(detailNo)) {
                return 0; // 如果detailNo为空，返回默认值0
            }
            try {
                return Integer.parseInt(detailNo);
            } catch (NumberFormatException e) {
                return 0; // 如果转换失败，返回默认值0
            }
        }, Comparator.nullsLast(Comparator.naturalOrder())));
        if (CollUtil.isNotEmpty(modelSizeGroups)) {
            List<ModelSizeGroupDetail> sizeGroupDetails = modelSizeGroupDetailBiz.queryList(ModelSizeGroupDetailQueryDto.builder().modelId(modelId).build());
            Map<String, List<ModelSizeGroupDetail>> detailDataListGroup = sizeGroupDetails.stream().collect(Collectors.groupingBy(ModelSizeGroupDetail::getModelSizeGroupId));

//            int sn = 0;
            for (ModelSizeGroup groupDetail : modelSizeGroups) {

                ObjectNode dataSource = JsonUtils.createJson();
                dataSourceArray.add(dataSource);
                String partName = groupDetail.getPartName();
                String measurementMethhod = groupDetail.getMeasurementMethhod();

//                dataSource.put("sn",++sn);
                dataSource.put("id", groupDetail.getId());
                dataSource.put("key", groupDetail.getId());
                dataSource.put("modelId", modelId);
                dataSource.put("detailNo", groupDetail.getDetailNo());
                dataSource.put("country", groupDetail.getCountry());
                dataSource.put("partName", partName);
                dataSource.put("measurementMethhod", measurementMethhod);
                dataSource.put("specificationUnit", groupDetail.getSpecificationUnit());
                dataSource.put("tolerance", groupDetail.getTolerance());

                String partAliaName = partName + "-" + extractOutside(groupDetail.getMeasurementMethhod());
                dataSource.put("partAliaName", partAliaName);


                //遍历尺码数据
                List<ModelSizeGroupDetail> groupDetails = detailDataListGroup.get(groupDetail.getId());
                for (ModelSizeGroupDetail sizeGroupDetail : groupDetails) {
                    dataSource.put(sizeGroupDetail.getModelSize(), sizeGroupDetail.getSizeData() == null ? "0" : sizeGroupDetail.getSizeData());
                    if (StrUtil.isNotBlank(sizeGroupDetail.getExtendData())) {
                        String cellConfigKey = sizeGroupDetail.getModelSize() + "_cellConfig";
                        JSONObject extendData = JSONUtil.parseObj(sizeGroupDetail.getExtendData());
                        if (extendData.containsKey(cellConfigKey)) {
                            JSONObject cellConfig = extendData.getJSONObject(cellConfigKey);
                            dataSource.putPOJO(cellConfigKey, cellConfig);
                        }
                    }
                }
            }
        }


        //返回数据组装
        ObjectNode tableConfig = JsonUtils.createJson();
        tableConfig.putPOJO("columns", columnsArray);
        tableConfig.putPOJO("dataSource", dataSourceArray);

        //返回数据
        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("tableConfig", tableConfig);

        //查询确认人信息
        List<TotalVO> totalList = new ArrayList<>(1);
        ModelConfirmQueryDto confirmQueryDto = ModelConfirmQueryDto.builder().modelId(modelId).build();
        confirmQueryDto.setSortColumn("-CreateTime");
        ModelConfirm modelConfirm = modelConfirmBiz.queryByModel(confirmQueryDto);
        if (ObjectUtil.isNotEmpty(modelConfirm)) {
            totalList.add(TotalVO.builder().title(modelConfirm.getCreateName()).number(CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, modelConfirm.getCreateTime())).build());
        }
        return RestResult.success(returnNode, null, totalList);
    }

    @Override
    public RestResult<ObjectNode> taQueryDetailByModelId(String modelId) {
        RestResult<ObjectNode> result = this.queryDetailByModelId(modelId);
        if (!result.isSuccess()) {
            return result;
        }

        ObjectNode returnNode = result.getBody();
        modelJumpYardService.calculateModelSize(modelId, returnNode);

        return RestResult.success(returnNode, null, result.getTotalList());
    }

    /**
     * 拆分字符串
     *
     * @param input 输入
     * @return {@link String }
     */
    private String extractOutside(String input) {
        return StrUtil.isBlank(input) ? "" : input.replaceAll("[（(][^）)]*[）)]", "");
    }


    /**
     * 获取 measureList 的通用方法
     *
     * @param modelId
     * @return
     */
    private List<String> getMeasureListByModelId(String modelId) {
        List<ModelSizeViewDto> sizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(sizeViewDtos)) {
            throw new ServiceException("款没有维护尺码数据");
        }
        List<String> sizeIdList = sizeViewDtos.stream().map(ModelSizeViewDto::getDataSizeId).toList();
        List<DataSizeViewDto> dataSizeViewDtos = dataSizeClient.querySizeList(DataSizeQueryDto.builder().idList(sizeIdList).build());
        return dataSizeViewDtos.stream()
                .sorted(Comparator.comparingInt(DataSizeViewDto::getSort))
                .map(DataSizeViewDto::getName).toList();
    }

    /**
     * 校验"部位+尺码"联合唯一性，兼容批量导入、单个/批量新增、更新
     *
     * @param modelId         款式ID
     * @param partNames       部位名集合
     * @param measureList     尺码名集合
     * @param excludeGroupIds 需要排除的主键集合
     */
    private void checkPartNameSizeUnique(String modelId, List<String> partNames, List<String> measureList, Set<String> excludeGroupIds) {
        // 1. 查询数据库中已存在的部位+尺码组合，排除excludeGroupIds
        List<ModelSizeGroup> existGroups = modelSizeGroupBiz.queryList(ModelSizeGroupQueryDto.builder().modelId(modelId).build());
        List<ModelSizeGroupDetail> existDetails = modelSizeGroupDetailBiz.queryList(ModelSizeGroupDetailQueryDto.builder().modelId(modelId).build());
        Map<String, String> groupIdToPartName = existGroups.stream()
                .collect(Collectors.toMap(ModelSizeGroup::getId, ModelSizeGroup::getPartName, (a, b) -> a));
        Set<String> existPartNameSizeSet = new HashSet<>();
        for (ModelSizeGroupDetail detail : existDetails) {
            String groupId = detail.getModelSizeGroupId();
            if (excludeGroupIds != null && excludeGroupIds.contains(groupId)) {
                continue; // 排除本次要更新的数据
            }
            String partName = groupIdToPartName.get(groupId);
            if (partName != null) {
                String key = partName + "-" + detail.getModelSize();
                existPartNameSizeSet.add(key);
            }
        }

        // 2. 校验本次数据内部有无重复
        Set<String> importPartNameSizeSet = new HashSet<>();
        for (String partName : partNames) {
            for (String measure : measureList) {
                String key = partName + "-" + measure;
                if (!importPartNameSizeSet.add(key)) {
                    throw new ServiceException("本次操作数据中存在重复的部位+尺码组合：" + key);
                }
                if (existPartNameSizeSet.contains(key)) {
                    throw new ServiceException("数据库中已存在该部位+尺码组合，不能重复：" + key);
                }
            }
        }
    }

    /**
     * 通用唯一性校验（支持单条和批量）
     *
     * @param modelId   款式ID
     * @param partNames 部位名集合（单条时传单个，批量时传多个）
     * @param ids       主键集合（单条时传单个，批量时传多个）
     */
    private void checkUniqueForSaveOrUpdateOrBatch(String modelId, List<String> partNames, List<String> ids) {
        Set<String> excludeGroupIds = Optional.ofNullable(ids).orElse(Collections.emptyList()).stream().filter(StrUtil::isNotBlank).collect(Collectors.toSet());
        List<String> measureList = getMeasureListByModelId(modelId);
        checkPartNameSizeUnique(modelId, partNames, measureList, excludeGroupIds);
    }

    /**
     * 新增或者修改尺寸
     *
     * @param param
     * @return
     */
    @Override
    public Boolean saveOrUpdate(String param) {
        JSONObject rootObj = JSONUtil.parseObj(param);
        // 唯一性校验
        String modelId = rootObj.getStr("modelId");
        String partName = rootObj.getStr("partName");
        String id = rootObj.getStr("id");
        checkUniqueForSaveOrUpdateOrBatch(modelId, Collections.singletonList(partName), Collections.singletonList(id));
        return isSaveBatch(rootObj);
    }

    /**
     * 删除款式尺寸库详情表
     *
     * @param id
     * @return
     */
    @Override
    public Boolean delete(String id) {
        ModelSizeGroup group = modelSizeGroupBiz.queryById(id);
        if (group == null) {
            throw new ServiceException("该数据不存在");
        }

        //删除关联的详情id
        List<ModelSizeGroupDetail> sizeGroupDetails = modelSizeGroupDetailBiz.queryList(ModelSizeGroupDetailQueryDto.builder().modelSizeGroupId(id).build());
        if (CollUtil.isNotEmpty(sizeGroupDetails)) {
            modelSizeGroupDetailBiz.removeBatchByIds(sizeGroupDetails.stream().map(ModelSizeGroupDetail::getId).toList());
        }

        modelJumpYardService.syncDelModelJumpYardSetting(group.getModelId(), id);

        return modelSizeGroupBiz.delete(id);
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

        // 先整体校验唯一性
        if (parseArray != null && !parseArray.isEmpty()) {
            List<String> partNames = new ArrayList<>();
            List<String> ids = new ArrayList<>();
            String modelId = null;
            for (int i = 0; i < parseArray.size(); i++) {
                JSONObject tmpRootObj = parseArray.getJSONObject(i);
                partNames.add(tmpRootObj.getStr("partName"));
                ids.add(tmpRootObj.getStr("id"));
                if (modelId == null) {
                    modelId = tmpRootObj.getStr("modelId");
                }
            }
            checkUniqueForSaveOrUpdateOrBatch(modelId, partNames, ids);
        }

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
     * 导入款式尺寸表详情
     *
     * @param file
     * @param modelId
     */
    @Override
    public void importDetail(MultipartFile file, String modelId) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }

        //导入转换
        ImportParams params = new ImportParams();
        params.setHeadRows(1);
        List<LinkedHashMap<String, Objects>> importMapList = new ArrayList<>();
        try {
            importMapList = ExcelImportUtil.importExcel(fileStream, Map.class, params);
        } catch (Exception e) {
            throw new ServiceException("导入Excel出错");
        }

        //款式信息
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);

        //查询款式尺码信息
        List<ModelSizeViewDto> sizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(sizeViewDtos)) {
            throw new ServiceException("款没有维护尺码数据");
        }
        List<String> sizeIdList = sizeViewDtos.stream().map(ModelSizeViewDto::getDataSizeId).toList();
        List<DataSizeViewDto> dataSizeViewDtos = dataSizeClient.querySizeList(DataSizeQueryDto.builder().idList(sizeIdList).build());
        List<String> measureList = dataSizeViewDtos.stream().map(DataSizeViewDto::getName).toList();

        List<ModelSizeGroupAddDto> sizeGroupList = new ArrayList<>();
        List<ModelSizeGroupDetailAddDto> modelSizeGroupDetailList = new ArrayList<>();

        // 校验唯一性（全新增，排除集传空集）
        List<String> partNames = importMapList.stream()
                .map(map -> String.valueOf(map.get("部位")))
                .toList();
        checkPartNameSizeUnique(modelId, partNames, measureList, Collections.emptySet());

        //遍历填充数据
        for (LinkedHashMap<String, Objects> map : importMapList) {
            String detailNo = String.valueOf(map.get("编号"));
            String partName = String.valueOf(map.get("部位"));
            String measurementMethhod = String.valueOf(map.get("度量方法"));
            String specificationUnit = String.valueOf(map.get("规格单位"));
            String tolerance = String.valueOf(map.get("正/负公差"));

            checkImportData(detailNo, partName, measurementMethhod, specificationUnit, tolerance);

            //新增款式尺寸库详情表
            ModelSizeGroupAddDto modelSizeGroup = ModelSizeGroupAddDto.builder().build();
            modelSizeGroup.setSizeGroupId(null);
            modelSizeGroup.setDetailNo(detailNo);
            modelSizeGroup.setPartName(partName);
            modelSizeGroup.setMeasurementMethhod(measurementMethhod);
            modelSizeGroup.setSpecificationUnit(specificationUnit);
            modelSizeGroup.setTolerance(tolerance);
            modelSizeGroup.setId(IdUtil.getSnowflakeNextIdStr());
            modelSizeGroup.setModelId(modelViewDto.getId());
            modelSizeGroup.setModelCode(modelViewDto.getModelCode());
            sizeGroupList.add(modelSizeGroup);

            //遍历尺寸主表选择的尺寸数据
            for (String measure : measureList) {
                String measureStr = getMeasureStr(map, measure);

                BigDecimal measureData = new BigDecimal(measureStr);

                //新增款式尺寸库尺寸详情数据表
                ModelSizeGroupDetailAddDto modelSizeGroupDetail = ModelSizeGroupDetailAddDto.builder().build();
                modelSizeGroupDetail.setModelSizeGroupId(modelSizeGroup.getId());
                modelSizeGroupDetail.setModelId(modelViewDto.getId());
                modelSizeGroupDetail.setModelCode(modelViewDto.getModelCode());
                modelSizeGroupDetail.setModelSize(measure);
                modelSizeGroupDetail.setSizeData(measureData.toString());
                modelSizeGroupDetailList.add(modelSizeGroupDetail);
            }
        }

        //新增款式尺寸库数据
        modelSizeGroupBiz.batchAdd(sizeGroupList);
        modelSizeGroupDetailBiz.batchAdd(modelSizeGroupDetailList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void taImportDetail(MultipartFile file, String modelId) {
        // 删除数据
        List<ModelSizeGroup> modelSizeGroups = modelSizeGroupBiz.queryList(ModelSizeGroupQueryDto.builder().modelId(modelId).build());
        List<ModelSizeGroupDetail> modelSizeGroupDetails = modelSizeGroupDetailBiz.queryList(ModelSizeGroupDetailQueryDto.builder().modelId(modelId).build());
        if (CollectionUtil.isNotEmpty(modelSizeGroups)) {
            modelSizeGroupBiz.removeBatchByIds(modelSizeGroups.stream().map(ModelSizeGroup::getId).toList());
        }
        if (CollectionUtil.isNotEmpty(modelSizeGroupDetails)) {
            modelSizeGroupDetailBiz.removeBatchByIds(modelSizeGroupDetails.stream().map(ModelSizeGroupDetail::getId).toList());
        }
        this.importDetail(file, modelId);
    }

    /**
     * 获取度量str
     *
     * @param map     地图
     * @param measure 测量
     * @return {@link String }
     */
    private String getMeasureStr(LinkedHashMap<String, Objects> map, String measure) {
        String measureStr = "";
        if (StrUtil.isNumeric(measure)) {
            measureStr = String.valueOf(map.get(measure + ".0"));
        } else {
            measureStr = String.valueOf(map.get(measure));
        }
        if (StrUtil.isBlank(measureStr) || "null".equals(measureStr)) {
            throw new ServiceException("尺码:" + measure + ",没有填充数据");
        }
        return measureStr;
    }

    /**
     * 检查导入数据
     *
     * @param detailNo           细节否
     * @param partName           零件名称
     * @param measurementMethhod 测量方法
     * @param specificationUnit  规格单位
     * @param tolerance          容忍
     */
    private void checkImportData(String detailNo, String partName, String measurementMethhod, String specificationUnit, String tolerance) {
        if (StrUtil.isBlank(detailNo) && !"null".equals(detailNo)) {
            throw new ServiceException("编号不可为空");
        }
        if (StrUtil.isBlank(partName) && !"null".equals(partName)) {
            throw new ServiceException("部位不可为空");
        }
        if (StrUtil.isBlank(measurementMethhod) && !"null".equals(measurementMethhod)) {
            throw new ServiceException("度量方法不可为空");
        }
        if (StrUtil.isBlank(specificationUnit) && !"null".equals(specificationUnit)) {
            throw new ServiceException("规格单位不可为空");
        }
        if (StrUtil.isBlank(tolerance) && !"null".equals(tolerance)) {
            throw new ServiceException("正/负公差不可为空");
        }
    }

    /**
     * 导出款式尺寸表详情
     *
     * @param queryModelSizeGroupVo
     * @param response
     */
    @Override
    public void export(ModelSizeGroupQueryVo queryModelSizeGroupVo, HttpServletResponse response) {
        //查询款式尺寸
        ModelSizeGroupQueryDto sizeGroupQueryDto = ModelSizeGroupQueryDto.builder().modelId(queryModelSizeGroupVo.getModelId()).build();
        sizeGroupQueryDto.setSortColumn("+createTime");
        List<ModelSizeGroup> modelSizeGroups = modelSizeGroupBiz.queryList(sizeGroupQueryDto);
        if (CollUtil.isEmpty(modelSizeGroups)) {
            throw new ServiceException("没有款式尺寸数据");
        }

        //数据查询
        ModelSizeGroupDetailQueryDto detailQueryDto = ModelSizeGroupDetailQueryDto.builder().modelId(queryModelSizeGroupVo.getModelId()).build();
        List<ModelSizeGroupDetail> sizeGroupDetails = modelSizeGroupDetailBiz.queryList(detailQueryDto);
        if (CollUtil.isEmpty(sizeGroupDetails)) {
            throw new ServiceException("没有款式尺寸数据");
        }
        Map<String, List<ModelSizeGroupDetail>> detailDataListGroup = sizeGroupDetails.stream().collect(Collectors.groupingBy(ModelSizeGroupDetail::getModelSizeGroupId));


        //数据查询
        List<ModelSizeViewDto> sizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(queryModelSizeGroupVo.getModelId()).build());
        if (CollUtil.isEmpty(sizeViewDtos)) {
            throw new ServiceException("款没有维护尺码数据");
        }
        List<String> sizeIdList = sizeViewDtos.stream().map(ModelSizeViewDto::getDataSizeId).toList();
        List<DataSizeViewDto> dataSizeViewDtos = dataSizeClient.querySizeList(DataSizeQueryDto.builder().idList(sizeIdList).build());
        List<String> measureList = dataSizeViewDtos.stream().map(DataSizeViewDto::getName).toList();


        //表头标题组装
        List<ExcelExportEntity> headList = new ArrayList<>();
        headList.add(new ExcelExportEntity("编号", "detailNo"));
        headList.add(new ExcelExportEntity("部位", "partName"));
        headList.add(new ExcelExportEntity("度量方法", "measurementMethhod"));
        headList.add(new ExcelExportEntity("规格单位", "specificationUnit"));
        headList.add(new ExcelExportEntity("正/负公差", "tolerance"));
        for (String measure : measureList) {
            headList.add(new ExcelExportEntity(measure, measure));
        }

        //列表数据组装
        List<Map<String, Object>> datas = new ArrayList<>();
        for (ModelSizeGroup modelSizeGroup : modelSizeGroups) {
            Map<String, Object> map = new HashMap<>(measureList.size() + 5);
            map.put("detailNo", modelSizeGroup.getDetailNo());
            map.put("partName", modelSizeGroup.getPartName());
            map.put("measurementMethhod", modelSizeGroup.getMeasurementMethhod());
            map.put("specificationUnit", modelSizeGroup.getSpecificationUnit());
            map.put("tolerance", modelSizeGroup.getTolerance());

            List<ModelSizeGroupDetail> modelSizeGroupDetails = detailDataListGroup.get(modelSizeGroup.getId());
            Map<String, ModelSizeGroupDetail> measureDetailDataMap = modelSizeGroupDetails.stream().collect(Collectors.toMap(ModelSizeGroupDetail::getModelSize, Function.identity()));
            for (String measure : measureList) {
                ModelSizeGroupDetail groupDetailData = measureDetailDataMap.get(measure);
                map.put(measure, groupDetailData.getSizeData());
            }
            datas.add(map);
        }


        //导出数据
        try {
            ExportParams exportParams = new ExportParams();
            Workbook workbook = ExcelExportUtil.exportExcel(exportParams, headList, datas);
            // 设置响应头
            String fileName = "款式尺寸导出" + System.currentTimeMillis() + ".xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, StandardCharsets.UTF_8));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new ServiceException(e.getMessage());
        }
    }

    /**
     * 同步款式至尺寸库
     *
     * @param node
     * @return
     */
    @Override
    public Boolean syncSizeGroup(ObjectNode node) {
        boolean sizeGroupIdHas = node.has("sizeGroupId");
        boolean modelIdHas = node.has("modelId");
        if (!sizeGroupIdHas || !modelIdHas) {
            throw new ServiceException("同步为选择当前款和需要同步覆盖的尺码数据");
        }
        String sizeGroupId = node.get("sizeGroupId").asText();
        String modelId = node.get("modelId").asText();

        //查询款式数据
        List<ModelSizeGroup> sizeGroupList = modelSizeGroupBiz.queryList(ModelSizeGroupQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(sizeGroupList)) {
            throw new ServiceException("没有可同步数据");
        }
        List<ModelSizeGroupDetail> modelSizeGroupDetails = modelSizeGroupDetailBiz.queryList(ModelSizeGroupDetailQueryDto.builder().modelId(modelId).build());
        Map<String, List<ModelSizeGroupDetail>> sizeGroup = modelSizeGroupDetails.stream().collect(Collectors.groupingBy(ModelSizeGroupDetail::getModelSizeGroupId));

        //遍历新增款式尺寸库数据
        List<SizeGroupDetailAddDto> sizeGroupDetails = new ArrayList<>(sizeGroupList.size());
        List<SizeGroupDetailDataAddDto> groupDetailDataList = new ArrayList<>(modelSizeGroupDetails.size());
        sizeGroupList.forEach(f -> {
            List<ModelSizeGroupDetail> modelSizeGroupDetailList = sizeGroup.get(f.getId());
            SizeGroupDetailAddDto detailAddDto = SizeGroupDetailAddDto.builder().build();
            BeanUtil.copyProperties(f, detailAddDto);
            detailAddDto.setSizeGroupId(sizeGroupId);
            detailAddDto.setCreator(null);
            detailAddDto.setCreateName(null);
            detailAddDto.setUpdater(null);
            detailAddDto.setUpdateName(null);
            detailAddDto.setUpdateTime(null);
            detailAddDto.setId(IdUtil.getSnowflakeNextIdStr());

            List<SizeGroupDetailDataAddDto> groupDetailDataAddDtoList = BeanUtil.copyToList(modelSizeGroupDetailList, SizeGroupDetailDataAddDto.class);
            groupDetailDataAddDtoList.forEach(detailDataAddDto -> {
                detailDataAddDto.setSizeGroupId(sizeGroupId);
                detailDataAddDto.setSizeGroupDetailId(detailAddDto.getId());
                detailDataAddDto.setCreator(null);
                detailDataAddDto.setCreateName(null);
                detailDataAddDto.setUpdater(null);
                detailDataAddDto.setUpdateName(null);
                detailDataAddDto.setUpdateTime(null);
            });

            sizeGroupDetails.add(detailAddDto);
            groupDetailDataList.addAll(groupDetailDataAddDtoList);
        });


        //同步款式尺寸
        sizeGroupList.forEach(f -> f.setSizeGroupId(sizeGroupId));
        boolean updateFlg1 = modelSizeGroupBiz.updateBatchById(sizeGroupList);

        //删除款式尺寸库历史数据
        List<SizeGroupDetail> groupDetailList = sizeGroupDetailBiz.queryList(SizeGroupDetailQueryDto.builder().sizeGroupId(sizeGroupId).build());
        List<SizeGroupDetailData> groupDetailData = sizeGroupDetailDataBiz.queryList(SizeGroupDetailDataQueryDto.builder().sizeGroupId(sizeGroupId).build());
        boolean deleteFlg1 = sizeGroupDetailBiz.removeBatchByIds(groupDetailList);

        boolean deleteFlg2 = sizeGroupDetailDataBiz.removeBatchByIds(groupDetailData);

        //更新款式尺寸库主表以及其他数据
        List<ModelSizeViewDto> sizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(sizeViewDtos)) {
            throw new ServiceException("当前款查询不到尺寸数据");
        }
        List<SizeGroupMeasureAddDto> groupMeasureAddDtos = sizeViewDtos.stream().map(f -> {
            SizeGroupMeasureAddDto measureAddDto = SizeGroupMeasureAddDto.builder().build();
            measureAddDto.setSizeGroupId(sizeGroupId);
            measureAddDto.setSizeDetailName(f.getSizeDictionaryDetailName());
            measureAddDto.setSizeDetailCode(f.getSizeDictionaryDetailCode());
            measureAddDto.setDataSizeId(f.getDataSizeId());
            measureAddDto.setDataSizeName(f.getDataSizeName());
            measureAddDto.setSort(f.getSort());
            return measureAddDto;
        }).toList();
        //同步尺码到款式尺寸库尺码中
        Boolean addFlg3 = sizeGroupMeasureBiz.batchAdd(groupMeasureAddDtos);

        String measureList = sizeViewDtos.stream().map(ModelSizeViewDto::getDataSizeName).collect(Collectors.joining(","));
        boolean updateFlg2 = sizeGroupBiz.updateById(SizeGroup.builder().id(sizeGroupId).measureList(measureList).build());

        Boolean addFlg1 = sizeGroupDetailBiz.batchAdd(sizeGroupDetails);

        Boolean addFlg2 = sizeGroupDetailDataBiz.batchAdd(groupDetailDataList);

        return updateFlg1 && updateFlg2 && addFlg1 && addFlg2 && addFlg3;
    }

    /**
     * 同步获取款式至尺寸库详情
     *
     * @param param
     * @return
     */
    @Override
    public Boolean syncObtainSizeGroupDetail(String param) {

        JSONObject jsonObject = JSONUtil.parseObj(param);
        if (!jsonObject.containsKey("modelId")) {
            throw new ServiceException("款式主键未传");
        }
        if (!jsonObject.containsKey("idList")) {
            throw new ServiceException("尺寸库详情主键未传");
        }

        String modelId = jsonObject.getStr("modelId");
        List<String> idList = jsonObject.getBeanList("idList", String.class);

        ModelViewDto modelViewDto = productModelClient.queryById(modelId);

        List<SizeGroupDetail> sizeGroupDetails = sizeGroupDetailBiz.queryList(SizeGroupDetailQueryDto.builder().idList(idList).build());
        List<SizeGroupDetailData> sizeGroupDetailDataList = sizeGroupDetailDataBiz.queryList(SizeGroupDetailDataQueryDto.builder().sizeGroupDetailIdList(idList).build());

        if (CollUtil.isEmpty(sizeGroupDetails)) {
            throw new ServiceException("未查询到尺寸库详情数据");
        }
        if (CollUtil.isEmpty(sizeGroupDetailDataList)) {
            throw new ServiceException("未查询到尺寸库详情数据");
        }

        //查看多少，排序需要更新
        QueryWrapper<ModelSizeGroup> groupQueryWrapper = new QueryWrapper<>();
        groupQueryWrapper.eq("model_id", modelId);
        //排序新增
        long sortNum = modelSizeGroupBiz.count(groupQueryWrapper) + 1;
        AtomicLong atomicLong = new AtomicLong(sortNum);

        List<ModelSizeGroupAddDto> sizeGroupAddDtos = new ArrayList<>();
        List<ModelSizeGroupDetailAddDto> sizeGroupDetailAddDtos = new ArrayList<>();

        Map<String, List<SizeGroupDetailData>> listMap = sizeGroupDetailDataList.stream().collect(Collectors.groupingBy(SizeGroupDetailData::getSizeGroupDetailId));
        sizeGroupDetails.forEach(f -> {

            String snowflakeNextIdStr = IdUtil.getSnowflakeNextIdStr();
            sizeGroupAddDtos.add(ModelSizeGroupAddDto
                    .builder()
                    .id(snowflakeNextIdStr)
                    .modelId(modelId)
                    .modelCode(modelViewDto.getModelCode())
                    .sizeGroupId(f.getSizeGroupId())
                    .detailNo(f.getDetailNo())
                    .partName(f.getPartName())
                    .measurementMethhod(f.getMeasurementMethhod())
                    .specificationUnit(f.getSpecificationUnit())
                    .tolerance(f.getTolerance())
                    .sortNum((int) atomicLong.getAndIncrement())
                    .build());

            List<SizeGroupDetailData> groupDetailDataList = listMap.get(f.getId());
            if (CollUtil.isNotEmpty(groupDetailDataList)) {
                List<ModelSizeGroupDetailAddDto> groupDetailAddDtos = groupDetailDataList.stream().map(m -> {
                    return ModelSizeGroupDetailAddDto
                            .builder()
                            .modelId(modelId)
                            .modelCode(modelViewDto.getModelCode())
                            .modelSizeGroupId(snowflakeNextIdStr)
                            .modelSize(m.getMeasure())
                            .sizeData(m.getMeasureData() + "")
                            .build();
                }).toList();
                sizeGroupDetailAddDtos.addAll(groupDetailAddDtos);
            }
        });

        //新增数据
        Boolean addFlg1 = true;
        Boolean addFlg2 = true;
        if (CollUtil.isNotEmpty(sizeGroupAddDtos)) {
            //新增
            addFlg1 = modelSizeGroupBiz.batchAdd(sizeGroupAddDtos);
            //新增
            addFlg2 = modelSizeGroupDetailBiz.batchAdd(sizeGroupDetailAddDtos);
        }
        return addFlg1 && addFlg2;
    }

    /**
     * 巡检页面获取尺寸信息
     *
     * @param param param
     * @return {@link RestResult }<{@link ? }>
     * @author lifuhao
     * @date 2024/09/12 21:26:57
     */
    @Override
    public RestResult<Object> queryDetailByModelIdAndSize(String param) {
        JSONObject jsonObject = JSONUtil.parseObj(param);
        if (!jsonObject.containsKey("modelId")) {
            throw new ServiceException("款式主键未传");
        }
        if (!jsonObject.containsKey("modelSize")) {
            throw new ServiceException("尺寸未传");
        }

        String modelId = jsonObject.getStr("modelId");
        String modelSize = jsonObject.getStr("modelSize");
        List<ObjectNode> columnsArray = new ArrayList<>();
        List<ModelSizeGroup> modelSizeGroups = modelSizeGroupBiz.queryList(ModelSizeGroupQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isNotEmpty(modelSizeGroups)) {
            List<ModelSizeGroupDetail> modelSizeGroupDetails =
                    modelSizeGroupDetailBiz.queryList(ModelSizeGroupDetailQueryDto.builder().modelId(modelId).modelSize(modelSize).build());
            Map<String, List<ModelSizeGroupDetail>> modelSizeGroupDetailMap = new HashMap<>();
            if (CollUtil.isNotEmpty(modelSizeGroupDetails)) {
                modelSizeGroupDetailMap = modelSizeGroupDetails.stream().collect(Collectors.groupingBy(ModelSizeGroupDetail::getModelSizeGroupId));
            }
            for (ModelSizeGroup modelSizeGroup : modelSizeGroups) {
                ObjectNode columns = JsonUtils.createJson();
                columns.put("partName", modelSizeGroup.getPartName());
                if (modelSizeGroupDetailMap.containsKey(modelSizeGroup.getId())) {
                    List<ModelSizeGroupDetail> modelSizeGroupDetailList = modelSizeGroupDetailMap.get(modelSizeGroup.getId());
                    ModelSizeGroupDetail modelSizeGroupDetail = modelSizeGroupDetailList.get(0);
                    columns.put("customerSuppliedSize", modelSizeGroupDetail.getSizeData() + " " + modelSizeGroup.getTolerance());
                }
                columnsArray.add(columns);
            }
        }
        return RestResult.success(columnsArray);
    }

    /**
     * 批量删除
     *
     * @param idList id列表
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/03/05 11:02:36
     */
    @Override
    public Boolean batchDelete(List<String> idList) {
        if (CollUtil.isNotEmpty(idList)) {
            UpdateWrapper<ModelSizeGroup> modelSizeGroupUpdateWrapper = new UpdateWrapper<>();
            modelSizeGroupUpdateWrapper.in("id", idList);
            modelSizeGroupUpdateWrapper.set("del_flag", 1);
            modelSizeGroupBiz.update(modelSizeGroupUpdateWrapper);
        }
        return Boolean.TRUE;
    }

    /**
     * 打印规格表(款主键|尺码)
     *
     * @param queryModelSizeGroupVo 查询条件
     * @return
     */
    @Override
    public RestResult<com.alibaba.fastjson.JSONObject> taQueryPrintDetail(ModelSizeGroupQueryVo queryModelSizeGroupVo) {
        List<ModelSizeGroupDetail> sizeGroupDetails = modelSizeGroupDetailBiz.queryList(ModelSizeGroupDetailQueryDto.builder()
                .modelSize(queryModelSizeGroupVo.getModelSize())
                .modelId(queryModelSizeGroupVo.getModelId()).build());
        //根据尺码查询主表数据
        if (CollUtil.isEmpty(sizeGroupDetails)) {
            return RestResult.success(null);
        }
        Map<String, List<ModelSizeGroupDetail>> sizeGroupIdGroup = sizeGroupDetails.stream().collect(Collectors.groupingBy(ModelSizeGroupDetail::getModelSizeGroupId));

        //查询尺寸主表数据
        ModelSizeGroupQueryDto groupQueryDto = ModelSizeGroupQueryDto
                .builder()
                .idList(sizeGroupDetails.stream().map(ModelSizeGroupDetail::getModelSizeGroupId).distinct().toList())
                .build();
        List<ModelSizeGroup> modelSizeGroups = modelSizeGroupBiz.queryList(groupQueryDto);
        if (CollUtil.isEmpty(modelSizeGroups)) {
            return RestResult.success(null);
        }

        //查询款式数据
        ModelViewDto modelViewDto = productModelClient.queryById(queryModelSizeGroupVo.getModelId());
        //上下装
        String udClothingName = modelViewDto.getUdClothingDictionaryDetailName();
        String modelCode = modelViewDto.getModelCode();

        //规格主数据
        List<com.alibaba.fastjson.JSONObject> sizeGroupList = new ArrayList<>();
        modelSizeGroups.forEach(m -> {
            com.alibaba.fastjson.JSONObject jsonObject = new com.alibaba.fastjson.JSONObject();
            String partAliaName = m.getPartName() + "-" + extractOutside(m.getMeasurementMethhod());
            jsonObject.put("partName", partAliaName);
            jsonObject.put("tolerance", m.getTolerance());

            //制单尺寸
            List<ModelSizeGroupDetail> modelSizeGroupDetails = sizeGroupIdGroup.get(m.getId());
            if (CollUtil.isNotEmpty(modelSizeGroupDetails)) {
                ModelSizeGroupDetail sizeGroupDetail = modelSizeGroupDetails.get(0);
                jsonObject.put("sizeData", sizeGroupDetail.getSizeData());
            }
            //测量尺寸
            jsonObject.put("surveySizeData", "");
            sizeGroupList.add(jsonObject);
        });

        //签字人
        String producerPerson = "样衣制作人:";
        String trackPerson = "跟单:";
        String auditPerson = "审核:";

        //返回给前端
        com.alibaba.fastjson.JSONObject returnObject = new com.alibaba.fastjson.JSONObject();
        returnObject.put("udClothingName", modelCode + udClothingName);
        returnObject.put("sizeGroupList", sizeGroupList);
        returnObject.put("producerPerson", producerPerson);
        returnObject.put("trackPerson", trackPerson);
        returnObject.put("auditPerson", auditPerson);

        return RestResult.success(returnObject);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void copyModelSizeGroup(String sourceModelId, String targetModelId) {
        if (StrUtil.isBlank(sourceModelId) || StrUtil.isBlank(targetModelId)) {
            throw new ServiceException("源和目标款式ID都不能为空");
        }
        if (sourceModelId.equals(targetModelId)) {
            throw new ServiceException("源和目标款式ID不能相同");
        }

        // 1. 验证款式存在
        ModelViewDto sourceModel = productModelClient.queryById(sourceModelId);
        if (sourceModel == null) {
            throw new ServiceException("源款式不存在");
        }
        ModelViewDto targetModel = productModelClient.queryById(targetModelId);
        if (targetModel == null) {
            throw new ServiceException("目标款式不存在");
        }

        // 2. 获取源尺寸组数据
        List<ModelSizeGroup> sourceGroups = modelSizeGroupBiz.queryList(ModelSizeGroupQueryDto.builder().modelId(sourceModelId).build());
        if (CollUtil.isEmpty(sourceGroups)) {
            log.info("源款式 [{}] 下没有尺寸组数据，无需复制。", sourceModel.getModelCode());
            return;
        }
        List<String> sourceGroupIds = sourceGroups.stream().map(ModelSizeGroup::getId).toList();
        List<ModelSizeGroupDetail> sourceGroupDetails = modelSizeGroupDetailBiz.queryList(ModelSizeGroupDetailQueryDto.builder().modelSizeGroupIdList(sourceGroupIds).build());
        Map<String, List<ModelSizeGroupDetail>> sourceDetailsMap = sourceGroupDetails.stream()
                .collect(Collectors.groupingBy(ModelSizeGroupDetail::getModelSizeGroupId));

        // 3. 检查目标款式是否已有尺寸数据，如有则先删除
        List<ModelSizeGroup> existingTargetGroups = modelSizeGroupBiz.queryList(ModelSizeGroupQueryDto.builder().modelId(targetModelId).build());
        if (CollUtil.isNotEmpty(existingTargetGroups)) {
            List<String> targetGroupIds = existingTargetGroups.stream().map(ModelSizeGroup::getId).toList();
            modelSizeGroupBiz.removeBatchByIds(targetGroupIds);

            List<ModelSizeGroupDetail> existingTargetGroupDetails = modelSizeGroupDetailBiz.queryList(ModelSizeGroupDetailQueryDto.builder().modelSizeGroupIdList(targetGroupIds).build());
            if (CollUtil.isNotEmpty(existingTargetGroupDetails)) {
                modelSizeGroupDetailBiz.removeBatchByIds(existingTargetGroupDetails);
            }
        }

        List<ModelSizeGroupAddDto> newGroups = new ArrayList<>();
        List<ModelSizeGroupDetailAddDto> newGroupDetails = new ArrayList<>();

        // 4. 准备批量新增的数据
        for (ModelSizeGroup sourceGroup : sourceGroups) {
            String newGroupId = IdUtil.getSnowflakeNextIdStr();

            // 复制主表
            ModelSizeGroupAddDto newGroup = new ModelSizeGroupAddDto();
            BeanUtil.copyProperties(sourceGroup, newGroup, "id", "modelId", "modelCode");
            newGroup.setId(newGroupId);
            newGroup.setModelId(targetModelId);
            newGroup.setModelCode(targetModel.getModelCode());
            newGroups.add(newGroup);

            // 复制子表
            List<ModelSizeGroupDetail> details = sourceDetailsMap.get(sourceGroup.getId());
            if (CollUtil.isNotEmpty(details)) {
                for (ModelSizeGroupDetail sourceDetail : details) {
                    ModelSizeGroupDetailAddDto newDetail = new ModelSizeGroupDetailAddDto();
                    BeanUtil.copyProperties(sourceDetail, newDetail, "id", "modelId", "modelCode", "modelSizeGroupId");
                    newDetail.setModelId(targetModelId);
                    newDetail.setModelCode(targetModel.getModelCode());
                    newDetail.setModelSizeGroupId(newGroupId);
                    newGroupDetails.add(newDetail);
                }
            }
        }

        // 5. 批量插入
        if (CollUtil.isNotEmpty(newGroups)) {
            modelSizeGroupBiz.batchAdd(newGroups);
        }
        if (CollUtil.isNotEmpty(newGroupDetails)) {
            modelSizeGroupDetailBiz.batchAdd(newGroupDetails);
        }
    }


    /**
     * 新增或者修改尺寸表数据
     *
     * @param rootObj
     * @return
     */
    private boolean isSaveBatch(JSONObject rootObj) {

        String modelId = rootObj.getStr("modelId");
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);

        ModelSizeGroup groupDetail = ModelSizeGroup.builder().build();
        String id = rootObj.getStr("id");
        String detailNo = rootObj.getStr("detailNo");
        String sizeGroupId = rootObj.getStr("sizeGroupId");
        String country = rootObj.getStr("country");
        String partName = rootObj.getStr("partName");
        String measurementMethhod = rootObj.getStr("measurementMethhod");
        String specificationUnit = rootObj.getStr("specificationUnit");
        String tolerance = rootObj.getStr("tolerance");
        if (StrUtil.isBlank(detailNo)
                || StrUtil.isBlank(partName)
                || StrUtil.isBlank(measurementMethhod)
                || StrUtil.isBlank(specificationUnit)
                || StrUtil.isBlank(tolerance)) {
            throw new ServiceException("请填写完整");
        }
        groupDetail.setId(id);
        groupDetail.setModelId(modelId);
        groupDetail.setModelCode(modelViewDto.getModelCode());
        groupDetail.setSizeGroupId(sizeGroupId);
        groupDetail.setDetailNo(detailNo);
        groupDetail.setCountry(country);
        groupDetail.setPartName(partName);
        groupDetail.setMeasurementMethhod(measurementMethhod);
        groupDetail.setSpecificationUnit(specificationUnit);
        groupDetail.setTolerance(tolerance);

        if (StrUtil.isBlank(id)) {

            //查看多少，排序需要更新
            QueryWrapper<ModelSizeGroup> groupQueryWrapper = new QueryWrapper<>();
            groupQueryWrapper.eq("model_id", modelId);

            //排序新增
            long sortNum = modelSizeGroupBiz.count(groupQueryWrapper) + 1;
            groupDetail.setSortNum((int) sortNum);

            modelSizeGroupBiz.save(groupDetail);
        } else {
            //更新
            modelSizeGroupBiz.updateById(groupDetail);
            //全量删除之前的历史数据,下面直接新增
            List<ModelSizeGroupDetail> modelSizeGroupDetails = modelSizeGroupDetailBiz.queryList(ModelSizeGroupDetailQueryDto.builder().modelSizeGroupId(id).build());
            if (CollUtil.isNotEmpty(modelSizeGroupDetails)) {
                List<String> modelSizeGroupDetailIdList = modelSizeGroupDetails.stream().map(ModelSizeGroupDetail::getId).toList();
                modelSizeGroupDetailBiz.removeBatchByIds(modelSizeGroupDetailIdList);
            }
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

        List<ModelSizeGroupDetail> sizeGroupDetailData = new ArrayList<>();
        for (String measure : measureList) {
            String measureData = rootObj.getStr(measure);
            String editFlagKey = measure + "_cellConfig";

            ModelSizeGroupDetail groupDetailData = ModelSizeGroupDetail.builder().build();
            groupDetailData.setModelId(modelId);
            groupDetailData.setModelCode(modelViewDto.getModelCode());
            groupDetailData.setModelSize(measure);
            groupDetailData.setModelSizeGroupId(groupDetail.getId());
            groupDetailData.setSizeData(measureData);
            if (rootObj.containsKey(editFlagKey)) {
                Map<String, Object> extendMap = new HashMap<>();
                extendMap.put(editFlagKey, rootObj.getJSONObject(editFlagKey));
                groupDetailData.setExtendData(JSONUtil.toJsonStr(extendMap));
            }
            sizeGroupDetailData.add(groupDetailData);
        }


        if (StrUtil.isBlank(id)) {
            modelJumpYardService.syncAddModelJumpYardSetting(groupDetail, sizeGroupDetailData);
        }

        return modelSizeGroupDetailBiz.saveBatch(sizeGroupDetailData);
    }

    /**
     * 通过款号（模糊查询）查询ModelSizeGroup里面的国家+款号+阶段信息
     *
     * @param queryVo 查询参数
     * @return 国家+款号+阶段信息列表
     */
    @Override
    public List<ModelSizeGroupCountryVo> queryModelSizeGroupCountry(ModelSizeGroupCountryQueryVo queryVo) {
        // 参数校验
        if (StrUtil.isBlank(queryVo.getLikeModelCode())) {
            throw new ServiceException("参数异常，款号不能为空");
        }

        // 通过款号模糊查询款式列表
        List<ModelViewDto> modelList = productModelClient.queryList(
                ModelQueryDto.builder().likeModelCode(queryVo.getLikeModelCode()).build());

        if (CollUtil.isEmpty(modelList)) {
            return new ArrayList<>();
        }

        // 获取所有款式ID列表
        List<String> modelIdList = modelList.stream()
                .map(ModelViewDto::getId)
                .filter(StrUtil::isNotBlank)
                .collect(Collectors.toList());
        // 构建款式ID到款式信息的映射（用于获取款号和阶段信息）
        Map<String, ModelViewDto> modelMap = modelList.stream()
                .collect(Collectors.toMap(ModelViewDto::getId, Function.identity(), (k1, k2) -> k1));

        // 查询ModelSizeGroup列表
        List<ModelSizeGroup> modelSizeGroupList = modelSizeGroupBiz.queryList(
                ModelSizeGroupQueryDto.builder().modelIdList(modelIdList).build());

        if (CollUtil.isEmpty(modelSizeGroupList)) {
            return modelList.stream().map(s -> ModelSizeGroupCountryVo.builder()
                    .modelId(s.getModelId())
                    .modelCode(s.getModelCode())
                    .stageDictionaryDetailCode(s.getStageDictionaryDetailCode())
                    .stageDictionaryDetailName(s.getStageDictionaryDetailName())
                    .styleClassifyId(s.getStyleClassifyId())
                    .styleClassifyName(s.getStyleClassifyName())
                    .build()).toList();
        }

        // 构建结果：按款号+国家+阶段组合去重，并包含款号和阶段信息
        Map<String, ModelSizeGroupCountryVo> resultMap = modelSizeGroupList.stream()
                .map(group -> {
                    ModelViewDto model = modelMap.get(group.getModelId());
                    if (model == null) {
                        return null;
                    }
                    return ModelSizeGroupCountryVo.builder()
                            .modelId(model.getModelId())
                            .country(group.getCountry())
                            .modelCode(model.getModelCode())
                            .stageDictionaryDetailCode(model.getStageDictionaryDetailCode())
                            .stageDictionaryDetailName(model.getStageDictionaryDetailName())
                            .styleClassifyId(model.getStyleClassifyId())
                            .styleClassifyName(model.getStyleClassifyName())
                            .build();
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toMap(
                        vo -> vo.getModelCode() + "_" + vo.getCountry() + "_" + vo.getStageDictionaryDetailCode(),
                        Function.identity(),
                        (k1, k2) -> k1
                ));

        return new ArrayList<>(resultMap.values());
    }
}
