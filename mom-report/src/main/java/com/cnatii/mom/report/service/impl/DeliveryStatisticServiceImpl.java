package com.cnatii.mom.report.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.crop.client.CropInstructFormClient;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.entity.vo.ColumnsDTO;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.entity.vo.TableConfigDTO;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.ProductModelPartClient;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelPartViewDto;
import com.cnatii.mom.common.report.dto.query.DeliveryStatisticQueryDto;
import com.cnatii.mom.common.report.dto.query.MatingStatisticPartOperateQueryDto;
import com.cnatii.mom.common.report.dto.view.DeliveryStatisticViewDto;
import com.cnatii.mom.report.biz.DeliveryStatisticBiz;
import com.cnatii.mom.report.biz.MatingStatisticDetailBiz;
import com.cnatii.mom.report.biz.MatingStatisticPartOperateBiz;
import com.cnatii.mom.report.entity.DeliveryStatistic;
import com.cnatii.mom.report.entity.MatingStatisticDetail;
import com.cnatii.mom.report.entity.MatingStatisticPartOperate;
import com.cnatii.mom.report.service.DeliveryStatisticService;
import com.cnatii.mom.report.vo.output.DeliveryStatisticExportVo;
import com.cnatii.mom.report.vo.query.DeliveryStatisticDetailQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Slf4j
public class DeliveryStatisticServiceImpl implements DeliveryStatisticService {
    @Resource
    private DeliveryStatisticBiz deliveryStatisticBiz;
    @Resource
    private ProductModelPartClient modelPartClient;
    @Resource
    private MatingStatisticDetailBiz matingStatisticDetailBiz;
    @Resource
    private MatingStatisticPartOperateBiz matingStatisticPartOperateBiz;
    @Resource
    private CropInstructFormClient cropInstructFormClient;

    @Override
    public PageInfo<DeliveryStatisticViewDto> queryDeliveryStatisticPage(DeliveryStatisticQueryDto queryDeliveryStatisticDto) {
        PageInfo<DeliveryStatisticViewDto> deliveryStatisticViewDtoPageInfo = deliveryStatisticBiz.queryDeliveryStatisticPage(queryDeliveryStatisticDto);
        return deliveryStatisticViewDtoPageInfo;
    }

    @Override
    public void exportReport(DeliveryStatisticQueryDto queryVo, HttpServletResponse response) {
        //查询数据
        List<DeliveryStatistic> dataList = deliveryStatisticBiz.queryList(queryVo);
        if (CollUtil.isEmpty(dataList)) {
            throw new CheckedException("无数据导出");
        }
        List<DeliveryStatisticExportVo> list = BeanUtil.copyToList(dataList, DeliveryStatisticExportVo.class);
        //导出数据
        ExcelUtil.exportExcel(list, "配送表报表", DeliveryStatisticExportVo.class, response);
    }

    @Override
    public DynamicTableTitleVo queryDetailTableTitleByCJ(DeliveryStatisticDetailQueryVo queryVo) {

        Map<String, MatingStatisticPartOperate> statisticPartOperateMap = new HashMap<>();
        List<MatingStatisticPartOperate> matingStatisticPartOperates = matingStatisticPartOperateBiz.queryList(MatingStatisticPartOperateQueryDto.builder().eqModelId(queryVo.getModelId()).build());
        if (CollUtil.isNotEmpty(matingStatisticPartOperates)){
            statisticPartOperateMap = matingStatisticPartOperates.stream().collect(Collectors.toMap(MatingStatisticPartOperate::getModelPartId, Function.identity()));
        }

        List<ColumnsDTO> columnsList = new ArrayList<>();
        TableConfigDTO vo = TableConfigDTO.builder()
                .isHideOperation(true)
                .isHidePagination(true)
                .rowKey(queryVo.getModelId())
                .columns(columnsList)
                .build();
        columnsList.add(ColumnsDTO.builder().title("拉布机").dataIndex("spreaderName").build());
        columnsList.add(ColumnsDTO.builder().title("款号").dataIndex("modelCode").build());
        columnsList.add(ColumnsDTO.builder().title("货号").dataIndex("articleNo").build());
        columnsList.add(ColumnsDTO.builder().title("尺码").dataIndex("measures").build());
        columnsList.add(ColumnsDTO.builder().title("顺序号").dataIndex("serialNumber").build());
        columnsList.add(ColumnsDTO.builder().title("顺序号件数").dataIndex("totalQuality").build());
        columnsList.add(ColumnsDTO.builder().title("已裁剪配套数量").dataIndex("quality").build());
        List<ModelPartViewDto> modelPartViewDtoList = modelPartClient.queryList(ModelPartQueryDto.builder()
                .modelId(queryVo.getModelId())
                .build());
        for (ModelPartViewDto modelPartViewDto : modelPartViewDtoList) {
            if (CollUtil.isNotEmpty(statisticPartOperateMap)){
                MatingStatisticPartOperate statisticPartOperate = statisticPartOperateMap.get(modelPartViewDto.getId());
                if (ObjectUtil.isNotEmpty(statisticPartOperate) && statisticPartOperate.getUseStatus().equals(BooleanEnum.YES.getCode().intValue())){
                    //不进行裁片计算的裁片列
                    continue;
                }
            }

            columnsList.add(ColumnsDTO.builder()
                    .title(modelPartViewDto.getPartName() + "(" + modelPartViewDto.getPartCode() + ")")
                    .dataIndex(modelPartViewDto.getPartCode() + modelPartViewDto.getId())
                    .build());
        }
        return DynamicTableTitleVo.builder().tableConfig(vo).build();
    }

