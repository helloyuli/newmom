package com.cnatii.mom.pdm.service.impl;


import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.dto.add.SizeGroupDetailAddDto;
import com.cnatii.mom.common.pdm.dto.add.SizeGroupDetailDataAddDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupDetailDataQueryDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupDetailQueryDto;
import com.cnatii.mom.pdm.biz.SizeGroupBiz;
import com.cnatii.mom.pdm.biz.SizeGroupDetailBiz;
import com.cnatii.mom.pdm.biz.SizeGroupDetailDataBiz;
import com.cnatii.mom.pdm.entity.SizeGroup;
import com.cnatii.mom.pdm.entity.SizeGroupDetail;
import com.cnatii.mom.pdm.entity.SizeGroupDetailData;
import com.cnatii.mom.pdm.service.SizeGroupDetailService;
import com.cnatii.mom.pdm.vo.query.SizeGroupDetailQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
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
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式尺寸库详情表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
@Slf4j
public class SizeGroupDetailServiceImpl implements SizeGroupDetailService {

    private final SizeGroupBiz sizeGroupBiz;
    private final SizeGroupDetailBiz sizeGroupDetailBiz;
    private final SizeGroupDetailDataBiz sizeGroupDetailDataBiz;
    private final DataSizeClient dataSizeClient;

    /**
     * 根据尺寸库条件查询列表数据
     * @param detailQueryDto
     * @param modelSelect
     * @return
     */
    @Override
    public Object queryDetailByModel(SizeGroupDetailQueryDto detailQueryDto, Boolean modelSelect) {

        SizeGroup sizeGroup = sizeGroupBiz.queryById(detailQueryDto.getSizeGroupId());
        String[] measureList = sizeGroup.getMeasureList().split(",");

        ObjectNode formItemPropsNode = JsonUtils.createJson().putPOJO("rules", JsonUtils.createArrayJson().add(JsonUtils.createJson().put("required", true).put("message", "必填")));

        //组装表头(标题)数据
        List<ObjectNode> columnsArray = new ArrayList<>(1);
        ObjectNode columns = JsonUtils.createJson();
        columns.put("dataIndex","sn");
        columns.put("title","序号");
        columns.put("readonly",true);
        columns.put("width",80);
        columnsArray.add(columns);
        columns = JsonUtils.createJson();
        columns.put("dataIndex","detailNo");
        columns.put("title","编号");
        columns.putPOJO("formItemProps",formItemPropsNode);
        columns.put("valueType","text");
        columns.put("width",80);
        columnsArray.add(columns);
        columns = JsonUtils.createJson();
        columns.put("dataIndex","partName");
        columns.put("title","部位");
        columns.put("valueType","text");
        columns.putPOJO("formItemProps",formItemPropsNode);
        columns.put("width",80);
//        columns.put("width",100);
        columnsArray.add(columns);
        columns = JsonUtils.createJson();
        columns.put("dataIndex","measurementMethhod");
        columns.put("title","度量方法");
        columns.put("valueType","text");
        columns.putPOJO("formItemProps",formItemPropsNode);
        columns.put("width",160);
        columnsArray.add(columns);
        columns = JsonUtils.createJson();
        columns.put("dataIndex","specificationUnit");
        columns.put("title","规格单位");
        columns.put("valueType","text");
        columns.putPOJO("formItemProps",formItemPropsNode);
        columns.put("width",160);
        columnsArray.add(columns);
        columns = JsonUtils.createJson();
        columns.put("dataIndex","tolerance");
        columns.put("title","正/负公差");
        columns.put("valueType","text");
        columns.put("width",200);
        columns.putPOJO("formItemProps",formItemPropsNode);
        columnsArray.add(columns);

        //可变尺码数据(组装表头)
        for (String measure : measureList) {
            columns = JsonUtils.createJson();
            columns.put("dataIndex",measure);
            columns.put("title",measure);
            columns.putPOJO("formItemProps",formItemPropsNode);
            columns.put("width",80);
//                columns.put("valueType","text");
            columnsArray.add(columns);
        }



        //数据源设置
        List<ObjectNode> dataSourceArray = new ArrayList<>();
//        SizeGroupDetailQueryDto detailQueryDto = SizeGroupDetailQueryDto.builder().sizeGroupId(sizeGroupId).build();
        detailQueryDto.setSortColumn("+createTime");
        List<SizeGroupDetail> groupDetails = sizeGroupDetailBiz.queryList(detailQueryDto);
        if (CollUtil.isNotEmpty(groupDetails)){
            List<SizeGroupDetailData> detailDataList = sizeGroupDetailDataBiz.queryList(SizeGroupDetailDataQueryDto.builder().sizeGroupId(detailQueryDto.getSizeGroupId()).build());
            Map<String, List<SizeGroupDetailData>> detailDataListGroup = detailDataList.stream().collect(Collectors.groupingBy(SizeGroupDetailData::getSizeGroupDetailId));

            int sn = 0;
            for (SizeGroupDetail groupDetail : groupDetails) {

                ObjectNode dataSource = JsonUtils.createJson();
                dataSourceArray.add(dataSource);

                dataSource.put("sn",++sn);
                dataSource.put("id",groupDetail.getId());
                dataSource.put("key",groupDetail.getId());
                dataSource.put("sizeGroupId",detailQueryDto.getSizeGroupId());
                dataSource.put("detailNo",groupDetail.getDetailNo());
                dataSource.put("partName",groupDetail.getPartName());
                dataSource.put("measurementMethhod",groupDetail.getMeasurementMethhod());
                dataSource.put("specificationUnit",groupDetail.getSpecificationUnit());
                dataSource.put("tolerance",groupDetail.getTolerance());
                //遍历尺码数据
                List<SizeGroupDetailData> sizeGroupDetailData = detailDataListGroup.get(groupDetail.getId());
                if (CollUtil.isNotEmpty(sizeGroupDetailData)){
                    for (SizeGroupDetailData sizeGroupDetailDatum : sizeGroupDetailData) {
                        dataSource.put(sizeGroupDetailDatum.getMeasure(),sizeGroupDetailDatum.getMeasureData() == null ? BigDecimal.ZERO : sizeGroupDetailDatum.getMeasureData());
                    }
                }
            }
        }


        //返回数据组装
        ObjectNode tableConfig = JsonUtils.createJson();
        tableConfig.putPOJO("columns",columnsArray);
        tableConfig.putPOJO("dataSource",dataSourceArray);
        //多选框
        if (modelSelect){
            tableConfig.put("isShowRowSelection",true);
            tableConfig.put("isHideOperation",true);
        }

        //返回数据
        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("tableConfig",tableConfig);

        return returnNode;
    }


