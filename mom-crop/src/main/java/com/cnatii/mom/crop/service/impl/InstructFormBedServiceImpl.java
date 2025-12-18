package com.cnatii.mom.crop.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.InstructFormBedAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructFormBedNumAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructFormPrintAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormBedModifyDto;
import com.cnatii.mom.common.crop.dto.query.*;
import com.cnatii.mom.common.enums.crop.CropPrintType;
import com.cnatii.mom.common.enums.crop.CropStatus;
import com.cnatii.mom.common.enums.crop.SpreaderStatus;
import com.cnatii.mom.common.enums.crop.TicketPrintStatus;
import com.cnatii.mom.common.enums.product.InstructCropWorkshopType;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.product.dto.view.other.CommonSelectDto;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.controller.InstructSpreaderDetailClothController;
import com.cnatii.mom.crop.dao.InstructFormBedDao;
import com.cnatii.mom.crop.entity.*;
import com.cnatii.mom.crop.mapper.InstructFormBedMapper;
import com.cnatii.mom.crop.service.InstructFormBedService;
import com.cnatii.mom.crop.vo.input.InstructFormBedPutVo;
import com.cnatii.mom.crop.vo.output.Column;
import com.cnatii.mom.crop.vo.output.CropHeader;
import com.cnatii.mom.crop.vo.output.InstructFormBedGetNewVo;
import com.cnatii.mom.crop.vo.query.InstructFormBedQueryVo;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Array;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁剪任务床次唛架 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Service
@AllArgsConstructor
public class InstructFormBedServiceImpl implements InstructFormBedService {


    private InstructFormMarkerPropBiz instructFormMarkerPropBiz;
    private InstructFormBedBiz instructFormBedBiz;
    private InstructFormBedNumBiz instructFormBedNumBiz;
    private InstructSpreaderDetailBiz instructSpreaderDetailBiz;
    private InstructSpreaderDetailClothBiz instructSpreaderDetailClothBiz;
    private InstructFormPrintBiz instructFormPrintBiz;

    @Resource
    private ProductModelPartClient productModelPartClient;
    @Resource
    private MarkerPropBedClient markerPropBedClient;
    @Resource
    private MarkerPropBedNumClient markerPropBedNumClient;
    @Resource
    private ReportRecordClient reportRecordClient;
    @Resource
    private ReportRecordCropClient reportRecordCropClient;
    @Resource
    private SupermarketBiz supermarketBiz;
    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;
    @Qualifier("com.cnatii.mom.common.product.client.ProductModelBomClient")
    @Autowired
    private ProductModelBomClient productModelBomClient;

    @Resource
    private MarkerPropArticleNoMergeClient markerPropArticleNoMergeClient;

    /**
     * 获取菲票床次打印计划数据
     * @param formBedQueryDto
     * @return
     */
    @Override
    public InstructFormBedGetNewVo queryBedNumPrint(InstructFormBedQueryDto formBedQueryDto) {
        //校验床次+ 裁剪任务主键
        if (StrUtil.isBlank(formBedQueryDto.getCropInstructFormMarkerPropId()) && formBedQueryDto.getMarkerBedNum() == null){
            throw new ServiceException("裁剪任务主键:id 或 床次:markerBedNum必填");
        }
        //查询任务床次数据
        InstructFormBed instructFormBed = instructFormBedBiz.queryByModel(formBedQueryDto);
        if (instructFormBed == null || instructFormBed.getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue().byteValue())){
            throw new ServiceException("对应参数查询不到已拉布的床次数据");
        }

        //查询任务
        InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(instructFormBed.getCropInstructFormMarkerPropId());


        //查询床次
        InstructSpreaderDetail spreaderDetail = instructSpreaderDetailBiz.queryByModel(InstructSpreaderDetailQueryDto.builder()
                .cropInstructFormMarkerPropId(instructFormBed.getCropInstructFormMarkerPropId())
                .cropInstructFormBedId(instructFormBed.getId()).build());
        if (spreaderDetail == null){
            throw new ServiceException("查询不到拉布详情数据");
        }
        //转换
        InstructFormBedGetNewVo instructFormBedGetNewVo = BeanUtil.copyProperties(instructFormBed, InstructFormBedGetNewVo.class);

        List<CropHeader> cropHeaders = new ArrayList<>();
        //床次明细组装
        JSONObject bedNumJSON = new JSONObject();
        bedNumJSON.put("key", instructFormBed.getId());
        bedNumJSON.put("plannedStorey", instructFormBed.getPlannedStorey());
        CropHeader cropHeader = new CropHeader();
        cropHeader.setTitle("计划层数");
        cropHeader.setDataIndex("plannedStorey");
        cropHeader.setReadonly(Boolean.TRUE);
        cropHeaders.add(cropHeader);

        cropHeader = new CropHeader();
        bedNumJSON.put("spreaderTorey", instructFormBed.getSpreaderTorey());
        cropHeader.setTitle("实际层数");
        cropHeader.setDataIndex("spreaderTorey");
        cropHeader.setReadonly(Boolean.TRUE);
        cropHeaders.add(cropHeader);

        cropHeader = new CropHeader();
        bedNumJSON.put("plannedUsedMarker", spreaderDetail.getPlannedUsedMarker());
        cropHeader.setTitle("计划码数");
        cropHeader.setDataIndex("plannedUsedMarker");
        cropHeader.setReadonly(Boolean.TRUE);
        cropHeaders.add(cropHeader);

        cropHeader = new CropHeader();
        bedNumJSON.put("usedMarker", spreaderDetail.getUsedMarker());
        cropHeader.setTitle("实际码数");
        cropHeader.setDataIndex("usedMarker");
        cropHeader.setReadonly(Boolean.TRUE);
        cropHeaders.add(cropHeader);

        cropHeader = new CropHeader();
        bedNumJSON.put("clothHeadNum", spreaderDetail.getClothHeadNum());
        cropHeader.setTitle("布头数量");
        cropHeader.setDataIndex("clothHeadNum");
        cropHeader.setReadonly(Boolean.TRUE);
        cropHeaders.add(cropHeader);

        cropHeader = new CropHeader();
        bedNumJSON.put("underdistributionNum", spreaderDetail.getUnderdistributionNum());
        cropHeader.setTitle("短码数量");
        cropHeader.setDataIndex("underdistributionNum");
        cropHeader.setReadonly(Boolean.TRUE);
        cropHeaders.add(cropHeader);


        cropHeader = new CropHeader();
        bedNumJSON.put("printMemo", spreaderDetail.getPrintMemo());
        cropHeader.setTitle("菲票备注");
        cropHeader.setDataIndex("printMemo");
        cropHeader.setReadonly(Boolean.TRUE);
        cropHeaders.add(cropHeader);

        //查询床次明细唛架保存数据
        List<InstructFormBedNum> instructFormBedNums = instructFormBedNumBiz.queryList(InstructFormBedNumQueryDto.builder().cropInstructFormBedId(instructFormBed.getId()).build());
        instructFormBedNums.forEach(f -> {
            bedNumJSON.put(f.getMeasures(), f.getSizeMarker());

            //尺码表头
            CropHeader sizeCropHeader = new CropHeader();
            sizeCropHeader.setTitle(f.getMeasures());
            sizeCropHeader.setDataIndex(f.getMeasures());
            cropHeaders.add(sizeCropHeader);
        });
        instructFormBedGetNewVo.setCropHeaders(cropHeaders);
        instructFormBedGetNewVo.setBedNumJSON(bedNumJSON);



        //床次顺序号设置优化
        if (instructFormBedGetNewVo.getMaxNextId() != null) {
            instructFormBedGetNewVo.setNumberSettingType(BooleanEnum.NO.getCode().intValue());
            instructFormBedGetNewVo.setMaxNextId(instructFormBedGetNewVo.getMaxNextId());
        } else {
            instructFormBedGetNewVo.setNumberSettingType(BooleanEnum.YES.getCode().intValue());
            instructFormBedGetNewVo.setMaxNextId(null);
        }

        //查寻是否有菲票，设置修改状态
        //校验菲票是否生成(已生成菲票不可更新)
        long count = instructFormPrintBiz.count(new QueryWrapper<InstructFormPrint>().select("id").eq("crop_instruct_form_bed_id", instructFormBed.getId()));
        if (count > 0){
            instructFormBedGetNewVo.setTicketPrintExistStatus(Boolean.TRUE);
        }else {
            instructFormBedGetNewVo.setTicketPrintExistStatus(Boolean.FALSE);
        }


        //查询裁片部位说明
        List<String> partCodeList = new ArrayList<>();
        partCodeList.add(instructFormBed.getPartCode());
        if (StrUtil.isNotBlank(instructFormBed.getPartCodeMemo())){
            List<String> otherPartCodeList = Arrays.stream(instructFormBed.getPartCodeMemo().split("/")).toList();
            partCodeList.addAll(otherPartCodeList);
        }
        List<ModelPartViewDto> modelPartViewDtos = productModelPartClient.queryList(ModelPartQueryDto.builder().partCodeList(partCodeList).modelId(instructFormBed.getModelId()).build());
        if (CollUtil.isNotEmpty(modelPartViewDtos)){

            modelPartViewDtos = modelPartViewDtos.stream().filter(f -> StrUtil.isBlank(f.getArticleNo()) || instructFormBed.getArticleNo().contains(f.getArticleNo())).toList();
            if (CollUtil.isNotEmpty(modelPartViewDtos)){
                String minPartName = modelPartViewDtos.stream().filter(ModelPartViewDto::getMinGeneratePrintStatus).map(ModelPartViewDto::getPartName).distinct().collect(Collectors.joining("、"));
                String maxPartName = modelPartViewDtos.stream().filter(ModelPartViewDto::getMaxGeneratePrintStatus).map(ModelPartViewDto::getPartName).distinct().collect(Collectors.joining("、"));
                instructFormBedGetNewVo.setPartNameList(List.of("大包菲-"+maxPartName,"小包菲-"+minPartName));
            }
        }


        //更新菲票顺序号允许状态
        instructFormBedGetNewVo.setUpdateNextIdStatus(Boolean.FALSE);
        if (!instructFormBed.getNextIdStartStatus()){
            MarkerPropArticleNoMergeViewDto mergeViewDto = markerPropArticleNoMergeClient.queryOneModel(MarkerPropArticleNoMergeQueryDto.builder()
                    .productInstructCropId(instructFormBed.getProductInstructCropId())
                    .articleNo(markerProp.getArticleNo()).build());
            //床次顺序号关闭，且该货号是户外车间
            if (mergeViewDto != null && mergeViewDto.getWorkshopType().equals(InstructCropWorkshopType.OUTDOORS.getCode())){
                instructFormBedGetNewVo.setUpdateNextIdStatus(Boolean.TRUE);
            }
        }