    @Override
    public DynamicTableTitleVo queryDetailTableTitle(DeliveryStatisticDetailQueryVo queryVo) {
        List<ColumnsDTO> columnsList = new ArrayList<>();
        TableConfigDTO vo = TableConfigDTO.builder()
                .isHideOperation(true)
                .isHidePagination(true)
                .rowKey(queryVo.getModelId())
                .columns(columnsList)
                .build();
        columnsList.add(ColumnsDTO.builder().title("拉布机").dataIndex("spreaderName").build());
        columnsList.add(ColumnsDTO.builder().title("款号").dataIndex("modelCode").build());
        columnsList.add(ColumnsDTO.builder().title("货号").dataIndex("articleNo").build());
        columnsList.add(ColumnsDTO.builder().title("尺码").dataIndex("measures").build());
        columnsList.add(ColumnsDTO.builder().title("顺序号").dataIndex("serialNumber").build());
        columnsList.add(ColumnsDTO.builder().title("顺序号件数").dataIndex("totalQuality").build());
        columnsList.add(ColumnsDTO.builder().title("已裁剪配套数量").dataIndex("quality").build());
        List<ModelPartViewDto> modelPartViewDtoList = modelPartClient.queryList(ModelPartQueryDto.builder()
                .modelId(queryVo.getModelId())
                .build());
        for (ModelPartViewDto modelPartViewDto : modelPartViewDtoList) {
            columnsList.add(ColumnsDTO.builder()
                    .title(modelPartViewDto.getPartName() + "(" + modelPartViewDto.getPartCode() + ")")
                    .dataIndex(modelPartViewDto.getPartCode() + modelPartViewDto.getId())
                    .build());
        }
        return DynamicTableTitleVo.builder().tableConfig(vo).build();
    }