    @Override
    public Boolean saveOrUpdate(String param) {
        JSONObject rootObj = JSONUtil.parseObj(param);

        return isSaveBatch(rootObj);
    }


    /**
     * 删除款式尺寸库详情表
     * @param id
     * @return
     */
    @Override
    public Boolean delete(String id) {
        List<SizeGroupDetailData> groupDetailDataList = sizeGroupDetailDataBiz.queryList(SizeGroupDetailDataQueryDto.builder().sizeGroupDetailId(id).build());
        if (CollUtil.isNotEmpty(groupDetailDataList)){
            List<String> sizeGroupDetailDataIdList = groupDetailDataList.stream().map(SizeGroupDetailData::getId).toList();
            sizeGroupDetailDataBiz.removeBatchByIds(sizeGroupDetailDataIdList);
        }

        return sizeGroupDetailBiz.delete(id);
    }

    /**
     * 批量编辑或者批量保存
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
            if (!saveBatch){
                //只要有一次失败直接返回失败
                return false;
            }
        }
        return true;
    }

    /**
     * 导入款式尺寸表详情
     * @param file
     * @param sizeGroupId
     */
    @Override
    public void importDetail(MultipartFile file, String sizeGroupId) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }
        //导入转换
        ImportParams params = new ImportParams();
        List<LinkedHashMap<String, Objects>> importMapList = new ArrayList<>();
        try {
            importMapList = ExcelImportUtil.importExcel(fileStream, Map.class, params);
        } catch (Exception e) {
            throw new ServiceException("导入Excel出错");
        }

        //款式尺寸库主表
        SizeGroup sizeGroup = sizeGroupBiz.queryById(sizeGroupId);
        String[] measureList = sizeGroup.getMeasureList().split(",");

        List<SizeGroupDetailAddDto> detailAddDtos = new ArrayList<>();
        List<SizeGroupDetailDataAddDto> detailDataAddDtos = new ArrayList<>();
        //遍历填充数据
        for (LinkedHashMap<String, Objects> map : importMapList) {
            //校验是否是填充数据
            String detailNo = String.valueOf(map.get("编号"));
            String partName = String.valueOf(map.get("部位"));
            String measurementMethhod = String.valueOf(map.get("度量方法"));
            String specificationUnit = String.valueOf(map.get("规格单位"));
            String tolerance = String.valueOf(map.get("正/负公差"));


            //使用部位
            checkImportData(detailNo, partName, measurementMethhod, specificationUnit, tolerance);
            //新增款式尺寸库详情表
            SizeGroupDetailAddDto detailAddDto = SizeGroupDetailAddDto.builder().build();
            detailAddDto.setSizeGroupId(sizeGroupId);
            detailAddDto.setDetailNo(detailNo);
            detailAddDto.setPartName(partName);
            detailAddDto.setMeasurementMethhod(measurementMethhod);
            detailAddDto.setSpecificationUnit(specificationUnit);
            detailAddDto.setTolerance(tolerance);
            detailAddDto.setId(IdUtil.getSnowflakeNextIdStr());

            detailAddDtos.add(detailAddDto);

            //遍历尺寸主表选择的尺寸数据
            for (String measure : measureList) {

                String measureStr = getMeasureStr(map, measure);

                BigDecimal measureData = new BigDecimal(measureStr);

                //新增款式尺寸库尺寸详情数据表
                SizeGroupDetailDataAddDto detailDataAddDto = SizeGroupDetailDataAddDto.builder().build();
                detailDataAddDto.setSizeGroupId(sizeGroupId);
                detailDataAddDto.setSizeGroupDetailId(detailAddDto.getId());
                detailDataAddDto.setMeasure(measure);
                detailDataAddDto.setMeasureData(measureData);
                detailDataAddDtos.add(detailDataAddDto);
            }

        }

        //新增款式尺寸库数据
        sizeGroupDetailBiz.batchAdd(detailAddDtos);
        sizeGroupDetailDataBiz.batchAdd(detailDataAddDtos);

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
        if (StrUtil.isNumeric(measure)){
            measureStr = String.valueOf(map.get(measure + ".0"));
        }else {
            measureStr = String.valueOf(map.get(measure));
        }
        if (StrUtil.isBlank(measureStr) || "null".equals(measureStr)){
            throw new ServiceException("尺码:"+ measure + ",没有填充数据");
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
        if (StrUtil.isBlank(detailNo) && !"null".equals(detailNo)){
            throw new ServiceException("编号不可为空");
        }
        if (StrUtil.isBlank(partName) && !"null".equals(partName)){
            throw new ServiceException("部位不可为空");
        }
        if (StrUtil.isBlank(measurementMethhod) && !"null".equals(measurementMethhod)){
            throw new ServiceException("度量方法不可为空");
        }
        if (StrUtil.isBlank(specificationUnit) && !"null".equals(specificationUnit)){
            throw new ServiceException("规格单位不可为空");
        }
        if (StrUtil.isBlank(tolerance) && !"null".equals(tolerance)){
            throw new ServiceException("正/负公差不可为空");
        }
    }

    /**
     * 导出款式尺寸表详情
     * @param querySizeGroupDetailVo
     * @param response
     */
    @Override
    public void export(SizeGroupDetailQueryVo querySizeGroupDetailVo, HttpServletResponse response) {

        //查询款式尺寸
        SizeGroup sizeGroup = sizeGroupBiz.queryById(querySizeGroupDetailVo.getSizeGroupId());
        //数据查询
        SizeGroupDetailQueryDto detailQueryDto = SizeGroupDetailQueryDto.builder().sizeGroupId(querySizeGroupDetailVo.getSizeGroupId()).build();
        detailQueryDto.setSortColumn("+createTime");
        List<SizeGroupDetail> groupDetails = sizeGroupDetailBiz.queryList(detailQueryDto);
        if (CollUtil.isEmpty(groupDetails)){
            throw new ServiceException("没有款式尺寸数据");
        }

        //数据查询
        List<SizeGroupDetailData> detailDataList = sizeGroupDetailDataBiz.queryList(SizeGroupDetailDataQueryDto.builder().sizeGroupId(querySizeGroupDetailVo.getSizeGroupId()).build());
        if (CollUtil.isEmpty(detailDataList)){
            throw new ServiceException("没有款式尺寸数据");
        }
        Map<String, List<SizeGroupDetailData>> detailDataListGroup = detailDataList.stream().collect(Collectors.groupingBy(SizeGroupDetailData::getSizeGroupDetailId));
        String[] measureList = sizeGroup.getMeasureList().split(",");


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
        for (SizeGroupDetail groupDetail : groupDetails) {
            Map<String, Object> map = new HashMap<>(measureList.length + 5);
            map.put("detailNo",groupDetail.getDetailNo());
            map.put("partName",groupDetail.getPartName());
            map.put("measurementMethhod",groupDetail.getMeasurementMethhod());
            map.put("specificationUnit",groupDetail.getSpecificationUnit());
            map.put("tolerance",groupDetail.getTolerance());

            List<SizeGroupDetailData> sizeGroupDetailData = detailDataListGroup.get(groupDetail.getId());
            Map<String, SizeGroupDetailData> measureDetailDataMap = sizeGroupDetailData.stream().collect(Collectors.toMap(SizeGroupDetailData::getMeasure, Function.identity()));
            for (String measure : measureList) {
                SizeGroupDetailData groupDetailData = measureDetailDataMap.get(measure);
                map.put(measure,groupDetailData.getMeasureData());
            }
            datas.add(map);
        }


        //导出数据
        try {
            ExportParams exportParams = new ExportParams();
            Workbook workbook = ExcelExportUtil.exportExcel(exportParams, headList, datas);
            // 设置响应头
            String fileName =  "款式尺寸库导出" + System.currentTimeMillis() + ".xls";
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
     * 新增或者修改尺寸表数据
     * @param rootObj
     * @return
     */
    private boolean isSaveBatch(JSONObject rootObj) {
        SizeGroupDetail groupDetail = SizeGroupDetail.builder().build();
        String id = rootObj.getStr("id");
        String sizeGroupId = rootObj.getStr("sizeGroupId");
        String detailNo = rootObj.getStr("detailNo");
        String partName = rootObj.getStr("partName");
        String measurementMethhod = rootObj.getStr("measurementMethhod");
        String specificationUnit = rootObj.getStr("specificationUnit");
        String tolerance = rootObj.getStr("tolerance");

        if (StrUtil.isBlank(sizeGroupId)
                || StrUtil.isBlank(detailNo)
                || StrUtil.isBlank(partName)
                || StrUtil.isBlank(measurementMethhod)
                || StrUtil.isBlank(specificationUnit)
                || StrUtil.isBlank(tolerance)){
            throw new ServiceException("请填写完整");
        }

        groupDetail.setId(id);
        groupDetail.setSizeGroupId(sizeGroupId);
        groupDetail.setDetailNo(detailNo);
        groupDetail.setPartName(partName);
        groupDetail.setMeasurementMethhod(measurementMethhod);
        groupDetail.setSpecificationUnit(specificationUnit);
        groupDetail.setTolerance(tolerance);

        if (StrUtil.isBlank(id)){
            sizeGroupDetailBiz.save(groupDetail);
        }else {
            //更新
            sizeGroupDetailBiz.updateById(groupDetail);
            //全量删除之前的历史数据,下面直接新增
            List<SizeGroupDetailData> groupDetailDataList = sizeGroupDetailDataBiz.queryList(SizeGroupDetailDataQueryDto.builder().sizeGroupDetailId(id).build());
            if (CollUtil.isNotEmpty(groupDetailDataList)){
                List<String> sizeGroupDetailDataIdLisst = groupDetailDataList.stream().map(SizeGroupDetailData::getId).toList();
                sizeGroupDetailDataBiz.removeBatchByIds(sizeGroupDetailDataIdLisst);
            }
        }

        //全量新增尺寸库尺寸详情数据
        List<SizeGroupDetailData> sizeGroupDetailData = new ArrayList<>();
        SizeGroup sizeGroup = sizeGroupBiz.queryById(sizeGroupId);
        String[] measureListStr = sizeGroup.getMeasureList().split(",");
        for (String measure : measureListStr) {
            String measureData = rootObj.getStr(measure);
            SizeGroupDetailData groupDetailData = SizeGroupDetailData.builder().build();
            groupDetailData.setSizeGroupId(groupDetail.getSizeGroupId());
            groupDetailData.setSizeGroupDetailId(groupDetail.getId());
            groupDetailData.setMeasure(measure);
            if (StrUtil.isNotBlank(measureData)){
                try {
                    groupDetailData.setMeasureData(new BigDecimal(measureData));
                } catch (Exception e) {
                    throw new ServiceException("尺码输入数据转换异常");
                }
            }

            sizeGroupDetailData.add(groupDetailData);
        }
        boolean saveBatch = sizeGroupDetailDataBiz.saveBatch(sizeGroupDetailData);
        return saveBatch;
    }
}