        return instructFormBedGetNewVo;
    }

    /**
     * 更新菲票床次打印计划数据
     * @param bedNumJSON
     * @return
     */
    @Override
    public Boolean updateBedNumPrint(JSONObject bedNumJSON) {

        //编辑床次数据
//        InstructFormBedModifyDto formBedModifyDto = BeanUtil.copyProperties(putInstructFormBedVo, InstructFormBedModifyDto.class);

        String cropInstructFormBedId = bedNumJSON.getString("cropInstructFormBedId");
        if (StrUtil.isBlank(cropInstructFormBedId)){
            throw new ServiceException("裁剪床次主键必填");
        }

        //查询床次
        InstructFormBed instructFormBed = instructFormBedBiz.queryById(cropInstructFormBedId);
        if (instructFormBed == null){
            throw new ServiceException("床次主键查询不到数据");
        }

        //编辑床次明细数据
        List<InstructFormBedNum> instructFormBedNums = instructFormBedNumBiz.queryList(InstructFormBedNumQueryDto.builder().cropInstructFormBedId(cropInstructFormBedId).build());
        //唛架数据
//        JSONObject bedNumJSON = putInstructFormBedVo.getBedNumJSON();

        //校验菲票是否生成(已生成菲票不可更新)
        long count = instructFormPrintBiz.count(new QueryWrapper<InstructFormPrint>().select("id").eq("crop_instruct_form_bed_id", instructFormBed.getId()));
        if (count > 0){
            throw new ServiceException("已生成菲票不可更新拉布唛架数据");
        }

        List<InstructFormBedNum> bedNumArrayList = new ArrayList<>();
        instructFormBedNums.forEach(f -> {
            //更新床次明细
            InstructFormBedNum formBedNum = InstructFormBedNum.builder().id(f.getId()).build();
            bedNumArrayList.add(formBedNum);

            Integer numJSONInteger = bedNumJSON.getInteger(f.getMeasures());
            if (numJSONInteger == null || numJSONInteger == 0){
                formBedNum.setSizeMarker(0);
            }else {
                formBedNum.setSizeMarker(numJSONInteger);
            }
        });
        return instructFormBedNumBiz.updateBatchById(bedNumArrayList);
    }

    /**
     * 更新菲票床次数据(规则)
     * @param putInstructFormBedVo
     * @return
     */
    @Override
    public Boolean updateBed(InstructFormBedPutVo putInstructFormBedVo) {

        if (StrUtil.isBlank(putInstructFormBedVo.getId())) {
            throw new ServiceException("床次主键为空");
        }
        InstructFormBed instructFormBed = instructFormBedBiz.queryById(putInstructFormBedVo.getId());
        if (instructFormBed == null) {
            throw new ServiceException("床次主键查询不到床次数据");
        }
        //校验菲票是否生成(已生成菲票不可更新)
        long count = instructFormPrintBiz.count(new QueryWrapper<InstructFormPrint>().select("id").eq("crop_instruct_form_bed_id", putInstructFormBedVo.getId()));
        if (count > 0){
            throw new ServiceException("已生成菲票不可更新");
        }

        //更新床次规则设置
        UpdateWrapper<InstructFormBed> bedUpdateWrapper = new UpdateWrapper<>();
        handleBedUpdateWrapper(putInstructFormBedVo, bedUpdateWrapper, instructFormBed);

        //更新数据
        return instructFormBedBiz.update(bedUpdateWrapper);
    }

    private void handleBedUpdateWrapper(InstructFormBedPutVo putInstructFormBedVo, UpdateWrapper<InstructFormBed> bedUpdateWrapper, InstructFormBed instructFormBed) {
        bedUpdateWrapper.eq("id", putInstructFormBedVo.getId());
        bedUpdateWrapper.set("next_id_start_status", putInstructFormBedVo.getNextIdStartStatus());

        //暂时注释，后续有一个尺码合并卷包数量设置
        bedUpdateWrapper.set("measures_merge_status", putInstructFormBedVo.getMeasuresMergeStatus());
//        if (putInstructFormBedVo.getMeasuresMergeStatus() ){
//            if (putInstructFormBedVo.getMergeMaxStorey() == null){
//                throw new ServiceException("尺码合并最大层数必填");
//            }
////            if (putInstructFormBedVo.getMergeMaxStorey() > instructFormBed.getSpreaderTorey()){
////                throw new ServiceException("尺码合并层数不可大于实际层数");
////            }
//
//            bedUpdateWrapper.set("merge_max_storey", putInstructFormBedVo.getMergeMaxStorey());
//
//            //如果传过来的是默认层数1，则取卷包层数汇总
//            List<InstructSpreaderDetailCloth> spreaderDetailCloths = instructSpreaderDetailClothBiz.queryList(InstructSpreaderDetailClothQueryDto.builder().cropInstructFormBedId(instructFormBed.getId()).build());
//            if (CollUtil.isNotEmpty(spreaderDetailCloths) && putInstructFormBedVo.getMergeMaxStorey() == 1){
//                int storeySum = spreaderDetailCloths.stream().mapToInt(InstructSpreaderDetailCloth::getClothSpreaderStorey).sum();
//                bedUpdateWrapper.set("merge_max_storey", storeySum);
//            }
//
//        }

        if (!putInstructFormBedVo.getMeasuresMergeStatus()){
            bedUpdateWrapper.set("merge_max_storey", null);
        }
        bedUpdateWrapper.set("bianhao_continuous", putInstructFormBedVo.getBianhaoContinuous());


        //顺序号设置
        Integer numberSettingType = putInstructFormBedVo.getNumberSettingType();
        Integer maxNextId = null;
        if (numberSettingType != null &&  numberSettingType.equals(BooleanEnum.NO.getCode().intValue())) {
            if (putInstructFormBedVo.getMaxNextId() == null) {
                throw new ServiceException("自定义顺序号必填");
            }
            maxNextId = putInstructFormBedVo.getMaxNextId();
            //如果是自定义设置顺序号，需要该设置顺序号是否和历史有重叠

            //倒序排序查询一条数据出来
            InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto.builder()
                    //对应任务下的数据
//                    .cropInstructFormMarkerPropId(instructFormBed.getCropInstructFormMarkerPropId())
                    .partCode(instructFormBed.getPartCode())
                    //以下是有索引的
                    .modelId(instructFormBed.getModelId())
                    .articleNo(instructFormBed.getArticleNo())
                    //有顺序号的数据
                    .isNotNextId(Boolean.TRUE)
                    .build();
            //顺序号倒序排序(取最新的)
            printQueryDto.setSortColumn("-nextId");
            //查询改任务下，有顺序号的菲票(取其中布种，防止查询大量的数据)
            InstructFormPrint instructFormPrint = instructFormPrintBiz.queryByModel(printQueryDto);
            //校验已经存在的顺序号是否和现在的有重叠
            if (instructFormPrint != null && instructFormPrint.getNextId() >=  maxNextId ){
                throw new ServiceException("自定义顺序号不能比历史的顺序号小,历史顺序号:"+instructFormPrint.getNextId());
            }


        }
        bedUpdateWrapper.set("max_next_id", maxNextId);
    }

    /**
     * 生成菲票接口(按照任务主键+床次生成)
     * @param formBedModifyDto
     * @return
     */
    @Override
    public Boolean createBedPrint(InstructFormBedModifyDto formBedModifyDto) {

        //校验床次+ 裁剪任务主键
        if (StrUtil.isBlank(formBedModifyDto.getCropInstructFormMarkerPropId()) && formBedModifyDto.getMarkerBedNum() == null){
            throw new ServiceException("裁剪任务主键:id 或 床次:markerBedNum必填");
        }
        //查询任务床次数据
        InstructFormBed instructFormBed = instructFormBedBiz
                .queryByModel(InstructFormBedQueryDto.builder()
                        .cropInstructFormMarkerPropId(formBedModifyDto.getCropInstructFormMarkerPropId())
                        .markerBedNum(formBedModifyDto.getMarkerBedNum())
                        .build());
        if (instructFormBed == null){
            throw new ServiceException("查询不到可生成菲票的床次");
        }
        if (!instructFormBed.getSpreaderStatus().equals(SpreaderStatus.ONSPREADER.getValue().byteValue())){
            throw new ServiceException("未完工不可生成菲票");
        }

        //查询是否生成过菲票
        QueryWrapper<InstructFormPrint> bedQueryWrapper = new QueryWrapper<>();
        bedQueryWrapper.eq("crop_instruct_form_bed_id", instructFormBed.getId());
        bedQueryWrapper.select("id");
        long printCount = instructFormPrintBiz.count(bedQueryWrapper);
        if (printCount > 0){
            throw new ServiceException("已生成菲票不可再次生成");
        }

        //查询床次明细数据
        List<InstructFormBedNum> instructFormBedNums = instructFormBedNumBiz.queryList(InstructFormBedNumQueryDto.builder().cropInstructFormBedId(instructFormBed.getId()).build());
        if (CollUtil.isEmpty(instructFormBedNums)){
            throw new ServiceException("查询不到唛架床次明细数据");
        }
        //查询床次
        InstructSpreaderDetail spreaderDetail = instructSpreaderDetailBiz.queryByModel(InstructSpreaderDetailQueryDto.builder()
                .cropInstructFormMarkerPropId(instructFormBed.getCropInstructFormMarkerPropId())
                .cropInstructFormBedId(instructFormBed.getId()).build());
        if (spreaderDetail == null){
            throw new ServiceException("查询不到拉布详情数据");
        }
        //查询卷包床次
        InstructSpreaderDetailClothQueryDto detailClothQueryDto = InstructSpreaderDetailClothQueryDto.builder().cropInstructFormBedId(instructFormBed.getId()).build();
        detailClothQueryDto.setSortColumn("+rollsNumber");
        List<InstructSpreaderDetailCloth> spreaderDetailCloths = instructSpreaderDetailClothBiz.queryList(detailClothQueryDto);
        if (CollUtil.isEmpty(spreaderDetailCloths)){
            throw new ServiceException("查询不到卷包明细数据,不可生成菲票");
        }

        //查询需要打印的菲票裁片(合裁的裁片需要查询出来)
        List<String> partCodeList = new ArrayList<>();
        partCodeList.add(instructFormBed.getPartCode());
        if (StrUtil.isNotBlank(instructFormBed.getPartCodeMemo())){
            List<String> otherPartCodeList = Arrays.stream(instructFormBed.getPartCodeMemo().split("/")).toList();
            partCodeList.addAll(otherPartCodeList);
        }
        List<ModelPartViewDto> modelPartViewDtos = productModelPartClient
                .queryList(ModelPartQueryDto.builder()
//                        .generatePrintStatus(Boolean.TRUE)
                        .modelId(instructFormBed.getModelId())
//                        .partCode(instructFormBed.getPartCode())
                        .partCodeList(partCodeList)
                        .build());
        if (CollUtil.isEmpty(modelPartViewDtos)){
            throw new ServiceException("查询不到裁片");
        }

        modelPartViewDtos = modelPartViewDtos.stream().filter(f -> StrUtil.isBlank(f.getArticleNo()) || instructFormBed.getArticleNo().contains(f.getArticleNo())).toList();
        if (CollUtil.isEmpty(modelPartViewDtos)){
            throw new ServiceException("对应款:"+instructFormBed.getArticleNo() + ",未设置打印菲票裁片");
        }

        //根据裁片分组()
//        Map<String, List<ModelPartViewDto>> articlePartGroup = modelPartViewDtos.stream().peek(m -> m.setArticleNo(StrUtil.isBlank(m.getArticleNo()) ? "" : m.getArticleNo())).collect(Collectors.groupingBy(ModelPartViewDto::getArticleNo));

        modelPartViewDtos = modelPartViewDtos.stream().filter(f -> f.getMaxGeneratePrintStatus() || f.getMinGeneratePrintStatus()).toList();
        if (CollUtil.isEmpty(modelPartViewDtos)){
            throw new ServiceException("对应款:"+instructFormBed.getModelCode() + ",对应布种:"+instructFormBed.getPartCode() + ",未设置打印菲票裁片");
        }

        //查询裁剪任务
        InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(formBedModifyDto.getCropInstructFormMarkerPropId());


        //查询菲票颜色(合裁颜色特殊，需要单独查询(会涉及到多色拆分，所以这里的颜色只能重新查一边))
        List<ModelColourGroupViewDto> colourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder()
                .modelId(instructFormBed.getModelId())
                .oldArticleNoList(Arrays.stream(instructFormBed.getArticleNo().split("/")).toList()).build());
        String color = colourGroupViewDtos.stream().map(ModelColourGroupViewDto::getColourDetails).distinct().collect(Collectors.joining("/"));

        //查询bom颜色
        Map<String, String> articleNoItemColorMap = new HashMap<>();
        ModelBomQueryDto mb = ModelBomQueryDto.builder().modelId(markerProp.getModelId())
                .articleNoList(Arrays.stream(instructFormBed.getArticleNo().split("/")).toList())
                .eqPartCode(markerProp.getPartCode())
                .eqMaterialCode(markerProp.getMaterialCode()).build();
        List<ModelBomViewDto> modelBomViewDtoList = productModelBomClient.queryList(mb);
        if (CollUtil.isNotEmpty(modelBomViewDtoList)){
            articleNoItemColorMap.putAll(modelBomViewDtoList.stream().collect(Collectors.toMap(ModelBomViewDto::getArticleNo, ModelBomViewDto::getItemColour)));
        }
        //菲票设置规则
        //顺序号设置
        //起始顺序号由1 开始
        int startNextId = getStartNextId(instructFormBed);
        AtomicInteger nextIdAtomic = new AtomicInteger(startNextId);