    @Override
    public void exportByCJ(DeliveryStatisticDetailQueryVo queryVo, HttpServletResponse response) {
        List<List<String>> headList = new ArrayList<>();
        headList.add(Arrays.asList("拉布机"));
        headList.add(Arrays.asList("款号"));
        headList.add(Arrays.asList("货号"));
        headList.add(Arrays.asList("尺码"));
        headList.add(Arrays.asList("顺序号"));
        headList.add(Arrays.asList("顺序号件数"));
        headList.add(Arrays.asList("已裁剪配套数量"));
        List<ModelPartViewDto> modelPartViewDtoList = modelPartClient.queryList(ModelPartQueryDto.builder()
                .modelId(queryVo.getModelId())
                .build());
        for (ModelPartViewDto modelPartViewDto : modelPartViewDtoList) {
            headList.add(Arrays.asList(modelPartViewDto.getPartName() + "(" + modelPartViewDto.getPartCode() + ")"));
        }


        LambdaQueryWrapper<MatingStatisticDetail> wrapper = new LambdaQueryWrapper<MatingStatisticDetail>()
                .eq(MatingStatisticDetail::getModelId, queryVo.getModelId())
                .eq(MatingStatisticDetail::getWorkshopCode, WorkshopCodeEnum.CJ.getCode())
                .orderByAsc(MatingStatisticDetail::getNextId);
        if (CommonStringUtils.isNotEmpty(queryVo.getArticleNo())) {
            wrapper = wrapper.eq(MatingStatisticDetail::getArticleNo, queryVo.getArticleNo());
        }
        if (queryVo.getNextId() != null) {
            wrapper = wrapper.eq(MatingStatisticDetail::getNextId, queryVo.getNextId());
        }

        //过滤不参与计算的配套
        MatingStatisticPartOperateQueryDto operateQueryDto = MatingStatisticPartOperateQueryDto.builder().eqModelId(queryVo.getModelId()).build();
        operateQueryDto.setUseStatus(BooleanEnum.YES.getCode().intValue());
        List<MatingStatisticPartOperate> statisticPartOperates = matingStatisticPartOperateBiz.queryList(operateQueryDto);
        if (CollUtil.isNotEmpty(statisticPartOperates)){
            List<String> modelPartIdList = statisticPartOperates.stream().map(MatingStatisticPartOperate::getModelPartId).distinct().toList();
            wrapper.notIn(MatingStatisticDetail::getModelPartId,modelPartIdList);
        }

        List<MatingStatisticDetail> list = matingStatisticDetailBiz.list(wrapper);

        List<List<String>> reList = new ArrayList<>();
        //跟据顺序号分组
        for (List<MatingStatisticDetail> value : list.stream().collect(Collectors
                .groupingBy(s -> s.getNextId(), LinkedHashMap::new, Collectors.toList())).values()) {
            MatingStatisticDetail fire = value.get(0);
            List<String> re = new ArrayList<>();
            reList.add(re);
            re.add("拉布机1");
            re.add(fire.getModelCode());
            re.add(fire.getArticleNo());
            re.add(fire.getMeasures());
            re.add(fire.getNextId().toString());
            re.add(fire.getTotalQuality().toString());
            //已裁剪配套数量
            int min = value.stream().mapToInt(s -> s.getNumber()).min().orElse(0);
            re.add(min + "件");
            for (ModelPartViewDto modelPartViewDto : modelPartViewDtoList) {
                value.stream().filter(s -> s.getModelPartId().equals(modelPartViewDto.getId())).findFirst().ifPresent(s -> {
                    re.add(s.getNumber() + "件");
                });
            }
        }
        ExcelUtil.dynamicHeadWrite(headList, reList, "裁剪报表", response);
    }

    @Override
    public List<Object> queryDetailByWorkshopCode(DeliveryStatisticDetailQueryVo queryVo) {
        LambdaQueryWrapper<MatingStatisticDetail> wrapper = new LambdaQueryWrapper<MatingStatisticDetail>()
                .eq(MatingStatisticDetail::getModelId, queryVo.getModelId())
                .eq(MatingStatisticDetail::getWorkshopCode, queryVo.getWorkshopCode())
                .orderByAsc(MatingStatisticDetail::getNextId);
        WorkshopCodeParamMap result = getWorkshopCodeParamMap(queryVo, wrapper);
        if (result == null) {
            return null;
        }

        List<Object> reList = new ArrayList<>();

        //合计对象
        Map<String, Object> totalMap = new LinkedHashMap<>();
        totalMap.put("spreaderName","合并");
        ObjectNode jsonNodes = JsonUtils.createJson();
        jsonNodes.put("colSpan",6);
        totalMap.put("spreaderName_cellConfig",jsonNodes);

        //跟据顺序号分组
        for (List<MatingStatisticDetail> value : result.list().stream().collect(Collectors
                .groupingBy(MatingStatisticDetail::getNextId, LinkedHashMap::new, Collectors.toList())).values()) {
            MatingStatisticDetail fire = value.get(0);
            Map<String, String> map = new HashMap<String, String>();
            reList.add(map);
            //拉布机
            String spreaderName = "";
            if (CollUtil.isNotEmpty(result.fromIdAndSpreaderNameMap())){
                spreaderName = result.fromIdAndSpreaderNameMap().get(fire.getInstructFormId());
            }
            map.put("spreaderName", spreaderName != null ? spreaderName : "");
            //款号
            map.put("modelCode", fire.getModelCode());
            //货号
            map.put("articleNo", fire.getArticleNo());
            //尺码
            map.put("measures", fire.getMeasures());
            //顺序号
            map.put("serialNumber", fire.getNextId().toString());
            //顺序号件数
            map.put("totalQuality", fire.getTotalQuality().toString());
            //已裁剪配套数量
            int min = value.stream().mapToInt(MatingStatisticDetail::getNumber).min().orElse(0);
            map.put("quality", min + "件");

            //最下面一行数据->合计数量统计
            Object qualityNumObj = totalMap.get("quality");
            if(ObjectUtil.isNotEmpty(qualityNumObj)){
                int qualityNum = Integer.parseInt(qualityNumObj.toString());
                int totalQualityNum = min + qualityNum;
                totalMap.put("quality", totalQualityNum);
            }else {
                totalMap.put("quality", min);
            }

            for (MatingStatisticDetail data : value) {
                map.put(data.getPartCode() + data.getModelPartId(), data.getNumber() + "件");

                //合计数量统计
                Object numObj = totalMap.get(data.getPartCode() + data.getModelPartId());
                if(ObjectUtil.isNotEmpty(numObj)){
                    int num = Integer.parseInt(numObj.toString());
                    int totalNum = data.getNumber() + num;
                    totalMap.put(data.getPartCode() + data.getModelPartId(), totalNum);
                }else {
                    totalMap.put(data.getPartCode() + data.getModelPartId(), data.getNumber());
                }
            }
        }

        //合计数量
        reList.add(totalMap);

        return reList;
    }