//        //尺码设置
//        AtomicInteger sizeNumberAtomic = new AtomicInteger(0);


        //菲票公共设置
        InstructFormPrintAddDto printAddDto = InstructFormPrintAddDto
                .builder()
                .cropInstructFormMarkerPropId(instructFormBed.getCropInstructFormMarkerPropId())
                .productInstructCropId(instructFormBed.getProductInstructCropId())
                .cropInstructFormBedId(instructFormBed.getId())
                //床次
                .bedNumber(instructFormBed.getMarkerBedNum())
                //颜色
                .articleNo(instructFormBed.getArticleNo())
                .color(color)
//                .color(markerProp.getColourDetails())
                //bom物料颜色
//                .itemColour(itemColour)
                .itemColour(markerProp.getItemColour())
                //款号
                .modelId(markerProp.getModelId())
                .modelCode(markerProp.getModelCode())
                //布种
                .partCode(markerProp.getPartCode())
                .flowingIdJoint(markerProp.getFlowingId().toString())
                //备注
                .printMemo(spreaderDetail.getPrintMemo())
                //国家
                .country(markerProp.getCountryName())
                .countryIdJoint(markerProp.getCountryId())
                .countryCodeJoint(markerProp.getCountryCode())

                //拉布明细id
                .spreaderDetailId(spreaderDetail.getId())
                .suitModelCode(markerProp.getSuitModelCode())
                .suit(markerProp.getSuit())
                .build();


        //菲票新增
        List<InstructFormPrintAddDto> printAddDtos = new ArrayList<>();
        //菲票逻辑处理
        handlePrintListAdd(instructFormBedNums, instructFormBed, nextIdAtomic,
                modelPartViewDtos, printAddDto, spreaderDetailCloths,
                markerProp, printAddDtos,articleNoItemColorMap);

        //新增裁片数据
        return instructFormPrintBiz.batchPrintAdd(printAddDtos);
    }

    private  void handlePrintListAdd(List<InstructFormBedNum> instructFormBedNums,
                                           InstructFormBed instructFormBed, AtomicInteger nextIdAtomic,
                                           List<ModelPartViewDto> modelPartViewDtos, InstructFormPrintAddDto printAddDto,
                                           List<InstructSpreaderDetailCloth> spreaderDetailCloths, InstructFormMarkerProp markerProp,
                                           List<InstructFormPrintAddDto> printAddDtos,Map<String, String> articleNoItemColorMap) {

        //如果编号连续，查询历史所有支持编号连续的床次
        Map<String, Integer> modelPartIdAndMaxNumMap = new HashMap<>();
        if (instructFormBed.getBianhaoContinuous()){

            InstructFormBedQueryDto formBedQueryDto = InstructFormBedQueryDto.builder()
                    .bianhaoContinuous(true)
                    .articleNo(instructFormBed.getArticleNo())
                    .modelId(instructFormBed.getModelId())
                    .partCode(instructFormBed.getPartCode())
                    .build();
            List<InstructFormBed> instructFormBeds = instructFormBedBiz.queryList(formBedQueryDto);

            if (CollUtil.isNotEmpty(instructFormBeds)){
                //查询历史菲票最大编号数量
                List<String> selectColumn = List.of("model_part_id", "sum(number) AS number");
                List<String> groupColumn = List.of("model_part_id");
                InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto.builder()
                        .selectColumns(selectColumn)
                        .groupByColumns(groupColumn)
                        .cropInstructFormBedIdList(instructFormBeds.stream().map(InstructFormBed::getId).toList())
                        .printType(CropPrintType.CLOTH_PRINT.getValue())
                        .sortStatus(Boolean.FALSE)
                        .build();
                List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(printQueryDto);
                if (CollUtil.isNotEmpty(instructFormPrints)){
                    modelPartIdAndMaxNumMap.putAll(instructFormPrints.stream().collect(Collectors.toMap(InstructFormPrint::getModelPartId, InstructFormPrint::getNumber)));
                }
            }

        }


            //尺码递增设置
        AtomicInteger sizeStrAtomic = new AtomicInteger(0);
        //排序生成
        AtomicInteger sortAtomic = new AtomicInteger(0);

        //遍历唛架
        for (InstructFormBedNum instructFormBedNum : instructFormBedNums) {

            //顺序号设置(按照尺码来设置，一个尺码一个顺序号)
            Integer nextId = null;
            if (instructFormBed.getNextIdStartStatus()){
                nextId = nextIdAtomic.get();
            }

            //尺码设置
            AtomicInteger sizeNumberAtomic = new AtomicInteger(0);

            //尺码唛架顺序设置
            sizeNumberAtomic.getAndIncrement();
            //尺码递增设置
            sizeStrAtomic.getAndIncrement();
            //排序生成
            sortAtomic.getAndIncrement();


            //尺码合并裁剪数量
            int mergeIntValue = 1;

            //遍历裁片数据
            for (ModelPartViewDto modelPartViewDto : modelPartViewDtos) {

                //编号连续
                AtomicInteger maxAtomicInteger = new AtomicInteger(0);
                if (instructFormBed.getBianhaoContinuous()){
                    //历史总数量
                    Integer maxNumber = modelPartIdAndMaxNumMap.get(modelPartViewDto.getId());
                    if (maxNumber != null && maxNumber > 0){
                        maxAtomicInteger.set(maxNumber + maxAtomicInteger.get());
                    }
                }

                printAddDto.setPartCode(modelPartViewDto.getPartCode());

                //处理菲票新增数据
                if (instructFormBed.getMeasuresMergeStatus()){


                    //将卷包按照货号分组，多色合裁需要按照具体拉布颜色设定
                    Map<String, List<InstructSpreaderDetailCloth>> artickeNoGroupMap = spreaderDetailCloths.stream()
                            .peek(p -> p.setArticleNoItem(StringUtils.defaultString(p.getArticleNoItem())))
                            .collect(Collectors.groupingBy(InstructSpreaderDetailCloth::getArticleNoItem));


                    for (Map.Entry<String, List<InstructSpreaderDetailCloth>> entry : artickeNoGroupMap.entrySet()) {


                        spreaderDetailCloths = entry.getValue();


                        //生成菲票货号、颜色、物料颜色
                        String articleNo = entry.getKey();
                        if (StrUtil.isNotBlank(articleNo)){
                            //货号
                            printAddDto.setArticleNo(articleNo);
                            //货号颜色
                            String colourItem = spreaderDetailCloths.get(0).getColourItem();
                            printAddDto.setColor(colourItem);
                            //物料颜色
                            printAddDto.setItemColour(Arrays.stream(articleNo.split("/")).map(articleNoItemColorMap::get).collect(Collectors.joining("/")));
                        }

                        //床次明细拉布总件数
                        int spreaderStorey = spreaderDetailCloths.stream().mapToInt(InstructSpreaderDetailCloth::getClothSpreaderStorey).sum();
                        if (instructFormBedNum.getSplitMarker() == null){
                            //默认拆分包数
                            mergeIntValue = 1;
                        }else {
                            //拆分包数
                            mergeIntValue = BigDecimal.valueOf(instructFormBedNum.getSizeMarker()).divide(BigDecimal.valueOf(instructFormBedNum.getSplitMarker()),RoundingMode.UP).intValue();
                        }


                        //菲票合并层数按照最大层数拆分
                        //mergeIntValue 最大层数拆分次数
                        for (int i = 0; i < mergeIntValue; i++) {
                            //nextId  =  顺序号
                            if (nextId != null){
                                printAddDto.setNextId(nextId + i);
                            }
                            //尺码排序
//                        int sizeNumber = sizeNumberAtomic.get() + i;
                            int packageNumber = i + 1;

                            //借用实体类，设置尺码拆分包数，层数
                            instructFormBed.setPackageNumber(packageNumber);

                            //处理打印菲票设置合裁层数以及数量
                            handleAddPrintBedSetClothSum(instructFormBed, instructFormBedNum, spreaderStorey, i, mergeIntValue);

                            handleMergePrintAdd(instructFormBedNum,
                                    modelPartViewDto,
                                    printAddDto,
                                    spreaderDetailCloths,
                                    instructFormBed,
                                    sizeNumberAtomic.get() + i,
                                    sizeStrAtomic.get() + i,
                                    markerProp,
                                    printAddDtos,
                                    maxAtomicInteger,
                                    sortAtomic);
                        }


                    }


                }else {
                    //不合并类型打印(遍历唛架明细)
                    for (int sizeMarkerNum = 0; sizeMarkerNum < instructFormBedNum.getSizeMarker(); sizeMarkerNum++) {
                        //sizeNumberAtomic.get() + sizeMarkerNum = 唛架尺码顺序号
                        //顺序号设置
                        if (nextId != null){
                            printAddDto.setNextId(nextId + sizeMarkerNum);
                        }
                        //不合并菲票处理
                        handleNotMergePrintAdd(instructFormBedNum,
                                modelPartViewDto,
                                printAddDto,
                                spreaderDetailCloths,
                                instructFormBed,
                                sizeNumberAtomic.get() + sizeMarkerNum,
                                sizeStrAtomic.get() + sizeMarkerNum,
                                markerProp,
                                printAddDtos,
                                articleNoItemColorMap,
                                maxAtomicInteger,
                                sortAtomic);
                    }
                }



                modelPartIdAndMaxNumMap.put(modelPartViewDto.getId(),maxAtomicInteger.get());
            }



            //唛架（尺码顺序号）,注：是尺码顺序号
            if (!instructFormBed.getMeasuresMergeStatus()){
//                //尺码顺序号
                sizeStrAtomic.set(sizeStrAtomic.get() + instructFormBedNum.getSizeMarker() -1);
                //菲票顺序号设置
                nextIdAtomic.set(nextIdAtomic.get() + instructFormBedNum.getSizeMarker());
            }else {
                //菲票顺序号设置
                nextIdAtomic.set(nextIdAtomic.get() + mergeIntValue);
//                //尺码顺序号
                sizeStrAtomic.set(sizeStrAtomic.get() + mergeIntValue -1);
            }
        }
    }

    private static void handleAddPrintBedSetClothSum(InstructFormBed instructFormBed, InstructFormBedNum instructFormBedNum, int spreaderStorey, int i, int mergeIntValue) {
        //有需要拆分的唛架件份
        if (instructFormBedNum.getSplitMarker() != null){
            //默认拆分包数(层数、件数默认拉布层数)
            if (i == mergeIntValue - 1){
                //最后一包(特殊计算:止出现   唛架5  最大拆分3   拆分后 3  2)
                //菲票编号需要到这个唛架
                int splitMarker = instructFormBedNum.getSizeMarker() - (instructFormBedNum.getSplitMarker() * (mergeIntValue - 1));
                instructFormBed.setSplitMarker(splitMarker);
            }else {
                //拆分包件份
                instructFormBed.setSplitMarker(instructFormBedNum.getSplitMarker());
            }
        }else {
            instructFormBed.setSplitMarker(instructFormBedNum.getSizeMarker());
        }

    }

    /**
     * 不合并尺码菲票处理
     * @param instructFormBedNum
     * @param modelPartViewDto
     * @param printAddDto
     * @param spreaderDetailCloths
     * @param instructFormBed
     * @param sizeNumber
     * @param markerProp
     * @param printAddDtos
     */
    private static void handleNotMergePrintAdd(InstructFormBedNum instructFormBedNum, ModelPartViewDto modelPartViewDto,
                                               InstructFormPrintAddDto printAddDto, List<InstructSpreaderDetailCloth> spreaderDetailCloths,
                                               InstructFormBed instructFormBed, Integer sizeNumber, Integer sizeStrNumber,
                                               InstructFormMarkerProp markerProp, List<InstructFormPrintAddDto> printAddDtos,
                                               Map<String, String> articleNoItemColorMap,AtomicInteger maxAtomicInteger,
                                               AtomicInteger sortAtomic) {

        Map<String, List<InstructSpreaderDetailCloth>> articleNoGroup = spreaderDetailCloths.stream()
                .peek(p -> p.setArticleNoItem(StringUtils.defaultString(p.getArticleNoItem())))
                .collect(Collectors.groupingBy(InstructSpreaderDetailCloth::getArticleNoItem));




        for (Map.Entry<String, List<InstructSpreaderDetailCloth>> entry : articleNoGroup.entrySet()) {

            spreaderDetailCloths = entry.getValue();

            //生成菲票货号、颜色、物料颜色
            String articleNo = entry.getKey();
            if (StrUtil.isNotBlank(articleNo)){
                //货号
                printAddDto.setArticleNo(articleNo);
                //货号颜色
                String colourItem = spreaderDetailCloths.get(0).getColourItem();
                printAddDto.setColor(colourItem);
                //物料颜色
                printAddDto.setItemColour(Arrays.stream(articleNo.split("/")).map(articleNoItemColorMap::get).collect(Collectors.joining("/")));
            }


            //提前将数据捞出来(编号顺延会使用到))
            int i = maxAtomicInteger.get();

            //卷包菲票
            InstructFormPrintAddDto formPrintAddDto = BeanUtil.copyProperties(printAddDto, InstructFormPrintAddDto.class);
            //处理卷包菲票新增数据
            handleClothPrintAddDto(instructFormBedNum, formPrintAddDto, spreaderDetailCloths, instructFormBed,
                    sizeNumber,sizeStrNumber, markerProp,modelPartViewDto,maxAtomicInteger,sortAtomic);

            //新增大包菲票
            printAddDtos.add(formPrintAddDto);

            //包次
            AtomicInteger piecesCopyAtomicInteger = new AtomicInteger(1);
            //小包编号起始编号
            AtomicInteger codeAtomicInteger = new AtomicInteger(1);
            //遍历卷包生成菲票
            //小包菲票
            for (InstructSpreaderDetailCloth spreaderDetailCloth : spreaderDetailCloths) {

                //遍历卷包明细生成小包菲票
                InstructFormPrintAddDto instructFormPrintAddDto = BeanUtil.copyProperties(printAddDto, InstructFormPrintAddDto.class);
                instructFormPrintAddDto.setMeasures(formPrintAddDto.getMeasures());
                instructFormPrintAddDto.setMeasuresSort(formPrintAddDto.getMeasuresSort());
                instructFormPrintAddDto.setMeasuresSortInt(formPrintAddDto.getMeasuresSortInt());
                //小包排序是设置
                instructFormPrintAddDto.setSort(sortAtomic.getAndIncrement());
                instructFormPrintAddDto.setNextId(formPrintAddDto.getNextId());
                //件份、包次组装
                instructFormPrintAddDto.setPiecesCopy(piecesCopyAtomicInteger.getAndIncrement() + "");
                instructFormPrintAddDto.setPgNumber(spreaderDetailCloths.size()+"-" + instructFormPrintAddDto.getPiecesCopy());
                instructFormPrintAddDto.setPackageNumber(instructFormPrintAddDto.getPgNumber());
                //数量
                instructFormPrintAddDto.setNumber(spreaderDetailCloth.getClothSpreaderStorey());
                instructFormPrintAddDto.setCode(codeAtomicInteger.get() +"-"+ (codeAtomicInteger.get() + spreaderDetailCloth.getClothSpreaderStorey() - 1));

                //编号顺延逻辑
                if (instructFormBed.getBianhaoContinuous()){
                    //编号顺延
                    String printCode = (i + 1) + "-" + (i + spreaderDetailCloth.getClothSpreaderStorey());
                    instructFormPrintAddDto.setCode(printCode);
                    i = i + instructFormPrintAddDto.getNumber();
                }
                //裁片
                instructFormPrintAddDto.setModelPartId(modelPartViewDto.getId());
                instructFormPrintAddDto.setModelPartCode(modelPartViewDto.getPartCode());
                instructFormPrintAddDto.setModelPartName(modelPartViewDto.getPartName());
                instructFormPrintAddDto.setCustomerId(modelPartViewDto.getCustomerId());
                instructFormPrintAddDto.setCustomerName(modelPartViewDto.getCustomerName());

                instructFormPrintAddDto.setParentId(formPrintAddDto.getId());

                instructFormPrintAddDto.setPartCode(modelPartViewDto.getPartCode());
                instructFormPrintAddDto.setPrintType(CropPrintType.MIN.getValue());
                //加工方案流向
                instructFormPrintAddDto.setFlowDirection(formPrintAddDto.getFlowDirection());
                //编号起始数据
                codeAtomicInteger.set(codeAtomicInteger.get() + spreaderDetailCloth.getClothSpreaderStorey());

                //按照次数生成菲票数量
                if (modelPartViewDto.getPartNum() == null){
                    //主键设置
                    instructFormPrintAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                    printAddDtos.add(instructFormPrintAddDto);
                }else {
                    //按照次数遍历生成菲票
                    for (int partNum = 0; partNum < modelPartViewDto.getPartNum(); partNum++) {
                        InstructFormPrintAddDto partNumPrintAddDto = BeanUtil.copyProperties(instructFormPrintAddDto, InstructFormPrintAddDto.class);
                        partNumPrintAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                        printAddDtos.add(partNumPrintAddDto);
                    }
                }
            }
        }
//        //卷包菲票
//        InstructFormPrintAddDto formPrintAddDto = BeanUtil.copyProperties(printAddDto, InstructFormPrintAddDto.class);
//        //处理卷包菲票新增数据
//        handleClothPrintAddDto(instructFormBedNum, formPrintAddDto, spreaderDetailCloths, instructFormBed, sizeNumber,sizeStrNumber, markerProp,modelPartViewDto);
//
//        //新增大包菲票
//        printAddDtos.add(formPrintAddDto);
//
//        //包次
//        AtomicInteger piecesCopyAtomicInteger = new AtomicInteger(1);
//        //小包编号起始编号
//        AtomicInteger codeAtomicInteger = new AtomicInteger(1);
//        //遍历卷包生成菲票
//        //小包菲票
//        for (InstructSpreaderDetailCloth spreaderDetailCloth : spreaderDetailCloths) {
//
//            //遍历卷包明细生成小包菲票
//            InstructFormPrintAddDto instructFormPrintAddDto = BeanUtil.copyProperties(printAddDto, InstructFormPrintAddDto.class);
//            instructFormPrintAddDto.setMeasures(formPrintAddDto.getMeasures());
//            instructFormPrintAddDto.setMeasuresSort(formPrintAddDto.getMeasuresSort());
//            instructFormPrintAddDto.setNextId(formPrintAddDto.getNextId());
//            //件份、包次组装
//            instructFormPrintAddDto.setPiecesCopy(piecesCopyAtomicInteger.getAndIncrement() + "");
//            instructFormPrintAddDto.setPgNumber(spreaderDetailCloths.size()+"-" + instructFormPrintAddDto.getPiecesCopy());
//            instructFormPrintAddDto.setPackageNumber(instructFormPrintAddDto.getPgNumber());
//            //数量
//            instructFormPrintAddDto.setNumber(spreaderDetailCloth.getClothSpreaderStorey());
//            instructFormPrintAddDto.setCode(codeAtomicInteger.get() +"-"+ (codeAtomicInteger.get() + spreaderDetailCloth.getClothSpreaderStorey() - 1));
//            //裁片
//            instructFormPrintAddDto.setModelPartId(modelPartViewDto.getId());
//            instructFormPrintAddDto.setModelPartCode(modelPartViewDto.getPartCode());
//            instructFormPrintAddDto.setModelPartName(modelPartViewDto.getPartName());
//            instructFormPrintAddDto.setCustomerId(modelPartViewDto.getCustomerId());
//            instructFormPrintAddDto.setCustomerName(modelPartViewDto.getCustomerName());
//
//            instructFormPrintAddDto.setParentId(formPrintAddDto.getId());
//
//            instructFormPrintAddDto.setPartCode(modelPartViewDto.getPartCode());
//            instructFormPrintAddDto.setPrintType(CropPrintType.MIN.getValue());
//            //加工方案流向
//            instructFormPrintAddDto.setFlowDirection(formPrintAddDto.getFlowDirection());
//            //编号起始数据
//            codeAtomicInteger.set(codeAtomicInteger.get() + spreaderDetailCloth.getClothSpreaderStorey());
//
//            //按照次数生成菲票数量
//            if (modelPartViewDto.getPartNum() == null){
//                //主键设置
//                instructFormPrintAddDto.setId(IdUtil.getSnowflakeNextIdStr());
//                printAddDtos.add(instructFormPrintAddDto);
//            }else {
//                //按照次数遍历生成菲票
//                for (int partNum = 0; partNum < modelPartViewDto.getPartNum(); partNum++) {
//                    InstructFormPrintAddDto partNumPrintAddDto = BeanUtil.copyProperties(instructFormPrintAddDto, InstructFormPrintAddDto.class);
//                    partNumPrintAddDto.setId(IdUtil.getSnowflakeNextIdStr());
//                    printAddDtos.add(partNumPrintAddDto);
//                }
//            }
//        }
    }

    private static void handleMergePrintAdd(InstructFormBedNum instructFormBedNum, ModelPartViewDto modelPartViewDto,
                                            InstructFormPrintAddDto printAddDto, List<InstructSpreaderDetailCloth> spreaderDetailCloths,
                                            InstructFormBed instructFormBed, Integer sizeNumber, Integer sizeStrNumber,
                                            InstructFormMarkerProp markerProp,
                                            List<InstructFormPrintAddDto> printAddDtos,AtomicInteger maxAtomicInteger,
                                            AtomicInteger sortAtomic) {
        //尺码合并类型打印(  当前床次明细中，不管有一个唛架，只算一个 )
        //卷包菲票
        InstructFormPrintAddDto formPrintAddDto = BeanUtil.copyProperties(printAddDto, InstructFormPrintAddDto.class);

        //处理卷包菲票新增数据
        handleClothPrintAddDto(instructFormBedNum, formPrintAddDto, spreaderDetailCloths,
                instructFormBed, sizeNumber,sizeStrNumber, markerProp,modelPartViewDto,
                maxAtomicInteger,sortAtomic);

        printAddDtos.add(formPrintAddDto);


        //提前将数据捞出来(编号顺延会使用到))
        int i = maxAtomicInteger.get();

        //包次
        AtomicInteger piecesCopyAtomicInteger = new AtomicInteger(1);
        //小包编号起始编号
        AtomicInteger codeAtomicInteger = new AtomicInteger(1);
        //遍历卷包生成菲票
        //小包菲票
        for (InstructSpreaderDetailCloth spreaderDetailCloth : spreaderDetailCloths) {


            //遍历卷包明细生成小包菲票
            InstructFormPrintAddDto instructFormPrintAddDto = BeanUtil.copyProperties(printAddDto, InstructFormPrintAddDto.class);
            instructFormPrintAddDto.setId(IdUtil.getSnowflakeNextIdStr());
            instructFormPrintAddDto.setMeasures(formPrintAddDto.getMeasures());
            instructFormPrintAddDto.setMeasuresSort(formPrintAddDto.getMeasuresSort());
            //尺码排序
            instructFormPrintAddDto.setMeasuresSortInt(formPrintAddDto.getMeasuresSortInt());
            //编号排序
            instructFormPrintAddDto.setSort(sortAtomic.getAndIncrement());
            instructFormPrintAddDto.setNextId(formPrintAddDto.getNextId());
            //小包包次(合并包次为1)
//            instructFormPrintAddDto.setPiecesCopy(instructFormBed.getPackageNumber() + "");
//            instructFormPrintAddDto.setPackageNumber("1-" + instructFormBed.getPackageNumber());
//            instructFormPrintAddDto.setPgNumber("1-" + instructFormBed.getPackageNumber());
//            //数量
////            instructFormPrintAddDto.setNumber(formPrintAddDto.getNumber());
////            spreaderDetailCloth.getClothSpreaderStorey() * ;
//            instructFormPrintAddDto.setNumber();
//
////        instructFormPrintAddDto.setCode("1-"+formPrintAddDto.getNumber());
//            //尺码合并，小包编号直接使用大包编号即可
//            instructFormPrintAddDto.setCode(formPrintAddDto.getCode());


            //件份包次处理
            instructFormPrintAddDto.setPiecesCopy(piecesCopyAtomicInteger.getAndIncrement() + "");
            instructFormPrintAddDto.setPgNumber(spreaderDetailCloths.size()+"-" + instructFormPrintAddDto.getPiecesCopy());
            instructFormPrintAddDto.setPackageNumber(instructFormPrintAddDto.getPgNumber());
            //数量
            instructFormPrintAddDto.setNumber(spreaderDetailCloth.getClothSpreaderStorey() * instructFormBed.getSplitMarker());
            //code
            instructFormPrintAddDto.setCode(codeAtomicInteger.get() +"-"+ (codeAtomicInteger.get() + instructFormPrintAddDto.getNumber() - 1));

            //编号顺延逻辑
            if (instructFormBed.getBianhaoContinuous()){
                //编号顺延
                String printCode = (i + 1) + "-" + (i + instructFormPrintAddDto.getNumber());
                instructFormPrintAddDto.setCode(printCode);
                i = i + instructFormPrintAddDto.getNumber();
            }



//        if (instructFormBed.getPackageNumber() > 1){
//            //尺码合并且有最大层数设置拆分多个尺码时
//            int code = ((instructFormBed.getPackageNumber() -1 ) * instructFormBed.getSetClothSpreaderStorey());
//            String printCode = (code + 1) + "-" + (code+formPrintAddDto.getNumber());
//        }
//

            instructFormPrintAddDto.setModelPartId(modelPartViewDto.getId());
            instructFormPrintAddDto.setModelPartCode(modelPartViewDto.getPartCode());
            instructFormPrintAddDto.setModelPartName(modelPartViewDto.getPartName());
            instructFormPrintAddDto.setCustomerId(modelPartViewDto.getCustomerId());
            instructFormPrintAddDto.setCustomerName(modelPartViewDto.getCustomerName());
            instructFormPrintAddDto.setSuitModelCode(modelPartViewDto.getSuit() != null ? instructFormPrintAddDto.getModelCode() + "/" + modelPartViewDto.getSuit() : null);
            instructFormPrintAddDto.setSuit(modelPartViewDto.getSuit());
            instructFormPrintAddDto.setParentId(formPrintAddDto.getId());

            instructFormPrintAddDto.setPartCode(modelPartViewDto.getPartCode());
            instructFormPrintAddDto.setPrintType(CropPrintType.MIN.getValue());
            //加工方案流向
            instructFormPrintAddDto.setFlowDirection(formPrintAddDto.getFlowDirection());

            //编号起始数据
            codeAtomicInteger.set(codeAtomicInteger.get() + instructFormPrintAddDto.getNumber());


            //按照次数生成菲票数量
            if (modelPartViewDto.getPartNum() == null){
                //主键设置
                instructFormPrintAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                printAddDtos.add(instructFormPrintAddDto);
            }else {
                //按照次数遍历生成菲票
                for (int partNum = 0; partNum < modelPartViewDto.getPartNum(); partNum++) {
                    InstructFormPrintAddDto partNumPrintAddDto = BeanUtil.copyProperties(instructFormPrintAddDto, InstructFormPrintAddDto.class);
                    partNumPrintAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                    printAddDtos.add(partNumPrintAddDto);
                }
            }
        }

    }

    /**
     * 处理卷包菲票新增数据
     * @param instructFormBedNum
     * @param formPrintAddDto
     * @param spreaderDetailCloths
     * @param instructFormBed
     * @param sizeNumber
     * @param markerProp
     */
    private static void handleClothPrintAddDto(InstructFormBedNum instructFormBedNum,
                                               InstructFormPrintAddDto formPrintAddDto,
                                               List<InstructSpreaderDetailCloth> spreaderDetailCloths,
                                               InstructFormBed instructFormBed,
                                               Integer sizeNumber,
                                               Integer sizeStrNumber,
                                               InstructFormMarkerProp markerProp,
                                               ModelPartViewDto modelPartViewDto,
                                               AtomicInteger maxAtomicInteger,
                                               AtomicInteger sortAtomic) {
        //设置流程流向
        formPrintAddDto.setFlowDirection(StringUtils.defaultString(modelPartViewDto.getCraftDictionaryDetailName())+ "-" + StringUtils.defaultString(modelPartViewDto.getCustomerName()));
        if ("-".equals(formPrintAddDto.getFlowDirection())){
            formPrintAddDto.setFlowDirection("");
        }

        //主键
        formPrintAddDto.setId(IdUtil.getSnowflakeNextIdStr());
        //处理菲票卷包编码数据
        if (instructFormBed.getMeasuresMergeStatus()) {
            //如尺码合并，需要将所有层数 * 唛架明细数量
            //层数(卷包总层数)
//            int  clothSpreaderStoreySum = instructFormBed.getSetClothSpreaderStorey() * instructFormBedNum.getSizeMarker();

            //clothSpreaderStoreySum  唛架合并分包的时候已经计算过一遍
//            int  clothSpreaderStoreySum = instructFormBed.getSetClothSpreaderStorey();
            //大于一个包时
//            String printCode = (instructFormBed.getMaxClothSpreaderStoreySum() - instructFormBed.getSetClothSpreaderStorey() + 1) + "-" + (instructFormBed.getMaxClothSpreaderStoreySum());
//
//            String printCode = 1 + "-" + clothSpreaderStoreySum;
//            formPrintAddDto.setCode(printCode);


//            if (instructFormBed.getPackageNumber() > 1){
//                //尺码合并且有最大层数设置拆分多个尺码时
////                int code = ((instructFormBed.getPackageNumber() -1 ) * instructFormBed.getSetClothSpreaderStorey());
////                String printCode = (code + 1) + "-" + (code+clothSpreaderStoreySum);
//                String printCode = (instructFormBed.getMaxClothSpreaderStoreySum() - instructFormBed.getSetClothSpreaderStorey() + 1) + "-" + (instructFormBed.getMaxClothSpreaderStoreySum());
//                formPrintAddDto.setCode(printCode);
//            }else {
//                String printCode = 1 + "-" + clothSpreaderStoreySum;
//                formPrintAddDto.setCode(printCode);
//            }

            int clothSpreaderStorey = spreaderDetailCloths.stream().mapToInt(InstructSpreaderDetailCloth::getClothSpreaderStorey).sum();

            int  clothSpreaderStoreySum  = instructFormBed.getSplitMarker() * clothSpreaderStorey;
            //合计总数
            formPrintAddDto.setNumber(clothSpreaderStoreySum);
            //编号
            String printCode = 1 + "-" + clothSpreaderStoreySum;
            formPrintAddDto.setCode(printCode);
            //层数
            formPrintAddDto.setClothSpreaderStorey(clothSpreaderStorey);
            //小包包次(合并包次为1)
            formPrintAddDto.setPiecesCopy(instructFormBed.getPackageNumber() + "");
            formPrintAddDto.setPackageNumber("1-" + instructFormBed.getPackageNumber());
            formPrintAddDto.setPgNumber("1-" + instructFormBed.getPackageNumber());
        }else {
            //尺码不合并设置数据
            int clothSpreaderStoreySum = spreaderDetailCloths.stream().mapToInt(InstructSpreaderDetailCloth::getClothSpreaderStorey).sum();
            //编号
            String code = "1-" + clothSpreaderStoreySum;
            formPrintAddDto.setCode(code);
            //合计总数
            formPrintAddDto.setNumber(clothSpreaderStoreySum);
            //层数
            formPrintAddDto.setClothSpreaderStorey(clothSpreaderStoreySum);
            //包次件份
            formPrintAddDto.setPackageNumber("1-1");
            formPrintAddDto.setPgNumber("1-1");
            formPrintAddDto.setPiecesCopy("1");
        }



        //编号顺延
        if (instructFormBed.getBianhaoContinuous()){
            //编号顺延
            String printCode = (maxAtomicInteger.get() + 1) + "-" + (maxAtomicInteger.get() + formPrintAddDto.getNumber());
            formPrintAddDto.setCode(printCode);
            maxAtomicInteger.set(maxAtomicInteger.get() + formPrintAddDto.getNumber());
        }

        //尺码
        formPrintAddDto.setMeasures(instructFormBedNum.getMeasures());
        //尺码顺序
        formPrintAddDto.setMeasuresSort(sizeNumber +  numberConvertNew(sizeStrNumber));
        formPrintAddDto.setMeasuresSortInt(sizeStrNumber);
        formPrintAddDto.setSort(sortAtomic.getAndIncrement());
        //类型
        formPrintAddDto.setPrintType(CropPrintType.CLOTH_PRINT.getValue());
        //布种
        formPrintAddDto.setPartCode(modelPartViewDto.getPartCode());
        //小包数
        formPrintAddDto.setMinPgNumber(spreaderDetailCloths.size());
        //床次
        formPrintAddDto.setBedNumber(instructFormBedNum.getMarkerBedNum());
        //裁片
        formPrintAddDto.setModelPartId(modelPartViewDto.getId());
        formPrintAddDto.setModelPartCode(modelPartViewDto.getPartCode());
        formPrintAddDto.setModelPartName(modelPartViewDto.getPartName());
        formPrintAddDto.setCustomerId(modelPartViewDto.getCustomerId());
        formPrintAddDto.setCustomerName(modelPartViewDto.getCustomerName());
    }

    private int getStartNextId(InstructFormBed instructFormBed) {
        int startNextId = 1;
        //查询历史的顺序号
        if (instructFormBed.getNextIdStartStatus() && instructFormBed.getMaxNextId() == null){
            //倒序排序查询一条数据出来
            InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto.builder()
                    //对应任务下的数据
//                    .cropInstructFormMarkerPropId(instructFormBed.getCropInstructFormMarkerPropId())
                    .partCode(instructFormBed.getPartCode())
                    //以下是有索引的
                    .modelId(instructFormBed.getModelId())
                    .articleNo(instructFormBed.getArticleNo())
                    //有顺序号的数据
                    .isNotNextId(Boolean.TRUE)
                    .build();
            //顺序号倒序排序(取最新的)
            printQueryDto.setSortColumn("-nextId");
            //查询改任务下，有顺序号的菲票(取其中布种，防止查询大量的数据)
            InstructFormPrint instructFormPrint = instructFormPrintBiz.queryByModel(printQueryDto);
            if (instructFormPrint != null){
                //起始顺序号
                startNextId = startNextId + instructFormPrint.getNextId();
            }
        }else if (instructFormBed.getNextIdStartStatus()){
            //自定义开始顺序号
            startNextId = instructFormBed.getMaxNextId();

            //校验历史顺序号是否比当前自定义大，需设置
            InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto.builder()
                    //对应任务下的数据
//                    .cropInstructFormMarkerPropId(instructFormBed.getCropInstructFormMarkerPropId())
                    .partCode(instructFormBed.getPartCode())
                    //以下是有索引的
                    .modelId(instructFormBed.getModelId())
                    .articleNo(instructFormBed.getArticleNo())
                    //有顺序号的数据
                    .isNotNextId(Boolean.TRUE)
                    .build();
            //顺序号倒序排序(取最新的)
            printQueryDto.setSortColumn("-nextId");
            //查询改任务下，有顺序号的菲票(取其中布种，防止查询大量的数据)
            InstructFormPrint instructFormPrint = instructFormPrintBiz.queryByModel(printQueryDto);
            //校验已经存在的顺序号是否和现在的有重叠
            if (instructFormPrint != null && instructFormPrint.getNextId() >=  startNextId ){
                throw new ServiceException("自定义顺序号不能比历史已生成的顺序号小:"+instructFormPrint.getNextId());
            }
        }
        return startNextId;
    }


    /**
     * 重置菲票(删除)
     * @param formBedModifyDto
     * @return
     */
    @Override
    public Boolean resetDeletePrint(InstructFormBedModifyDto formBedModifyDto){
        //校验床次+ 裁剪任务主键
        if (StrUtil.isBlank(formBedModifyDto.getCropInstructFormMarkerPropId()) && formBedModifyDto.getMarkerBedNum() == null){
            throw new ServiceException("裁剪任务主键:id 或 床次:markerBedNum必填");
        }
        //查询任务床次数据
        InstructFormBed instructFormBed = instructFormBedBiz
                .queryByModel(InstructFormBedQueryDto.builder()
                        .cropInstructFormMarkerPropId(formBedModifyDto.getCropInstructFormMarkerPropId())
                        .markerBedNum(formBedModifyDto.getMarkerBedNum())
                        .build());
        if (instructFormBed == null){
            throw new ServiceException("查询不到床次");
        }
        if(instructFormBed.getCropStatus().equals(CropStatus.ONCROP.getValue().byteValue())){
            throw new ServiceException("已确认裁剪床次不可删除");
        }


        //查询裁片是否已入库、报工(已使用不可删除)
        Integer reportRecordCount = reportRecordClient.count(ReportRecordQueryDto.builder().instructFormMarkerPropId(instructFormBed.getCropInstructFormMarkerPropId()).bedNumber(instructFormBed.getMarkerBedNum()).build());
        if (reportRecordCount != null && reportRecordCount > 0){
            throw new ServiceException("(其他)该床次已使用报工,不可删除");
        }
        List<ReportRecordCropViewDto> recordCropViewDtos = reportRecordCropClient.queryList(ReportRecordCropQueryDto.builder().instructFormMarkerPropId(instructFormBed.getCropInstructFormMarkerPropId()).bedNumber(instructFormBed.getMarkerBedNum()).build());
        if (CollUtil.isNotEmpty(recordCropViewDtos)){
            throw new ServiceException("(配套)该床次已使用报工,不可删除");
        }

        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().cropInstructFormMarkerPropId(instructFormBed.getCropInstructFormMarkerPropId()).bedNumber(instructFormBed.getMarkerBedNum()).build());
        if (CollUtil.isNotEmpty(instructFormPrints)){
            Supermarket supermarket = supermarketBiz.queryByModel(CropSupermarketQueryDto.builder().instructFormPrintIdList(instructFormPrints.stream().map(InstructFormPrint::getId).toList()).build());
            if (supermarket != null){
                throw new ServiceException("该床次已入库,不可删除");
            }
        }

        //删除菲票
        LambdaQueryWrapper<InstructFormPrint> printQueryWrapper = new LambdaQueryWrapper<>();
        printQueryWrapper.eq(InstructFormPrint::getCropInstructFormBedId, instructFormBed.getId());
        return instructFormPrintBiz.remove(printQueryWrapper);
    }

    /**
     * 拉布-> 完工查询拉布中的数据
     * @param formBedQueryDto
     * @return
     */
    @Override
    public List<JSONObject> queryPartSpreader(InstructFormBedQueryDto formBedQueryDto) {
        //校验任务主键是否存在
        if (StrUtil.isBlank(formBedQueryDto.getCropInstructFormMarkerPropId())){
            throw new ServiceException("裁剪任务主键必填:cropInstructFormMarkerPropId()");
        }

        //查询任务主数据校验
        InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(formBedQueryDto.getCropInstructFormMarkerPropId());
        if (markerProp == null){
            throw new ServiceException("裁剪任务查询不到数据");
        }

        //查询拉布中的床次状态数据
        InstructFormBedQueryDto bedQueryDto = InstructFormBedQueryDto.builder()
                .spreaderStatus(SpreaderStatus.PARTSPREADER.getValue().byteValue())
                .cropInstructFormMarkerPropId(formBedQueryDto.getCropInstructFormMarkerPropId()).build();
        List<InstructFormBed> instructFormBeds = instructFormBedBiz.queryList(bedQueryDto);
        if (CollUtil.isEmpty(instructFormBeds)){
            throw new ServiceException("查询不到拉布中的数据");
        }

        //返回循环数据处理
        List<JSONObject> returnJSONList = new ArrayList<>();
        for (InstructFormBed instructFormBed : instructFormBeds) {
            //返回数据设置
            JSONObject json = new JSONObject();
            returnJSONList.add(json);

            //添加数据
            json.put("id",instructFormBed.getId());
            json.put("markerBedNum",instructFormBed.getMarkerBedNum());
        }

        return returnJSONList;
    }


    /**
     * 拉布-> 完工床次拉布状态
     * @param bedModifyDto
     * @return
     */
    @Override
    public Boolean completeBedSpreader(InstructFormBedModifyDto bedModifyDto) {

        //校验选中的任务数据
        if (CollUtil.isEmpty(bedModifyDto.getIdList())){
            throw new ServiceException("完工确认选择必填");
        }
        //更新床次完成状态、实际拉布完成时间
        List<String> bedIdList = bedModifyDto.getIdList();
        List<InstructFormBed> formBeds = bedIdList.stream()
                .map(bedId -> InstructFormBed.builder()
                        .id(bedId)
                        .spreaderStatus(SpreaderStatus.ONSPREADER.getValue().byteValue())
                        .detailSpreaderRealityEndTime(LocalDateTime.now())
                        .build())
                .toList();
        //更新床次完工状态、完工时间
        instructFormBedBiz.updateBatchById(formBeds);

        //查询任务床次数据
        InstructFormBed instructFormBed = instructFormBedBiz.queryById(bedIdList.get(0));
        if (instructFormBed == null){
            throw new ServiceException("查询不到任务床次数据");
        }
        //查询裁剪任务数据(更新任务状态、完成时间)
        InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(instructFormBed.getCropInstructFormMarkerPropId());
        List<InstructFormBed> instructFormBeds = instructFormBedBiz.queryList(InstructFormBedQueryDto.builder()
                .cropInstructFormMarkerPropId(instructFormBed.getCropInstructFormMarkerPropId())
                .build());
        long bedCompleteCount = instructFormBeds.stream().filter(f -> f.getSpreaderStatus().equals(SpreaderStatus.ONSPREADER.getValue().byteValue())).count();
        //如果任务床次状态全部拉布完成
        //更新裁剪任务状态、时间
        if (instructFormBeds.size() == bedCompleteCount){
            InstructFormMarkerProp formMarkerProp = InstructFormMarkerProp.builder()
                    .id(markerProp.getId())
                    .spreaderStatus(SpreaderStatus.ONSPREADER.getValue().byteValue())
                    .spreaderRealityEndTime(LocalDateTime.now())
                    .build();
            instructFormMarkerPropBiz.updateById(formMarkerProp);
        }

        return true;
    }


    /**
     * 获取裁片下拉数据
     * @param queryVo
     * @return
     */
    @Override
    public List<JSONObject> optionsPart(InstructFormBedQueryVo queryVo) {
        //获取裁剪任务主数据、校验
        InstructFormMarkerProp markerProp = queryOptionsGetInstructFormMarkerProp(queryVo);

        //查询裁片数据
        List<String> partCodeList = new ArrayList<>();
        partCodeList.add(markerProp.getPartCode());
        if (StrUtil.isNotBlank(markerProp.getPartCodeMemo())){
            List<String> otherPartCodeList = Arrays.stream(markerProp.getPartCodeMemo().split("/")).toList();
            partCodeList.addAll(otherPartCodeList);
        }
        List<ModelPartViewDto> modelPartViewDtos = productModelPartClient.queryList(ModelPartQueryDto.builder()
                .partCodeList(partCodeList)
                .modelId(markerProp.getModelId())
                .build());
        if (CollUtil.isEmpty(modelPartViewDtos)){
            return null;
        }


        //查询床次
        InstructFormBed instructFormBed = instructFormBedBiz.queryByModel(InstructFormBedQueryDto.builder().cropInstructFormMarkerPropId(markerProp.getId()).markerBedNum(queryVo.getMarkerBedNum()).build());
        //过过滤符合条件的裁片数据
        modelPartViewDtos = modelPartViewDtos.stream().filter(f -> StrUtil.isBlank(f.getArticleNo()) || instructFormBed.getArticleNo().contains(f.getArticleNo())).toList();
        if (CollUtil.isEmpty(modelPartViewDtos)){
            return null;
        }

        //过滤卷包、小包菲票优化
        if (queryVo.getPrintType() != null){
            if (queryVo.getPrintType().equals(CropPrintType.MIN.getValue())){
                modelPartViewDtos = modelPartViewDtos.stream().filter(ModelPartViewDto::getMinGeneratePrintStatus).toList();
            }else if (queryVo.getPrintType().equals(CropPrintType.CLOTH_PRINT.getValue())){
                modelPartViewDtos = modelPartViewDtos.stream().filter(ModelPartViewDto::getMaxGeneratePrintStatus).toList();
            }
        }

        if (CollUtil.isEmpty(modelPartViewDtos)){
            return null;
        }

        return modelPartViewDtos.stream().map(modelPartViewDto -> {
            JSONObject json = new JSONObject();
            json.put("id", modelPartViewDto.getId());
            json.put("name", modelPartViewDto.getPartName());
            return json;
        }).toList();
    }


    /**
     * 获取顺序号下拉数据
     * @param queryVo
     * @return
     */
    @Override
    public List<JSONObject> optionsNextId(InstructFormBedQueryVo queryVo) {
        //获取裁剪任务主数据、校验
        InstructFormMarkerProp markerProp = queryOptionsGetInstructFormMarkerProp(queryVo);

        //查询床次
        InstructFormBed instructFormBed = instructFormBedBiz.queryByModel(InstructFormBedQueryDto.builder()
                .cropInstructFormMarkerPropId(markerProp.getId())
                .markerBedNum(queryVo.getMarkerBedNum())
                .build());
        if (instructFormBed == null){
            return null;
        }

        //如果不是按照顺序号开启，不需要再进行查询顺序
        if (!instructFormBed.getNextIdStartStatus()){
            return null;
        }

        //查询卷包菲票数据，过滤顺序号出来
        InstructFormPrintQueryDto formPrintQueryDto = InstructFormPrintQueryDto.builder()
                .sortStatus(false)
                .selectColumns(List.of("DISTINCT next_id"))
                .cropInstructFormBedId(instructFormBed.getId())
                .printType(CropPrintType.CLOTH_PRINT.getValue())
                .isNotNextId( true)
                .build();
        formPrintQueryDto.setSortColumn("+nextId");
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(formPrintQueryDto);
        if (CollUtil.isEmpty(instructFormPrints)){
            return null;
        }
        //返回下拉数据
        return instructFormPrints.stream().map(instructFormPrint -> {
            JSONObject json = new JSONObject();
            json.put("code", instructFormPrint.getNextId());
            json.put("name", instructFormPrint.getNextId());
            return json;
        }).toList();
    }

    /**
     * 获取尺码下拉数据
     * @param queryVo
     * @return
     */
    @Override
    public List<JSONObject> optionsMeasure(InstructFormBedQueryVo queryVo) {
        //获取裁剪任务主数据、校验
        InstructFormMarkerProp markerProp = queryOptionsGetInstructFormMarkerProp(queryVo);
        //查询床次
        InstructFormBed instructFormBed = instructFormBedBiz.queryByModel(InstructFormBedQueryDto.builder()
                .cropInstructFormMarkerPropId(markerProp.getId())
                .markerBedNum(queryVo.getMarkerBedNum())
                .build());
        if (instructFormBed == null){
            return null;
        }
        //查询床次尺码数据
        List<InstructFormBedNum> instructFormBedNums = instructFormBedNumBiz.queryList(InstructFormBedNumQueryDto.builder().cropInstructFormBedId(instructFormBed.getId()).build());
        if (CollUtil.isEmpty(instructFormBedNums)){
            return null;
        }
        //返回尺码下拉数据
        return instructFormBedNums.stream().map(bedNum -> {
            JSONObject json = new JSONObject();
            json.put("code", bedNum.getMeasures());
            json.put("name", bedNum.getMeasures());
            return json;
        }).toList();
    }


    /**
     * 拆分拉布剩余层数，查询拆分最大床次
     * @param queryVo
     * @return
     */
    @Override
    public Integer splitGetMaxBed(InstructFormBedQueryVo queryVo) {
        if (StrUtil.isBlank(queryVo.getId())){
            throw new ServiceException("主键id必填:id");
        }

        InstructFormBed instructFormBed = instructFormBedBiz.queryById(queryVo.getId());
        if (instructFormBed == null){
            throw new ServiceException("床次查询不到数据");
        }

        //查询拆分最大床次
        Integer incrementalBedCode = markerPropBedClient.incrementalBedCode(MarkerPropBedQueryDto.builder().propId(instructFormBed.getProductMarkerPropId()).build());
        return incrementalBedCode;
    }

    /**
     * 查询菲票床次尺码拆分件数
     * @param queryVo
     * @return
     */
    @Override
    public JSONObject queryBedNumSplitMarker(InstructFormBedQueryVo queryVo) {

        if (StrUtil.isBlank(queryVo.getId())){
            throw new ServiceException("床次id不可为空");
        }
        InstructFormBed instructFormBed = instructFormBedBiz.queryById(queryVo.getId());
        if (Objects.isNull(instructFormBed)){
            throw new ServiceException("床次查询不到数据");
        }

        List<CropHeader> cropHeaders = new ArrayList<>();
        //床次明细组装
        JSONObject bedNumJSON = new JSONObject();
        //尺码表头
        CropHeader cropHeader = new CropHeader();
        cropHeader.setTitle("尺码");
        cropHeader.setDataIndex("measures");
        cropHeader.setReadonly(true);
        cropHeaders.add(cropHeader);
        bedNumJSON.put("measures", "最大合并件份");


//        CropHeader mergeCropHeader = new CropHeader();
//        mergeCropHeader.setTitle("尺码合并");
//        mergeCropHeader.setDataIndex("measuresMergeStatus");
//        cropHeaders.add(mergeCropHeader);
        bedNumJSON.put("measuresMergeStatus", instructFormBed.getMeasuresMergeStatus());
        //查询床次明细唛架保存数据
        List<InstructFormBedNum> instructFormBedNums = instructFormBedNumBiz.queryList(InstructFormBedNumQueryDto.builder().cropInstructFormBedId(instructFormBed.getId()).build());
        instructFormBedNums.forEach(f -> {

            //没有就默认拆分件数
            if (f.getSplitMarker() == null){
                bedNumJSON.put(f.getMeasures(), f.getSizeMarker());
            }else {
                bedNumJSON.put(f.getMeasures(), f.getSplitMarker());
            }

            //尺码表头
            CropHeader sizeCropHeader = new CropHeader();
            sizeCropHeader.setTitle(f.getMeasures());
            sizeCropHeader.setDataIndex(f.getMeasures());
            cropHeaders.add(sizeCropHeader);
        });

        //床次id()
//        bedNumJSON.put("key",instructFormBed.getId());
//        bedNumJSON.put("id",instructFormBed.getId());
        bedNumJSON.put("cropInstructFormBedId",instructFormBed.getId());

        //返回数据
        JSONObject returnJSON = new JSONObject();
        returnJSON.put("cropHeaders", cropHeaders);
        returnJSON.put("bedNumJSON", bedNumJSON);

        return returnJSON;
    }

    /**
     * 更新菲票床次尺码拆分件数
     * @param bedNumJSON
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateBedNumSplitMarker(JSONObject bedNumJSON) {

        String cropInstructFormBedId = bedNumJSON.getString("cropInstructFormBedId");
        if (StrUtil.isBlank(cropInstructFormBedId)){
            throw new ServiceException("裁剪床次主键必填");
        }
        //查询床次
        InstructFormBed instructFormBed = instructFormBedBiz.queryById(cropInstructFormBedId);
        if (instructFormBed == null){
            throw new ServiceException("床次主键查询不到数据");
        }

        //编辑床次明细数据
        List<InstructFormBedNum> instructFormBedNums = instructFormBedNumBiz.queryList(InstructFormBedNumQueryDto.builder().cropInstructFormBedId(cropInstructFormBedId).build());

        //校验菲票是否生成(已生成菲票不可更新)
        long count = instructFormPrintBiz.count(new QueryWrapper<InstructFormPrint>().select("id").eq("crop_instruct_form_bed_id", instructFormBed.getId()));
        if (count > 0){
            throw new ServiceException("已生成菲票不可更新拉布唛架数据");
        }

        //床次尺码合并
        boolean measuresMergeStatus = bedNumJSON.getBooleanValue("measuresMergeStatus");


        instructFormBedNums.forEach(f -> {
            //更新床次明细
            Integer numJSONInteger = bedNumJSON.getInteger(f.getMeasures());
            if (measuresMergeStatus && (numJSONInteger == null || numJSONInteger == 0)){
                //如果是尺码合并，最大拆分件份不能为空
                throw new ServiceException("尺码合并,最大件份拆分不可为空或等于0");
            }else if (numJSONInteger != null && numJSONInteger > f.getSizeMarker()){
                throw new ServiceException("最大拆分件份不可大于唛架数量");
            }

            UpdateWrapper<InstructFormBedNum> numUpdateWrapper = new UpdateWrapper<>();
            numUpdateWrapper.eq("id", f.getId());
            numUpdateWrapper.set("split_marker", numJSONInteger);
            instructFormBedNumBiz.update(numUpdateWrapper);
        });

        return instructFormBedBiz.updateById(InstructFormBed.builder().id(instructFormBed.getId()).measuresMergeStatus(measuresMergeStatus).build());
    }


    /**
     * 拆分拉布剩余层数，新增床次
     * @param putInstructFormBedVo
     * @return
     */
    @Override
    public Boolean splitFormBed(InstructFormBedPutVo putInstructFormBedVo){
        if (StrUtil.isBlank(putInstructFormBedVo.getId()) || putInstructFormBedVo.getMarkerBedNum() == null){
            throw new ServiceException("主键id必填:id" + ",床次id必填:markerBedNum");
        }
        //查询床次
        InstructFormBed instructFormBed = instructFormBedBiz.queryById(putInstructFormBedVo.getId());
        if (instructFormBed == null){
            throw new ServiceException("床次查询不到数据");
        }
        if (!instructFormBed.getSpreaderStatus().equals(SpreaderStatus.ONSPREADER.getValue().byteValue())){
            throw new ServiceException("床次非已拉布不可拆分");
        }
        //剩余层数
        int remainingStorey = instructFormBed.getPlannedStorey() - instructFormBed.getSpreaderTorey();
        if (remainingStorey <= 0){
            throw new ServiceException("剩余层数为0不可拆分");
        }

        //新增裁剪指令单唛架床次
        String splitFormBedId = markerPropBedClient.splitFormBed(MarkerPropBedModifyDto.builder().id(instructFormBed.getProductMarkerPropBedId()).splitStorey(remainingStorey).bedCode(putInstructFormBedVo.getMarkerBedNum()).build());
        if (StrUtil.isBlank(splitFormBedId)){
            throw new ServiceException("拆分床次失败");
        }

        //处理拆分床次新增床次和床次明细
        hangdleAddSplitBedAndBedNumAdd(splitFormBedId, instructFormBed,null);

        //更新裁剪任务为部分拉布
        InstructFormMarkerProp formMarkerProp = InstructFormMarkerProp.builder().id(instructFormBed.getCropInstructFormMarkerPropId()).spreaderStatus(SpreaderStatus.PARTSPREADER.getValue().byteValue()).build();
        instructFormMarkerPropBiz.updateById(formMarkerProp);

        //更新拉布状态
        InstructFormBed updateBed = InstructFormBed.builder().id(instructFormBed.getId()).plannedStorey(instructFormBed.getSpreaderTorey()).spreaderStatus(SpreaderStatus.ONSPREADER.getValue().byteValue()).build();
        return instructFormBedBiz.updateById(updateBed);

    }

    /**
     * 多色合并裁剪拆分
     * @param putInstructFormBedVo
     * @return
     */
    @Override
    public Boolean mergeSplitFormBed(InstructFormBedPutVo putInstructFormBedVo){

        //多色合裁床次拆分结果
        MergeSplitFormBedResult result = getMergeSplitFormBedResult(putInstructFormBedVo);

        InstructSpreaderDetailCloth spreaderDetailCloth = result.spreaderDetailCloths().get(0);
        List<InstructSpreaderDetailCloth> oldSplitDetailCloth = result.artileNoItemGroup().get(spreaderDetailCloth.getArticleNoItem());

        String splitOldArticleNo = spreaderDetailCloth.getArticleNoItem();
        int oldBedStorey = oldSplitDetailCloth.stream().mapToInt(InstructSpreaderDetailCloth::getClothSpreaderStorey).sum();

        //遍历需要拆分的货号
        result.artileNoItemGroup().forEach((articleNoItem, instructSpreaderDetailCloths) -> {
            //第一个货号不做处理，剩余货号进行拆分
            if (articleNoItem.equals(spreaderDetailCloth.getArticleNoItem())){
                return;
            }

            int splitStorey = instructSpreaderDetailCloths.stream().mapToInt(InstructSpreaderDetailCloth::getClothSpreaderStorey).sum();

            //新增裁剪指令单唛架床次
            String splitFormBedId = markerPropBedClient.splitFormBed(MarkerPropBedModifyDto.builder()
                    .id(result.instructFormBed().getProductMarkerPropBedId())
                    .splitStorey(splitStorey)
                    .oldBedStorey(oldBedStorey)
                    .splitOldArticleNo(splitOldArticleNo)
                    .splitNewArticleNo(articleNoItem)
                    .build());
            if (StrUtil.isBlank(splitFormBedId)){
                throw new ServiceException("拆分床次失败");
            }
            //处理拆分床次新增床次和床次明细
            InstructFormBedAddDto instructFormBedAddDto = hangdleAddSplitBedAndBedNumAdd(splitFormBedId, result.instructFormBed(), true);

            InstructSpreaderDetail copyProperties = BeanUtil.copyProperties(result.spreaderDetail(), InstructSpreaderDetail.class);
            copyProperties.setId(IdUtil.getSnowflakeNextIdStr());
            copyProperties.setPlannedStorey(splitStorey);
            copyProperties.setSpreaderStorey(splitStorey);
            copyProperties.setArticleNo(articleNoItem);
            copyProperties.setBedNum(instructFormBedAddDto.getMarkerBedNum());
            copyProperties.setCropInstructFormBedId(instructFormBedAddDto.getId());
            copyProperties.setInstructFormBedNum(instructFormBedAddDto.getMarkerBedNum());
            instructSpreaderDetailBiz.save(copyProperties);

            instructSpreaderDetailCloths.forEach(cloth ->{
                cloth.setCropInstructFormBedId(instructFormBedAddDto.getId());
                cloth.setInstructSpreaderDetailId(copyProperties.getId());
                cloth.setBedNum(instructFormBedAddDto.getMarkerBedNum());
            });
            instructSpreaderDetailClothBiz.updateBatchById(instructSpreaderDetailCloths);
        });

        //更新床次拉布状态,货号信息
        InstructFormBed updateBed = InstructFormBed.builder().id(result.instructFormBed().getId())
                .articleNo(splitOldArticleNo)
                .plannedStorey(oldBedStorey)
                .spreaderTorey(oldBedStorey)
                .spreaderStatus(SpreaderStatus.ONSPREADER.getValue().byteValue())
                .build();
        instructFormBedBiz.updateById(updateBed);
        List<InstructFormBedNum> instructFormBedNums = instructFormBedNumBiz.queryList(InstructFormBedNumQueryDto.builder()
                .cropInstructFormMarkerPropId(result.instructFormBed().getCropInstructFormMarkerPropId())
                .cropInstructFormBedId(result.instructFormBed().getId())
                .build());
        instructFormBedNums.forEach(f -> {
            f.setArticleNo(splitOldArticleNo);
        });
        instructFormBedNumBiz.updateBatchById(instructFormBedNums);

        //更新拉布明细
        result.spreaderDetail().setArticleNo(splitOldArticleNo);
        result.spreaderDetail().setPlannedStorey(oldBedStorey);
        result.spreaderDetail().setSpreaderStorey(oldBedStorey);
        instructSpreaderDetailBiz.updateById(result.spreaderDetail());

        return true;
    }

    /**
     * 获取菲票床次货号颜色下拉数据
     * @param formBedQueryDto
     * @return
     */
    @Override
    public List<CommonSelectDto> queryBedArtileNo(InstructFormBedQueryDto formBedQueryDto) {
        //校验床次+ 裁剪任务主键
        if (StrUtil.isBlank(formBedQueryDto.getCropInstructFormMarkerPropId()) && formBedQueryDto.getMarkerBedNum() == null){
            throw new ServiceException("裁剪任务主键:id 或 床次:markerBedNum必填");
        }
        //查询任务床次数据
        InstructFormBed instructFormBed = instructFormBedBiz.queryByModel(formBedQueryDto);
        if (instructFormBed == null ){
            throw new ServiceException("对应参数查询不到已拉布的床次数据");
        }

        //查询床次货号
        ModelColourGroupQueryDto colourGroupQueryDto = ModelColourGroupQueryDto.builder().modelId(instructFormBed.getModelId()).colourArticleNoList(Arrays.stream(instructFormBed.getArticleNo().split("/")).toList()).build();
        colourGroupQueryDto.setSortColumn("+colourArticleNo");
        List<ModelColourGroupViewDto> colourGroupViewDtos = productModelColourGroupClient.queryList(colourGroupQueryDto);
        if (CollUtil.isEmpty(colourGroupViewDtos)){
            throw new ServiceException("查询不到床次货号");
        }

        return colourGroupViewDtos.stream().map(colourGroupViewDto -> {
            CommonSelectDto commonSelectDto = new CommonSelectDto();
            commonSelectDto.setCode(colourGroupViewDto.getColourArticleNo());
            commonSelectDto.setName(colourGroupViewDto.getColourDetails());
            return commonSelectDto;
        }).collect(Collectors.toList());
    }


    /**
     * 多色合裁床次拆分结果
     * @param putInstructFormBedVo
     * @return
     */
    private MergeSplitFormBedResult getMergeSplitFormBedResult(InstructFormBedPutVo putInstructFormBedVo) {
        if (StrUtil.isBlank(putInstructFormBedVo.getId())){
            throw new ServiceException("主键id必填:id");
        }
        //查询床次
        InstructFormBed instructFormBed = instructFormBedBiz.queryById(putInstructFormBedVo.getId());
        if (instructFormBed == null){
            throw new ServiceException("床次查询不到数据");
        }
        if (!instructFormBed.getSpreaderStatus().equals(SpreaderStatus.ONSPREADER.getValue().byteValue())){
            throw new ServiceException("多色合裁,床次非已拉布不可拆分");
        }
//        //剩余层数
//        int remainingStorey = instructFormBed.getPlannedStorey() - instructFormBed.getSpreaderTorey();
//        if (remainingStorey > 0){
//            throw new ServiceException("多色合裁需要所以拉布已完成");
//        }

        //校验货号，是否是多色裁剪
        List<String> articleNoList = Arrays.stream(instructFormBed.getArticleNo().split("/")).toList();
        if (articleNoList.size() == 1){
            throw new ServiceException("当前床次非多色裁剪不可拆分");
        }

        //查询拉布明细，卷包明细
        InstructSpreaderDetail spreaderDetail = instructSpreaderDetailBiz.queryByModel(InstructSpreaderDetailQueryDto.builder()
                .cropInstructFormMarkerPropId(instructFormBed.getCropInstructFormMarkerPropId())
                .cropInstructFormBedId(instructFormBed.getId()).build());
        if (spreaderDetail == null) {
            throw new ServiceException("查询不到拉布详情数据");
        }

        List<InstructSpreaderDetailCloth> spreaderDetailCloths = instructSpreaderDetailClothBiz.queryList(InstructSpreaderDetailClothQueryDto.builder().instructSpreaderDetailId(spreaderDetail.getId()).build());
        if (CollUtil.isEmpty(spreaderDetailCloths)){
            throw new ServiceException("查询不到卷包拉布明细数据");
        }

        //卷包明细，货号分组
        Map<String, List<InstructSpreaderDetailCloth>> artileNoItemGroup = spreaderDetailCloths.stream().collect(Collectors.groupingBy(InstructSpreaderDetailCloth::getArticleNoItem));
        if (artileNoItemGroup.size() == 1){
            throw new ServiceException("卷包拉布只有一个货号,不可多色合裁拆分");
        }
        MergeSplitFormBedResult result = new MergeSplitFormBedResult(instructFormBed, spreaderDetail, spreaderDetailCloths, artileNoItemGroup);
        return result;
    }

    private record MergeSplitFormBedResult(InstructFormBed instructFormBed, InstructSpreaderDetail spreaderDetail, List<InstructSpreaderDetailCloth> spreaderDetailCloths, Map<String, List<InstructSpreaderDetailCloth>> artileNoItemGroup) {
    }

    /**
     * 查询拆分床次
     * @param queryVo
     * @return
     */
    @Override
    public List<JSONObject> waitSplitQueryBed(InstructFormBedQueryVo queryVo) {
        //校验任务数据
        if (StrUtil.isBlank(queryVo.getCropInstructFormMarkerPropId())){
            throw new ServiceException("裁剪任务主数据必填:cropInstructFormMarkerPropId");
        }

        List<InstructFormBed> instructFormBeds = instructFormBedBiz.queryList(InstructFormBedQueryDto.builder().spreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue()).cropInstructFormMarkerPropId(queryVo.getCropInstructFormMarkerPropId()).build());
        if (CollUtil.isEmpty(instructFormBeds)){
            return null;
        }
        //只过滤出来未拉布的床次
        List<InstructFormBed> formBeds = instructFormBeds.stream().filter(instructFormBed -> instructFormBed.getSpreaderTorey() == null).toList();
        if (CollUtil.isEmpty(formBeds)){
            return null;
        }

        List<JSONObject> objectList = instructFormBeds.stream().map(m -> {
            JSONObject object = new JSONObject();
            object.put("code", m.getMarkerBedNum());
            object.put("name", m.getMarkerBedNum());
            return object;
        }).toList();
        return objectList;
    }

    private InstructFormBedAddDto hangdleAddSplitBedAndBedNumAdd(String splitFormBedId, InstructFormBed instructFormBed,Boolean mergeSplitFlag) {
        //查询床次
        List<MarkerPropBedViewDto> markerPropBedViewDtos = markerPropBedClient.queryList(MarkerPropBedQueryDto.builder().id(splitFormBedId).build());
        if (CollUtil.isEmpty(markerPropBedViewDtos)){
            throw new ServiceException("拆分床次查询不到数据");
        }
        MarkerPropBedViewDto markerPropBedViewDto = markerPropBedViewDtos.get(0);
        //查询床次明细
        List<MarkerPropBedNumViewDto> propBedNumViewDtos = markerPropBedNumClient.queryList(MarkerPropBedNumQueryDto.builder().propBedId(markerPropBedViewDtos.get(0).getId()).build());

        //新增床次，写入再当前任务下
        //查询任务
        InstructFormMarkerProp instructFormMarkerProp = instructFormMarkerPropBiz.queryById(instructFormBed.getCropInstructFormMarkerPropId());


        InstructFormBedAddDto bedAddDto = InstructFormBedAddDto
                .builder()
                .cropInstructFormMarkerPropId(instructFormMarkerProp.getId())
                .id(IdUtil.getSnowflakeNextIdStr())
                .modelId(instructFormMarkerProp.getModelId())
                .modelCode(instructFormMarkerProp.getModelCode())
                .productInstructCropId(instructFormMarkerProp.getProductInstructCropId())
                .productInstructCropCode(instructFormMarkerProp.getProductInstructCropCode())
                .productMarkerPropId(instructFormMarkerProp.getProductMarkerPropId())
                .productMarkerPropBedId(markerPropBedViewDto.getId())
                .articleNo(instructFormMarkerProp.getArticleNo())
                .partCode(instructFormMarkerProp.getPartCode())
                .partCodeMemo(instructFormMarkerProp.getPartCodeMemo())
                .spreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue())
                .cropStatus(CropStatus.WAITCROP.getValue().byteValue())
                .ticketPrintStatus(TicketPrintStatus.UNPRINTED.getValue())
                .markerBedNum(markerPropBedViewDto.getBedCode())
                .plannedStorey(markerPropBedViewDto.getStorey())
                .nextIdStartStatus(Boolean.FALSE)
                .suitModelCode(instructFormMarkerProp.getSuitModelCode())
                .suit(instructFormMarkerProp.getSuit())
                .build();

        //合裁新增裁剪任务床次
        if (mergeSplitFlag != null && mergeSplitFlag){
            bedAddDto.setArticleNo(markerPropBedViewDto.getArticleNo());
            bedAddDto.setSpreaderStatus(SpreaderStatus.ONSPREADER.getValue().byteValue());
            bedAddDto.setSpreaderTorey(markerPropBedViewDto.getStorey());
            bedAddDto.setDetailSpreaderRealityStartTime(instructFormBed.getDetailSpreaderRealityStartTime());
            bedAddDto.setDetailSpreaderRealityEndTime(instructFormBed.getDetailSpreaderRealityEndTime());
            bedAddDto.setSpreaderTorey(markerPropBedViewDto.getStorey());

        }

        instructFormBedBiz.add(bedAddDto);

        List<InstructFormBedNumAddDto> bedNumAddDtoList = new ArrayList<>();
        propBedNumViewDtos.forEach(bedNum -> {
            InstructFormBedNumAddDto bedNumAddDto = InstructFormBedNumAddDto
                    .builder()
                    .cropInstructFormMarkerPropId(instructFormMarkerProp.getId())
                    .cropInstructFormBedId(bedAddDto.getId())
                    .modelId(instructFormMarkerProp.getModelId())
                    .modelCode(instructFormMarkerProp.getModelCode())
                    .productInstructCropId(instructFormMarkerProp.getProductInstructCropId())
                    .productInstructCropCode(instructFormMarkerProp.getProductInstructCropCode())
                    .productMarkerPropId(instructFormMarkerProp.getProductMarkerPropId())
                    .markerBedNum(markerPropBedViewDto.getBedCode())
                    .articleNo(bedAddDto.getArticleNo())
                    .partCode(instructFormMarkerProp.getPartCode())
                    .measures(bedNum.getMeasures())
                    .sizeMarker(bedNum.getSizeMaker())
                    .build();
            bedNumAddDtoList.add(bedNumAddDto);
        });
        instructFormBedNumBiz.batchAdd(bedNumAddDtoList);

        return bedAddDto;
    }

    private InstructFormMarkerProp queryOptionsGetInstructFormMarkerProp(InstructFormBedQueryVo queryVo) {
        //校验任务主键和床次
        if (StrUtil.isBlank(queryVo.getCropInstructFormMarkerPropId()) || queryVo.getMarkerBedNum() == null){
            throw new ServiceException("裁剪任务主键和床次必填");
        }
        //查询任务主数据
        InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(queryVo.getCropInstructFormMarkerPropId());
        if (markerProp == null){
            throw new ServiceException("裁剪任务查询不到数据");
        }
        return markerProp;
    }


    /**
     * 根据数字转字母
     * 输入: 1   输出 A
     * 输入: 26   输出 Z
     * 输入: 27   输出 AA
     * 输入: 52   输出 AZ
     * 输入: 53   输出 BA
     * 输入: 89   输出 CA
     * @param number
     * @return
     */
    public static  String numberConvertNew(int number){

        //不用校验了，足够唛架两三千使用
//        if (number > 1000){
//            //极端情况校验,超出1000已经四极限了
//            throw new ServiceException("唛架数超出1000过多,请检查是否异常");
//        }

        if (number <= 26) {
            return String.valueOf((char) ('A' + number - 1));
        }

        //计算有几个字母A(默认初始为A)
        String join = "";
        //获取一共又多少字母
        int i = number / 26;
        //获取余数计算余数是什么字母
        int i1 = number % 26;

        //如果唛架数过大的时候
        while (i > 26){
            int j = i / 26;
            join =  String.valueOf(((char) ('A' + j - 1)));
            i = i % 26;
        }

        if (i1 == 0 ){
            i = i - 1;
            join =  join + ((char) ('A' + i - 1)) + "Z";
        }else {
            join = join +  String.valueOf(((char) ('A' + i - 1))) + String.valueOf(((char) ('A' + i1 - 1)));
        }

        return join;

    }

    private static String getPrintItemColour(String itemColour){

        String filter = "[^\\u4e00-\\u9fff]";
        return itemColour.replaceAll(filter, ""); // 删除非中文字符
    }

}