    private WorkshopCodeParamMap getWorkshopCodeParamMap(DeliveryStatisticDetailQueryVo queryVo, LambdaQueryWrapper<MatingStatisticDetail> wrapper) {
        //货号
        if (CommonStringUtils.isNotEmpty(queryVo.getArticleNo())) {
            wrapper = wrapper.eq(MatingStatisticDetail::getArticleNo, queryVo.getArticleNo());
        }
        //尺码
        if (StrUtil.isNotBlank(queryVo.getMeasures())){
            wrapper = wrapper.eq(MatingStatisticDetail::getMeasures, queryVo.getMeasures());
        }
        if (queryVo.getNextId() != null) {
            wrapper = wrapper.eq(MatingStatisticDetail::getNextId, queryVo.getNextId());
        } else {
            wrapper = wrapper.gt(MatingStatisticDetail::getNextId, (queryVo.getIndex() - 1) * queryVo.getSize())
                    .le(MatingStatisticDetail::getNextId, queryVo.getIndex() * queryVo.getSize());
        }
        //拉布机
        Map<String, String> fromIdAndSpreaderNameMap = new HashMap<>();
        if (CommonStringUtils.isNotEmpty(queryVo.getSpreaderCode())){
            List<CropInstructFormViewDto> instructFormViewDtos = cropInstructFormClient.queryList(CropInstructFormQueryDto.builder().eqModelId(queryVo.getModelId()).spreaderId(queryVo.getSpreaderCode()).build());
            if (CollUtil.isEmpty(instructFormViewDtos)){
                return null;
            }

            List<String> cropInstructFormViewDtoIdList = instructFormViewDtos.stream().map(CropInstructFormViewDto::getId).toList();
            wrapper = wrapper.in(MatingStatisticDetail::getInstructFormId, cropInstructFormViewDtoIdList);

            fromIdAndSpreaderNameMap = instructFormViewDtos.stream().collect(Collectors.toMap(CropInstructFormViewDto::getId, CropInstructFormViewDto::getSpreaderName));
        }

        //过滤不参与计算的配套
        MatingStatisticPartOperateQueryDto operateQueryDto = MatingStatisticPartOperateQueryDto.builder().eqModelId(queryVo.getModelId()).build();
        operateQueryDto.setUseStatus(BooleanEnum.YES.getCode().intValue());
        List<MatingStatisticPartOperate> statisticPartOperates = matingStatisticPartOperateBiz.queryList(operateQueryDto);
        if (CollUtil.isNotEmpty(statisticPartOperates)){
            List<String> modelPartIdList = statisticPartOperates.stream().map(MatingStatisticPartOperate::getModelPartId).distinct().toList();
            wrapper.notIn(MatingStatisticDetail::getModelPartId,modelPartIdList);
        }

        List<MatingStatisticDetail> list = matingStatisticDetailBiz.list(wrapper);
        if (CollUtil.isNotEmpty(list)){
            //没有拉布机映射关系
            if (CollUtil.isEmpty(fromIdAndSpreaderNameMap)){
                List<String> instructFormId = list.stream().map(MatingStatisticDetail::getInstructFormId).toList();

                List<CropInstructFormViewDto> instructFormViewDtos = cropInstructFormClient.queryList(CropInstructFormQueryDto.builder().idList(instructFormId).build());
                if (CollUtil.isNotEmpty(instructFormViewDtos)){
                    fromIdAndSpreaderNameMap = instructFormViewDtos.stream().collect(Collectors.toMap(CropInstructFormViewDto::getId, CropInstructFormViewDto::getSpreaderName));
                }
            }
        }
        WorkshopCodeParamMap result = new WorkshopCodeParamMap(fromIdAndSpreaderNameMap, list);
        return result;
    }

    private record WorkshopCodeParamMap(Map<String, String> fromIdAndSpreaderNameMap, List<MatingStatisticDetail> list) {
    }


}
