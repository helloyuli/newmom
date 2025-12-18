package com.cnatii.mom.crop.service.impl;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.enmus.ExcelType;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.FeignCatchException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.SystemUtils;
import com.cnatii.mom.common.crop.dto.modify.CropInstructFormModifyDto;
import com.cnatii.mom.common.crop.dto.query.*;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailClothViewDto;
import com.cnatii.mom.common.data.client.*;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceTypeQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DevicePersonQueryDto;
import com.cnatii.mom.common.data.dto.view.*;
import com.cnatii.mom.common.entity.vo.ChildrenDTO;
import com.cnatii.mom.common.entity.vo.ColumnsDTO;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.entity.vo.TableConfigDTO;
import com.cnatii.mom.common.enums.crop.*;
import com.cnatii.mom.common.enums.data.DeviceTypeEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.enums.wms.Coefficient;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.product.dto.view.other.ModelConditionDto;
import com.cnatii.mom.common.wms.client.FabricPickingClient;
import com.cnatii.mom.common.wms.dto.add.FabricPickingAddDto;
import com.cnatii.mom.common.wms.dto.add.FabricPickingDetailAddDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailViewDto;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.entity.*;
import com.cnatii.mom.crop.mapper.FabricPickingDetailMapper;
import com.cnatii.mom.crop.mapper.InstructFormMapper;
import com.cnatii.mom.crop.mapper.InstructSpreaderDetailClothMapper;
import com.cnatii.mom.crop.mapper.ProductCropPlanTimesMapper;
import com.cnatii.mom.crop.service.CropInstructFormService;
import com.cnatii.mom.crop.service.InstructBindService;
import com.cnatii.mom.crop.service.InstructSpreaderDetailService;
import com.cnatii.mom.crop.vo.input.CropInfoPostVo;
import com.cnatii.mom.crop.vo.input.CropInstructFormPostVo;
import com.cnatii.mom.crop.vo.input.FabricObject;
import com.cnatii.mom.crop.vo.input.poi.EasyPoiCropInstructForm;
import com.cnatii.mom.crop.vo.input.poi.EasyPoiCropInstructFormSum;
import com.cnatii.mom.crop.vo.output.*;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 裁剪任务单 服务实现类 (0.3优化 裁剪指令单功能改成裁剪任务单)
 * <p>
 * *******废弃: 裁剪指令单 服务实现类 ****************
 *
 * @author fyname
 * @since 2023-10-12
 */
@Slf4j
@Transactional(rollbackFor = Exception.class)
@Service
public class CropInstructFormServiceImpl implements CropInstructFormService {

    @Resource
    private CropInstructFormBiz cropInstructFormBiz;
    @Resource
    private ClassMeteBiz classMeteBiz;

    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private FabricPickingClient fabricPickingClient;

    @Resource
    private InstructFormPrintBiz instructFormPrintBiz;
    @Resource
    private ProductCropPlanTimesClient productCropPlanTimesClient;
    @Resource
    private ProductCropPlanTimesDetailClient productCropPlanTimesDetailClient;

    @Resource
    private ProductModelBomClient productModelBomClient;
    @Resource
    private ProductModelBomItemClient productModelBomItemClient;

    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;

    @Resource
    private InstructSpreaderDetailBiz instructSpreaderDetailBiz;
    @Resource
    private InstructSpreaderDetailClothBiz instructSpreaderDetailClothBiz;

    @Resource
    private InstructSpreaderDetailService instructSpreaderDetailService;

    @Resource
    private DataDeviceClient dataDeviceClient;
    @Resource
    private DataDevicePersonClient dataDevicePersonClient;

    @Resource
    private DataDeviceTypeClient dataDeviceTypeClient;


    @Resource
    private InstructFromAllBiz instructFromAllBiz;

    @Resource
    private InstructFormCropSortClient instructFormCropSortClient;
    @Resource
    private InstructSettingSortClient instructSettingSortClient;

    @Resource
    private ProductCropPlanClient productCropPlanClient;

    @Resource
    private InstructBindService instructBindService;

    @Resource
    private InstructBindDetailSerialBiz instructBindDetailSerialBiz;

    @Resource
    private InstructBindDetailBiz instructBindDetailBiz;
    @Resource
    private BedDetailBiz bedDetailBiz;
    @Resource
    private DataWorkshopClient workshopClient;
    @Resource
    private ProductModelPartClient modelPartClient;
    @Resource
    private MarkerPropClient markerPropClient;

    @Resource
    private ReportRecordClient reportRecordClient;

    @Resource
    private InstructFormAllocationBiz instructFormAllocationBiz;

    @Resource
    private ProductBiweeklyPlanItemClient productBiweeklyPlanItemClient;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private ProductModelPartClient productModelPartClient;
    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private ProductModelColourGroupClient groupClient;

    @Override
    public List<MatingStatisticViewDto> matingStatisticCJ(MatingStatisticQueryDto queryDto) {
        List<CropInstructForm> list = cropInstructFormBiz.list(new LambdaQueryWrapper<CropInstructForm>()
                .gt(CropInstructForm::getCropRealityEndTime, queryDto.getStartCreateTime())
                .le(CropInstructForm::getCropRealityEndTime, queryDto.getEndCreateTime()));
        if (CollectionUtil.isEmpty(list)) {
            return new ArrayList<>();
        }
        log.info("收集到裁剪任务单条数：" + list.size());
        DataWorkshopViewDto dataWorkshopViewDto = workshopClient.queryByCode(WorkshopCodeEnum.CJ.getCode());
        if (dataWorkshopViewDto == null || CommonStringUtils.isEmpty(dataWorkshopViewDto.getId())) {
            throw new FeignCatchException("数据异常:找不到裁剪工段");
        }
        return getMatingStatisticData(list, dataWorkshopViewDto);

    }

    private List<MatingStatisticViewDto> getMatingStatisticData(List<CropInstructForm> matingSatisticViewDtos, DataWorkshopViewDto dataWorkshopViewDto) {

        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(matingSatisticViewDtos.get(0).getModelId()).colourArticleNoList(matingSatisticViewDtos.stream().map(CropInstructForm::getArticleNo).distinct().toList()).build());

        List<MatingStatisticViewDto> list = new ArrayList<>();
        for (CropInstructForm data : matingSatisticViewDtos) {
            ProductCropPlanViewDto cropPlan = productCropPlanClient.queryByModel(ProductCropPlanQueryDto.builder()
                    .eqModelId(data.getModelId())
                    .cropCode(data.getCropCode())
                    .build());
            List<ModelPartViewDto> modelPartViewDtoList = modelPartClient.queryList(ModelPartQueryDto.builder()
                    .modelId(data.getModelId())
                    .partCode(data.getPartCode())
                    .build());
            if (CollectionUtil.isEmpty(modelPartViewDtoList)) {
                throw new FeignCatchException("数据异常:找不到裁片信息:modelId:" + data.getModelId() + ";partCode:" + data.getPartCode());
            }
            for (ModelPartViewDto modelPartViewDto : modelPartViewDtoList) {
                if (articleNoIndexPartCode.getOrDefault(data.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(data.getPartCode())) {
                    //尺码1:顺序号1/顺序号2 尺码2:顺序号1/顺序号3
                    String[] sizeList = data.getSizeOrderNum().split(" ");
                    for (String sizeString : sizeList) {
                        //尺码1:顺序号1/顺序号2
                        String[] orderList = sizeString.split(":")[1].split("/");
                        List<InstructFormCropSortViewDto> instructFormCropSortViewDtos = instructFormCropSortClient.queryList(InstructFormCropSortQueryDto.builder()
                                .eqModelId(data.getModelId())
                                .instructFormId(cropPlan.getInstructFormId())
                                .build());
                        for (String orderNum : orderList) {
                            int serialNumber = Integer.parseInt(orderNum);
                            InstructFormCropSortViewDto instructFormCropSortViewDto = instructFormCropSortViewDtos
                                    .stream()
                                    .filter(s -> s.getSerialNumber().equals(serialNumber)).findFirst().orElse(null);
                            if (instructFormCropSortViewDto == null) {
                                throw new FeignCatchException("数据异常:CropInstructForm-id:" + data.getId() + "找不到顺序号:" + serialNumber + ";ModelId:" + data.getModelId() + ";instructFormId:" + cropPlan.getInstructFormId());
                            }
                            list.add(MatingStatisticViewDto.builder()
                                    .modelCode(data.getModelCode())
                                    .modelId(data.getModelId())
                                    .instructFormCode(cropPlan.getInstructFormCode())
                                    .instructFormId(cropPlan.getInstructFormId())
                                    .number(instructFormCropSortViewDto.getQuality())
                                    .workshopId(dataWorkshopViewDto.getId())
                                    .workshopCode(dataWorkshopViewDto.getCode())
                                    .workshopName(dataWorkshopViewDto.getName())
                                    .articleNo(data.getArticleNo())
                                    .color(data.getColourDetails())
                                    .size(data.getMeasures())
                                    .nextId(serialNumber)
                                    .cropTaskCode(data.getCropTaskCode())
                                    .modelPartId(modelPartViewDto.getId())
                                    .modelPartName(modelPartViewDto.getPartName())
                                    .partCode(data.getPartCode())
                                    .tenantId(data.getTenantId())
                                    .processCode("")
                                    .processId("")
                                    .processName("")
                                    .build());
                        }
                    }
                    //非A在绑定中查找顺序号和绑定数量
                } else {
                    List<InstructBindDetailSerial> bindList = instructBindDetailSerialBiz.list(new LambdaQueryWrapper<InstructBindDetailSerial>()
                            .eq(InstructBindDetailSerial::getInstructFormId, data.getId()));
                    if (CollectionUtil.isEmpty(bindList)) {
                        throw new FeignCatchException("数据异常:非A绑定顺序号找不到裁片绑定信息:modelId:" + data.getModelId() + ";partCode:" + data.getPartCode() + ";instructFormId:" + data.getId());
                    }
                    Map<Integer, List<InstructBindDetailSerial>> collect = bindList.stream().collect(Collectors
                            .groupingBy(InstructBindDetailSerial::getSerialNumber));
                    for (Integer orderNum : collect.keySet()) {
                        int sum = collect.get(orderNum).stream().mapToInt(InstructBindDetailSerial::getQualityBind).sum();
                        list.add(MatingStatisticViewDto.builder()
                                .modelCode(data.getModelCode())
                                .modelId(data.getModelId())
                                .instructFormCode(cropPlan.getInstructFormCode())
                                .instructFormId(cropPlan.getInstructFormId())
                                .number(sum)
                                .workshopId(dataWorkshopViewDto.getId())
                                .workshopCode(dataWorkshopViewDto.getCode())
                                .workshopName(dataWorkshopViewDto.getName())
                                .articleNo(data.getArticleNo())
                                .color(data.getColourDetails())
                                .size(data.getMeasures())
                                .nextId(orderNum)
                                .modelPartId(modelPartViewDto.getId())
                                .modelPartName(modelPartViewDto.getPartName())
                                .partCode(data.getPartCode())
                                .tenantId(data.getTenantId())
                                .processCode("")
                                .processId("")
                                .processName("")
                                .build());
                    }
                }
            }

        }
        log.info("裁剪配套数据条数：" + list.size());
        return list;
    }


    @Override
    public PageInfo<CropInstructFormViewDto> queryListPageList(CropInstructFormQueryDto cropInstructFormQueryDto) {

        //查询数据初始化
        queryInit(cropInstructFormQueryDto);
        //分页组装
        PageInfo<CropInstructFormViewDto> cropInstructFormViewDtoPageInfo = cropInstructFormBiz.queryCropInstructFormPage(cropInstructFormQueryDto);
        if (ObjectUtil.isEmpty(cropInstructFormViewDtoPageInfo)) {
            return cropInstructFormViewDtoPageInfo;
        }
        //组装返回数据

        initListResult(cropInstructFormViewDtoPageInfo.getList());
        return cropInstructFormViewDtoPageInfo;
    }

    @Override
    public List<CropInstructFormViewDto> queryList(CropInstructFormQueryDto cropInstructFormQueryDto) {

        queryInit(cropInstructFormQueryDto);


        List<CropInstructForm> instructFormList = cropInstructFormBiz.queryList(cropInstructFormQueryDto);

        if (CollUtil.isEmpty(instructFormList)) {
            return null;
        }
        List<CropInstructFormViewDto> viewDtoPageInfoList = InstructFormMapper.INSTANCE.entity2ViewDto(instructFormList);


        initListResult(viewDtoPageInfoList);

        return viewDtoPageInfoList;
    }

    private void initListResult(List<CropInstructFormViewDto> infoList) {

        //查询款式信息
        Map<String, ModelViewDto> modelIdViewMap = getModelMap(infoList);

        //查询货号颜色对应信息
        List<String> articleNoList = infoList.stream().map(CropInstructFormViewDto::getArticleNo).distinct().toList();
        List<String> cropPlanIdList = infoList.stream().map(CropInstructFormViewDto::getProductCropPlanId).distinct().toList();
        Map<String, ModelColourGroupViewDto> groupViewDtoMap = getModelColourGroupMap(articleNoList);

        //查询裁剪班组分配
        Map<String, String> classMap = new HashMap<>();
        classMap = getClassMateMap(cropPlanIdList, classMap);

        //查询 bom对应的物料信息
        Map<String, List<CropInstructFormViewDto>> mapModleIdFormGroup = infoList.stream().collect(Collectors.groupingBy(CropInstructFormViewDto::getModelId));
        HashMap<String, List<String>> modelIdPartCodeGroup = getBomMaterialMap(mapModleIdFormGroup);
        HashMap<String, HashMap<String, String>> mapHashMap = productModelBomClient.queryModelBomInstructMap(ModelBomQueryDto.builder().modelIdList(infoList.stream().map(CropInstructFormViewDto::getModelId).distinct().toList()).articleNoList(articleNoList).modelBomInstructCondition(modelIdPartCodeGroup).build());

        //裁剪计划裁次信息
        Map<String, ProductCropPlanTimesViewDto> planTimesViewDtoMap = new HashMap<>();
        planTimesViewDtoMap = getStringProductCropPlanTimesViewDtoMap(infoList, planTimesViewDtoMap);

        //拉布详情
        List<String> instructFormIdList = infoList.stream().map(CropInstructFormViewDto::getId).toList();
        List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto
                .builder().instructFormIdList(instructFormIdList)
                .build());

        //卷包数据
        Map<String, List<InstructSpreaderDetailClothViewDto>> clothBySpreaderDetailIdGroup = getInstruuctSpreaderDetailMap(instructFormIdList);

        //国家信息
        List<String> productCropPlanIdList = infoList.stream().map(CropInstructFormViewDto::getProductCropPlanId).toList();
        HashMap<String, String> cropPlanAndCountryMap = productCropPlanClient.queryCountry(ProductCropPlanQueryDto.builder().idList(productCropPlanIdList).build());
        //订单批次--唛架批次
        HashMap<String, String> cropPlanAndBatchMap = productCropPlanClient.queryBatch(ProductCropPlanQueryDto.builder().idList(productCropPlanIdList).build());


        //裁剪任务分配更新
        Map<String, Integer> formIdAndAllocatedStorey = getCropInstructFormMap(infoList);


        //填充拉布的数据
        for (CropInstructFormViewDto cropInstructFormViewDto : infoList) {

            List<InstructSpreaderDetail> spreaderDetailList = instructSpreaderDetails.stream().filter(s -> s.getInstructFormId().equals(cropInstructFormViewDto.getId())).toList();
            //拉布详情
            initSpreaderDetail(cropInstructFormViewDto, spreaderDetailList, clothBySpreaderDetailIdGroup);


            //款式信息
            ModelViewDto dto = modelIdViewMap.get(cropInstructFormViewDto.getModelId());
            initModel(cropInstructFormViewDto, dto);

            //款式货号色域
            ModelColourGroupViewDto groupViewDto = groupViewDtoMap.get(cropInstructFormViewDto.getModelId() + "-" + cropInstructFormViewDto.getArticleNo());
            initColor(cropInstructFormViewDto, groupViewDto);

            //bom布种物料 ---> {"款式id+布种+货号":{"materialName":"" ,"materialCode":""}}  --> 款式id布种 组成唯一 查询 bom下面的物料
            initBomMaterial(cropInstructFormViewDto, mapHashMap);

            initStoreyQuality(cropInstructFormViewDto);

            initBtnStatus(cropInstructFormViewDto);
            //分配班组
            String classData = classMap.get(cropInstructFormViewDto.getProductCropPlanId());
            cropInstructFormViewDto.setClassMete(classData);
            //当前任务计划层数
            ProductCropPlanTimesViewDto cropPlanTimesViewDto = planTimesViewDtoMap.get(cropInstructFormViewDto.getCropPlanTimesId());
            cropInstructFormViewDto.setCurrentStorey(ObjectUtil.isNotEmpty(cropPlanTimesViewDto) ? cropPlanTimesViewDto.getCurrentStorey() : 0);


            //处理布种及布种注释
            initShowPartCode(cropInstructFormViewDto);
            //时间需要组装一下,前端需要
            initCropTimeList(cropInstructFormViewDto);

            initSpreaderTimeList(cropInstructFormViewDto);


            initCountry(cropInstructFormViewDto, cropPlanAndCountryMap);

            initBatchName(cropInstructFormViewDto, cropPlanAndBatchMap);

            //查询已分配数量,做一个兼容，如果是以分配的，但是查询不出来的分配数据，默认分配了全部层数
            Integer alreadyAllocatedStorey = initAlreadyStorey(cropInstructFormViewDto, formIdAndAllocatedStorey);
            //计划层数 - 已分配层数 = 剩余层数
            cropInstructFormViewDto.setResidueStorey(cropInstructFormViewDto.getCurrentStorey() - alreadyAllocatedStorey);
        }
    }

    /**
     * init批处理名称
     *
     * @param cropInstructFormViewDto 裁剪指令表单视图dto
     * @param cropPlanAndBatchMap     作物计划和批量图
     */
    private void initBatchName(CropInstructFormViewDto cropInstructFormViewDto, HashMap<String, String> cropPlanAndBatchMap) {
        if (CollUtil.isNotEmpty(cropPlanAndBatchMap)) {
            String batchName = cropPlanAndBatchMap.get(cropInstructFormViewDto.getProductCropPlanId());
            cropInstructFormViewDto.setBatchName(batchName);
        }
    }

    /**
     * 初始国家
     *
     * @param cropInstructFormViewDto 裁剪指令表单视图dto
     * @param cropPlanAndCountryMap   作物计划和国家地图
     */
    private void initCountry(CropInstructFormViewDto cropInstructFormViewDto, HashMap<String, String> cropPlanAndCountryMap) {
        if (CollUtil.isNotEmpty(cropPlanAndCountryMap)) {
            String CountryNameJoint = cropPlanAndCountryMap.get(cropInstructFormViewDto.getProductCropPlanId());
            cropInstructFormViewDto.setCountry(CountryNameJoint);
        }
    }

    /**
     * init已楼层
     *
     * @param cropInstructFormViewDto  裁剪指令表单视图dto
     * @param formIdAndAllocatedStorey 表格id和分配楼层
     * @return {@link Integer }
     */
    private Integer initAlreadyStorey(CropInstructFormViewDto cropInstructFormViewDto, Map<String, Integer> formIdAndAllocatedStorey) {
        Integer alreadyAllocatedStorey = 0;
        if (CollUtil.isNotEmpty(formIdAndAllocatedStorey)) {
            alreadyAllocatedStorey = formIdAndAllocatedStorey.get(cropInstructFormViewDto.getId());
        }

        if (alreadyAllocatedStorey == null) {
            if (cropInstructFormViewDto.getSpreaderStatus().equals(SpreaderStatus.WAITALLOCATION.getValue())) {
                //如果是待分配默认是0
                alreadyAllocatedStorey = 0;
            } else {
                //如果是已分配历史数据，默认是全部计划数据
                alreadyAllocatedStorey = cropInstructFormViewDto.getCurrentStorey();
            }
        }
        cropInstructFormViewDto.setAlreadyAllocatedStorey(alreadyAllocatedStorey);
        return alreadyAllocatedStorey;
    }

    /**
     * init裁剪时间列表
     *
     * @param cropInstructFormViewDto 裁剪指令表单视图dto
     */
    private void initCropTimeList(CropInstructFormViewDto cropInstructFormViewDto) {
        List<String> cropTime = new ArrayList<>(2);
        if (cropInstructFormViewDto.getCropStartTime() != null) {
            String cropStartTimeStr = CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM, cropInstructFormViewDto.getCropStartTime());
            cropTime.add(cropStartTimeStr);
        }
        if (cropInstructFormViewDto.getCropStartTime() != null) {
            String cropEndTimeStr = CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM, cropInstructFormViewDto.getCropEndTime());
            cropTime.add(cropEndTimeStr);
        }
        cropInstructFormViewDto.setCropTimeList(cropTime);
    }

    /**
     * init显示部件代码
     *
     * @param cropInstructFormViewDto 裁剪指令表单视图dto
     */
    private void initShowPartCode(CropInstructFormViewDto cropInstructFormViewDto) {
        if (StrUtil.isNotBlank(cropInstructFormViewDto.getPartCodeMemo())) {
            cropInstructFormViewDto.setShowPartCode(cropInstructFormViewDto.getPartCode() + "/" + cropInstructFormViewDto.getPartCodeMemo());
        } else {
            cropInstructFormViewDto.setShowPartCode(cropInstructFormViewDto.getPartCode());
        }
    }

    /**
     * init扩展器时间列表
     *
     * @param cropInstructFormViewDto 裁剪指令表单视图dto
     */
    private void initSpreaderTimeList(CropInstructFormViewDto cropInstructFormViewDto) {
        List<String> spreaderTime = new ArrayList<>(2);
        if (cropInstructFormViewDto.getCropStartTime() != null) {
            String spreaderStartTimeStr = CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM, cropInstructFormViewDto.getSpreaderStartTime());
            spreaderTime.add(spreaderStartTimeStr);
        }
        if (cropInstructFormViewDto.getCropStartTime() != null) {
            String spreaderEndTimeStr = CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM, cropInstructFormViewDto.getSpreaderEndTime());
            spreaderTime.add(spreaderEndTimeStr);
        }
        cropInstructFormViewDto.setSpreaderTimeList(spreaderTime);
    }

    /**
     * 初始化btn状态
     *
     * @param cropInstructFormViewDto 裁剪指令表单视图dto
     */
    private void initBtnStatus(CropInstructFormViewDto cropInstructFormViewDto) {
        if (SpreaderStatus.WAITALLOCATION.getValue().equals(cropInstructFormViewDto.getSpreaderStatus())) {
            cropInstructFormViewDto.setBtnsStatus(PrintStatus.ON.getValue());
        } else if (SpreaderStatus.WAITSPREADER.getValue().equals(cropInstructFormViewDto.getSpreaderStatus())) {
            cropInstructFormViewDto.setBtnsStatus(PrintStatus.OFF.getValue());
        } else if (SpreaderStatus.PARTSPREADER.getValue().equals(cropInstructFormViewDto.getSpreaderStatus())) {
            //2 是 显示打印菲票显示按钮
            cropInstructFormViewDto.setBtnsStatus(SpreaderStatus.PARTSPREADER.getValue());
        } else {
            //2 是 显示打印菲票显示按钮
            cropInstructFormViewDto.setBtnsStatus(SpreaderStatus.ONSPREADER.getValue());
        }
    }

    /**
     * 初始层质量
     *
     * @param cropInstructFormViewDto 裁剪指令表单视图dto
     */
    private void initStoreyQuality(CropInstructFormViewDto cropInstructFormViewDto) {
        if (CommonStringUtils.isNotEmpty(cropInstructFormViewDto.getSizeMarkerJoint())) {
            int storeyQuality = 0;
            for (String s : cropInstructFormViewDto.getSizeMarkerJoint().split("/")) {
                storeyQuality += Integer.parseInt(s);
            }
            cropInstructFormViewDto.setStoreyQuality(storeyQuality);
        }
    }

    /**
     * 初始bom材料
     *
     * @param cropInstructFormViewDto 裁剪指令表单视图dto
     * @param mapHashMap              映射哈希图
     */
    private void initBomMaterial(CropInstructFormViewDto cropInstructFormViewDto, HashMap<String, HashMap<String, String>> mapHashMap) {
        if (CollUtil.isNotEmpty(mapHashMap)) {
            for (Map.Entry<String, HashMap<String, String>> entry : mapHashMap.entrySet()) {
                //在bom那边也是这么组装的
                String item = cropInstructFormViewDto.getModelId() + "-" + cropInstructFormViewDto.getPartCode() + "-" + cropInstructFormViewDto.getArticleNo();
                if (item.equals(entry.getKey())) {
                    for (Map.Entry<String, String> ent : entry.getValue().entrySet()) {
                        initMaterial(cropInstructFormViewDto, ent);
                    }
                }
            }
        }
    }

    /**
     * 初始化材料
     *
     * @param cropInstructFormViewDto 裁剪指令表单视图dto
     * @param ent                     ent
     */
    private void initMaterial(CropInstructFormViewDto cropInstructFormViewDto, Map.Entry<String, String> ent) {
        if (ent.getKey().equals("materialName")) {
            cropInstructFormViewDto.setMaterialName(ent.getValue());
        }
        if (ent.getKey().equals("materialCode")) {
            cropInstructFormViewDto.setMaterialCode(ent.getValue());
        }
        if (ent.getKey().equals("itemColour")) {
            cropInstructFormViewDto.setItemColour(ent.getValue());
        }
    }

    /**
     * 初始颜色
     *
     * @param cropInstructFormViewDto 裁剪指令表单视图dto
     * @param groupViewDto            组视图dto
     */
    private void initColor(CropInstructFormViewDto cropInstructFormViewDto, ModelColourGroupViewDto groupViewDto) {
        if (ObjectUtil.isNotEmpty(groupViewDto)) {
            cropInstructFormViewDto.setColor(groupViewDto.getColourDetails());
        } else {
            log.info("批量根据获取获取对应的颜色为空");
        }
    }

    /**
     * init模型
     *
     * @param cropInstructFormViewDto 裁剪指令表单视图dto
     * @param dto                     到
     */
    private void initModel(CropInstructFormViewDto cropInstructFormViewDto, ModelViewDto dto) {
        if (!Objects.isNull(dto)) {
            cropInstructFormViewDto.setModelCode(dto.getModelCode());
            cropInstructFormViewDto.setStyleClassifyName(dto.getStyleClassifyName());
            cropInstructFormViewDto.setQuarterDictionaryDetailName(dto.getQuarterDictionaryDetailName());
            cropInstructFormViewDto.setStageDictionaryDetailName(dto.getStageDictionaryDetailName());
            if (CollectionUtil.isNotEmpty(dto.getImgUrlList())) {
                cropInstructFormViewDto.setImage(dto.getImgUrlList().get(0));
            }
        }
    }

    /**
     * init撒布器详细信息
     *
     * @param cropInstructFormViewDto      裁剪指令表单视图dto
     * @param spreaderDetailList           撒布机详细清单
     * @param clothBySpreaderDetailIdGroup 布料按布料器细节id组
     */
    private void initSpreaderDetail(CropInstructFormViewDto cropInstructFormViewDto, List<InstructSpreaderDetail> spreaderDetailList, Map<String, List<InstructSpreaderDetailClothViewDto>> clothBySpreaderDetailIdGroup) {
        if (CollUtil.isNotEmpty(spreaderDetailList)) {
            Integer sumStorey = spreaderDetailList.stream().map(InstructSpreaderDetail::getSpreaderStorey).reduce(Integer::sum).orElse(0);
            cropInstructFormViewDto.setSumStorey(sumStorey);

            //卷包数据
            List<InstructSpreaderDetailClothViewDto> instructSpreaderDetailClothList = new ArrayList<>();
            for (InstructSpreaderDetail instructSpreaderDetail : spreaderDetailList) {
                List<InstructSpreaderDetailClothViewDto> spreaderDetailClothViewDtos = clothBySpreaderDetailIdGroup.get(instructSpreaderDetail.getId());
                if (CollUtil.isNotEmpty(spreaderDetailClothViewDtos)) {
                    spreaderDetailClothViewDtos.forEach(f -> f.setBedNum(instructSpreaderDetail.getBedNum()));
                    instructSpreaderDetailClothList.addAll(spreaderDetailClothViewDtos);
                }
            }
            cropInstructFormViewDto.setToolTipTableList(instructSpreaderDetailClothList);
        }
    }

    private Map<String, Integer> getCropInstructFormMap(List<CropInstructFormViewDto> infoList) {
        Map<String, Integer> formIdAndAllocatedStorey = new HashMap<>();
        List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().instructFormIdList(infoList.stream().map(CropInstructFormViewDto::getId).toList()).build());
        if (CollUtil.isNotEmpty(instructFormAllocations)) {
            formIdAndAllocatedStorey = instructFormAllocations.stream().collect(Collectors.groupingBy(InstructFormAllocation::getInstructFormId, Collectors.summingInt(InstructFormAllocation::getAllocatedStorey)));
        }
        return formIdAndAllocatedStorey;
    }

    private Map<String, List<InstructSpreaderDetailClothViewDto>> getInstruuctSpreaderDetailMap(List<String> instructFormIdList) {
        Map<String, List<InstructSpreaderDetailClothViewDto>> clothBySpreaderDetailIdGroup = new HashMap<>();
        InstructSpreaderDetailClothQueryDto detailClothQueryDto = InstructSpreaderDetailClothQueryDto.builder().instructFormIdList(instructFormIdList).build();
        detailClothQueryDto.setSortColumn("+instructSpreaderDetailId,+rollsNumber");
        List<InstructSpreaderDetailCloth> spreaderDetailCloths = instructSpreaderDetailClothBiz.queryList(detailClothQueryDto);
        if (CollUtil.isNotEmpty(spreaderDetailCloths)) {
            List<InstructSpreaderDetailClothViewDto> spreaderDetailClothViewDtos = InstructSpreaderDetailClothMapper.INSTANCE.entityList2ViewDtoList(spreaderDetailCloths);
            clothBySpreaderDetailIdGroup = spreaderDetailClothViewDtos.stream().collect(Collectors.groupingBy(InstructSpreaderDetailClothViewDto::getInstructSpreaderDetailId));
        }
        return clothBySpreaderDetailIdGroup;
    }

    private Map<String, ProductCropPlanTimesViewDto> getStringProductCropPlanTimesViewDtoMap(List<CropInstructFormViewDto> infoList, Map<String, ProductCropPlanTimesViewDto> planTimesViewDtoMap) {
        List<String> cropPlanTimesIdList = infoList.stream().map(CropInstructFormViewDto::getCropPlanTimesId).toList();
        List<ProductCropPlanTimesViewDto> productCropPlanTimesViewDtoList = productCropPlanTimesClient.queryList(ProductCropPlanTimesQueryDto.builder().idList(cropPlanTimesIdList).build());
        if (CollUtil.isNotEmpty(productCropPlanTimesViewDtoList)) {
            planTimesViewDtoMap = productCropPlanTimesViewDtoList.stream().collect(Collectors.toMap(ProductCropPlanTimesViewDto::getId, Function.identity()));
        }
        return planTimesViewDtoMap;
    }

    private static HashMap<String, List<String>> getBomMaterialMap(Map<String, List<CropInstructFormViewDto>> mapModleIdFormGroup) {
        HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>();
        for (Map.Entry<String, List<CropInstructFormViewDto>> entry : mapModleIdFormGroup.entrySet()) {
            List<String> partCodes = entry.getValue().stream().map(CropInstructFormViewDto::getPartCode).distinct().collect(Collectors.toList());
            //modelId + 布种列表
            modelIdPartCodeGroup.put(entry.getKey(), partCodes);
        }
        return modelIdPartCodeGroup;
    }

    private Map<String, String> getClassMateMap(List<String> cropPlanIdList, Map<String, String> classMap) {
        List<ClassMete> classList = classMeteBiz.list(new LambdaQueryWrapper<ClassMete>()
                .in(ClassMete::getCropPlanId, cropPlanIdList)
                .select(ClassMete::getCropPlanId, ClassMete::getDeptName));
        if (CollUtil.isNotEmpty(classList)) {
            classMap = classList.stream().collect(Collectors.toMap(ClassMete::getCropPlanId, ClassMete::getDeptName, (existing, replacement) -> existing));
        }
        return classMap;
    }

    private Map<String, ModelColourGroupViewDto> getModelColourGroupMap(List<String> articleNoList) {
        Map<String, ModelColourGroupViewDto> groupViewDtoMap = new HashMap<>();
        List<ModelColourGroupViewDto> modelColourGroupViewDtoList = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().colourArticleNoList(articleNoList).build());
        if (CollUtil.isNotEmpty(modelColourGroupViewDtoList)) {
            groupViewDtoMap = modelColourGroupViewDtoList.stream().collect(Collectors.toMap(m -> m.getModelId() + "-" + m.getColourArticleNo(), Function.identity()));
        }
        return groupViewDtoMap;
    }

    private Map<String, ModelViewDto> getModelMap(List<CropInstructFormViewDto> infoList) {
        Map<String, ModelViewDto> modelIdViewMap = new HashMap<>();
        List<ModelViewDto> modelViewDtos = productModelClient.queryAllModelList(ModelQueryDto.builder().idList(infoList.stream().map(CropInstructFormViewDto::getModelId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(modelViewDtos)) {
            modelIdViewMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }
        return modelIdViewMap;
    }


    @Override
    public List<Column> queryDeviceList(String param) {


        //按照部门查询
        String deptId = null;
        if (param != null) {
            JSONObject object = JSON.parseObject(param);
            if (object.containsKey("deptId")) {
                deptId = object.getString("deptId");
            }
        }


        //查询拉布机类型数据
        DataDeviceTypeViewDto deviceTypeViewDto = dataDeviceTypeClient.queryDeviceTypeByModel(DataDeviceTypeQueryDto.builder().typeCode(DeviceTypeEnum.SPREADER.getCode()).build());
        if (deviceTypeViewDto == null) {
            throw new ServiceException("查询不到类型为[001]的拉布机,请维护");
        }
//        String deviceTypeId = "1712750409277222913";

        List<DataDeviceViewDto> dataDeviceViewDtoList = dataDeviceClient.queryDeviceList(DataDeviceQueryDto.builder().accountDeptId(deptId).deviceTypeId(deviceTypeViewDto.getId()).build());

        List<Column> columnList = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(dataDeviceViewDtoList)) {
            dataDeviceViewDtoList.stream().forEach(dataDeviceViewDto -> {
                columnList.add(Column.builder().code(dataDeviceViewDto.getDeviceCode()).name(dataDeviceViewDto.getDeviceName()).build());
            });
        }
        return columnList;
    }


    @Override
    public Column queryPartCodeDevice(String code) {
        //与产品确认该数据写死
//        String deviceTypeId = "1712750409277222913";

        //查询拉布机类型数据
        DataDeviceTypeViewDto deviceTypeViewDto = dataDeviceTypeClient.queryDeviceTypeByModel(DataDeviceTypeQueryDto.builder().typeCode(DeviceTypeEnum.SPREADER.getCode()).build());
        if (deviceTypeViewDto == null) {
            throw new ServiceException("查询不到类型为[001]的拉布机,请维护");
        }

        List<DataDeviceViewDto> dataDeviceViewDtoList = dataDeviceClient.queryDeviceList(DataDeviceQueryDto.builder().deviceTypeId(deviceTypeViewDto.getId()).build());

        List<DataDeviceViewDto> dataDeviceViewDtoList1 = dataDeviceViewDtoList.stream().filter(dto -> dto.getDeviceCode().equals(code)).collect(Collectors.toList());
        Column column = new Column();
        if (CollectionUtil.isNotEmpty(dataDeviceViewDtoList1)) {
            DataDeviceViewDto dataDeviceViewDto = dataDeviceViewDtoList1.stream().findFirst().orElse(null);
            if (dataDeviceViewDto == null) {
                return column;
            }

            String ns = dataDeviceViewDto.getDevicePositionName();
            if (ObjectUtil.isNotEmpty(ns)) {
                String key = ns.split("\\[")[0];
                String value = ns.split("\\[")[1].replace("]", "");
                column = Column.builder().code(key).name(value).build();
            }

        }
        return column;
    }

    @Override
    public List<InstructSpreaderGetVo> queryListSpreader(CropInstructFormQueryDto cropInstructFormQueryDto) {
        if (cropInstructFormQueryDto.getCropTimes() != null) {

            List<Byte> spreaderStatusList = Arrays.asList(SpreaderStatus.WAITSPREADER.getValue().byteValue(), SpreaderStatus.PARTSPREADER.getValue().byteValue());


            InstructFromAllQueryDto allQueryDto = InstructFromAllQueryDto
                    .builder()
                    .cropTimes(cropInstructFormQueryDto.getCropTimes())
//                    .spreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue())
                    .spreaderStatusList(spreaderStatusList)
                    .build();
            List<InstructFromAll> instructFromAlls = instructFromAllBiz.queryList(allQueryDto);
            if (CollUtil.isNotEmpty(instructFromAlls)) {
                List<String> instructFromAllIdList = instructFromAlls.stream().map(InstructFromAll::getId).toList();
                cropInstructFormQueryDto.setCropInstructFormAllIdList(instructFromAllIdList);
            } else {
                //查询一个固定查不到即可
                cropInstructFormQueryDto.setCropInstructFormAllId("0");
            }
        }


        //获取裁剪任务单
        List<Integer> spreaderStatusList = Arrays.asList(SpreaderStatus.WAITSPREADER.getValue(), SpreaderStatus.PARTSPREADER.getValue());
        cropInstructFormQueryDto.setSpreaderStatusList(spreaderStatusList);
        //因为更新唛架需求，部分拉布不能删除，需要查询没停用的裁剪任务
        cropInstructFormQueryDto.setStopUseStatus(Boolean.FALSE);
        List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryListSpreader(cropInstructFormQueryDto);

        List<CropInstructFormViewDto> cropInstructFormViewDtoList = InstructFormMapper.INSTANCE.entity2ViewDto(cropInstructFormList);

        if (CollectionUtil.isEmpty(cropInstructFormList)) {
            return null;
        }

        return getInstructSpreaderGetVos(cropInstructFormViewDtoList);
    }

    /**
     * 查询裁剪任务单列表---> 部分完成、已完成(查询拉布记录)
     *
     * @param cropInstructFormQueryDto
     * @return
     */
    @Override
    public PageInfo<InstructSpreaderGetVo> queryListRecordSpreaderPage(CropInstructFormQueryDto cropInstructFormQueryDto) {

        if (cropInstructFormQueryDto.getCropTimes() != null) {
            InstructFromAllQueryDto fromAllQueryDto = InstructFromAllQueryDto.builder().spreaderId(cropInstructFormQueryDto.getSpreaderId()).cropTimes(cropInstructFormQueryDto.getCropTimes()).build();
            List<InstructFromAll> instructFromAllList = instructFromAllBiz.queryList(fromAllQueryDto);
            if (CollUtil.isEmpty(instructFromAllList)) {
                return null;
            }

            List<String> instructFromAllIdList = instructFromAllList.stream().map(InstructFromAll::getId).toList();

            cropInstructFormQueryDto.setCropInstructFormAllIdList(instructFromAllIdList);
        }

        List<Integer> spreaderStatusList = Arrays.asList(SpreaderStatus.ONSPREADER.getValue(), SpreaderStatus.PARTSPREADER.getValue());
        cropInstructFormQueryDto.setSpreaderStatusList(spreaderStatusList);
        PageInfo<CropInstructFormViewDto> pageInfo = cropInstructFormBiz.queryCropInstructFormPage(cropInstructFormQueryDto);
        if (ObjectUtil.isEmpty(pageInfo)) {
            return null;
        }


        List<InstructSpreaderGetVo> instructSpreaderGetVoList = getInstructSpreaderGetVos(pageInfo.getList());

        //4、返回数据
        PageInfo<InstructSpreaderGetVo> voPageInfo = new PageInfo<>();
        BeanUtil.copyProperties(pageInfo, voPageInfo);
        voPageInfo.setList(instructSpreaderGetVoList);
        return voPageInfo;
    }


    @Override
    public ColumnList listOptions() {

        //季度
        List<Column> jduList = new ArrayList<>();

        //阶段
        List<Column> jdList = new ArrayList<>();

        //品名
        List<Column> pmList = new ArrayList<>();

        //布种
        List<Column> partList = new ArrayList<>();

        //领料
        List<Column> llList = new ArrayList<>();

        //裁剪
        List<Column> cjList = new ArrayList<>();

        //拉布
        List<Column> lbList = new ArrayList<>();

        llList.add(Column.builder().code(PickingStatus.OFFPICKING.getValue().toString()).name(PickingStatus.OFFPICKING.getCode()).build());
        llList.add(Column.builder().code(PickingStatus.ONPICKING.getValue().toString()).name(PickingStatus.ONPICKING.getCode()).build());


        cjList.add(Column.builder().code(CropStatus.ONCROP.getValue().toString()).name(CropStatus.ONCROP.getCode()).build());
        cjList.add(Column.builder().code(CropStatus.WAITCROP.getValue().toString()).name(CropStatus.WAITCROP.getCode()).build());

        lbList.add(Column.builder().code(SpreaderStatus.ONSPREADER.getValue().toString()).name(SpreaderStatus.ONSPREADER.getCode()).build());
        lbList.add(Column.builder().code(SpreaderStatus.WAITSPREADER.getValue().toString()).name(SpreaderStatus.WAITSPREADER.getCode()).build());
        lbList.add(Column.builder().code(SpreaderStatus.WAITALLOCATION.getValue().toString()).name(SpreaderStatus.WAITALLOCATION.getCode()).build());


        ModelConditionDto modelConditionDto = productModelClient.queryModelConditionList(ModelViewDto.builder().build());

        if (modelConditionDto != null) {

            if (CollectionUtil.isNotEmpty(modelConditionDto.getQuarlist())) {
                modelConditionDto.getQuarlist().stream().forEach(commonSelectDto -> {
                    jduList.add(Column.builder().code(commonSelectDto.getCode()).name(commonSelectDto.getName()).build());
                });
            }
            if (CollectionUtil.isNotEmpty(modelConditionDto.getStaglist())) {
                modelConditionDto.getStaglist().stream().forEach(commonSelectDto -> {
                    jdList.add(Column.builder().code(commonSelectDto.getCode()).name(commonSelectDto.getName()).build());
                });
            }
            if (CollectionUtil.isNotEmpty(modelConditionDto.getClasslist())) {
                modelConditionDto.getClasslist().stream().forEach(commonSelectDto -> {
                    pmList.add(Column.builder().code(commonSelectDto.getCode()).name(commonSelectDto.getName()).build());
                });
            }
            if (CollectionUtil.isNotEmpty(modelConditionDto.getPartlist())) {
                modelConditionDto.getPartlist().stream().forEach(commonSelectDto -> {
                    partList.add(Column.builder().code(commonSelectDto.getCode()).name(commonSelectDto.getName()).build());
                });
            }
        }

        return ColumnList.builder().jduList(jduList.stream().distinct().collect(Collectors.toList())).jdList(jdList.stream().distinct().collect(Collectors.toList())).pmList(pmList.stream().distinct().collect(Collectors.toList())).partList(partList.stream().distinct().collect(Collectors.toList())).llList(llList.stream().distinct().collect(Collectors.toList())).cjList(cjList.stream().distinct().collect(Collectors.toList())).lbList(lbList.stream().collect(Collectors.toList())).build();
    }

    @Override
    public PickingDetailViewVo queryFabricPickingDetail(String instructFormId) {

/*        //跟老接口数据做兼容
        String instructFormId = instructFormOrAllocationId;
        //这里做兼容,从裁剪任务分配列表进来的数据直接查询任务分配，查询不到才查任务
        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(instructFormOrAllocationId);
        if (ObjectUtil.isNotEmpty(formAllocation)){
            instructFormId = formAllocation.getInstructFormId();
        }*/

        CropInstructForm cropInstructForm = cropInstructFormBiz.queryById(instructFormId);
        if (cropInstructForm == null) {
            throw new ServiceException("当前主键查询不到裁剪任务");
        }


        List<FabricPickingDetailViewDto> fabricPickingDetailViewDtoList = fabricPickingClient.queryFabricPicking(FabricPickingQueryDto.builder().eqInstructFormId(cropInstructForm.getId()).build());
        List<FabricPickingDetailGetVo> fabricPickingDetailGetVoList = FabricPickingDetailMapper.INSTANCE.view2get(fabricPickingDetailViewDtoList);

        ProductCropPlanTimesQueryDto planTimesQueryDto = ProductCropPlanTimesQueryDto
                .builder()
                .id(cropInstructForm.getCropPlanTimesId())
                .build();
        ProductCropPlanTimesViewDto productCropPlanTimesViewDto = productCropPlanTimesClient.queryModel(planTimesQueryDto);

        CropPlanTimesGetVo cropPlanTimesGetVo = ProductCropPlanTimesMapper.INSTANCE.view2get(productCropPlanTimesViewDto);
        //裁次  ---> 如果没分配指令单是没有裁次这一说法的
        if (StrUtil.isNotBlank(cropInstructForm.getCropInstructFormAllId())) {
            InstructFromAll instructFromAll = instructFromAllBiz.queryById(cropInstructForm.getCropInstructFormAllId());
            //裁次---> 这个其实是裁剪指令单的裁次，没有就说明没分配裁剪指令单
            cropPlanTimesGetVo.setCropTimes(instructFromAll.getCropTimes());
        } else {
            cropPlanTimesGetVo.setCropTimes(null);
        }
        List<CropPlanTimesDetailGetVo> timesDetailList = cropPlanTimesGetVo.getTimesDetailList();
        //唛架长
        BigDecimal markerLength = timesDetailList.stream().map(CropPlanTimesDetailGetVo::getMarkerLength).reduce(BigDecimal.ZERO, BigDecimal::add);
        cropPlanTimesGetVo.setMarkerLength(markerLength);


        //组装合并数据

        Map<Integer, List<CropPlanTimesDetailGetVo>> integerListMapTimes = cropPlanTimesGetVo.getTimesDetailList().stream().collect(Collectors.groupingBy(CropPlanTimesDetailGetVo::getMarkerBedNum));
//        Map<Integer, List<CropPlanTimesDetailGetVo>> integerListMapTimes = cropPlanTimesGetVo.getTimesDetailList().stream().collect(Collectors.groupingBy(CropPlanTimesDetailGetVo::getInstructFormBedNum));

        for (Map.Entry<Integer, List<CropPlanTimesDetailGetVo>> integerListEntry : integerListMapTimes.entrySet()) {
            Integer count = integerListEntry.getValue().size();
            integerListEntry.getValue().stream().forEach(cropPlanTimesDetailGetVo -> {
                cropPlanTimesDetailGetVo.setSizeMarker_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                cropPlanTimesDetailGetVo.setMarkerPropLength_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                cropPlanTimesDetailGetVo.setCurrentStorey_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                cropPlanTimesDetailGetVo.setUseMarker_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                cropPlanTimesDetailGetVo.setImageNum_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                cropPlanTimesDetailGetVo.setInstructFormBedNum_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                cropPlanTimesDetailGetVo.setUsedStorey_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
                cropPlanTimesDetailGetVo.setUsedMarker_cellConfig(PrintSpanVO.builder().rowSpan(count).build());
            });
        }
        for (Map.Entry<Integer, List<CropPlanTimesDetailGetVo>> integerListEntryLast : integerListMapTimes.entrySet()) {
            integerListEntryLast.getValue().stream().skip(1).forEach(cropPlanTimesDetailGetVo -> {
                cropPlanTimesDetailGetVo.setSizeMarker_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                cropPlanTimesDetailGetVo.setMarkerPropLength_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                cropPlanTimesDetailGetVo.setCurrentStorey_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                cropPlanTimesDetailGetVo.setUseMarker_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                cropPlanTimesDetailGetVo.setImageNum_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                cropPlanTimesDetailGetVo.setInstructFormBedNum_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                cropPlanTimesDetailGetVo.setUsedStorey_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
                cropPlanTimesDetailGetVo.setUsedMarker_cellConfig(PrintSpanVO.builder().rowSpan(1).build());
            });
        }


        PickingDetailViewVo pickingDetailViewVo = PickingDetailViewVo.builder().cropPlanTimesGetVo(cropPlanTimesGetVo).fabricPickingDetailGetVoList(fabricPickingDetailGetVoList).build();

        return pickingDetailViewVo;
    }


    /**
     * 查询打印裁剪计划数据(按照指令单下面的任务查询)
     * 外层的以进对应的裁次展示，其他对应的裁次明细以关联指令单下面其余的任务查询
     *
     * @param cropInfoPostVo
     * @return
     */
    @Override
    public CropPlanTimesGetVo queryAllCropFromPrint(CropInfoPostVo cropInfoPostVo) {

        //查询裁剪分配任务
        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(cropInfoPostVo.getId());
        if (ObjectUtil.isEmpty(formAllocation)) {
            throw new ServiceException("查询不到裁剪任务分配");
        }
        //任务单
        CropInstructForm cropInstructForm = cropInstructFormBiz.queryById(cropInfoPostVo.getInstructFormId());
        if (ObjectUtil.isEmpty(cropInstructForm)) {
            throw new ServiceException("裁剪任务单主键不存在");
        }

        //查询指令单下所有分配任务
        InstructFormAllocationQueryDto allocationQueryDto = InstructFormAllocationQueryDto.builder().cropInstructFormAllId(formAllocation.getCropInstructFormAllId()).build();
        //套装合裁任务处理
        if (StrUtil.isNotBlank(formAllocation.getMergeHostAllocationId())) {
            allocationQueryDto.setMergeHostAllocationIdNotEmpty(true);
        }
        List<InstructFormAllocation> instructFormAllocationList = instructFormAllocationBiz.queryList(allocationQueryDto);
        Map<String, String> timesIdAndFormIdMap = instructFormAllocationList.stream().collect(Collectors.toMap(InstructFormAllocation::getCropPlanTimesId, InstructFormAllocation::getInstructFormId, (v1, v2) -> v1));
        Map<String, Integer> timesIdAndFlowingIdMap = instructFormAllocationList.stream().collect(Collectors.toMap(InstructFormAllocation::getCropPlanTimesId, InstructFormAllocation::getFlowingId, (v1, v2) -> v1));

        //需要把套餐拆分的货号塞进去，特殊处理一下
        Map<String, InstructFormAllocation> allocationMap = instructFormAllocationList.stream().collect(Collectors.toMap(InstructFormAllocation::getCropPlanTimesId, Function.identity(), (v1, v2) -> v1));


        //注：查询拉布记录 且对应的床次
        InstructSpreaderDetailQueryDto detailQueryDto = InstructSpreaderDetailQueryDto.builder()
                .cropInstructFormAllocationIdList(instructFormAllocationList.stream().map(InstructFormAllocation::getId).collect(Collectors.toList()))
                .bedNum(cropInfoPostVo.getBedNumber())
                .build();
        if (StrUtil.isNotBlank(formAllocation.getMergeHostAllocationId())) {
            List<String> allocationIdList = instructFormAllocationList.stream()
                    .map(InstructFormAllocation::getMergeHostAllocationId)
                    .filter(StrUtil::isNotBlank).toList();
            detailQueryDto.setCropInstructFormAllocationIdList(allocationIdList);
        }

        List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(detailQueryDto);
        Map<String, String> planTimesIdAndDetailIdMap = instructSpreaderDetails.stream().collect(Collectors.toMap(InstructSpreaderDetail::getCropPlanTimesId, InstructSpreaderDetail::getId, (v1, v2) -> v1));
        Map<String, Integer> planTimesIdAndSpreaderStoreyMap = instructSpreaderDetails.stream().collect(Collectors.toMap(InstructSpreaderDetail::getCropPlanTimesId, InstructSpreaderDetail::getSpreaderStorey, (v1, v2) -> v1));


        //裁剪任务对应的 ->  裁剪计划裁次表 (仅查询已经拉布的任务，拉布未完全的不展示出来)
        List<ProductCropPlanTimesViewDto> cropPlanTimesViewDtos = productCropPlanTimesClient.queryList(ProductCropPlanTimesQueryDto.builder().idList(instructSpreaderDetails.stream().map(InstructSpreaderDetail::getCropPlanTimesId).distinct().toList()).build());


        List<ProductCropPlanTimesDetailViewDto> cropPlanTimesDetailViewDtos = cropPlanTimesViewDtos.stream().flatMap(m -> m.getTimesDetailList().stream()).toList();
        List<CropPlanTimesDetailGetVo> planTimesDetailGetVos = ProductCropPlanTimesMapper.INSTANCE.viewDeatail2get(cropPlanTimesDetailViewDtos);
        planTimesDetailGetVos = planTimesDetailGetVos.stream().filter(i -> i.getArticleNo().equals(cropInstructForm.getArticleNo())).toList();
        if (CollUtil.isNotEmpty(planTimesDetailGetVos)) {
            planTimesDetailGetVos.forEach(cropPlanTimesDetailGetVo -> {
                //拉布详情id
                cropPlanTimesDetailGetVo.setSpreaderDetailId(planTimesIdAndDetailIdMap.get(cropPlanTimesDetailGetVo.getCropPlanTimesId()));
                //任务id
                cropPlanTimesDetailGetVo.setInstructFormId(timesIdAndFormIdMap.get(cropPlanTimesDetailGetVo.getCropPlanTimesId()));
                //流水id
                cropPlanTimesDetailGetVo.setFlowingId(timesIdAndFlowingIdMap.get(cropPlanTimesDetailGetVo.getCropPlanTimesId()));
                //床次
                cropPlanTimesDetailGetVo.setBedNum(cropInfoPostVo.getBedNumber());
                //层数
                cropPlanTimesDetailGetVo.setSpreaderStorey(planTimesIdAndSpreaderStoreyMap.get(cropPlanTimesDetailGetVo.getCropPlanTimesId()));
                // 补裁顺序号
                cropPlanTimesDetailGetVo.setRestockSortNumber(cropPlanTimesDetailGetVo.getSortNumber());
//            //裁剪任务分配id
//            cropPlanTimesDetailGetVo.setCropInstructFormAllocationId());
                cropPlanTimesDetailGetVo.setSortNumber(null);
                cropPlanTimesDetailGetVo.setSortQuality(null);

                //套装货号特殊处理
                InstructFormAllocation allocation = allocationMap.get(cropPlanTimesDetailGetVo.getCropPlanTimesId());
                if (allocation != null && StrUtil.isNotBlank(allocation.getMergeHostAllocationId())) {
                    cropPlanTimesDetailGetVo.setArticleNo(allocation.getArticleNo());
                    cropPlanTimesDetailGetVo.setPartCode(allocation.getPartCode());
                }


                //顺序号
                CropInfoPostVo newInfoPostVo = CropInfoPostVo.builder().instructFormId(cropPlanTimesDetailGetVo.getInstructFormId()).cropPlanTimesId(cropPlanTimesDetailGetVo.getCropPlanTimesId()).bedNumber(cropInfoPostVo.getBedNumber()).build();
                if (allocation != null) {
                    newInfoPostVo.setCropInstructFormAllocationId(allocation.getId());
                }
                String sortNumber = instructBindService.queryByAll(cropInstructForm, newInfoPostVo, cropPlanTimesDetailGetVo.getMeasures());
                cropPlanTimesDetailGetVo.setSortNumber(sortNumber);



/*            if (ObjectUtil.isNotEmpty(sortNumber)) {
                cropPlanTimesDetailGetVo.setSortNumber(sortNumber);
            }*/
            });
        }

        ProductCropPlanTimesViewDto planTimesViewDto = cropPlanTimesViewDtos.stream().filter(m -> m.getId().equals(cropInstructForm.getCropPlanTimesId())).findFirst().orElse(null);
        if (planTimesViewDto == null) {
            throw new ServiceException("查询不到裁剪计划裁次表");
        }
        CropPlanTimesGetVo cropPlanTimesGetVo = ProductCropPlanTimesMapper.INSTANCE.view2get(planTimesViewDto);
        cropPlanTimesGetVo.setShowPartCode(StrUtil.isNotBlank(planTimesViewDto.getPartCodeMemo()) ? planTimesViewDto.getPartCode() + "/" + planTimesViewDto.getPartCodeMemo() : planTimesViewDto.getPartCode());
        //套装合并裁剪拆分的货号布种，这里需要特殊处理一下
        if (StrUtil.isNotBlank(formAllocation.getMergeHostAllocationId())) {
            cropPlanTimesGetVo.setPartCode(formAllocation.getPartCode());
            cropPlanTimesGetVo.setShowPartCode(formAllocation.getPartCode());
        }
        cropPlanTimesGetVo.setInstructFormId(cropInstructForm.getId());
        cropPlanTimesGetVo.setTimesDetailList(planTimesDetailGetVos);


        // 拉布操作人员名称
        setSpreaderPerson(cropInstructForm, cropPlanTimesGetVo);

        //拉布操作人员名称
//        handleSetSpreaderOperatePersonJoinName(cropInfoPostVo, instructSpreaderDetails, cropPlanTimesGetVo);
        return cropPlanTimesGetVo;
    }

    /**
     * 拉布操作人员名称
     * @param cropInstructForm
     * @param cropPlanTimesGetVo
     */
    private void setSpreaderPerson(CropInstructForm cropInstructForm, CropPlanTimesGetVo cropPlanTimesGetVo) {
        List<DevicePersonViewDto> devicePersonViewDtos = new ArrayList<>();
        List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().cropPlanTimesId(cropInstructForm.getCropPlanTimesId()).build());
        if (CollUtil.isNotEmpty(instructFormAllocations)) {
            InstructFormAllocation instructFormAllocation = instructFormAllocations.get(0);
            if (StrUtil.isNotBlank(instructFormAllocation.getSpreaderId())) {
                List<DataDeviceViewDto> dataDeviceViewDtos = dataDeviceClient.queryDeviceList(DataDeviceQueryDto.builder().deviceCode(instructFormAllocation.getSpreaderId()).build());
                if (CollUtil.isNotEmpty(dataDeviceViewDtos)) {
                    devicePersonViewDtos = dataDevicePersonClient.queryList(DevicePersonQueryDto.builder().deviceId(dataDeviceViewDtos.get(0).getId()).build());
                }
            }
        }
        if (CollUtil.isNotEmpty(devicePersonViewDtos)) {
            List<String> usernameList = devicePersonViewDtos.stream().map(DevicePersonViewDto::getUserName).distinct().toList();
            cropPlanTimesGetVo.setSpreaderOperatePersonJoinName((StringUtils.join(usernameList, ",")));
        }
    }

    /**
     * 拉布操作人员名称
     *
     * @param cropInfoPostVo
     * @param instructSpreaderDetails
     * @param cropPlanTimesGetVo
     */
    private void handleSetSpreaderOperatePersonJoinName(CropInfoPostVo cropInfoPostVo, List<InstructSpreaderDetail> instructSpreaderDetails, CropPlanTimesGetVo cropPlanTimesGetVo) {
        InstructSpreaderDetail instructSpreaderDetail = instructSpreaderDetails.stream().filter(f -> f.getBedNum().equals(cropInfoPostVo.getBedNumber()) && f.getInstructFormId().equals(cropInfoPostVo.getInstructFormId())).findFirst().orElse(null);
        if (instructSpreaderDetail != null && StrUtil.isNotBlank(instructSpreaderDetail.getOperatePersonIdJoin())) {
            List<String> userIdList = Arrays.stream(instructSpreaderDetail.getOperatePersonIdJoin().split(",")).toList();
            List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIdList).build());
            if (CollUtil.isNotEmpty(accountUserViewDtos)) {
                cropPlanTimesGetVo.setSpreaderOperatePersonJoinName(accountUserViewDtos.stream().map(AccountUserViewDto::getName).collect(Collectors.joining(",")));
            }
        }
    }


    /**
     * 修改裁剪时间
     *
     * @param modifyDto 裁剪指示表单修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean modifyCropTimes(CropInstructFormModifyDto modifyDto) {
        if (modifyDto.getCropRealityStartTime() == null && modifyDto.getCropRealityEndTime() == null) {
            throw new ServiceException("参数异常");
        }
        LambdaUpdateWrapper<CropInstructForm> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(CropInstructForm::getId, modifyDto.getId());

        if (modifyDto.getCropRealityStartTime() != null) {
            updateWrapper.set(CropInstructForm::getCropRealityStartTime, modifyDto.getCropRealityStartTime());
        }
        if (modifyDto.getCropRealityEndTime() != null) {
            updateWrapper.set(CropInstructForm::getCropRealityEndTime, modifyDto.getCropRealityEndTime());
            updateWrapper.set(CropInstructForm::getCropStatus, CropStatus.ONCROP.getValue());
        }

        return cropInstructFormBiz.update(updateWrapper);
    }


    /**
     * 领料
     *
     * @param fabricPickingAddDtoList
     * @return
     */
    public Boolean fabricPicking(List<CropInstructFormPostVo> cropinstructformpost, List<FabricPickingAddDto> fabricPickingAddDtoList) {

        boolean flag = fabricPickingClient.addBatch(fabricPickingAddDtoList);
        if (!flag) {
            throw new ServiceException("添加领料失败");
        }

        List<CropInstructForm> cropInstructFormList = InstructFormMapper.INSTANCE.postVo2Entity(cropinstructformpost);

        cropInstructFormList.forEach(cropInstructForm -> cropInstructForm.setPickingStatus(PickingStatus.OFFPICKING.getValue()));

        boolean up = cropInstructFormBiz.updateBatchById(cropInstructFormList);
        if (!up) {
            throw new ServiceException("更新领料状态失败");
        }
        return true;
    }

    /**
     * 查询裁剪任务单详情
     *
     * @param id
     * @return
     */
    @Override
    public CropInstructFormViewDto queryById(String id) {
        CropInstructForm cropInstructForm = cropInstructFormBiz.queryById(id);
        if (ObjectUtil.isEmpty(cropInstructForm)) {
            throw new ServiceException("当前主键查询不到裁剪任务");
        }
        CropInstructFormViewDto cropInstructFormViewDto = InstructFormMapper.INSTANCE.entity2ViewDto(cropInstructForm);

//        if (StrUtil.isNotBlank(cropInstructForm.getCropInstructFormAllId())) {
//            InstructFromAll instructFromAll = instructFromAllBiz.queryById(cropInstructForm.getCropInstructFormAllId());
//            cropInstructFormViewDto.setCropTimes(instructFromAll.getCropTimes());
//        }

        //AB合裁展示的
        String shpwPartCode = cropInstructFormViewDto.getPartCode();
        if (StrUtil.isNotBlank(cropInstructFormViewDto.getPartCodeMemo())) {
            shpwPartCode = cropInstructFormViewDto.getPartCode() + "/" + cropInstructFormViewDto.getPartCodeMemo();
        }
        cropInstructFormViewDto.setShowPartCode(shpwPartCode);

        return cropInstructFormViewDto;
    }

    @Override
    public void exportInstructForm(String productCropPlanId, HttpServletResponse response) {
        List<CropInstructForm> instructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().productCropPlanId(productCropPlanId).build());
        if (CollUtil.isEmpty(instructFormList)) {
            return;
        }
        // 款式信息
        CropInstructForm cropInstructForm = instructFormList.iterator().next();
        ModelViewDto modelViewDto = productModelClient.queryById(cropInstructForm.getModelId());
        // 裁剪计划裁次信息
        List<ProductCropPlanTimesViewDto> cropPlanTimesViewDtoList = productCropPlanTimesClient.queryList(ProductCropPlanTimesQueryDto.builder().eqCropPlanId(productCropPlanId).build());
        Map<String, Integer> cropPlanTimesMap = new HashMap<>();
        Map<String, ProductCropPlanTimesViewDto> timesViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(cropPlanTimesViewDtoList)) {
            cropPlanTimesMap = cropPlanTimesViewDtoList.stream().collect(Collectors.toMap(ProductCropPlanTimesViewDto::getId, ProductCropPlanTimesViewDto::getCurrentStorey));
            timesViewDtoMap = cropPlanTimesViewDtoList.stream().collect(Collectors.toMap(ProductCropPlanTimesViewDto::getId, Function.identity()));
        }

        // 款式bom信息
        List<String> partCodeList = instructFormList.stream().map(CropInstructForm::getPartCode).collect(Collectors.toList());
        List<ModelBomViewDto> modelBomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder().modelId(cropInstructForm.getModelId()).partCodeList(partCodeList).build());
        Map<String, List<ModelBomViewDto>> modelBomMap = new HashMap<>();
        Map<String, String> arteileNoAndBomIdMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelBomViewDtoList)) {
            // bom表 modelId与partCode非联合唯一
            modelBomMap = modelBomViewDtoList.stream().collect(Collectors.groupingBy(ModelBomViewDto::getPartCode));

            Map<String, String> bomIdAndPartCodeMap = modelBomViewDtoList.stream().collect(Collectors.toMap(ModelBomViewDto::getId, ModelBomViewDto::getPartCode));
            List<String> modelBomIdList = modelBomViewDtoList.stream().map(ModelBomViewDto::getId).toList();
            List<ModelBomItemViewDto> bomItemViewDtos = productModelBomItemClient.queryList(ModelBomItemQueryDto.builder().modelBomIdList(modelBomIdList).build());
            if (CollUtil.isNotEmpty(bomItemViewDtos)) {
                bomItemViewDtos.forEach(f -> {
                    arteileNoAndBomIdMap.put(f.getColourArticleNo() + f.getModelBomId() + bomIdAndPartCodeMap.get(f.getModelBomId()), f.getItemColour());
                });
            }

        }

        List<EasyPoiCropInstructForm> easyPoiCropInstructFormList = BeanUtil.copyToList(instructFormList, EasyPoiCropInstructForm.class);


        for (int i = 0; i < easyPoiCropInstructFormList.size(); i++) {
            EasyPoiCropInstructForm item = easyPoiCropInstructFormList.get(i);
            item.setSerialNumber(i + 1);
            item.setStyleClassifyName(modelViewDto.getStyleClassifyName());
            item.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
            item.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
            item.setCurrentStorey(cropPlanTimesMap.get(item.getCropPlanTimesId()));

            ProductCropPlanTimesViewDto planTimesViewDto = timesViewDtoMap.get(item.getCropPlanTimesId());
            //对部位代码进行处理
            if (StrUtil.isNotBlank(planTimesViewDto.getPartCodeMemo())) {
                item.setShowPartCode(planTimesViewDto.getPartCode() + "/" + planTimesViewDto.getPartCodeMemo());
            } else {
                item.setShowPartCode(planTimesViewDto.getPartCode());
            }
            List<ProductCropPlanTimesDetailViewDto> detailList = planTimesViewDto.getTimesDetailList();
            //唛架配比件数合计
            int sizeMarkerSum = detailList.stream().mapToInt(ProductCropPlanTimesDetailViewDto::getSizeMarker).sum();
            item.setSizeMarkerSum(sizeMarkerSum);
            //马克长损耗
            item.setYardLength(detailList.get(0).getYardLength());


            if (modelBomMap.containsKey(item.getPartCode())) {
                List<ModelBomViewDto> modelBomViewDtos = modelBomMap.get(item.getPartCode());
                ModelBomViewDto modelBomViewDto = modelBomViewDtos.get(0);

                item.setMaterialCode(modelBomViewDto.getMaterialCode());
                item.setMaterialName(modelBomViewDto.getMaterialName());
                item.setUnit(modelBomViewDto.getUnit());

                //颜色
                String itemColour = getItemColour(arteileNoAndBomIdMap, item, modelBomViewDtos);
                item.setItemColour(itemColour);

            }
            item.setSizeOrderNum(simplifyOrderNum(item.getSizeOrderNum()));

            //导出新增-颜色、数量、唛架长度
            item.setQualityTotal(item.getCurrentStorey() * item.getSizeMarkerSum());
            item.setMarkerLength(detailList.get(0).getMarkerLength());


        }


        List<Map<String, Object>> sheetsList = new ArrayList<>();

        //裁剪任务
        // 创建参数对象（用来设定excel得sheet得内容等信息）
        ExportParams easyPoiCropInstructFormParams = new ExportParams();
        // 设置sheet得名称
        easyPoiCropInstructFormParams.setSheetName(productCropPlanId + "-裁剪任务");
        // 创建sheet1使用得map
        Map<String, Object> deptExportMap = new HashMap<>();
        // title的参数为ExportParams类型，目前仅仅在ExportParams中设置了sheetName
        deptExportMap.put("title", easyPoiCropInstructFormParams);
        // 模版导出对应得实体类型
        deptExportMap.put("entity", EasyPoiCropInstructForm.class);
        // sheet中要填充得数据
        deptExportMap.put("data", easyPoiCropInstructFormList);
        sheetsList.add(deptExportMap);

        //用量合计
        // 创建参数对象（用来设定excel得sheet得内容等信息）

        //反查product 裁剪计划展示的用量合计
        ProductCropPlanViewDto productCropPlanViewDto = productCropPlanClient.querySumById(productCropPlanId);
        if (ObjectUtil.isNotEmpty(productCropPlanViewDto)) {
            List<ProductCropPlanSumViewDto> sumList = productCropPlanViewDto.getSumList();
            if (CollUtil.isNotEmpty(sumList)) {
                List<EasyPoiCropInstructFormSum> cropInstructFormSumList = BeanUtil.copyToList(sumList, EasyPoiCropInstructFormSum.class);

                EasyPoiCropInstructFormSum cropInstructFormSum1 = new EasyPoiCropInstructFormSum();
                cropInstructFormSumList.add(cropInstructFormSum1);

                EasyPoiCropInstructFormSum cropInstructFormSum2 = new EasyPoiCropInstructFormSum();
                cropInstructFormSum2.setQuality(productCropPlanViewDto.getAllSum());
                cropInstructFormSum2.setColor("合计");
                cropInstructFormSumList.add(cropInstructFormSum2);

                ExportParams cropInstructFormSumParams = new ExportParams();
                cropInstructFormSumParams.setSheetName("用量合计");
                // 创建sheet2使用得map
                Map<String, Object> empExportMap = new HashMap<>();
                empExportMap.put("title", cropInstructFormSumParams);
                empExportMap.put("entity", EasyPoiCropInstructFormSum.class);
                empExportMap.put("data", cropInstructFormSumList);
                sheetsList.add(empExportMap);

            }
        }


        try {
            Workbook workbook = ExcelExportUtil.exportExcel(sheetsList, ExcelType.XSSF);
            response.setCharacterEncoding("UTF-8");
            response.setHeader("content-Type", "application/vnd.ms-excel");
            // 就像核心方法所示，导出.xlsx文件后，导入会报错，所以我就用写死.xls文件了，fileName，对应文件名
            response.setHeader("Content-Disposition",
                    "attachment;filename=" + URLEncoder.encode(productCropPlanId + "-裁剪任务" + ".xls", "UTF-8"));
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            // 写完数据关闭流
            outputStream.flush();
            outputStream.close();
//            workbook.close();
        } catch (IOException e) {
            log.error(e.getMessage(), e);
            throw new ServiceException(e.getMessage());
        }


//        ExcelUtil.exportExcel(easyPoiCropInstructFormList, productCropPlanId + "-裁剪任务", EasyPoiCropInstructForm.class, response);
    }

    private String getItemColour(Map<String, String> arteileNoAndBomIdMap, EasyPoiCropInstructForm item, List<ModelBomViewDto> modelBomViewDtos) {
        String itemColour = "";
        List<String> itemColorList = modelBomViewDtos.stream().map(m -> arteileNoAndBomIdMap.get(item.getArticleNo() + m.getId() + m.getPartCode())).filter(Objects::nonNull).toList();
        if (CollUtil.isNotEmpty(itemColorList)) {
            itemColour = itemColorList.get(0);
        }
        return itemColour;
    }

    /**
     * 处理领料信息
     *
     * @param fabricObject
     * @return
     */
    @Override
    public boolean addFabricPicking(FabricObject fabricObject) {
        List<FabricPickingAddDto> fabricPickingAddDtoList = getFabricPickingAddDtos(fabricObject);

        boolean flag = fabricPicking(fabricObject.getCropinstructformpost(), fabricPickingAddDtoList);

        return flag;
    }

    /**
     * 撤销分配
     *
     * @param instructFormIdList
     * @return
     */
    @Override
    public Boolean revokeAllocation(List<String> instructFormIdList) {

        List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(instructFormIdList).build());
        if (CollUtil.isEmpty(cropInstructFormList)) {
            throw new ServiceException("选择撤销分配数据异常");
        }
        List<CropInstructForm> filterInstructFormList = cropInstructFormList.stream().filter(f -> f.getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue())).toList();
        if (CollUtil.isEmpty(filterInstructFormList) || filterInstructFormList.size() != cropInstructFormList.size()) {
            throw new ServiceException("选中的撤销分配数据有已拉布过的");
        }

        //按照工作指令单分组
        Map<String, List<CropInstructForm>> cropInstructFormByAllIdGroup = cropInstructFormList.stream().collect(Collectors.groupingBy(CropInstructForm::getCropInstructFormAllId));

        //工作指令单id
        List<String> cropInstructFormAllIdList = cropInstructFormList.stream().map(CropInstructForm::getCropInstructFormAllId).distinct().toList();

        List<InstructFromAll> instructFromAlls = instructFromAllBiz.queryList(InstructFromAllQueryDto.builder().idList(cropInstructFormAllIdList).build());
        if (CollUtil.isEmpty(instructFromAlls)) {
            throw new ServiceException("找不到工作指令单");
        }

        List<String> delIdList = new ArrayList<>();
        List<InstructFromAll> updateFromAllList = new ArrayList<>();
        for (InstructFromAll instructFromAll : instructFromAlls) {

            List<CropInstructForm> cropInstructForms = cropInstructFormByAllIdGroup.get(instructFromAll.getId());
            int jobNum = Integer.parseInt(instructFromAll.getJobNum());

            //当前指令单下全部撤销任务，删除指令单
            if (jobNum == cropInstructForms.size()) {
                delIdList.add(instructFromAll.getId());
            } else {
                int newJobNum = jobNum - cropInstructForms.size();
                instructFromAll.setJobNum(String.valueOf(newJobNum));
                updateFromAllList.add(instructFromAll);
            }
        }

        cropInstructFormList.forEach(f -> {
            f.setCropInstructFormAllId("");
            f.setSpreaderStatus(SpreaderStatus.WAITALLOCATION.getValue());
        });


        //修改或者删除裁剪指令单、裁剪任务
        if (CollUtil.isNotEmpty(delIdList)) {
            instructFromAllBiz.removeByIds(delIdList);
        }
        if (CollUtil.isNotEmpty(updateFromAllList)) {
            instructFromAllBiz.updateBatchById(updateFromAllList);
        }


        return cropInstructFormBiz.updateBatchById(cropInstructFormList);
    }


    /**
     * 撤销裁剪任务分配
     *
     * @param formAllocationIdList
     * @return
     */
    @Override
    public Boolean revokeFormAllocation(List<String> formAllocationIdList) {

        //任务分配数据
        List<InstructFormAllocation> formAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().idList(formAllocationIdList).build());
        if (CollUtil.isEmpty(formAllocations)) {
            throw new ServiceException("选择撤销裁剪任务分配查询不到");
        }
        List<InstructFormAllocation> filterList = formAllocations.stream().filter(f -> f.getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue().byteValue())).toList();
        if (CollUtil.isEmpty(filterList) || filterList.size() != formAllocations.size()) {
            throw new ServiceException("选中的撤销分配数据有已拉布过的");
        }

        //按照工作指令单分组
        Map<String, List<InstructFormAllocation>> allocationByAllIdGroup = formAllocations.stream().collect(Collectors.groupingBy(InstructFormAllocation::getCropInstructFormAllId));

        //工作指令单
        List<InstructFromAll> instructFromAlls = instructFromAllBiz.queryList(InstructFromAllQueryDto.builder().idList(formAllocations.stream().map(InstructFormAllocation::getCropInstructFormAllId).distinct().toList()).build());
        if (CollUtil.isEmpty(instructFromAlls)) {
            throw new ServiceException("找不到工作指令单");
        }

        //查询工作指令单处理删除工作指令单数据
        List<String> delIdList = new ArrayList<>();
        List<InstructFromAll> updateFromAllList = new ArrayList<>();
        instructFromAlls.forEach(instructFromAll -> {
            List<InstructFormAllocation> instructFormAllocations = allocationByAllIdGroup.get(instructFromAll.getId());
            int jobNum = Integer.parseInt(instructFromAll.getJobNum());

            //当前指令单下全部撤销任务，删除指令单
            if (jobNum == instructFormAllocations.size()) {
                delIdList.add(instructFromAll.getId());
            } else {
                int newJobNum = jobNum - instructFormAllocations.size();
                instructFromAll.setJobNum(String.valueOf(newJobNum));
                updateFromAllList.add(instructFromAll);
            }
        });


        //更新裁剪任务分配状态(只要撤销裁剪任务分配，那么裁剪任务单的状态一定是待分配)
        List<CropInstructForm> cropInstructForms = formAllocations.stream()
                .map(InstructFormAllocation::getInstructFormId)
                .distinct()
                .map(m -> CropInstructForm.builder().id(m).spreaderStatus(SpreaderStatus.WAITALLOCATION.getValue()).build()).toList();


        //修改或者删除裁剪指令单、裁剪任务
        if (CollUtil.isNotEmpty(delIdList)) {
            instructFromAllBiz.removeByIds(delIdList);
        }

        //更新裁剪指令单
        if (CollUtil.isNotEmpty(updateFromAllList)) {
            instructFromAllBiz.updateBatchById(updateFromAllList);
        }

        //更新状态
        boolean updateFlg = cropInstructFormBiz.updateBatchById(cropInstructForms);
        //删除状态
        boolean removeFlg = instructFormAllocationBiz.removeBatchByIds(formAllocationIdList);

        return updateFlg && removeFlg;
    }


    /**
     * 查询拉布裁剪报表
     */
    @Override
    public PageInfo<ObjectNode> queryInstructFormReportNew(CropInstructFormQueryDto queryCropCropInstructFormDto, ObjectNode mergeNode, Boolean paging) {

        //查询条件做生产单后面兼容
        //1、查询校验
        String modelId = queryCropCropInstructFormDto.getModelId();
        if (StrUtil.isBlank(modelId)) {
            throw new ServiceException("请输入款号");
        }
        //查询款式
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);
        if (modelViewDto == null) {
            throw new ServiceException("当前款式不存在");
        }

        // 获取套装标识
        Map<String, String> modelColourpMap = getModelColourpMap(modelId);

        List<InstructSettingSortViewDto> settingSortViewDtos = instructSettingSortClient
                .queryList(InstructSettingSortQueryDto.builder().modelId(modelId)
                        .countryNameJoint(queryCropCropInstructFormDto.getCountry()).build());
        if (CollUtil.isEmpty(settingSortViewDtos)) {
            throw new ServiceException("查询无工作指令单信息");
        }

        Map<String, String> instructFormIdAndCountryMap = new HashMap<>();
        //查询条件初始化
        InstructFormCropSortQueryDto cropSortQueryDto = querySortInit(queryCropCropInstructFormDto, modelViewDto, instructFormIdAndCountryMap);
        //分页查询顺序号,数据太多了
        PageInfo<InstructFormCropSortViewDto> dtoPageInfo = null;
        List<InstructFormCropSortViewDto> instructFormCropSortViewDtos = new ArrayList<>();
        if (paging) {
            dtoPageInfo = instructFormCropSortClient.page(cropSortQueryDto);
        } else {
            // 导出查询全部数据
            instructFormCropSortViewDtos = instructFormCropSortClient.queryList(cropSortQueryDto);
        }
        List<InstructFormCropSortViewDto> cropSortViewDtos;
        if (dtoPageInfo != null) {
            cropSortViewDtos = dtoPageInfo.getList();
        } else {
            cropSortViewDtos = instructFormCropSortViewDtos;
        }

        if (CollUtil.isEmpty(cropSortViewDtos)) {
            throw new ServiceException("相关查询条件查询不到顺序号数据");
        }

        List<MarkerPropViewDto> markerPropViewDtos = markerPropClient.queryList(MarkerPropQueryDto.builder().styleId(modelViewDto.getId()).build());
        Map<String, List<MarkerPropViewDto>> markerPropViewDtoMap = new HashMap<>();
        //过滤款式裁片布种
        List<String> partCodeList = new ArrayList<>();
        Map<String, List<MarkerPropViewDto>> partCodeMemoMap = new HashMap<>();
//        List<ModelPartViewDto> modelPartViewDtos = modelPartClient.queryList(ModelPartQueryDto.builder().modelId(modelViewDto.getId()).build());
        if (CollUtil.isNotEmpty(markerPropViewDtos)) {
            partCodeList.addAll(markerPropViewDtos.stream().map(MarkerPropViewDto::getPartCode).distinct().sorted().toList());
            partCodeMemoMap = markerPropViewDtos.stream().filter(m -> StrUtil.isNotBlank(m.getPartCodeMemo())).collect(Collectors.groupingBy(MarkerPropViewDto::getPartCode));
            markerPropViewDtoMap = markerPropViewDtos.stream().collect(Collectors.groupingBy(s -> s.getArticleNo() + "-" + s.getPartCode()));
        }

        List<String> timesIdList = new ArrayList<>();
        Map<String, List<Integer>> timesIdAndNextIdListMap = new HashMap<>();

        // 查询允许生成废票的裁片明细数据
        List<String> modelPartIdList = getModelPartIdList(modelViewDto);
        //顺序号拉布数据
        Map<String, Integer> spreaderAndSortNumMap = new HashMap<>();
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().modelId(modelViewDto.getId()).sortStatus(false).selectColumns(List.of("crop_plan_times_id", "model_part_id", "part_code", "SUM(number)  AS number", "next_id")).groupByColumns(List.of("part_code", "next_id", "model_part_id", "crop_plan_times_id")).nextIdList(cropSortViewDtos.stream().map(InstructFormCropSortViewDto::getSerialNumber).toList()).build());
        if (CollUtil.isNotEmpty(instructFormPrints) && instructFormPrints.stream().anyMatch(Objects::nonNull)) {
            // 过滤款式裁片分包设置 不允许生成菲票的裁片
            instructFormPrints = instructFormPrints.stream().filter(m -> modelPartIdList.contains(m.getModelPartId())).toList();

            spreaderAndSortNumMap.putAll(instructFormPrints.stream().collect(Collectors.toMap(m -> m.getPartCode() + "-" + m.getNextId(), InstructFormPrint::getNumber, (v1, v2) -> v1)));

            timesIdList = instructFormPrints.stream().map(InstructFormPrint::getCropPlanTimesId).distinct().toList();

            timesIdAndNextIdListMap.putAll(instructFormPrints.stream().collect(Collectors.groupingBy(InstructFormPrint::getCropPlanTimesId, Collectors.mapping(InstructFormPrint::getNextId, Collectors.toList()))));
        }


        //分包数据
        Map<String, Integer> fenBaoSortNumMap = getFenBaoSortNumMap(modelViewDto, cropSortViewDtos, modelPartIdList);

        //3.1- 裁剪计划裁次数据(已裁剪数据)
        //数据处理
        HashMap<String, Integer> cropSortNumMap = getCropSortNumMap(timesIdList, modelViewDto, timesIdAndNextIdListMap);

        // 获取双周计划明细数据
        Map<Integer, List<BiweeklyPlanItemViewDto>> biweeklyPlanItemViewDtoMap = new HashMap<>();
        List<Integer> serialNumberList = cropSortViewDtos.stream().map(InstructFormCropSortViewDto::getSerialNumber).distinct().toList();
        List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtos = productBiweeklyPlanItemClient.queryList(BiweeklyPlanItemQueryDto.builder().modelId(modelViewDto.getId()).serialNumberList(serialNumberList).build());
        if (CollUtil.isNotEmpty(biweeklyPlanItemViewDtos)) {
            biweeklyPlanItemViewDtoMap = biweeklyPlanItemViewDtos.stream().collect(Collectors.groupingBy(BiweeklyPlanItemViewDto::getSerialNumber));
        }

        // 获取拉布完成时间
        Map<Integer, List<InstructFormPrint>> integerListMap = new HashMap<>();
        List<InstructFormPrint> instructFormPrints2 = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().modelCode(queryCropCropInstructFormDto.getModelCode()).selectColumns(List.of("crop_plan_times_id", "next_id", "part_code")).nextIdList(serialNumberList).build());
        if (CollUtil.isNotEmpty(instructFormPrints2)) {
            // cropPlanTimesId 去重
            instructFormPrints2 = instructFormPrints2.stream().distinct().toList();
            integerListMap = instructFormPrints2.stream().collect(Collectors.groupingBy(InstructFormPrint::getNextId));
        }

        //查询对应的裁剪任务分配数据(做兼容老的数据)
        InstructFormAllocationQueryDto formAllocationQueryDto = InstructFormAllocationQueryDto.builder().cropPlanTimesIdList(instructFormPrints2.stream().map(InstructFormPrint::getCropPlanTimesId).distinct().toList()).spreaderStatusList(Arrays.asList(SpreaderStatus.ONSPREADER.getValue().byteValue(), SpreaderStatus.PARTSPREADER.getValue().byteValue())).build();
        List<InstructFormAllocation> instructFormAllocationList = instructFormAllocationBiz.queryList(formAllocationQueryDto);
        Map<String, List<InstructFormAllocation>> formGroup = getInstruuctFormAllocationMap(instructFormAllocationList);

        Map<String, List<CropInstructForm>> cropInstructFormMap = getMap(instructFormPrints2);


        //返回列表-->  组装数据
        ArrayList<ObjectNode> objectNodes = new ArrayList<>(cropSortViewDtos.size());

        HashMap<String, Integer> numberMap = new HashMap<>();
        Map<Integer, List<BiweeklyPlanItemViewDto>> finalBiweeklyPlanItemViewDtoMap = biweeklyPlanItemViewDtoMap;
        Map<Integer, List<InstructFormPrint>> finalIntegerListMap = integerListMap;
        Map<String, List<MarkerPropViewDto>> finalMarkerPropViewDtoMap = markerPropViewDtoMap;
        Map<String, List<MarkerPropViewDto>> finalPartCodeMemoMap = partCodeMemoMap;
        cropSortViewDtos.forEach(f -> {
            ObjectNode node = getJsonNodes(f, modelViewDto, instructFormIdAndCountryMap, finalBiweeklyPlanItemViewDtoMap, numberMap);
            node.put("suit", modelColourpMap.get(f.getArticleNo()));
            handlePartCode(queryCropCropInstructFormDto, f, finalIntegerListMap, partCodeList, cropInstructFormMap,
                    formGroup, spreaderAndSortNumMap, node, fenBaoSortNumMap, cropSortNumMap, numberMap, objectNodes, finalMarkerPropViewDtoMap, finalPartCodeMemoMap);
        });

        //合计合并
        mergeNode.put("modelCode", "合计");
        ObjectNode json = JsonUtils.createJson();
//        json.put("rowSpan",1);
        json.put("colSpan", 5);
        mergeNode.putPOJO("modelCode_cellConfig", json);

        ObjectNode json1 = JsonUtils.createJson();
        json1.put("colSpan", 0);

        mergeNode.put("articleNo", "articleNo");
        mergeNode.putPOJO("articleNo_cellConfig", json1);
        mergeNode.put("color", "color");
        mergeNode.putPOJO("color_cellConfig", json1);
        mergeNode.put("nextId", "nextId");
        mergeNode.putPOJO("nextId_cellConfig", json1);
        mergeNode.put("country", "country");
        mergeNode.putPOJO("country_cellConfig", json1);

        Integer totalQuality = 0;
        for (ObjectNode objectNode : objectNodes) {
            totalQuality += Integer.parseInt(objectNode.get("quality").asText());
        }

        mergeNode.put("quality", totalQuality);
        mergeNode.put("btnsStatus", 0);

        //按照布种区分数据
        for (String partCode : partCodeList) {
            //拉布情况
            setNode("spreader", partCode, numberMap, mergeNode);
            //裁剪情况
            setNode("crop", partCode, numberMap, mergeNode);
            //分包情况
            setNode("fenbao", partCode, numberMap, mergeNode);
        }


        //4、返回数据
        PageInfo<ObjectNode> pageInfo = new PageInfo<>();
        BeanUtil.copyProperties(dtoPageInfo, pageInfo);
        pageInfo.setList(objectNodes);
        return pageInfo;
    }

    /**
     *  获取套装标识
     *
     * @param modelId 款式信息
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getModelColourpMap(String modelId) {
        List<ModelColourGroupViewDto> colourGroupViewDtoList = groupClient.queryList(ModelColourGroupQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(colourGroupViewDtoList)) {
            return new HashMap<>();
        }

        return colourGroupViewDtoList.stream().filter(g -> StrUtil.isNotBlank(g.getSuit()))
                .collect(Collectors.toMap(ModelColourGroupViewDto::getColourArticleNo, ModelColourGroupViewDto::getSuit));
    }

    private Map<String, Integer> getFenBaoSortNumMap(ModelViewDto modelViewDto, List<InstructFormCropSortViewDto> cropSortViewDtos, List<String> modelPartIdList) {
        Map<String, Integer> fenBaoSortNumMap = new HashMap<>();
        List<InstructFormPrint> instructFormPrints1 = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().modelId(modelViewDto.getId()).sortStatus(false).selectColumns(List.of("crop_plan_times_id", "model_part_id", "part_code", "SUM(number)  AS number", "next_id")).groupByColumns(List.of("next_id", "part_code", "model_part_id", "crop_plan_times_id")).status(BooleanEnum.YES.getCode()).nextIdList(cropSortViewDtos.stream().map(InstructFormCropSortViewDto::getSerialNumber).toList()).build());
        if (CollUtil.isNotEmpty(instructFormPrints1) && instructFormPrints1.stream().anyMatch(Objects::nonNull)) {
            // 裁剪裁次主键
            List<String> cropPlanTimesIdList = instructFormPrints1.stream().map(InstructFormPrint::getCropPlanTimesId).distinct().toList();
            List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().cropPlanTimesIdList(cropPlanTimesIdList).reportStatus(true).build());
            List<String> yesCropPlanTimesIdList = new ArrayList<>();
            if (CollUtil.isNotEmpty(instructSpreaderDetails)) {
                yesCropPlanTimesIdList = instructSpreaderDetails.stream().map(InstructSpreaderDetail::getCropPlanTimesId).distinct().toList();
            }
            // 过滤款式裁片分包设置 不允许生成菲票的裁片  并且分包裁剪已经报工的
            List<String> finalYesCropPlanTimesIdList = yesCropPlanTimesIdList;
            instructFormPrints1 = instructFormPrints1.stream().filter(m -> modelPartIdList.contains(m.getModelPartId()) && finalYesCropPlanTimesIdList.contains(m.getCropPlanTimesId())).toList();
            fenBaoSortNumMap.putAll(instructFormPrints1.stream().collect(Collectors.toMap(m -> m.getPartCode() + "-" + m.getNextId(), InstructFormPrint::getNumber, (v1, v2) -> v1)));
        }
        return fenBaoSortNumMap;
    }

    private List<String> getModelPartIdList(ModelViewDto modelViewDto) {
        List<String> modelPartIdList = new ArrayList<>();
        List<ModelPartViewDto> modelPartViewDtos = productModelPartClient.queryList(ModelPartQueryDto.builder().modelId(modelViewDto.getId()).build());
        if (CollUtil.isNotEmpty(modelPartViewDtos)) {
            modelPartIdList = modelPartViewDtos.stream().filter(ModelPartViewDto::getGeneratePrintStatus).map(ModelPartViewDto::getId).toList();
        }
        return modelPartIdList;
    }

    private List<String> getDictCodeList() {
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }
        return dictCodeList;
    }

    private static ObjectNode getJsonNodes(InstructFormCropSortViewDto f, ModelViewDto modelViewDto, Map<String, String> instructFormIdAndCountryMap, Map<Integer, List<BiweeklyPlanItemViewDto>> finalBiweeklyPlanItemViewDtoMap, HashMap<String, Integer> numberMap) {
        ObjectNode node = JsonUtils.createJson();
//            objectNodes.add(node);

        node.put("modelCode", modelViewDto.getModelCode());
        node.put("articleNo", f.getArticleNo());
        node.put("color", f.getColour());
        node.put("nextId", f.getSerialNumber());
        node.put("measures", f.getMeasures());
        node.put("country", instructFormIdAndCountryMap.get(f.getInstructFormId()));
        //件数取值顺序号绑定件数
        node.put("quality", f.getQuality());

        // 车间计划配送时间
        if (finalBiweeklyPlanItemViewDtoMap.containsKey(f.getSerialNumber())) {
            List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtoList = finalBiweeklyPlanItemViewDtoMap.get(f.getSerialNumber());
            node.put("plantTime", String.valueOf(biweeklyPlanItemViewDtoList.get(0).getPlantTime()));
        } else {
            node.put("plantTime", "");
        }
        numberMap.merge("quality", f.getQuality(), Integer::sum);

        //冗余字段
        node.put("instructFormCropInfoId", f.getInstructFormCropInfoId());
        node.put("modelId", f.getModelId());
        node.put("productInstructFormId", f.getInstructFormId());
        node.put("btnsStatus", 1);
        return node;
    }

    private Map<String, List<CropInstructForm>> getMap(List<InstructFormPrint> instructFormPrints2) {
        Map<String, List<CropInstructForm>> cropInstructFormMap = new HashMap<>();
        if (CollUtil.isNotEmpty(instructFormPrints2)) {
            CropInstructFormQueryDto formQueryDto = CropInstructFormQueryDto.builder().cropPlanTimesIdList(instructFormPrints2.stream().map(InstructFormPrint::getCropPlanTimesId).distinct().toList()).build();
//            formQueryDto.setSpreaderStatusList(Arrays.asList(SpreaderStatus.ONSPREADER.getValue(), SpreaderStatus.PARTSPREADER.getValue()));
            List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(formQueryDto);
            if (CollUtil.isNotEmpty(cropInstructFormList)) {
                cropInstructFormMap = cropInstructFormList.stream().collect(Collectors.groupingBy(s -> s.getPartCode() + "-" + s.getCropPlanTimesId()));
            }
        }
        return cropInstructFormMap;
    }

    private static void handlePartCode(CropInstructFormQueryDto queryCropCropInstructFormDto, InstructFormCropSortViewDto f,
                                       Map<Integer, List<InstructFormPrint>> finalIntegerListMap, List<String> partCodeList,
                                       Map<String, List<CropInstructForm>> finalCropInstructFormMap, Map<String, List<InstructFormAllocation>> formGroup,
                                       Map<String, Integer> spreaderAndSortNumMap, ObjectNode node, Map<String, Integer> fenBaoSortNumMap,
                                       HashMap<String, Integer> cropSortNumMap, HashMap<String, Integer> numberMap,
                                       ArrayList<ObjectNode> objectNodes, Map<String, List<MarkerPropViewDto>> markerPropViewDtoMap,
                                       Map<String, List<MarkerPropViewDto>> partCodeMemoMap) {

        // 合裁的布种集合
        List<String> partCodeMemoList = getPartCodeMemoList(partCodeMemoMap);


        // 判断是否完成
        boolean isFinish = true;
        // 判断主A是否完成
        boolean isFinishA = true;

        Map<String, List<InstructFormPrint>> instructFormPrintMap = new HashMap<>();
        if (finalIntegerListMap.containsKey(f.getSerialNumber())) {
            List<InstructFormPrint> formPrints = finalIntegerListMap.get(f.getSerialNumber());
            instructFormPrintMap = formPrints.stream().collect(Collectors.groupingBy(InstructFormPrint::getPartCode));
        }
        HashMap<String, Integer> numberLineMap = new HashMap<>();

        if (CollUtil.isEmpty(partCodeList)) {
            isFinish = false;
        }

        //按照布种区分数据
        for (String partCode : partCodeList) {

            String markerPropKey = f.getArticleNo() + "-" + partCode;
            if (!markerPropViewDtoMap.containsKey(markerPropKey) && !partCodeMemoList.contains(markerPropKey)) {
                // 说明当前货号 唛架配比主表没有对应的布种 并且合裁也不包含 就返回 “无”,然后不参与是否完成的判断
                // 页面显示 “无”
                String k1 = "spreader" + partCode;
                node.put(k1, "无");
                HashMap<String, String> map = new HashMap<>(1);
                HashMap<String, Object> map1 = new HashMap<>(1);
                map.put("color", "#dc230d");
                map1.put("style", map);
                node.putPOJO(k1 + "_cellConfig", map1);

                String k2 = "fenbao" + partCode;
                node.put(k2, "无");
                node.putPOJO(k2 + "_cellConfig", map1);

                String k3 = "crop" + partCode;
                node.put(k3, "无");
                node.putPOJO(k3 + "_cellConfig", map1);

                continue;
            }

            String spreaderEndTime = getSpreaderEndTime(finalCropInstructFormMap, formGroup, partCode, instructFormPrintMap);

            // 说明存在合裁的情况
            String partCodeMemo = null;
            if (partCodeMemoMap.containsKey(partCode)) {
                partCodeMemo = partCodeMemoMap.get(partCode).get(0).getPartCodeMemo();
            }

            // 当前存在合裁的情况 布种数量保持一致
//            String partCodeMemo = null;
//            if (CollUtil.isNotEmpty(cropInstructForms)){
//                partCodeMemo = cropInstructForms.get(0).getPartCodeMemo();
//            }

            //拉布情况 对 spreaderSortNum 重新赋值
            Integer spreaderSortNum = spreaderAndSortNumMap.get(partCode + "-" + f.getSerialNumber());
            spreaderSortNum = setSpreaderStyle(f, partCode, spreaderSortNum, node, numberLineMap, spreaderEndTime, partCodeMemo);

            //分包情况
            Integer fenbaoSortNum = fenBaoSortNumMap.get(partCode + "-" + f.getSerialNumber());
            putFenbaoStyle(f, partCode, fenbaoSortNum, node, numberLineMap, partCodeMemo);


            //裁剪情况
//            Integer cropNum = cropSortNumMap.get(partCode + "-" + f.getSerialNumber());
            putCropStyle(f, partCode, fenbaoSortNum, node, numberLineMap, partCodeMemo);


            if (spreaderSortNum != null) {
                if (spreaderSortNum < f.getQuality()) {
                    isFinish = false;
                }
                if (partCode.equals("A")) {
                    if (spreaderSortNum < f.getQuality()) {
                        isFinishA = false;
                    }
                }
            } else {
                isFinish = false;
                isFinishA = false;
            }
        }
        // 过滤查询
        if (fifterSelect(queryCropCropInstructFormDto, isFinish, node, isFinishA)) {
            return;
        }
        numberLineMap.forEach((k, v) -> {
            numberMap.merge(k, v, Integer::sum);
        });
        objectNodes.add(node);
    }

    private static String getSpreaderEndTime(Map<String, List<CropInstructForm>> finalCropInstructFormMap, Map<String, List<InstructFormAllocation>> formGroup, String partCode, Map<String, List<InstructFormPrint>> instructFormPrintMap) {
        String spreaderEndTime = "";
        List<CropInstructForm> cropInstructForms = new ArrayList<>();
        if (instructFormPrintMap.containsKey(partCode)) {
            List<InstructFormPrint> formPrints = instructFormPrintMap.get(partCode);
            String key = partCode + "-" + formPrints.get(0).getCropPlanTimesId();
            if (finalCropInstructFormMap.containsKey(key)) {
                cropInstructForms = finalCropInstructFormMap.get(key);
                if (formGroup.containsKey(cropInstructForms.get(0).getId())) {
                    List<InstructFormAllocation> instructFormAllocations = formGroup.get(cropInstructForms.get(0).getId());
                    spreaderEndTime = LocalDateTimeUtil.format(instructFormAllocations.get(0).getSpreaderRealityEndTime(), DatePattern.NORM_DATE_PATTERN);
                }
            }
        }
        return spreaderEndTime;
    }

    private static List<String> getPartCodeMemoList(Map<String, List<MarkerPropViewDto>> partCodeMemoMap) {
        List<String> partCodeMemoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(partCodeMemoMap)) {
            for (String s : partCodeMemoMap.keySet()) {
                List<MarkerPropViewDto> markerPropViewDtos = partCodeMemoMap.get(s);
                for (MarkerPropViewDto markerPropViewDto : markerPropViewDtos) {
                    char[] partCodeMemoChars = markerPropViewDto.getPartCodeMemo().toCharArray();
                    for (char partCodeChar : partCodeMemoChars) {
                        partCodeMemoList.add(markerPropViewDto.getArticleNo() + "-" + partCodeChar);
                    }
                }
            }
        }
        return partCodeMemoList;
    }

    private static boolean fifterSelect(CropInstructFormQueryDto queryCropCropInstructFormDto, Boolean isFinish, ObjectNode node, Boolean isFinishA) {
        if (isFinish) {
            // 如果有状态查询条件 如果是未完成 则跳过当前循环 不封装数据
            if (StrUtil.isNotBlank(queryCropCropInstructFormDto.getStatus()) && queryCropCropInstructFormDto.getStatus().equals("0")) {
                return true;
            }
            node.put("status", "已完成");
        } else {
            // 如果有状态查询条件 如果是已完成 则跳过当前循环 不封装数据
            if ("1".equals(queryCropCropInstructFormDto.getStatus())) {
                return true;
            }
            node.put("status", "未完成");
        }
        // 主A完成
        if ("2".equals(queryCropCropInstructFormDto.getStatus())) {
            if (!isFinishA) {
                return true;
            }
        }
        return false;
    }


    private HashMap<String, Integer> getCropSortNumMap(List<String> timesIdList, ModelViewDto modelViewDto, Map<String, List<Integer>> timesIdAndNextIdListMap) {
        HashMap<String, Integer> cropSortNumMap = new HashMap<>();
        if (CollUtil.isNotEmpty(timesIdList)) {
            List<BedDetail> bedDetails = bedDetailBiz.queryList(BedDetailQueryDto.builder().modelId(modelViewDto.getId()).cropPlanTimesIdList(timesIdList).cropFlag(Boolean.TRUE).build());
            if (CollUtil.isNotEmpty(bedDetails)) {
                //裁次列表
                Set<String> cropBedDetailFilterStrList = bedDetails.stream().map(m -> m.getCropPlanTimesId() + "-" + m.getBedNum()).collect(Collectors.toSet());
                List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().cropPlanTimesIdList(bedDetails.stream().map(BedDetail::getCropPlanTimesId).toList()).reportStatus(true).build());

                instructSpreaderDetails.forEach(m -> {
                    String timesAndBedNum = m.getCropPlanTimesId() + "-" + m.getBedNum();

                    putCropSortNumMap(m, cropBedDetailFilterStrList, timesAndBedNum, timesIdAndNextIdListMap, cropSortNumMap);

                });
            }
        }
        return cropSortNumMap;
    }

    private static void putCropSortNumMap(InstructSpreaderDetail m, Set<String> cropBedDetailFilterStrList, String timesAndBedNum, Map<String, List<Integer>> timesIdAndNextIdListMap, HashMap<String, Integer> cropSortNumMap) {
        if (cropBedDetailFilterStrList.contains(timesAndBedNum)) {

            List<Integer> sortNumList = timesIdAndNextIdListMap.get(m.getCropPlanTimesId());

            for (Integer nextId : sortNumList.stream().distinct().toList()) {
                if (!cropSortNumMap.containsKey(m.getPartCode() + "-" + nextId)) {
                    cropSortNumMap.put(m.getPartCode() + "-" + nextId, m.getSpreaderStorey());
                } else {
                    cropSortNumMap.merge(m.getPartCode() + "-" + nextId, m.getSpreaderStorey(), Integer::sum);
                }
            }
        }
    }

    private static void putCropStyle(InstructFormCropSortViewDto f, String partCode, Integer cropNum, ObjectNode node, HashMap<String, Integer> numberMap, String partCodeMemo) {
        if (cropNum != null) {
            //防止历史数据问题
            if (cropNum > f.getQuality()) {
                cropNum = f.getQuality();
            }
            String k2 = "crop" + partCode;
            node.put(k2, cropNum);
            numberMap.merge(k2, cropNum, Integer::sum);

            HashMap<String, String> map = new HashMap<>(1);
            HashMap<String, Object> map1 = new HashMap<>(1);
            if (cropNum.equals(f.getQuality())) {
                map.put("color", "#70B603");
            } else {
                map.put("color", "#dc230d");
            }
            map1.put("style", map);
            node.putPOJO(k2 + "_cellConfig", map1);

            // 合裁情况
            if (partCodeMemo != null) {
                //多个布种合裁,用字符拆开，
                List<String> partCodeMemoList = new ArrayList<>();
                char[] partCodeMemoChars = partCodeMemo.toCharArray();
                for (char partCodeChar : partCodeMemoChars) {
                    partCodeMemoList.add(String.valueOf(partCodeChar));
                }
                for (String p : partCodeMemoList) {
                    String k3 = "crop" + p;
                    // 先判断node中是否存在该布种，如果存在，则不再添加
                    if (node.has(k3)) {
                        continue;
                    }
                    node.put(k3, cropNum);
                    numberMap.merge(k3, cropNum, Integer::sum);
                    HashMap<String, String> map2 = new HashMap<>(1);
                    HashMap<String, Object> map3 = new HashMap<>(1);
                    if (cropNum.equals(f.getQuality())) {
                        map2.put("color", "#70B603");
                    } else {
                        map2.put("color", "#dc230d");
                    }
                    map3.put("style", map2);
                    node.putPOJO(k3 + "_cellConfig", map3);
                }
            }
        } else {
            // 不包含 赋值0  包含已经存在则跳过
            String qualityKey = "crop" + partCode;
            if (!node.has(qualityKey)) {
                String k3 = "crop" + partCode;
                node.put(k3, 0);
                HashMap<String, String> map = new HashMap<>(1);
                HashMap<String, Object> map1 = new HashMap<>(1);
                map.put("color", "#dc230d");
                map1.put("style", map);
                node.putPOJO(k3 + "_cellConfig", map1);
            }
        }
    }

    private static void putFenbaoStyle(InstructFormCropSortViewDto f, String partCode, Integer fenbaoSortNum, ObjectNode node, HashMap<String, Integer> numberMap, String partCodeMemo) {
        if (fenbaoSortNum != null) {
            //防止历史数据问题
            if (fenbaoSortNum > f.getQuality()) {
                fenbaoSortNum = f.getQuality();
            }
            String k3 = "fenbao" + partCode;
            node.put(k3, fenbaoSortNum);
            numberMap.merge(k3, fenbaoSortNum, Integer::sum);
            HashMap<String, String> fenbaoMap = new HashMap<>(1);
            HashMap<String, Object> fenbaoMap1 = new HashMap<>(1);
            if (fenbaoSortNum.equals(f.getQuality())) {
                fenbaoMap.put("color", "#70B603");
            } else {
                fenbaoMap.put("color", "#dc230d");
            }
            fenbaoMap1.put("style", fenbaoMap);
            node.putPOJO(k3 + "_cellConfig", fenbaoMap1);
            // 合裁情况
            if (partCodeMemo != null) {
                //多个布种合裁,用字符拆开，
                List<String> partCodeMemoList = new ArrayList<>();
                char[] partCodeMemoChars = partCodeMemo.toCharArray();
                for (char partCodeChar : partCodeMemoChars) {
                    partCodeMemoList.add(String.valueOf(partCodeChar));
                }
                for (String p : partCodeMemoList) {
                    String k2 = "fenbao" + p;
                    // 先判断node中是否存在该布种，如果存在，则不再添加
                    if (node.has(k2)) {
                        continue;
                    }
                    node.put(k2, fenbaoSortNum);
                    numberMap.merge(k2, fenbaoSortNum, Integer::sum);
                    HashMap<String, String> map2 = new HashMap<>(1);
                    HashMap<String, Object> map3 = new HashMap<>(1);
                    if (fenbaoSortNum.equals(f.getQuality())) {
                        map2.put("color", "#70B603");
                    } else {
                        map2.put("color", "#dc230d");
                    }
                    map3.put("style", map2);
                    node.putPOJO(k2 + "_cellConfig", map3);
                }
            }
        } else {
            // 判断是否已经有当前布种的值 有则是合裁情况 直接赋值与主布种数量保持一致
            String qualityKey = "fenbao" + partCode;
            if (!node.has(qualityKey)) {
                String k3 = "fenbao" + partCode;
                node.put(k3, 0);
                HashMap<String, String> map = new HashMap<>(1);
                HashMap<String, Object> map1 = new HashMap<>(1);
                map.put("color", "#dc230d");
                map1.put("style", map);
                node.putPOJO(k3 + "_cellConfig", map1);
            }
        }
    }

    private static Integer setSpreaderStyle(InstructFormCropSortViewDto f, String partCode, Integer spreaderSortNum, ObjectNode node, HashMap<String, Integer> numberMap, String spreaderEndTime, String partCodeMemo) {
        if (spreaderSortNum != null) {
            //防止历史数据问题
            if (spreaderSortNum > f.getQuality()) {
                spreaderSortNum = f.getQuality();
            }

            String k1 = "spreader" + partCode;
            if (spreaderSortNum.equals(f.getQuality()) && StrUtil.isNotBlank(spreaderEndTime)) {
                node.put(k1, spreaderEndTime);
            } else {
                node.put(k1, spreaderSortNum);
            }
            node.put(k1 + "quality", spreaderSortNum);
            numberMap.merge(k1, spreaderSortNum, Integer::sum);
            HashMap<String, String> map = new HashMap<>(1);
            HashMap<String, Object> map1 = new HashMap<>(1);
            if (spreaderSortNum.equals(f.getQuality())) {
                map.put("color", "#70B603");
            } else {
                map.put("color", "#dc230d");
            }

            map1.put("style", map);
            node.putPOJO(k1 + "_cellConfig", map1);

            // 合裁情况
            if (partCodeMemo != null) {
                jointCutting(f, spreaderSortNum, node, numberMap, spreaderEndTime, partCodeMemo);
            }
        } else {
            // 判断是否已经有当前布种的值 有则是合裁情况 直接赋值与主布种数量保持一致
            String qualityKey = "spreader" + partCode + "quality";
            if (node.has(qualityKey)) {
                String spreaderText = node.get(qualityKey).asText();
                spreaderSortNum = Integer.parseInt(spreaderText);
            } else {
                String k1 = "spreader" + partCode;
                node.put(k1 + "quality", 0);
                HashMap<String, String> map = new HashMap<>(1);
                HashMap<String, Object> map1 = new HashMap<>(1);
                map.put("color", "#dc230d");
                map1.put("style", map);
                node.putPOJO(k1 + "_cellConfig", map1);
            }
        }
        return spreaderSortNum;
    }

    /**
     * 合裁情况
     */
    private static void jointCutting(InstructFormCropSortViewDto f, Integer spreaderSortNum, ObjectNode node, HashMap<String, Integer> numberMap, String spreaderEndTime, String partCodeMemo) {
        //多个布种合裁,用字符拆开，
        List<String> partCodeMemoList = new ArrayList<>();
        char[] partCodeMemoChars = partCodeMemo.toCharArray();
        for (char partCodeChar : partCodeMemoChars) {
            partCodeMemoList.add(String.valueOf(partCodeChar));
        }
        for (String p : partCodeMemoList) {
            String k2 = "spreader" + p;
            // 先判断node中是否存在该布种，如果存在，则不再添加
            if (node.has(k2)) {
                continue;
            }
            if (Objects.equals(spreaderSortNum, f.getQuality()) && StrUtil.isNotBlank(spreaderEndTime)) {
                node.put(k2, spreaderEndTime);
            } else {
                node.put(k2, spreaderSortNum);
            }
            node.put(k2 + "quality", spreaderSortNum);
            numberMap.merge(k2, spreaderSortNum, Integer::sum);
            HashMap<String, String> map2 = new HashMap<>(1);
            HashMap<String, Object> map3 = new HashMap<>(1);
            if (spreaderSortNum.equals(f.getQuality())) {
                map2.put("color", "#70B603");
            } else {
                map2.put("color", "#dc230d");
            }
            map3.put("style", map2);
            node.putPOJO(k2 + "_cellConfig", map3);
        }
    }

    private void setNode(String crop, String partCode, HashMap<String, Integer> numberMap, ObjectNode mergeNode) {
        String k2 = crop + partCode;
        Integer num2 = numberMap.get(k2);
        if (num2 != null) {
            mergeNode.put(k2, num2);
        }
    }

    /**
     * 查询排序初始化数据
     *
     * @param queryCropCropInstructFormDto
     * @param modelViewDto
     * @param instructFormIdAndCountryMap
     * @return
     */
    private InstructFormCropSortQueryDto querySortInit(CropInstructFormQueryDto queryCropCropInstructFormDto, ModelViewDto modelViewDto, Map<String, String> instructFormIdAndCountryMap) {

        // 计划配送车间日期
        if (queryCropCropInstructFormDto.getPlantTime() != null) {
            List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtos = productBiweeklyPlanItemClient.queryList(BiweeklyPlanItemQueryDto.builder()
                    .modelId(modelViewDto.getId())
                    .plantTime(queryCropCropInstructFormDto.getPlantTime()).build());
            if (CollUtil.isEmpty(biweeklyPlanItemViewDtos)) {
                return new InstructFormCropSortQueryDto();
            }
            List<Integer> serialNumberList = biweeklyPlanItemViewDtos.stream().map(BiweeklyPlanItemViewDto::getSerialNumber).distinct().toList();
            if (CollUtil.isNotEmpty(queryCropCropInstructFormDto.getNextIdList())) {
                List<Integer> nextIdList = queryCropCropInstructFormDto.getNextIdList();
                // 存在不同的 则过滤掉
                nextIdList = nextIdList.stream().filter(f -> serialNumberList.contains(f)).toList();
                nextIdList.addAll(serialNumberList);
                queryCropCropInstructFormDto.setNextIdList(nextIdList);
            } else {
                queryCropCropInstructFormDto.setNextIdList(serialNumberList);
            }

        }

        // 过滤对应货号
        initArticleNo(queryCropCropInstructFormDto, modelViewDto);

        //查询工作指令单
        List<InstructSettingSortViewDto> settingSortViewDtos = instructSettingSortClient.queryList(InstructSettingSortQueryDto.builder().modelId(modelViewDto.getId()).countryNameJoint(queryCropCropInstructFormDto.getCountry()).build());
        if (CollUtil.isEmpty(settingSortViewDtos)) {
            throw new ServiceException("查询无工作指令单信息");
        }

        //2、数据前置处理
        List<String> productInstructFormIdList = settingSortViewDtos.stream().map(InstructSettingSortViewDto::getInstructFormId).toList();
        instructFormIdAndCountryMap.putAll(settingSortViewDtos.stream().collect(Collectors.toMap(InstructSettingSortViewDto::getInstructFormId, InstructSettingSortViewDto::getCountryNameJoint, (k1, k2) -> k2)));

        InstructFormCropSortQueryDto cropSortQueryDto = InstructFormCropSortQueryDto.builder().eqArticleNo(queryCropCropInstructFormDto.getArticleNo()).modelId(modelViewDto.getId()).build();
        cropSortQueryDto.setArticleNoList(queryCropCropInstructFormDto.getArticleNoList());
        cropSortQueryDto.setSortColumn("+articleNo,+serialNumber");
        cropSortQueryDto.setInstructFormIdList(productInstructFormIdList);
        cropSortQueryDto.setIndex(queryCropCropInstructFormDto.getIndex());
        cropSortQueryDto.setSize(queryCropCropInstructFormDto.getSize());
        //过滤顺序号标准绑定数据
        initSerialNumber(queryCropCropInstructFormDto, cropSortQueryDto);
        cropSortQueryDto.setEqMeasures(queryCropCropInstructFormDto.getMeasure());
        return cropSortQueryDto;
    }

    /**
     *  初始化货号
     *
     * @param queryCropCropInstructFormDto 查询参数
     * @param modelViewDto 模型信息
     */
    private void initArticleNo(CropInstructFormQueryDto queryCropCropInstructFormDto, ModelViewDto modelViewDto) {
        if (StrUtil.isNotBlank(queryCropCropInstructFormDto.getArticleNo()) && StrUtil.isBlank(queryCropCropInstructFormDto.getSuit())) {
            ModelColourGroupViewDto groupViewDto = productModelColourGroupClient.queryModel(ModelColourGroupQueryDto.builder()
                    .colourArticleNo(queryCropCropInstructFormDto.getArticleNo()).modelId(modelViewDto.getModelId()).build());
            if (ObjectUtil.isEmpty(groupViewDto)) {
                throw new ServiceException("当前款当前货号不存在");
            }
        } else {
            List<ModelColourGroupViewDto> groupViewList = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder()
                    .modelId(modelViewDto.getModelId()).articleNo(queryCropCropInstructFormDto.getArticleNo())
                    .suit(queryCropCropInstructFormDto.getSuit()).build());
            if (CollUtil.isEmpty(groupViewList)) {
                throw new ServiceException("当前款当前货号不存在");
            }
            queryCropCropInstructFormDto.setArticleNoList(groupViewList.stream().map(ModelColourGroupViewDto::getColourArticleNo).toList());
        }
    }

    /**
     * 查询拉布裁剪报表
     *
     * @param queryCropCropInstructFormDto
     * @return
     */
    @Override
    public PageInfo<ObjectNode> queryInstructFormReport(CropInstructFormQueryDto queryCropCropInstructFormDto, ObjectNode mergeNode) {

        //查询条件做生产单后面兼容
        //1、查询校验
        ReportData reportData = getReportData(queryCropCropInstructFormDto);


        //2、数据前置处理
        List<String> productInstructFormIdList = reportData.settingSortViewDtos().stream().map(InstructSettingSortViewDto::getInstructFormId).toList();
        Map<String, String> instructFormIdAndCountryMap = reportData.settingSortViewDtos().stream().collect(Collectors.toMap(InstructSettingSortViewDto::getInstructFormId, InstructSettingSortViewDto::getCountryNameJoint, (k1, k2) -> k2));

        InstructFormCropSortQueryDto cropSortQueryDto = InstructFormCropSortQueryDto.builder().eqArticleNo(queryCropCropInstructFormDto.getArticleNo()).modelId(reportData.modelViewDto().getId()).build();
        cropSortQueryDto.setSortColumn("+articleNo,+serialNumber");
        cropSortQueryDto.setInstructFormIdList(productInstructFormIdList);
        cropSortQueryDto.setIndex(queryCropCropInstructFormDto.getIndex());
        cropSortQueryDto.setSize(queryCropCropInstructFormDto.getSize());
        //过滤顺序号标准绑定数据
        initSerialNumber(queryCropCropInstructFormDto, cropSortQueryDto);
        //分页查询顺序号,数据太多了
        PageInfo<InstructFormCropSortViewDto> dtoPageInfo = instructFormCropSortClient.page(cropSortQueryDto);
        if (dtoPageInfo == null) {
            throw new ServiceException("相关查询条件查询不到顺序号数据");
        }
        List<InstructFormCropSortViewDto> cropSortViewDtos = dtoPageInfo.getList();


        //过滤款式布种
        List<String> partCodeList = getPartCodeList(reportData);

        //3、拉布数据查询来源

        //数据处理
        //注: 拉布数据绑定数据代表的就是分包数据
        HashMap<String, Integer> spreaderAndFenBaoSortNumMap = new HashMap<>();
        HashMap<String, Integer> fenBaoSortNumMap = new HashMap<>();
        HashMap<String, Integer> cropSortNumMap = new HashMap<>();

        //注: 查询两次，后面也可以查询一次然后在进行处理
        //查询主A数据的裁剪计划裁次
        List<String> instructFormCropInfoIdList = cropSortViewDtos.stream().map(InstructFormCropSortViewDto::getInstructFormCropInfoId).distinct().toList();
        List<ProductCropPlanTimesDetailViewDto> aCropPlanTimesDetailViewDtos = productCropPlanTimesDetailClient.queryList(ProductCropPlanTimesDetailQueryDto.builder().modelId(reportData.modelViewDto().getId()).instructFormCropInfoIdList(instructFormCropInfoIdList).build());

        HashMap<String, List<Integer>> timesIdSortNumberMap = getTimesIdSortNumberMap(aCropPlanTimesDetailViewDtos);
        List<String> aCropPlanTimesIdList = aCropPlanTimesDetailViewDtos.stream().map(ProductCropPlanTimesDetailViewDto::getCropPlanTimesId).distinct().toList();


        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelIdList(cropSortViewDtos.stream().map(InstructFormCropSortViewDto::getModelId).distinct().toList()).colourArticleNoList(cropSortViewDtos.stream().map(InstructFormCropSortViewDto::getArticleNo).distinct().toList()).build());

        //查询非A数据的裁剪计划按照尺码查询
        List<String> measuresList = cropSortViewDtos.stream().map(InstructFormCropSortViewDto::getMeasures).distinct().toList();
        List<ProductCropPlanTimesDetailViewDto> notACropPlanTimesDetailViewDtos = productCropPlanTimesDetailClient.queryList(ProductCropPlanTimesDetailQueryDto.builder().modelId(reportData.modelViewDto().getId()).measuresList(measuresList).build());
        List<String> notACropPlanTimesIdList = notACropPlanTimesDetailViewDtos.stream().filter(f -> !articleNoIndexPartCode.getOrDefault(f.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(f.getPartCode())).map(ProductCropPlanTimesDetailViewDto::getCropPlanTimesId).distinct().toList();


        //所有裁次id
        List<String> cropPlanTimesIdList = new ArrayList<>(aCropPlanTimesIdList.size() + notACropPlanTimesIdList.size());
        cropPlanTimesIdList.addAll(aCropPlanTimesIdList);
        cropPlanTimesIdList.addAll(notACropPlanTimesIdList);


        //3.1- 裁剪计划裁次数据(已裁剪数据)
        List<BedDetail> bedDetails = bedDetailBiz.queryList(BedDetailQueryDto.builder().cropPlanTimesIdList(cropPlanTimesIdList).cropFlag(Boolean.TRUE).build());
        Set<String> cropBedDetailFilterStrList = bedDetails.stream().map(m -> m.getCropPlanTimesId() + "-" + m.getBedNum()).collect(Collectors.toSet());


        //3.2 查询全部拉布数据
        List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().cropPlanTimesIdList(cropPlanTimesIdList).build());

        //A布种拉布数据
        List<InstructSpreaderDetail> indexSpreaderDetailList = instructSpreaderDetails.stream().filter(f -> f.getPartCode().equals(articleNoIndexPartCode.getOrDefault(f.getArticleNo(), PartCodeStatus.INDEX.getValue()))).toList();
        //非A布种拉布数据
        List<InstructSpreaderDetail> notASpreaderDetailList = instructSpreaderDetails.stream().filter(f -> !f.getPartCode().equals(articleNoIndexPartCode.getOrDefault(f.getArticleNo(), PartCodeStatus.INDEX.getValue()))).toList();


        //拉布数据处理
        //A布种的数据
        Map<String, List<InstructSpreaderDetail>> listMap = indexSpreaderDetailList.stream().collect(Collectors.groupingBy(InstructSpreaderDetail::getCropPlanTimesId));
        for (Map.Entry<String, List<InstructSpreaderDetail>> entry : listMap.entrySet()) {

            List<InstructSpreaderDetail> spreaderDetails = entry.getValue();

            putCropSortNum(entry, spreaderDetails, cropBedDetailFilterStrList, timesIdSortNumberMap, spreaderAndFenBaoSortNumMap, cropSortNumMap);
        }


        //非A顺序号数据
        List<String> notACropInstructFormIdList = notASpreaderDetailList.stream().map(InstructSpreaderDetail::getInstructFormId).distinct().toList();
        //查询绑定详情(查出来反查对应的床次是否已裁剪报工)
        List<InstructBindDetail> instructBindDetails = instructBindDetailBiz.queryList(InstructBindDetailQueryDto.builder().instructFormIdList(notACropInstructFormIdList).build());


        if (CollUtil.isNotEmpty(instructBindDetails)) {
            //非A报工数据
            List<String> cropInstructBindDetailIdList = new ArrayList<>();
            List<String> instructBindDetailAllIdList = instructBindDetails.stream().map(InstructBindDetail::getId).toList();

            //已裁剪报工的床次、分包报工  绑定id(过滤并删除)
            initCropInstructBindDetailIdList(instructBindDetails, cropBedDetailFilterStrList, cropInstructBindDetailIdList);


            //非A绑定数据填充
            Map<String, List<InstructBindDetail>> partCodeBinddetailGroupMap = instructBindDetails.stream().collect(Collectors.groupingBy(InstructBindDetail::getPartCode));
            List<InstructBindDetailSerial> instructBindDetailSerials = instructBindDetailSerialBiz.queryList(InstructBindDetailSerialQueryDto.builder().instructBindDetailIdList(instructBindDetailAllIdList).build());


            for (Map.Entry<String, List<InstructBindDetail>> stringListEntry : partCodeBinddetailGroupMap.entrySet()) {
                //布种
                String partCode = stringListEntry.getKey();
                //区分布种的绑定id
                List<String> partCodeInstructBindDetailIdList = stringListEntry.getValue().stream().map(InstructBindDetail::getId).toList();

                //对应布种的拉布绑定数据
                List<InstructBindDetailSerial> partCodeInstructBindDetailSerials = instructBindDetailSerials.stream().filter(f -> partCodeInstructBindDetailIdList.contains(f.getInstructBindDetailId())).toList();


                //拉布数据
                //分包报工数据  非A拉布绑定过后代表的就是  已经分包生成菲票了
                initSpreaderSortNumMap(partCodeInstructBindDetailSerials, spreaderAndFenBaoSortNumMap, partCode);

                //裁剪数据
                initCropSortNumMap(partCodeInstructBindDetailSerials, cropInstructBindDetailIdList, cropSortNumMap, partCode);

            }
        }


        //返回列表-->  组装数据
        ArrayList<ObjectNode> objectNodes = new ArrayList<>(cropSortViewDtos.size());

        HashMap<String, Integer> numberMap = new HashMap<>();
        List<String> finalPartCodeList = partCodeList;
        cropSortViewDtos.forEach(f -> {
            ObjectNode node = JsonUtils.createJson();
            objectNodes.add(node);

            node.put("modelCode", reportData.modelViewDto().getModelCode());
            node.put("articleNo", f.getArticleNo());
            node.put("color", f.getColour());
            node.put("nextId", f.getSerialNumber());
            node.put("measures", f.getMeasures());
            node.put("country", instructFormIdAndCountryMap.get(f.getInstructFormId()));
            //件数取值顺序号绑定件数
            node.put("quality", f.getQuality());
            numberMap.merge("quality", f.getQuality(), Integer::sum);

            //冗余字段
            node.put("instructFormCropInfoId", f.getInstructFormCropInfoId());
            node.put("modelId", f.getModelId());
            node.put("productInstructFormId", f.getInstructFormId());
            node.put("btnsStatus", 1);

            //按照布种区分数据
            for (String partCode : finalPartCodeList) {

                Integer spreaderAndFenBaoSortNum = spreaderAndFenBaoSortNumMap.get(partCode + "-" + f.getSerialNumber());
                putSpreaderStyle(f, partCode, spreaderAndFenBaoSortNum, node, numberMap);


                //裁剪情况
                String k2 = "crop" + partCode;
                Integer cropNum = cropSortNumMap.get(partCode + "-" + f.getSerialNumber());
                putCropStyle(f, cropNum, node, k2, numberMap);

            }
        });

        //合计合并
        mergeNode.put("modelCode", "合计");
        ObjectNode json = JsonUtils.createJson();
//        json.put("rowSpan",1);
        json.put("colSpan", 5);
        mergeNode.putPOJO("modelCode_cellConfig", json);

        ObjectNode json1 = JsonUtils.createJson();
        json1.put("colSpan", 0);

        mergeNode.put("articleNo", "articleNo");
        mergeNode.putPOJO("articleNo_cellConfig", json1);
        mergeNode.put("color", "color");
        mergeNode.putPOJO("color_cellConfig", json1);
        mergeNode.put("nextId", "nextId");
        mergeNode.putPOJO("nextId_cellConfig", json1);
        mergeNode.put("country", "country");
        mergeNode.putPOJO("country_cellConfig", json1);


        mergeNode.put("quality", numberMap.get("quality"));
        mergeNode.put("btnsStatus", 0);

        //按照布种区分数据
        for (String partCode : finalPartCodeList) {
            //拉布情况
            setNode("spreader", partCode, numberMap, mergeNode);
            //裁剪情况
            setNode("crop", partCode, numberMap, mergeNode);
            //分包情况
            setNode("fenbao", partCode, numberMap, mergeNode);
        }


        //4、返回数据
        PageInfo<ObjectNode> pageInfo = new PageInfo<>();
        BeanUtil.copyProperties(dtoPageInfo, pageInfo);
        pageInfo.setList(objectNodes);
        return pageInfo;
    }

    private static void putCropStyle(InstructFormCropSortViewDto f, Integer cropNum, ObjectNode node, String k2, HashMap<String, Integer> numberMap) {
        if (cropNum != null) {

            HashMap<String, String> map = new HashMap<>(1);
            HashMap<String, Object> map1 = new HashMap<>(1);

            if (cropNum.equals(f.getQuality())) {
                map.put("color", "#70B603");
            } else {
                map.put("color", "#dc230d");
            }

            map1.put("style", map);
            node.putPOJO(k2 + "_cellConfig", map1);

            node.put(k2, cropNum);
            numberMap.merge(k2, cropNum, Integer::sum);
        }
    }

    private static void putSpreaderStyle(InstructFormCropSortViewDto f, String partCode, Integer spreaderAndFenBaoSortNum, ObjectNode node, HashMap<String, Integer> numberMap) {
        if (spreaderAndFenBaoSortNum != null) {
            //拉布情况
            String k1 = "spreader" + partCode;
            node.put(k1, spreaderAndFenBaoSortNum);
            numberMap.merge(k1, spreaderAndFenBaoSortNum, Integer::sum);

            //分包情况
            String k3 = "fenbao" + partCode;
            node.put(k3, spreaderAndFenBaoSortNum);
            numberMap.merge(k3, spreaderAndFenBaoSortNum, Integer::sum);

            HashMap<String, String> map = new HashMap<>(1);
            HashMap<String, Object> map1 = new HashMap<>(1);

            if (spreaderAndFenBaoSortNum.equals(f.getQuality())) {
                map.put("color", "#70B603");
            } else {
                map.put("color", "#dc230d");
            }

            map1.put("style", map);
            node.putPOJO(k1 + "_cellConfig", map1);
            node.putPOJO(k3 + "_cellConfig", map1);
        }
    }


    private static void initSpreaderSortNumMap(List<InstructBindDetailSerial> partCodeInstructBindDetailSerials, HashMap<String, Integer> spreaderAndFenBaoSortNumMap, String partCode) {
        partCodeInstructBindDetailSerials.forEach(f -> {
            spreaderAndFenBaoSortNumMap.merge(partCode + "-" + f.getSerialNumber(), f.getQualityBind(), Integer::sum);
        });
    }

    private static void initCropSortNumMap(List<InstructBindDetailSerial> partCodeInstructBindDetailSerials, List<String> cropInstructBindDetailIdList, HashMap<String, Integer> cropSortNumMap, String partCode) {
        List<InstructBindDetailSerial> cropBindDetailSerials = partCodeInstructBindDetailSerials.stream().filter(f -> cropInstructBindDetailIdList.contains(f.getInstructBindDetailId())).toList();
        if (CollUtil.isNotEmpty(cropBindDetailSerials)) {
            initSpreaderSortNumMap(cropBindDetailSerials, cropSortNumMap, partCode);
        }
    }

    private static void initCropInstructBindDetailIdList(List<InstructBindDetail> instructBindDetails, Set<String> cropBedDetailFilterStrList, List<String> cropInstructBindDetailIdList) {
        instructBindDetails.forEach(f -> {
            String containsKey = f.getCropPlanTimesId() + "-" + f.getBedNum();

            boolean cropContains = cropBedDetailFilterStrList.contains(containsKey);
            if (cropContains) {
                cropBedDetailFilterStrList.remove(containsKey);
                cropInstructBindDetailIdList.add(f.getId());
            }

        });
    }

    private static void putCropSortNum(Map.Entry<String, List<InstructSpreaderDetail>> entry, List<InstructSpreaderDetail> spreaderDetails, Set<String> cropBedDetailFilterStrList, HashMap<String, List<Integer>> timesIdSortNumberMap, HashMap<String, Integer> spreaderAndFenBaoSortNumMap, HashMap<String, Integer> cropSortNumMap) {
        //裁剪数据
        int cropSum = getCropSum(spreaderDetails, cropBedDetailFilterStrList);

        //拉布数据
        int spreaderSum = spreaderDetails.stream().mapToInt(InstructSpreaderDetail::getSpreaderStorey).sum();

        List<Integer> integerList = timesIdSortNumberMap.get(entry.getKey());
        for (Integer integer : integerList) {
            //分包件数
            //拉布顺序号件数
            spreaderAndFenBaoSortNumMap.put("A-" + integer, spreaderSum);
            //裁剪件数
            cropSortNumMap.put("A-" + integer, cropSum);
        }
    }

    private static int getCropSum(List<InstructSpreaderDetail> spreaderDetails, Set<String> cropBedDetailFilterStrList) {
        return spreaderDetails.stream().filter(f -> {
            String containsKey = f.getCropPlanTimesId() + "-" + f.getBedNum();
            boolean contains = cropBedDetailFilterStrList.contains(containsKey);
            if (contains) {
                cropBedDetailFilterStrList.remove(containsKey);
            }
            return contains;
        }).mapToInt(InstructSpreaderDetail::getSpreaderStorey).sum();
    }

    private static HashMap<String, List<Integer>> getTimesIdSortNumberMap(List<ProductCropPlanTimesDetailViewDto> aCropPlanTimesDetailViewDtos) {
        HashMap<String, List<Integer>> timesIdSortNumberMap = new HashMap<>();
        Map<String, List<ProductCropPlanTimesDetailViewDto>> stringListMap = aCropPlanTimesDetailViewDtos.stream().collect(Collectors.groupingBy(ProductCropPlanTimesDetailViewDto::getCropPlanTimesId));
        for (Map.Entry<String, List<ProductCropPlanTimesDetailViewDto>> entry : stringListMap.entrySet()) {
            List<ProductCropPlanTimesDetailViewDto> value = entry.getValue();
            ArrayList<Integer> arrayList = new ArrayList<>();
            value.forEach(f -> {
                arrayList.addAll(Arrays.stream(f.getSortNumber().split("/")).map(Integer::parseInt).toList());
            });
            timesIdSortNumberMap.put(entry.getKey(), arrayList);
        }
        return timesIdSortNumberMap;
    }

    private List<String> getPartCodeList(ReportData reportData) {
        List<String> partCodeList = new ArrayList<>();
        List<ModelPartViewDto> modelPartViewDtos = modelPartClient.queryList(ModelPartQueryDto.builder().modelId(reportData.modelViewDto().getId()).build());
        if (CollUtil.isNotEmpty(modelPartViewDtos)) {
            partCodeList = modelPartViewDtos.stream().map(ModelPartViewDto::getPartCode).distinct().sorted().toList();
        }
        return partCodeList;
    }

    private static void initSerialNumber(CropInstructFormQueryDto queryCropCropInstructFormDto, InstructFormCropSortQueryDto cropSortQueryDto) {
        if (queryCropCropInstructFormDto.getNextId() != null) {
            cropSortQueryDto.setSerialNumber(queryCropCropInstructFormDto.getNextId());
        }
        if (CollUtil.isNotEmpty(queryCropCropInstructFormDto.getNextIdList())) {
            cropSortQueryDto.setSerialNumberList(queryCropCropInstructFormDto.getNextIdList());
        }
    }

    private ReportData getReportData(CropInstructFormQueryDto queryCropCropInstructFormDto) {
        if (StrUtil.isBlank(queryCropCropInstructFormDto.getModelCode())) {
            throw new ServiceException("请输入款号");
        }

        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉
        List<String> dictCodeList = getDictCodeList();


        //查询款式
        List<ModelViewDto> modelViewDtoList = productModelClient.queryList(ModelQueryDto.builder().notStageDictionaryDetailCodeList(dictCodeList).modelCode(queryCropCropInstructFormDto.getModelCode()).build());
        if (CollUtil.isEmpty(modelViewDtoList)) {
            throw new ServiceException("当前款式不存在");
        }
        ModelViewDto modelViewDto = modelViewDtoList.get(0);

        if (StrUtil.isNotBlank(queryCropCropInstructFormDto.getArticleNo())) {
            ModelColourGroupViewDto groupViewDto = productModelColourGroupClient.queryModel(ModelColourGroupQueryDto.builder().colourArticleNo(queryCropCropInstructFormDto.getArticleNo()).modelId(modelViewDto.getModelId()).build());
            if (ObjectUtil.isEmpty(groupViewDto)) {
                throw new ServiceException("当前款当前货号不存在");
            }
        }

        //查询工作指令单
        List<InstructSettingSortViewDto> settingSortViewDtos = instructSettingSortClient.queryList(InstructSettingSortQueryDto.builder().modelId(modelViewDto.getId()).countryNameJoint(queryCropCropInstructFormDto.getCountry()).build());
        if (CollUtil.isEmpty(settingSortViewDtos)) {
            throw new ServiceException("查询国家没有信息");
        }
        return new ReportData(modelViewDto, settingSortViewDtos);
    }

    private record ReportData(ModelViewDto modelViewDto, List<InstructSettingSortViewDto> settingSortViewDtos) {
    }

    /**
     * 查询拉布裁剪报表详情数据
     *
     * @param queryCropCropInstructFormDto
     * @return
     */
    @Override
    public List<JSONObject> queryInstructFormReportDetail(CropInstructFormQueryDto queryCropCropInstructFormDto) {
        if (queryCropCropInstructFormDto.getNextId() == null || StrUtil.isBlank(queryCropCropInstructFormDto.getModelId())
                || StrUtil.isBlank(queryCropCropInstructFormDto.getProductInstructFormId())) {
            throw new ServiceException("顺序号、款式id、工作指令单id为空");
        }
        String productInstructFormId = queryCropCropInstructFormDto.getProductInstructFormId();
        Integer nextId = queryCropCropInstructFormDto.getNextId();

        //顺序号不存在
        List<InstructFormCropSortViewDto> cropSortViewDtos = instructFormCropSortClient.queryList(InstructFormCropSortQueryDto.builder()
                .instructFormId(productInstructFormId).serialNumber(nextId).build());
        if (CollUtil.isEmpty(cropSortViewDtos)) {
            return null;
        }
        //顺序号数据
        InstructFormCropSortViewDto cropSortViewDto = cropSortViewDtos.get(0);
        String instructFormCropInfoId = cropSortViewDto.getInstructFormCropInfoId();
        String measures = cropSortViewDto.getMeasures();


        //国家
        List<InstructSettingSortViewDto> settingSortViewDtos = instructSettingSortClient.queryList(InstructSettingSortQueryDto.builder().instructFormId(productInstructFormId).countryNameJoint(queryCropCropInstructFormDto.getCountry()).build());
        String countryNameJoint = "";
        if (CollUtil.isNotEmpty(settingSortViewDtos)) {
            countryNameJoint = settingSortViewDtos.get(0).getCountryNameJoint();
        }

        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelIdList(cropSortViewDtos.stream().map(InstructFormCropSortViewDto::getModelId).distinct().toList()).colourArticleNoList(cropSortViewDtos.stream().map(InstructFormCropSortViewDto::getArticleNo).distinct().toList()).build());


        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder()
                .modelId(queryCropCropInstructFormDto.getModelId()).selectColumns(List.of("crop_plan_times_id"))
                .nextId(nextId).build());

        if (CollUtil.isEmpty(instructFormPrints)) {
            return null;
        }

        //查询对应的裁剪任务分配数据(做兼容老的数据)
        Map<String, List<InstructFormAllocation>> formGroup = new HashMap<>();
        InstructFormAllocationQueryDto formAllocationQueryDto = InstructFormAllocationQueryDto.builder()
                .cropPlanTimesIdList(instructFormPrints.stream().map(InstructFormPrint::getCropPlanTimesId).distinct().toList())
                .spreaderStatusList(Arrays.asList(SpreaderStatus.ONSPREADER.getValue().byteValue(), SpreaderStatus.PARTSPREADER.getValue().byteValue())).build();
        List<InstructFormAllocation> instructFormAllocationList = instructFormAllocationBiz.queryList(formAllocationQueryDto);
        if (CollUtil.isNotEmpty(instructFormAllocationList)) {
            formGroup = getInstruuctFormAllocationMap(instructFormAllocationList);
        }


        CropInstructFormQueryDto formQueryDto = CropInstructFormQueryDto.builder().cropPlanTimesIdList(instructFormPrints
                .stream().map(InstructFormPrint::getCropPlanTimesId).distinct().toList()).build();
        //部分分拉布
//        formQueryDto.setSpreaderStatusList(Arrays.asList(SpreaderStatus.ONSPREADER.getValue(), SpreaderStatus.PARTSPREADER.getValue()));

        List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(formQueryDto);

        if (CollUtil.isEmpty(cropInstructFormList)) {
            throw new ServiceException("当前顺序号未进行拉布处理");
        }
        List<String> cropInstructFormIdList = cropInstructFormList.stream().map(CropInstructForm::getId).toList();

        //拉布数据
        Map<String, List<InstructSpreaderDetail>> instructFormIdGroup = getInstructFormIdGroupMap(cropInstructFormIdList);


        //按照布种分组
        Map<String, List<CropInstructForm>> partCodeFormGroup = cropInstructFormList.stream().collect(Collectors.groupingBy(CropInstructForm::getPartCode));
        //查询非A布种绑定的顺序号 数据
        List<InstructBindDetailSerial> instructBindDetailSerials = instructBindDetailSerialBiz.queryList(InstructBindDetailSerialQueryDto.builder()/*.cropInstructFormAllocationIdList(allocationIdList)*/.instructFormIdList(cropInstructFormIdList).serialNumber(nextId).build());
        //过滤是否绑定这个顺序号数据
        List<String> bindDetailSet = getBindDetailSet(instructBindDetailSerials);


        //分包时间，查询分包报工的时间数据
        Map<String, List<ReportRecordViewDto>> reportRecordGroup = new HashMap<>();
        List<ReportRecordViewDto> reportRecordViewDtos = reportRecordClient.queryList(ReportRecordQueryDto.builder().reportType(InspectTypeEnum.FB.getCode()).printNextId(queryCropCropInstructFormDto.getNextId()).instructFormIdList(cropInstructFormIdList).build());
        if (CollUtil.isNotEmpty(reportRecordViewDtos)) {
            reportRecordGroup = reportRecordViewDtos.stream().collect(Collectors.groupingBy(f -> f.getInstructFormId() + "-" + f.getPrintPartCode()));
        }


        //过滤款式布种
        List<String> partCodeList = new ArrayList<>();
        List<ModelPartViewDto> modelPartViewDtos = modelPartClient.queryList(ModelPartQueryDto.builder().modelId(queryCropCropInstructFormDto.getModelId()).build());
        HashMap<String, HashMap<String, String>> mapHashMap = new HashMap<>();


        if (CollUtil.isNotEmpty(modelPartViewDtos)) {
            partCodeList = modelPartViewDtos.stream().map(ModelPartViewDto::getPartCode).distinct().sorted().toList();

            HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>();
            modelIdPartCodeGroup.put(queryCropCropInstructFormDto.getModelId(), partCodeList);

            ModelBomQueryDto bomQueryDto = ModelBomQueryDto.builder()
                    .partCodeList(partCodeList)
                    .articleNo(queryCropCropInstructFormDto.getArticleNo())
                    .modelId(queryCropCropInstructFormDto.getModelId())
                    .modelBomInstructCondition(modelIdPartCodeGroup).build();
            mapHashMap = productModelBomClient.queryModelBomInstructMap(bomQueryDto);
        }

        List<JSONObject> objectNodes = new ArrayList<>();


        for (String partCode : partCodeList) {

            List<CropInstructForm> instructFormList = partCodeFormGroup.get(partCode);

            if (CollUtil.isEmpty(instructFormList)) {
                continue;
            }

            for (CropInstructForm instructForm : instructFormList) {

                //非A有绑定的数据
                JSONObject node = new JSONObject();

                node.put("partCode", partCode);
                node.put("nextId", queryCropCropInstructFormDto.getNextId());
                node.put("country", countryNameJoint);
                node.put("flowingId", instructForm.getFlowingId());
                node.put("measures", measures);

                //面料名称
                putMaterialName(queryCropCropInstructFormDto, partCode, mapHashMap, node);


                //分包时间
                putSubPackageTime(partCode, instructForm, reportRecordGroup, node);


                //查询是否有任务分配的数据 ---> 新需求兼容老的数据
                initObjectNode(partCode, instructForm, formGroup, node, articleNoIndexPartCode, instructFormIdGroup, bindDetailSet, objectNodes);
            }


        }
        return objectNodes;
    }

    /**
     * init对象节点
     *
     * @param partCode               零件代码
     * @param instructForm           指示表格
     * @param formGroup              表格组
     * @param node                   node
     * @param articleNoIndexPartCode 文章无索引零件代码
     * @param instructFormIdGroup    指示表单id组
     * @param bindDetailSet          绑定详细信息集
     * @param objectNodes            对象节点
     */
    private void initObjectNode(String partCode, CropInstructForm instructForm, Map<String, List<InstructFormAllocation>> formGroup, JSONObject node, Map<String, String> articleNoIndexPartCode, Map<String, List<InstructSpreaderDetail>> instructFormIdGroup, List<String> bindDetailSet, List<JSONObject> objectNodes) {
        List<InstructFormAllocation> instructFormAllocations = formGroup.get(instructForm.getId());
        if (CollUtil.isNotEmpty(instructFormAllocations)) {

            for (InstructFormAllocation instructFormAllocation : instructFormAllocations) {

                //时间格式化
                node.put("spreaderRealityStartTime", instructFormAllocation.getSpreaderRealityStartTime() == null ? "" : LocalDateTimeUtil.format(instructFormAllocation.getSpreaderRealityStartTime(), DatePattern.NORM_DATETIME_PATTERN));
                node.put("spreaderRealityEndTime", instructFormAllocation.getSpreaderRealityEndTime() == null ? "" : LocalDateTimeUtil.format(instructFormAllocation.getSpreaderRealityEndTime(), DatePattern.NORM_DATETIME_PATTERN));
                node.put("cropRealityStartTime", instructFormAllocation.getCropRealityStartTime() == null ? "" : LocalDateTimeUtil.format(instructFormAllocation.getCropRealityStartTime(), DatePattern.NORM_DATETIME_PATTERN));
                node.put("cropRealityEndTime", instructFormAllocation.getCropRealityEndTime() == null ? "" : LocalDateTimeUtil.format(instructFormAllocation.getCropRealityEndTime(), DatePattern.NORM_DATETIME_PATTERN));


                Integer spreaderStorey = getSpreaderStorey(partCode, instructForm, instructFormAllocation, articleNoIndexPartCode, instructFormIdGroup, bindDetailSet);
                if (spreaderStorey == null) {
                    continue;
                }

                node.put("spreaderName", instructForm.getSpreaderName());
                if (spreaderStorey != 0) {
                    node.put("spreaderStorey", spreaderStorey);
                }


                JSONObject objectNode = new JSONObject();

                BeanUtil.copyProperties(node, objectNode);
                //新增数据
                objectNodes.add(objectNode);
            }

        } else {
            //对应裁次拉布层数
            Integer spreaderStorey = getSpreaderStoreyTwo(partCode, instructForm, articleNoIndexPartCode, instructFormIdGroup, bindDetailSet);
            if (spreaderStorey == null) {
                return;
            }
            node.put("spreaderName", instructForm.getSpreaderName());
            if (spreaderStorey != 0) {
                node.put("spreaderStorey", spreaderStorey);
            }

            //新增数据
            objectNodes.add(node);
        }
    }

    private Integer getSpreaderStoreyTwo(String partCode, CropInstructForm instructForm, Map<String, String> articleNoIndexPartCode, Map<String, List<InstructSpreaderDetail>> instructFormIdGroup, List<String> bindDetailSet) {
        int spreaderStorey = 0;

        if (!partCode.equals(articleNoIndexPartCode.getOrDefault(instructForm.getArticleNo(), PartCodeStatus.INDEX.getValue()))) {
            if (!instructFormIdGroup.containsKey(instructForm.getId())) {
                return null;
            }
            List<InstructSpreaderDetail> spreaderDetails = instructFormIdGroup.get(instructForm.getId());
            List<String> finalBindDetailSet = bindDetailSet;
            List<InstructSpreaderDetail> spreaderDetailList = spreaderDetails.stream().filter(f -> finalBindDetailSet.contains(f.getInstructFormId() + "-" + f.getBedNum())).toList();
            if (CollUtil.isEmpty(spreaderDetailList)) {
                return null;
            }
            spreaderStorey = spreaderDetailList.stream().mapToInt(InstructSpreaderDetail::getSpreaderStorey).sum();

        } else {
            List<InstructSpreaderDetail> spreaderDetails = instructFormIdGroup.get(instructForm.getId());
            if (CollUtil.isNotEmpty(spreaderDetails)) {
                spreaderStorey = spreaderDetails.stream().mapToInt(InstructSpreaderDetail::getSpreaderStorey).sum();
            }
        }
        return spreaderStorey;
    }

    private Integer getSpreaderStorey(String partCode, CropInstructForm instructForm, InstructFormAllocation instructFormAllocation, Map<String, String> articleNoIndexPartCode, Map<String, List<InstructSpreaderDetail>> instructFormIdGroup, List<String> bindDetailSet) {
        int spreaderStorey = 0;
        if (!partCode.equals(articleNoIndexPartCode.getOrDefault(instructForm.getArticleNo(), PartCodeStatus.INDEX.getValue()))) {
            List<InstructSpreaderDetail> spreaderDetails = instructFormIdGroup.get(instructForm.getId());
            List<InstructSpreaderDetail> spreaderDetailList = spreaderDetails.stream()
                    .filter(f -> StrUtil.isNotBlank(f.getCropInstructFormAllocationId()) &&
                            f.getCropInstructFormAllocationId().equals(instructFormAllocation.getId()) &&
                            bindDetailSet.contains(f.getInstructFormId() + "-" + f.getBedNum()))
                    .toList();
            if (CollUtil.isEmpty(spreaderDetailList)) {
                return null;
            }
            spreaderStorey = spreaderDetailList.stream().mapToInt(InstructSpreaderDetail::getSpreaderStorey).sum();

        } else {

            List<InstructSpreaderDetail> spreaderDetails = instructFormIdGroup.get(instructForm.getId());
            if (CollUtil.isNotEmpty(spreaderDetails)) {
                spreaderStorey = spreaderDetails.stream()
                        .filter(f -> StrUtil.isNotBlank(f.getCropInstructFormAllocationId()) &&
                                f.getCropInstructFormAllocationId().equals(instructFormAllocation.getId()))
                        .mapToInt(InstructSpreaderDetail::getSpreaderStorey)
                        .sum();
            }
        }
        return spreaderStorey;
    }

    private static void putSubPackageTime(String partCode, CropInstructForm instructForm, Map<String, List<ReportRecordViewDto>> reportRecordGroup, JSONObject node) {
        String subpackageTime = "";
        List<ReportRecordViewDto> recordViewDtos = reportRecordGroup.get(instructForm.getId() + "-" + partCode);
        if (CollUtil.isNotEmpty(recordViewDtos)) {
            List<String> subpackageTimeList = recordViewDtos.stream().map(ReportRecordViewDto::getReportDate).sorted().toList();
            subpackageTime = subpackageTimeList.get(subpackageTimeList.size() - 1);
        }
        node.put("subpackageTime", subpackageTime);
    }

    private static void putMaterialName(CropInstructFormQueryDto queryCropCropInstructFormDto, String partCode, HashMap<String, HashMap<String, String>> mapHashMap, JSONObject node) {
        if (mapHashMap != null) {
            String queryBomKey = queryCropCropInstructFormDto.getModelId() + "-" + partCode + "-" + queryCropCropInstructFormDto.getArticleNo();
            HashMap<String, String> materialHashMap = mapHashMap.get(queryBomKey);
            if (materialHashMap != null) {
                String materialName = materialHashMap.get("materialName");
                if (materialName != null) {
                    node.put("materialName", materialName);
                }
            }
        }
    }

    private List<String> getBindDetailSet(List<InstructBindDetailSerial> instructBindDetailSerials) {
        List<String> bindDetailSet = new ArrayList<>();
        if (CollUtil.isNotEmpty(instructBindDetailSerials)) {
            List<String> instructBindDetailIdList = instructBindDetailSerials.stream().map(InstructBindDetailSerial::getInstructBindDetailId).distinct().toList();
            List<InstructBindDetail> instructBindDetails = instructBindDetailBiz.queryList(InstructBindDetailQueryDto.builder().idList(instructBindDetailIdList).build());
            bindDetailSet = instructBindDetails.stream().map(m -> m.getInstructFormId() + "-" + m.getBedNum()).toList();
        }
        return bindDetailSet;
    }

    private Map<String, List<InstructSpreaderDetail>> getInstructFormIdGroupMap(List<String> cropInstructFormIdList) {
        Map<String, List<InstructSpreaderDetail>> instructFormIdGroup = new HashMap<>();
        List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder()/*.cropInstructFormAllocationIdList(allocationIdList)*/.instructFormIdList(cropInstructFormIdList).build());
        if (CollUtil.isNotEmpty(instructSpreaderDetails)) {
            instructFormIdGroup = instructSpreaderDetails.stream().collect(Collectors.groupingBy(InstructSpreaderDetail::getInstructFormId));
        }
        return instructFormIdGroup;
    }

    private static Map<String, List<InstructFormAllocation>> getInstruuctFormAllocationMap(List<InstructFormAllocation> instructFormAllocationList) {
        Map<String, List<InstructFormAllocation>> formGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(instructFormAllocationList)) {
            formGroup = instructFormAllocationList.stream().collect(Collectors.groupingBy(InstructFormAllocation::getInstructFormId));
        }
        return formGroup;
    }

    /**
     * 拉布裁剪报表->表头
     *
     * @param queryCropCropInstructFormDto
     * @return
     */
    @Override
    public DynamicTableTitleVo queryInstructFormReportTableTitle(CropInstructFormQueryDto queryCropCropInstructFormDto) {
        if (StrUtil.isBlank(queryCropCropInstructFormDto.getModelId())) {
            throw new ServiceException("款号必填");
        }

        //查询款式
        ModelViewDto modelViewDto = productModelClient.queryById(queryCropCropInstructFormDto.getModelId());
        if (modelViewDto == null) {
            throw new ServiceException("当前款式不存在");
        }


        List<ColumnsDTO> columnsList = new ArrayList<>();
        TableConfigDTO vo = TableConfigDTO.builder()
                .isHideOperation(false)
                .isHidePagination(false)
                .isDynamicOperation(true)
                .wrapperClassName("zf-common-footerTotal-children")
                .rowKey(modelViewDto.getId())
                .columns(columnsList)
                .build();
        columnsList.add(ColumnsDTO.builder().title("款式编码").dataIndex("modelCode").build());
        columnsList.add(ColumnsDTO.builder().title("货号").dataIndex("articleNo").build());
        columnsList.add(ColumnsDTO.builder().title("颜色").dataIndex("color").build());
        columnsList.add(ColumnsDTO.builder().title("套装标识").dataIndex("suit").build());
        columnsList.add(ColumnsDTO.builder().title("顺序号").dataIndex("nextId").build());
        columnsList.add(ColumnsDTO.builder().title("尺码").dataIndex("measures").build());
        columnsList.add(ColumnsDTO.builder().title("国家").dataIndex("country").build());
        columnsList.add(ColumnsDTO.builder().title("件数").dataIndex("quality").build());
        columnsList.add(ColumnsDTO.builder().title("状态").dataIndex("status").build());
        columnsList.add(ColumnsDTO.builder().title("开单日期").dataIndex("plantTime").width(160).build());

        // 查询裁剪任务单
        CropInstructFormQueryDto formQueryDto = CropInstructFormQueryDto.builder().modelId(modelViewDto.getId())
                .neSpreaderStatus(SpreaderStatus.TERMINATE.getValue()).build();
        formQueryDto.setSortColumn("+part_code");
        List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(formQueryDto);
        if (CollUtil.isNotEmpty(cropInstructFormList)) {
            List<String> partCodeList = cropInstructFormList.stream().map(CropInstructForm::getPartCode).distinct().toList();

            //查询 bom对应的物料信息
            HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>();
            modelIdPartCodeGroup.put(modelViewDto.getId(), partCodeList);
            HashMap<String, HashMap<String, String>> mapHashMap = productModelBomClient.queryModelBomInstructMap(ModelBomQueryDto.builder()
                    .modelId(modelViewDto.getId()).modelBomInstructCondition(modelIdPartCodeGroup).build());

            List<String> articleNoList = cropInstructFormList.stream().map(CropInstructForm::getArticleNo).distinct().toList();

//            //遍历不同
//            for (MarkerPropViewDto markerPropViewDto : markerPropViewDtos) {
//                String queryBomKey = markerPropViewDto.getStyleId() + "-" + markerPropViewDto.getPartCode() + "-" + markerPropViewDto.getArticleNo();
//
//                HashMap<String, String> hashMap = mapHashMap.get(queryBomKey);
//                String materialName = hashMap.get("materialName");
//            }


            List<ChildrenDTO> spreaderList = new ArrayList<>(partCodeList.size());
            List<ChildrenDTO> cropList = new ArrayList<>(partCodeList.size());
            List<ChildrenDTO> fenbaoList = new ArrayList<>(partCodeList.size());

            //表头返回对应货号的物料信息
            for (String partCode : partCodeList) {
                List<String> arrayList = new ArrayList<>();
                articleNoList.forEach(articleNo -> {
                    String queryBomKey = modelViewDto.getId() + "-" + partCode + "-" + articleNo;
                    if (mapHashMap != null) {
                        HashMap<String, String> hashMap = mapHashMap.get(queryBomKey);
                        if (hashMap != null) {
                            String materialName = hashMap.get("materialName");
                            if (materialName != null) {
                                arrayList.add(articleNo + ":" + materialName);
                            }
                        }
                    }
                });

                // .valueType("zf_text_wrap")
                spreaderList.add(ChildrenDTO.builder().dataIndex("spreader" + partCode).title(partCode).otherData(arrayList).build());
                cropList.add(ChildrenDTO.builder().dataIndex("crop" + partCode).title(partCode).build());
                fenbaoList.add(ChildrenDTO.builder().dataIndex("fenbao" + partCode).title(partCode).build());
            }


//            List<ChildrenDTO> spreaderList = partCodeList.stream().map(m -> ChildrenDTO.builder().dataIndex("spreader" + m).title(m).build()).toList();
//            List<ChildrenDTO> cropList = partCodeList.stream().map(m -> ChildrenDTO.builder().dataIndex("crop" + m).title(m).build()).toList();
//            List<ChildrenDTO> fenbaoList = partCodeList.stream().map(m -> ChildrenDTO.builder().dataIndex("fenbao" + m).title(m).build()).toList();

            columnsList.add(ColumnsDTO.builder().title("拉布情况").dataIndex("spreader").children(spreaderList).build());
            columnsList.add(ColumnsDTO.builder().title("裁剪情况").dataIndex("crop").children(cropList).build());
            columnsList.add(ColumnsDTO.builder().title("分包情况").dataIndex("fenbao").children(fenbaoList).build());

        }

        return DynamicTableTitleVo.builder().tableConfig(vo).build();
    }

    /**
     * 拉布裁剪记录报表导出
     *
     * @param queryCropCropInstructFormDto 拉布裁剪记录报表导出dto
     * @param response
     * @author lifuhao
     * @date 2024/11/04 17:10:48
     */
    @Override
    public void exportInstructReportForm(CropInstructFormQueryDto queryCropCropInstructFormDto, HttpServletResponse response) {

        // 1.获取子表头
        HashMap<String, Map<String, String>> partCodeMap = getChildPartCodeTitleList(queryCropCropInstructFormDto);

        // 2.封装表头
        List<ExcelExportEntity> headList = getExcelExportEntities(partCodeMap);

        // 3.获取数据
        ObjectNode mergeNode = JsonUtils.createJson();
        PageInfo<ObjectNode> objectNodePageInfo = this.queryInstructFormReportNew(queryCropCropInstructFormDto, mergeNode, false);
        if (objectNodePageInfo == null) {
            throw new ServiceException("查询数据为空");
        }
        // 4.封装数据
        List<Map<String, Object>> list = getMaps(objectNodePageInfo, partCodeMap);

        try {
            ExportParams exportParams = new ExportParams();
            Workbook workbook = ExcelExportUtil.exportExcel(exportParams, headList, list);
            Sheet sheet = workbook.sheetIterator().next();
            //所有行设置自适应行高
            Iterator<Row> it = sheet.rowIterator();
            while (it.hasNext()) {
                Row row = it.next();
                row.setHeight((short) -1);
                CellStyle cellStyle = workbook.createCellStyle();
                cellStyle.setWrapText(true);
                row.setRowStyle(cellStyle);
            }

            String fileName = "拉布裁剪记录表.xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "utf-8"));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            throw new ServiceException("导出文件异常");
        }
    }



    /**
     * 获取菲票打印补裁裁剪计划数据
     *
     * @param cropInfoPostVo 裁剪信息
     * @return {@link CropPlanTimesGetVo }
     */
    @Override
    public CropPlanTimesGetVo queryRestockPrint(CropInfoPostVo cropInfoPostVo) {
        // 查询裁剪任务分配
        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(cropInfoPostVo.getId());
        if (formAllocation == null) {
            throw new ServiceException("裁剪任务分配不存在");
        }
        // 查询任务单
        CropInstructForm instructForm = cropInstructFormBiz.queryById(formAllocation.getInstructFormId());
        if (instructForm == null) {
            throw new ServiceException("裁剪任务单不存在");
        }
        // 查询拉布详情数据
        InstructSpreaderDetailQueryDto instructSpreaderDetailQueryDto = InstructSpreaderDetailQueryDto.builder()
                .cropInstructFormAllocationId(formAllocation.getId())
                .cropPlanTimesId(instructForm.getCropPlanTimesId())
                .bedNum(cropInfoPostVo.getBedNumber())
                .build();

        InstructSpreaderDetail spreaderDetail = instructSpreaderDetailBiz.queryByModel(instructSpreaderDetailQueryDto);
        if (spreaderDetail == null) {
            return null;
        }

        // 查询对应的裁剪计划裁次表
        ProductCropPlanTimesViewDto planTimesViewDto = productCropPlanTimesClient.queryModel(ProductCropPlanTimesQueryDto
                .builder().id(spreaderDetail.getCropPlanTimesId()).build());
        if (planTimesViewDto == null) {
            return null;
        }

        CropPlanTimesGetVo cropPlanTimesGetVo = ProductCropPlanTimesMapper.INSTANCE.view2get(planTimesViewDto);

        for (CropPlanTimesDetailGetVo timesDetailGetVo : cropPlanTimesGetVo.getTimesDetailList()) {
            // 实际拉布层数
            timesDetailGetVo.setSpreaderStorey(spreaderDetail.getSpreaderStorey());

            // 任务ID
            timesDetailGetVo.setFlowingId(formAllocation.getFlowingId());
        }

        // 拉布操作人员名称
        setSpreaderPerson(instructForm, cropPlanTimesGetVo);

        return cropPlanTimesGetVo;
    }

    /**
     *  修改裁剪任务单
     *
     * @param modifyDto 修改裁剪任务单dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean updateCropInstructFormStop(CropInstructFormModifyDto modifyDto) {
        // 查询对应裁剪任务单
        CropInstructForm instructForm = cropInstructFormBiz.queryById(modifyDto.getId());
        if (instructForm == null) {
            throw new ServiceException("裁剪任务单不存在，请检查！");
        }
        if (!SpreaderStatus.WAITALLOCATION.getValue().equals(instructForm.getSpreaderStatus())) {
            throw new ServiceException("该裁剪任务单已停用，请勿重复操作！");
        }
        // 查询对应是否有裁剪任务分配 -> 双重校验
        List<InstructFormAllocation> formAllocationList = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto
                .builder().instructFormId(modifyDto.getId()).build());
        if (CollUtil.isNotEmpty(formAllocationList)) {
            throw new ServiceException("该裁剪任务单已分配，请勿重复操作！");
        }
        // 更新对应的裁剪任务单
        return cropInstructFormBiz.update(CropInstructFormModifyDto.builder()
                .id(modifyDto.getId()).spreaderStatus(SpreaderStatus.TERMINATE.getValue()).build());
    }

    /**
     *  修改裁剪任务单为启用
     *
     * @param modifyDto 修改裁剪任务
     * @return {@link Boolean }
     */
    @Override
    public Boolean updateCropInstructFormResume(CropInstructFormModifyDto modifyDto) {
        CropInstructForm instructForm = cropInstructFormBiz.queryById(modifyDto.getId());
        if (instructForm == null) {
            throw new ServiceException("裁剪任务单不存在，请检查！");
        }

        if (!SpreaderStatus.TERMINATE.getValue().equals(instructForm.getSpreaderStatus())) {
            throw new ServiceException("该裁剪任务单不是终止状态，请勿重复操作！");
        }
        return cropInstructFormBiz.update(CropInstructFormModifyDto.builder()
                .id(modifyDto.getId()).spreaderStatus(SpreaderStatus.WAITALLOCATION.getValue()).build());
    }

    /**
     * 拉布裁剪记录表导出数据封装
     *
     * @param objectNodePageInfo 拉布裁剪记录表
     * @param partCodeMap
     * @return {@link List }<{@link Map }<{@link String }, {@link Object }>>
     * @author lifuhao
     * @date 2024/11/18 10:06:14
     */
    private static List<Map<String, Object>> getMaps(PageInfo<ObjectNode> objectNodePageInfo, HashMap<String, Map<String, String>> partCodeMap) {
        // 合计件数
        Integer totalQuality = 0;
        List<ObjectNode> dataList = objectNodePageInfo.getList();
        List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
        for (ObjectNode j : dataList) {
            Map<String, Object> valMap = new HashMap<String, Object>();
            valMap.put("modelCode", j.get("modelCode").asText());
            valMap.put("articleNo", j.get("articleNo").asText());
            valMap.put("color", j.get("color").asText());
            valMap.put("nextId", j.get("nextId").asText());
            valMap.put("measures", j.get("measures").asText());
            valMap.put("country", j.get("country").asText());
            valMap.put("quality", j.get("quality").asText());
            valMap.put("status", j.get("status").asText());
            valMap.put("plantTime", j.get("plantTime").asText());
            totalQuality += Integer.parseInt(j.get("quality").asText());
            handle(j, valMap);

            list.add(valMap);
        }

        // 最后一行合计
        Map<String, Object> totalMap = new HashMap<String, Object>();
        totalMap.put("modelCode", "合计");
        totalMap.put("articleNo", "");
        totalMap.put("color", "");
        totalMap.put("nextId", "");
        totalMap.put("measures", "");
        totalMap.put("quality", totalQuality);
        List<String> titleList = Arrays.asList("spreader", "crop", "fenbao");
        for (String titles : titleList) {
            List<Map<String, Object>> deliDetailList = getMapList(partCodeMap, titles, list);
            totalMap.put(titles, deliDetailList);
        }
        list.add(totalMap);
        return list;
    }

    private static List<Map<String, Object>> getMapList(HashMap<String, Map<String, String>> partCodeMap, String titles, List<Map<String, Object>> list) {
        List<Map<String, Object>> deliDetailList = new ArrayList<Map<String, Object>>();
        Map<String, Object> deliValMap = new HashMap<String, Object>();
        if (CollUtil.isNotEmpty(partCodeMap) && partCodeMap.containsKey(titles)) {
            for (String partCode : partCodeMap.get(titles).keySet()) {
                // 合计
                Integer total = 0;
                for (Map<String, Object> stringObjectMap : list) {
                    if (stringObjectMap.containsKey(titles)) {
                        List<Map<String, Object>> totalDetailList = (List<Map<String, Object>>) stringObjectMap.get(titles);
                        for (Map<String, Object> totalValMap : totalDetailList) {
                            if (totalValMap.containsKey(partCode + "quality")) {
                                total += Integer.parseInt(totalValMap.get(partCode + "quality").toString());
                            }
                        }
                    }
                }
                deliValMap.put(partCode, total);
            }
        }
        deliDetailList.add(deliValMap);
        return deliDetailList;
    }

    private static void handle(ObjectNode j, Map<String, Object> valMap) {
        List<String> titleList = Arrays.asList("spreader", "crop", "fenbao");
        for (String titles : titleList) {
            // 判断key包含(拉布情况)“spreader”都有哪些
            List<String> spreaderKeys = new ArrayList<>();
            for (Iterator<String> it = j.fieldNames(); it.hasNext(); ) {
                String key = it.next();
                if (key.contains(titles) && !key.contains("_cellConfig")) {
                    spreaderKeys.add(key);
                }
            }
            List<Map<String, Object>> deliDetailList = new ArrayList<Map<String, Object>>();
            Map<String, Object> deliValMap = new HashMap<String, Object>();
            for (String spreaderKey : spreaderKeys) {
                if (j.get(spreaderKey).asText().contains("\n")) {
                    String[] split = j.get(spreaderKey).asText().split("\n");
                    deliValMap.put(spreaderKey, split[0]);
                } else {
                    deliValMap.put(spreaderKey, j.get(spreaderKey).asText());
                }
            }
            deliDetailList.add(deliValMap);
            valMap.put(titles, deliDetailList);
        }
    }

    /**
     * 封装excel导出实体表头
     *
     * @param partCodeMap 零件代码图
     * @return {@link List }<{@link ExcelExportEntity }>
     * @author lifuhao
     * @date 2024/11/05 14:45:18
     */
    private static List<ExcelExportEntity> getExcelExportEntities(HashMap<String, Map<String, String>> partCodeMap) {
        List<String> titleName = Arrays.asList("款式编码", "货号", "颜色", "顺序号", "尺码", "国家", "件数", "状态", "开单日期", "拉布情况", "裁剪情况", "分包情况");
        List<String> titleCode = Arrays.asList("modelCode", "articleNo", "color", "nextId", "measures", "country", "quality", "status", "plantTime", "spreader", "crop", "fenbao");

        List<ExcelExportEntity> headList = new ArrayList<>();
        for (int i = 0; i < titleName.size(); i++) {
            ExcelExportEntity exportEntity = new ExcelExportEntity(titleName.get(i), titleCode.get(i));
            exportEntity.setWidth(14);
            if (i > 6) {
                if (partCodeMap.containsKey(titleCode.get(i))) {
                    Map<String, String> childMap = partCodeMap.get(titleCode.get(i));
                    List<ExcelExportEntity> deliColList = new ArrayList<ExcelExportEntity>();
                    childMap.forEach((k, v) -> {
                        deliColList.add(new ExcelExportEntity(v, k));
                    });
                    exportEntity.setList(deliColList);
                }
            } else {
                exportEntity.setNeedMerge(true);
            }
            headList.add(exportEntity);
        }
        return headList;
    }

    /**
     * 封装子标题列表
     *
     * @param queryCropCropInstructFormDto 查询作物裁剪指令表dto
     * @return {@link HashMap }<{@link String }, {@link Map }<{@link String }, {@link String }>>
     * @author lifuhao
     * @date 2024/11/05 14:45:38
     */
    private HashMap<String, Map<String, String>> getChildPartCodeTitleList(CropInstructFormQueryDto queryCropCropInstructFormDto) {
        String modelId = queryCropCropInstructFormDto.getModelId();
        if (StrUtil.isBlank(modelId)) {
            throw new ServiceException("款号必填");
        }
        //查询款式
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);
        if (ObjectUtil.isEmpty(modelViewDto)) {
            throw new ServiceException("当前款式不存在");
        }

        HashMap<String, Map<String, String>> partCodeMap = new HashMap<>();
        List<MarkerPropViewDto> markerPropViewDtos = markerPropClient.queryList(MarkerPropQueryDto.builder().styleId(modelViewDto.getId()).build());
        if (CollUtil.isNotEmpty(markerPropViewDtos)) {
            //过滤款式布种
            List<String> partCodeList = markerPropViewDtos.stream()
                    .sorted(Comparator.comparing(MarkerPropViewDto::getPartCode))
                    .map(MarkerPropViewDto::getPartCode).distinct().toList();

            LinkedHashMap<String, String> spreaderMap = new LinkedHashMap<>();
            LinkedHashMap<String, String> cropMap = new LinkedHashMap<>();
            LinkedHashMap<String, String> fenbaoMap = new LinkedHashMap<>();

            //表头返回对应货号的物料信息
            for (String partCode : partCodeList) {
                spreaderMap.put("spreader" + partCode, partCode);
                cropMap.put("crop" + partCode, partCode);
                fenbaoMap.put("fenbao" + partCode, partCode);
            }
            partCodeMap.put("spreader", spreaderMap);
            partCodeMap.put("crop", cropMap);
            partCodeMap.put("fenbao", fenbaoMap);
        }
        return partCodeMap;
    }


    /**
     * @describe 简化尺码/顺序号
     * 50:55/54/53/52/51/50/49/48/47/46/45/44 40:61/60/59/58/57/56 -> 50:44-55; 40:56-61;
     * @author sxm
     * @date 2023/12/7 18:40
     **/
    private String simplifyOrderNum(String sizeOrderNum) {
        if (StrUtil.isBlank(sizeOrderNum) || !sizeOrderNum.contains(":")) {
            return sizeOrderNum;
        }

        String[] splits = StrUtil.splitToArray(sizeOrderNum, " ");
        List<String> strList = new ArrayList<>();
        for (String str : splits) {
            String[] split = StrUtil.splitToArray(str, ":");
            if (!split[1].contains("/")) {
                strList.add(str);
                continue;
            }
            String[] numSplit = StrUtil.splitToArray(split[1], "/");
            Integer[] intArray = Convert.toIntArray(numSplit);
            strList.add(split[0] + ":" + ArrayUtil.min(intArray) + "-" + ArrayUtil.max(intArray));
        }
        return CollUtil.join(strList, "; ");
    }


    public void cropList(List<ModelViewDto> modelList, List<CropInstructFormViewDto> list) {
        if (CollectionUtil.isNotEmpty(modelList)) {

            List<String> arlist = list.stream().map(CropInstructFormViewDto::getArticleNo).collect(Collectors.toList()).stream().distinct().toList();

            List<ModelColourGroupViewDto> modelColourGroupViewDtoList = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().colourArticleNoList(arlist).build());

            Map<String, List<CropInstructFormViewDto>> mapModleIds = list.stream().collect(Collectors.groupingBy(CropInstructFormViewDto::getModelId, Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(o -> o.getPartCode()))), ArrayList::new)));

            HashMap<String, List<String>> stringListMap = new HashMap<>();

            for (Map.Entry<String, List<CropInstructFormViewDto>> entry : mapModleIds.entrySet()) {
                List<String> partCodes = entry.getValue().stream().map(CropInstructFormViewDto::getPartCode).collect(Collectors.toList());
                stringListMap.put(entry.getKey(), partCodes);
            }

            HashMap<String, HashMap<String, String>> mapHashMap = productModelBomClient.queryModelBomInstructMap(ModelBomQueryDto.builder().modelBomInstructCondition(stringListMap).build());

            Map<String, ModelViewDto> modelViewDtoMap = modelList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
            list.forEach(i -> {
                ModelViewDto dto = modelViewDtoMap.get(i.getModelId());
                initModel(i, dto);
                if (CollectionUtil.isNotEmpty(modelColourGroupViewDtoList)) {
                    modelColourGroupViewDtoList.stream().forEach(modelColourGroupViewDto -> {
                        if (i.getArticleNo().equals(modelColourGroupViewDto.getColourArticleNo())) {
                            i.setColor(modelColourGroupViewDto.getColourDetails());
                        }
                    });
                } else {
                    log.info("批量根据获取获取对应的颜色为空");
                }

                if (CollectionUtil.isNotEmpty(mapHashMap)) {
                    for (Map.Entry<String, HashMap<String, String>> entry : mapHashMap.entrySet()) {
                        String item = i.getModelId() + "-" + i.getPartCode();
                        if (item.equals(entry.getKey())) {
                            for (Map.Entry<String, String> ent : entry.getValue().entrySet()) {
                                if (ent.getKey().equals("materialName")) {
                                    i.setMaterialName(ent.getValue());
                                }
                                if (ent.getKey().equals("materialCode")) {
                                    i.setMaterialCode(ent.getValue());
                                }
                            }
                        }
                    }
                }
            });
        }
    }

//    /**
//     * 组装
//     *
//     * @param modelList
//     * @param list
//     */
//    public List<CropInstructFormViewDto> cropListReturn(List<ModelViewDto> modelList, List<CropInstructFormViewDto> list) {
//        List<CropInstructFormViewDto> cropInstructFormViewDtoList = new ArrayList<>();
//        if (CollectionUtil.isNotEmpty(modelList)) {
//
//            List<String> arlist = list.stream().map(CropInstructFormViewDto::getArticleNo).collect(Collectors.toList()).stream().distinct().toList();
//
//            List<ModelColourGroupViewDto> modelColourGroupViewDtoList = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().colourArticleNoList(arlist).build());
//
//            Map<String, List<CropInstructFormViewDto>> mapModleIds = list.stream().collect(Collectors.groupingBy(CropInstructFormViewDto::getModelId, Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(o -> o.getPartCode()))), ArrayList::new)));
//
//            HashMap<String, List<String>> stringListMap = new HashMap<>();
//
//            for (Map.Entry<String, List<CropInstructFormViewDto>> entry : mapModleIds.entrySet()) {
//                List<String> partCodes = entry.getValue().stream().map(CropInstructFormViewDto::getPartCode).collect(Collectors.toList());
//                stringListMap.put(entry.getKey(), partCodes);
//            }
//
//            HashMap<String, HashMap<String, String>> mapHashMap = productModelBomClient.queryModelBomInstructMap(ModelBomQueryDto.builder().modelBomInstructCondition(stringListMap).build());
//
//            Map<String, ModelViewDto> modelViewDtoMap = modelList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
//
//            modelList.stream().forEach(modelViewDto -> {
//                list.stream().forEach(cropInstructFormViewDto -> {
//                    if (modelViewDto.getId().equals(cropInstructFormViewDto.getModelId())) {
//                        cropInstructFormViewDtoList.add(cropInstructFormViewDto);
//                    }
//                });
//            });
//
//            cropInstructFormViewDtoList.forEach(i -> {
//                ModelViewDto dto = modelViewDtoMap.get(i.getModelId());
//                if (!Objects.isNull(dto)) {
//                    i.setModelCode(dto.getModelCode());
//                    i.setStyleClassifyName(dto.getStyleClassifyName());
//                    i.setQuarterDictionaryDetailName(dto.getQuarterDictionaryDetailName());
//                    i.setStageDictionaryDetailName(dto.getStageDictionaryDetailName());
//                    if (CollectionUtil.isNotEmpty(dto.getImgUrlList())) {
//                        i.setImage(dto.getImgUrlList().get(0));
//                    }
//                }
//                if (CollectionUtil.isNotEmpty(modelColourGroupViewDtoList)) {
//                    modelColourGroupViewDtoList.stream().forEach(modelColourGroupViewDto -> {
//                        if (i.getArticleNo().equals(modelColourGroupViewDto.getColourArticleNo())) {
//                            i.setColor(modelColourGroupViewDto.getColourDetails());
//                        }
//                    });
//                } else {
//                    log.info("批量根据获取获取对应的颜色为空");
//                }
//
//                if (CollectionUtil.isNotEmpty(mapHashMap)) {
//                    for (Map.Entry<String, HashMap<String, String>> entry : mapHashMap.entrySet()) {
//                        String item = i.getModelId() + "-" + i.getPartCode();
//                        if (item.equals(entry.getKey())) {
//                            for (Map.Entry<String, String> ent : entry.getValue().entrySet()) {
//                                if (ent.getKey().equals("materialName")) {
//                                    i.setMaterialName(ent.getValue());
//                                }
//                                if (ent.getKey().equals("materialCode")) {
//                                    i.setMaterialCode(ent.getValue());
//                                }
//                            }
//                        }
//                    }
//                }
//            });
//        }
//        return cropInstructFormViewDtoList;
//    }

    public String getPath(String ph) {
        String path = null;
        if (SystemUtils.isWindows()) {

            path = Coefficient.WPATH.getValue() + ph + "/";
            File file = new File(path);
            if (!file.exists()) {
                try {
                    FileUtils.forceMkdir(new File(path));
                } catch (IOException e) {
                    log.error(e.getMessage(), e);
                    throw new ServiceException(e.getMessage());
                }
            }

        }
        if (SystemUtils.isLinux()) {
            path = Coefficient.LPATH.getValue() + ph + "/";
            File file = new File(path);
            if (!file.exists()) {
                try {
                    FileUtils.forceMkdir(new File(path));
                } catch (IOException e) {
                    log.error(e.getMessage(), e);
                    throw new ServiceException(e.getMessage());
                }
            }
        }
        return path;
    }

    /**
     * 初始化文件夹
     */
    @PostConstruct
    public void makePath() {
        String path = null;
        if (SystemUtils.isWindows()) {
            path = Coefficient.WZIP.getValue();

            try {
                FileUtils.forceMkdir(new File(path));
            } catch (IOException e) {
                log.error(e.getMessage(), e);
                throw new ServiceException(e.getMessage());
            }
        }
        if (SystemUtils.isLinux()) {
            path = Coefficient.LZIP.getValue();

            try {
                FileUtils.forceMkdir(new File(path));
            } catch (IOException e) {
                log.error(e.getMessage(), e);
                throw new ServiceException(e.getMessage());
            }
        }
    }

    /**
     * 初始化文件夹
     *
     * @return
     */
    public String getPathZip(String ph) {
        String path = null;
        if (SystemUtils.isWindows()) {
            path = Coefficient.WZIP.getValue() + ph + "/";
            File file = new File(path);
            if (!file.exists()) {
                try {
                    FileUtils.forceMkdir(new File(path));
                } catch (IOException e) {
                    log.error(e.getMessage(), e);
                    throw new ServiceException(e.getMessage());
                }
            }
        }
        if (SystemUtils.isLinux()) {
            path = Coefficient.LZIP.getValue() + ph + "/";
            File file = new File(path);
            if (!file.exists()) {
                try {
                    FileUtils.forceMkdir(new File(path));
                } catch (IOException e) {
                    log.error(e.getMessage(), e);
                    throw new ServiceException(e.getMessage());
                }
            }
        }
        return path;
    }

    /**
     * 清理临时文件
     */
    @PostConstruct
    public void cleanFile() {

        if (SystemUtils.isWindows()) {
            try {
                FileUtils.deleteDirectory(new File(Coefficient.WZIP.getValue()));
                FileUtils.deleteDirectory(new File(Coefficient.WPATH.getValue()));
            } catch (IOException e) {
                log.error(e.getMessage(), e);
                throw new ServiceException(e.getMessage());
            }
        }
        if (SystemUtils.isLinux()) {
            try {
                FileUtils.deleteDirectory(new File(Coefficient.LZIP.getValue()));
                FileUtils.deleteDirectory(new File(Coefficient.LPATH.getValue()));
            } catch (IOException e) {
                log.error(e.getMessage(), e);
                throw new ServiceException(e.getMessage());
            }
        }

    }

    /**
     * 查询条件初始化
     *
     * @param cropInstructFormQueryDto
     */
    private void queryInit(CropInstructFormQueryDto cropInstructFormQueryDto) {
//        if (StrUtil.isNotBlank(cropInstructFormQueryDto.getQuarterDictionaryDetailCode())
//                || StrUtil.isNotBlank(cropInstructFormQueryDto.getStyleClassifyId())) {
//
//            ModelQueryDto modelQueryDto = ModelQueryDto.builder().build();
//            modelQueryDto.setStyleClassifyId(cropInstructFormQueryDto.getStyleClassifyId());
//            modelQueryDto.setEqQuarterDictionaryDetailCode(cropInstructFormQueryDto.getQuarterDictionaryDetailCode());
//
//            List<ModelViewDto> modelViewDtos = productModelClient.queryAllModelList(modelQueryDto);
//            if (CollUtil.isNotEmpty(modelViewDtos)) {
//                List<String> modelIdList = modelViewDtos.stream().map(ModelViewDto::getId).toList();
//                cropInstructFormQueryDto.setModelIdList(modelIdList);
//            } else {
//                //随便给一个查不到即可
//                cropInstructFormQueryDto.setEqModelId("0");
//            }
//
//        }
        /*if (cropInstructFormQueryDto.getIsShowUnDistributedWorkshop() == null) {
            cropInstructFormQueryDto.setIsShowUnDistributedWorkshop(Boolean.FALSE);
        }*/

        // 条件查询，季度，阶段，品名
        if (CommonStringUtils.isNotEmpty(cropInstructFormQueryDto.getQuarterDictionaryDetailCode())
                || CommonStringUtils.isNotEmpty(cropInstructFormQueryDto.getStageDictionaryDetailCode())
                || CommonStringUtils.isNotEmpty(cropInstructFormQueryDto.getStyleClassifyId())) {

            ModelQueryDto modelQueryDto = ModelQueryDto.builder()
                    .eqQuarterDictionaryDetailCode(cropInstructFormQueryDto.getQuarterDictionaryDetailCode())
                    .eqStageDictionaryDetailCode(cropInstructFormQueryDto.getStageDictionaryDetailCode())
                    .eqStyleClassifyId(cropInstructFormQueryDto.getStyleClassifyId())
                    .build();
            List<ModelViewDto> modelViewDtos = productModelClient.queryAllModelList(modelQueryDto);

            if (CollectionUtil.isEmpty(modelViewDtos)) {
                throw new ServiceException("当前季度、品名条件查询没款式数据");
            }
            List<String> modelIdList = modelViewDtos.stream().map(ModelViewDto::getId).toList();
            cropInstructFormQueryDto.setModelIdList(modelIdList);
        }

        if (StrUtil.isNotBlank(cropInstructFormQueryDto.getCountry())) {
            List<String> cropPlanIdList = productCropPlanClient.queryPlanIdByCountry(ProductCropPlanQueryDto.builder().country(cropInstructFormQueryDto.getCountry()).build());
            if (CollUtil.isEmpty(cropPlanIdList)) {
                throw new ServiceException("当前国家查询不到工作指令单、计划数据");
            }
            cropInstructFormQueryDto.setProductCropPlanIdList(cropPlanIdList);
        }

        if (StrUtil.isNotBlank(cropInstructFormQueryDto.getBatchNo())) {
            List<String> cropPlanIdList = productCropPlanClient.queryPlanIdList(ProductCropPlanQueryDto.builder().modelIdList(cropInstructFormQueryDto.getModelIdList()).country(cropInstructFormQueryDto.getCountry()).batchNo(cropInstructFormQueryDto.getBatchNo()).build());
            if (CollUtil.isEmpty(cropPlanIdList)) {
                throw new ServiceException("当前订单批次查询不到工作令单、计划数据");
            }
            cropInstructFormQueryDto.setProductCropPlanIdList(cropPlanIdList);
        }

        //查询未分配和已分配的数据
        if (cropInstructFormQueryDto.getAllocationType() != null) {
            if (cropInstructFormQueryDto.getAllocationType().equals(BooleanEnum.YES.getCode().intValue())) {
                //
                List<Integer> spreaderStatusList = Arrays.asList(SpreaderStatus.WAITSPREADER.getValue(), SpreaderStatus.ONSPREADER.getValue(), SpreaderStatus.PARTSPREADER.getValue());
                cropInstructFormQueryDto.setSpreaderStatusList(spreaderStatusList);
            } else if (cropInstructFormQueryDto.getAllocationType().equals(BooleanEnum.NO.getCode().intValue())) {
                //待分配就是未分配的数据
                cropInstructFormQueryDto.setSpreaderStatus(SpreaderStatus.WAITALLOCATION.getValue());
            }
        }

        //班组
        if (StrUtil.isNotBlank(cropInstructFormQueryDto.getDeptId())) {
            List<ClassMete> classMetes = classMeteBiz.queryList(ClassMeteQueryDto.builder().cropPlanIdList(cropInstructFormQueryDto.getProductCropPlanIdList()).eqDeptId(cropInstructFormQueryDto.getDeptId()).build());
            if (CollUtil.isEmpty(classMetes)) {
                throw new ServiceException("当前班组条件没数据");
            }
            cropInstructFormQueryDto.setProductCropPlanIdList(classMetes.stream().map(ClassMete::getCropPlanId).toList());
        }


    }


    /**
     * 按照条件 查询拉布任务数据()
     *
     * @param cropInstructFormViewDtoList
     * @return
     */
    private List<InstructSpreaderGetVo> getInstructSpreaderGetVos(List<CropInstructFormViewDto> cropInstructFormViewDtoList) {


        //查询裁剪指令单
        Map<String, Integer> cropTimesFromAllIdMap = new HashMap<>();
        List<String> instructFromAllIdList = cropInstructFormViewDtoList.stream().map(CropInstructFormViewDto::getCropInstructFormAllId).distinct().filter(StrUtil::isNotBlank).toList();
        List<InstructFromAll> instructFromAlls = instructFromAllBiz.queryList(InstructFromAllQueryDto.builder().idList(instructFromAllIdList).build());
        if (CollUtil.isNotEmpty(instructFromAlls)) {
            cropTimesFromAllIdMap = instructFromAlls.stream().filter(i -> ObjectUtil.isNotEmpty(i.getCropTimes())).collect(Collectors.toMap(InstructFromAll::getId, InstructFromAll::getCropTimes));
        }


        List<String> modelIdList = cropInstructFormViewDtoList.stream().map(CropInstructFormViewDto::getModelId).toList();

        List<ModelViewDto> modelList = productModelClient.queryAllModelList(ModelQueryDto.builder().idList(modelIdList).build());
        if (CollectionUtil.isEmpty(modelList)) {
            throw new ServiceException("获取款式信息为空");
        }

        cropList(modelList, cropInstructFormViewDtoList);

        Map<String, List<InstructSpreaderDetail>> instructSpreaderDetailsGroup = new HashMap<>();
        List<String> instructFormIdList = cropInstructFormViewDtoList.stream().map(CropInstructFormViewDto::getId).toList();
        List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().instructFormIdList(instructFormIdList).build());
        if (CollUtil.isNotEmpty(instructSpreaderDetails)) {
            instructSpreaderDetailsGroup = instructSpreaderDetails.stream().collect(Collectors.groupingBy(InstructSpreaderDetail::getInstructFormId));
        }


        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).colourArticleNoList(cropInstructFormViewDtoList.stream().map(CropInstructFormViewDto::getArticleNo).distinct().toList()).build());


        //过滤非A布种，然后查询手动绑定的顺序号
        List<String> cropInstructFormIdList = cropInstructFormViewDtoList
                .stream()
                .filter(f -> !f.getPartCode().equals(articleNoIndexPartCode.getOrDefault(f.getArticleNo(), PartCodeStatus.INDEX.getValue())))
                .map(CropInstructFormViewDto::getId)
                .toList();


        Map<String, List<InstructBindDetailSerial>> instructBindDetailSerialGroup = getInstructBindDetailSerialGroup(cropInstructFormIdList);


        //查询 bom对应的物料信息
        Map<String, List<CropInstructFormViewDto>> mapModleIdFormGroup = cropInstructFormViewDtoList.stream().collect(Collectors.groupingBy(CropInstructFormViewDto::getModelId));
        HashMap<String, List<String>> modelIdPartCodeGroup = getBomMaterialMap(mapModleIdFormGroup);
        List<String> articleNoList = cropInstructFormViewDtoList.stream().map(CropInstructFormViewDto::getArticleNo).toList();

        HashMap<String, HashMap<String, String>> colorHashMap = productModelBomClient.queryModelBomInstructMap(ModelBomQueryDto.builder().modelIdList(modelIdList).articleNoList(articleNoList).modelBomInstructCondition(modelIdPartCodeGroup).build());


        //拉布列表国家字段新增 {"裁剪计划主键":"国家名称"}
        List<String> productCropPlanIdList = cropInstructFormViewDtoList.stream().map(CropInstructFormViewDto::getProductCropPlanId).toList();
        HashMap<String, String> cropPlanAndCountryMap = productCropPlanClient.queryCountry(ProductCropPlanQueryDto.builder().idList(productCropPlanIdList).build());


        List<InstructSpreaderGetVo> instructSpreaderGetVoList = new ArrayList<>();
        Map<String, Integer> finalCropTimesFromAllIdMap = cropTimesFromAllIdMap;
        Map<String, List<InstructSpreaderDetail>> finalInstructSpreaderDetailsGroup = instructSpreaderDetailsGroup;

        //循环处理数据，此处代码是复制前面的人，并不是直接写成这样
        cropInstructFormViewDtoList.forEach(cropInstructForm1 -> {
            ProductCropPlanTimesQueryDto planTimesQueryDto = ProductCropPlanTimesQueryDto
                    .builder()
                    .id(cropInstructForm1.getCropPlanTimesId())
                    .build();

            ProductCropPlanTimesViewDto productCropPlanTimesViewDto = productCropPlanTimesClient.queryModel(planTimesQueryDto);
            //拿到指令单的裁次
            Integer cropTimes = finalCropTimesFromAllIdMap.get(cropInstructForm1.getCropInstructFormAllId());

            if (productCropPlanTimesViewDto != null && CollectionUtil.isNotEmpty(productCropPlanTimesViewDto.getTimesDetailList())) {
                BigDecimal sum = productCropPlanTimesViewDto.getTimesDetailList().stream().map(productCropPlanTimesDetailViewDto -> BigDecimal.valueOf(productCropPlanTimesDetailViewDto.getSizeMarker()).multiply(BigDecimal.valueOf(productCropPlanTimesDetailViewDto.getCurrentStorey())).multiply(BigDecimal.valueOf(productCropPlanTimesDetailViewDto.getImageNum()))).reduce(BigDecimal.ZERO, BigDecimal::add).setScale(3, RoundingMode.CEILING);

                BigDecimal userMarkeSum = productCropPlanTimesViewDto.getTimesDetailList().stream().map(ProductCropPlanTimesDetailViewDto::getUseMarker).reduce(BigDecimal.ZERO, BigDecimal::add).setScale(3, RoundingMode.CEILING);
                String cm = productCropPlanTimesViewDto.getTimesDetailList().stream().map(ProductCropPlanTimesDetailViewDto::getMeasures).filter(StrUtil::isNotBlank).collect(Collectors.joining("/"));


                //拉布列表顺序号
                String sortNumber = getSortNumber(cropInstructForm1, articleNoIndexPartCode, productCropPlanTimesViewDto, instructBindDetailSerialGroup);


                BigDecimal sumSize = productCropPlanTimesViewDto.getTimesDetailList().stream().reduce(BigDecimal.ZERO, (x, y) -> {
                    return x.add(new BigDecimal(y.getSizeMarker()).multiply(new BigDecimal(y.getCurrentStorey())));
                }, BigDecimal::add);

                Integer waitNum = sum.subtract(sumSize).intValue();

                Integer spreaderStoreySum = 0;
                //统计已拉布数量
                if (CollUtil.isNotEmpty(finalInstructSpreaderDetailsGroup)) {
                    List<InstructSpreaderDetail> instructSpreaderDetails1 = finalInstructSpreaderDetailsGroup.get(cropInstructForm1.getId());
                    if (CollUtil.isNotEmpty(instructSpreaderDetails1)) {
                        spreaderStoreySum = instructSpreaderDetails1.stream().mapToInt(InstructSpreaderDetail::getSpreaderStorey).sum();

                    }
                }

                //国家
                String country = null;
                if (CollUtil.isNotEmpty(cropPlanAndCountryMap)) {
                    country = cropPlanAndCountryMap.get(cropInstructForm1.getProductCropPlanId());
                }

                String itemColour = getItemColour(cropInstructForm1, colorHashMap);

                InstructSpreaderGetVo spreaderGetVo = InstructSpreaderGetVo
                        .builder()
                        .instructFormId(cropInstructForm1.getId())
                        .cropCode(cropInstructForm1.getCropCode())
                        .articleNo(cropInstructForm1.getArticleNo())
                        .modelCode(cropInstructForm1.getModelCode())
                        .styleClassifyName(cropInstructForm1.getStyleClassifyName())
                        .quarterDictionaryDetailName(cropInstructForm1.getQuarterDictionaryDetailName())
                        .color(itemColour)
                        .image(cropInstructForm1.getImage())
                        .cropTimes(cropTimes)
                        .partCode(cropInstructForm1.getPartCode())
                        .showPartCode(StrUtil.isNotBlank(productCropPlanTimesViewDto.getPartCodeMemo()) ? cropInstructForm1.getPartCode() + "/" + productCropPlanTimesViewDto.getPartCodeMemo() : cropInstructForm1.getPartCode())
                        .fabricSpecs(productCropPlanTimesViewDto.getFabricSpecs())
                        .partCode(productCropPlanTimesViewDto.getPartCode())
                        .markerProp(productCropPlanTimesViewDto.getMarkerProp())
                        .measures(cm)
                        .markerSum(userMarkeSum)
                        .yardSum(productCropPlanTimesViewDto.getYardSum())
                        .plannedNum(sum)
                        .waitNum(waitNum)
                        //计划、实际
                        .plannedStorey(productCropPlanTimesViewDto.getCurrentStorey())
                        .residueStorey(productCropPlanTimesViewDto.getCurrentStorey() - spreaderStoreySum)
                        .sortNumber(sortNumber)
                        .flowingId(cropInstructForm1.getFlowingId())
                        .country(country)
                        .build();
                instructSpreaderGetVoList.add(spreaderGetVo);
            } else {
                log.info("getTimesDetailList 为空");
                InstructSpreaderGetVo spreaderGetVo = InstructSpreaderGetVo
                        .builder()
                        .instructFormId(cropInstructForm1.getId())
                        .cropCode(cropInstructForm1.getCropCode())
                        .articleNo(cropInstructForm1.getArticleNo())
                        .modelCode(cropInstructForm1.getModelCode())
                        .styleClassifyName(cropInstructForm1.getStyleClassifyName())
                        .quarterDictionaryDetailName(cropInstructForm1.getQuarterDictionaryDetailName())
                        .color(cropInstructForm1.getColor())
                        .image(cropInstructForm1.getImage())
                        .cropTimes(cropTimes)
                        .partCode(cropInstructForm1.getPartCode())
                        .build();
                instructSpreaderGetVoList.add(spreaderGetVo);
            }

        });
        return instructSpreaderGetVoList;
    }

    private static String getItemColour(CropInstructFormViewDto cropInstructForm1, HashMap<String, HashMap<String, String>> colorHashMap) {
        String itemColour = "";
        if (CollUtil.isNotEmpty(colorHashMap)) {
            HashMap<String, String> stringHashMap = colorHashMap.get(cropInstructForm1.getModelId() + "-" + cropInstructForm1.getPartCode() + "-" + cropInstructForm1.getArticleNo());
            if (stringHashMap != null) {
                itemColour = stringHashMap.get("itemColour");
            }
        }
        return itemColour;
    }

    private static String getSortNumber(CropInstructFormViewDto cropInstructForm1, Map<String, String> articleNoIndexPartCode, ProductCropPlanTimesViewDto productCropPlanTimesViewDto, Map<String, List<InstructBindDetailSerial>> instructBindDetailSerialGroup) {
        String sortNumber = "";
        if (cropInstructForm1.getPartCode().equals(articleNoIndexPartCode.getOrDefault(cropInstructForm1.getArticleNo(), PartCodeStatus.INDEX.getValue()))) {

            //A布种查自身顺序号即可
            sortNumber = productCropPlanTimesViewDto.getTimesDetailList()
                    .stream()
                    .map(ProductCropPlanTimesDetailViewDto::getSortNumber)
                    .filter(StrUtil::isNotBlank)
                    .collect(Collectors.joining("/"));
        } else if (CollUtil.isNotEmpty(instructBindDetailSerialGroup)) {
            //其他步骤查询绑定数据
            List<InstructBindDetailSerial> instructBindDetailSerials = instructBindDetailSerialGroup.get(cropInstructForm1.getId());
            if (CollUtil.isNotEmpty(instructBindDetailSerials)) {
                sortNumber = instructBindDetailSerials.stream().map(m -> m.getSerialNumber().toString()).collect(Collectors.joining("/"));
            }
        }
        return sortNumber;
    }

    private Map<String, List<InstructBindDetailSerial>> getInstructBindDetailSerialGroup(List<String> cropInstructFormIdList) {
        Map<String, List<InstructBindDetailSerial>> instructBindDetailSerialGroup = new HashMap<>();

        if (CollUtil.isNotEmpty(cropInstructFormIdList) && !cropInstructFormIdList.isEmpty()) {
            InstructBindDetailSerialQueryDto serialQueryDto = InstructBindDetailSerialQueryDto.builder().instructFormIdList(cropInstructFormIdList).build();
            serialQueryDto.setSortColumn("+serialNumber");
            List<InstructBindDetailSerial> instructBindDetailSerials = instructBindDetailSerialBiz.queryList(serialQueryDto);
            if (CollUtil.isNotEmpty(instructBindDetailSerials)) {
                instructBindDetailSerialGroup = instructBindDetailSerials.stream().collect(Collectors.groupingBy(InstructBindDetailSerial::getInstructFormId));
            }
        }
        return instructBindDetailSerialGroup;
    }


    private List<FabricPickingAddDto> getFabricPickingAddDtos(FabricObject fabricObject) {
        if (fabricObject.getPickingTime() != null) {
            // 领料日期大于等于今天
            if (LocalDate.now().isAfter(fabricObject.getPickingTime()) && !LocalDate.now().isEqual(fabricObject.getPickingTime())) {
                throw new ServiceException("领料日期不能小于今天");
            }
        }


        //裁剪指令单id  ---> 作用于裁次
        Map<String, InstructFromAll> instructFromAllMap = new HashMap<>();
        List<String> cropInstructFormAllIdList = fabricObject.getCropinstructformpost().stream().map(CropInstructFormPostVo::getCropInstructFormAllId).distinct().toList();
        if (CollUtil.isNotEmpty(cropInstructFormAllIdList) && cropInstructFormAllIdList.size() > 0) {
            List<InstructFromAll> instructFromAlls = instructFromAllBiz.queryList(InstructFromAllQueryDto.builder().idList(cropInstructFormAllIdList).build());
            if (CollUtil.isNotEmpty(instructFromAlls)) {
                instructFromAllMap = instructFromAlls.stream().collect(Collectors.toMap(InstructFromAll::getId, Function.identity()));
            }
        }

        //查询颜色处理
        //物料编码
        List<String> materialCodeList = fabricObject.getCropinstructformpost().stream().map(CropInstructFormPostVo::getMaterialCode).toList();
        //款式id
        List<String> modelIdList = fabricObject.getCropinstructformpost().stream().map(CropInstructFormPostVo::getModelId).toList();
        ModelBomQueryDto bomQueryDto = ModelBomQueryDto.builder().modelIdList(modelIdList).materialCodeList(materialCodeList).build();


        Map<String, ModelBomViewDto> bomViewDtoMap = new HashMap<>();
//        Map<String, List<ModelBomItemViewDto>> modelBomItemGroup = new HashMap<>();
        List<ModelBomViewDto> modelBomViewDtos = productModelBomClient.queryList(bomQueryDto);
        if (CollUtil.isNotEmpty(modelBomViewDtos)) {
            List<String> modelBomIdList = modelBomViewDtos.stream().map(ModelBomViewDto::getId).toList();
//            List<ModelBomItemViewDto> modelBomItemViewDtos = productModelBomItemClient.queryList(ModelBomItemQueryDto.builder().bomIdList(modelBomIdList).build());

//            if (CollUtil.isNotEmpty(modelBomItemViewDtos)) {
//                modelBomItemGroup = modelBomItemViewDtos.stream().collect(Collectors.groupingBy(ModelBomItemViewDto::getModelBomId));
//            }
            bomViewDtoMap = modelBomViewDtos.stream().collect(Collectors.toMap(f -> f.getModelId() + f.getMaterialCode() + f.getPartCode(), Function.identity(), (k1, k2) -> k2));
        }


        Map<String, List<CropInstructFormPostVo>> collect = fabricObject.getCropinstructformpost().stream().collect(Collectors.groupingBy(this::fetchGroupKey));

        List<FabricPickingAddDto> fabricPickingAddDtoList = new ArrayList<>();

        for (Map.Entry<String, List<CropInstructFormPostVo>> stringListEntry : collect.entrySet()) {

            //领料数据
            List<CropInstructFormPostVo> cropInstructFormPostVos = stringListEntry.getValue();


            Map<String, InstructFromAll> finalInstructFromAllMap = instructFromAllMap;
            Map<String, ModelBomViewDto> finalBomViewDtoMap = bomViewDtoMap;
//            Map<String, List<ModelBomItemViewDto>> finalModelBomItemGroup = modelBomItemGroup;
            cropInstructFormPostVos.forEach(cropInstructFormPostVo -> {
                Integer cropTimes = null;
                if (StrUtil.isNotBlank(cropInstructFormPostVo.getCropInstructFormAllId()) && CollUtil.isNotEmpty(finalInstructFromAllMap)) {
                    InstructFromAll instructFromAll = finalInstructFromAllMap.get(cropInstructFormPostVo.getCropInstructFormAllId());
                    cropTimes = instructFromAll.getCropTimes();
                }

                //物料颜色要 ---> bom里面的颜色获取


                //组装bom的key值
                //颜色
//                String materialColor = "";
                //单位
                String unit = "";

                String bomKey = cropInstructFormPostVo.getModelId() + cropInstructFormPostVo.getMaterialCode() + cropInstructFormPostVo.getPartCode();
                ModelBomViewDto modelBomViewDto = finalBomViewDtoMap.get(bomKey);
                if (ObjectUtil.isNotEmpty(modelBomViewDto)) {
                    unit = modelBomViewDto.getUnit();

//                    List<ModelBomItemViewDto> modelBomItemViewDtos = finalModelBomItemGroup.get(modelBomViewDto.getId());
//                    if (CollUtil.isNotEmpty(modelBomItemViewDtos)) {
//                        for (ModelBomItemViewDto modelBomItemViewDto : modelBomItemViewDtos) {
//                            if (modelBomItemViewDto.getColourArticleNo().equals(cropInstructFormPostVo.getArticleNo())) {
//                                materialColor = modelBomItemViewDto.getItemColour();
//                                continue;
//                            }
//                        }
//                    }
                }


                List<FabricPickingDetailAddDto> fabricPickingDetailAddDtoList = new ArrayList<>();
                FabricPickingDetailAddDto detailAddDto = FabricPickingDetailAddDto.builder().materialCode(cropInstructFormPostVo.getMaterialCode())
                        .materialColor(cropInstructFormPostVo.getItemColour())
                        .materialName(cropInstructFormPostVo.getMaterialName())
                        .partCode(cropInstructFormPostVo.getPartCode())
                        .appCode(cropInstructFormPostVo.getUsedNumber())
                        .inventoryUnit(unit)
                        .build();


                fabricPickingDetailAddDtoList.add(detailAddDto);

                String generate = CommonStringUtils.getGenerate();
                FabricPickingAddDto pickingAddDto = FabricPickingAddDto.builder().pickingNumber(generate).outType(1).orderFrom(1)
                        .instructFormId(cropInstructFormPostVo.getInstructFormId())
                        .modelId(cropInstructFormPostVo.getModelId())
                        .modelCode(cropInstructFormPostVo.getModelCode())
                        .cropCode(cropInstructFormPostVo.getCropCode())
                        .articleNo(cropInstructFormPostVo.getArticleNo())
                        .partCode(cropInstructFormPostVo.getPartCode())
                        .cropTimes(cropTimes)
                        .cropPlanTimesId(cropInstructFormPostVo.getCropPlanTimesId())
                        .flowingId(cropInstructFormPostVo.getFlowingId())
                        .appNumber(cropInstructFormPostVo.getUsedNumber())
                        .sizeOrderNum(cropInstructFormPostVo.getSizeOrderNum())
                        .color(cropInstructFormPostVo.getItemColour())
                        .fabricPickingDetailAddDtoList(fabricPickingDetailAddDtoList)
                        .country(cropInstructFormPostVo.getCountry())
                        .pickingTime(fabricObject.getPickingTime()).build();


                fabricPickingAddDtoList.add(pickingAddDto);
            });
        }
        return fabricPickingAddDtoList;
    }

    /**
     * 根据裁剪单号，裁次，布种 分组
     *
     * @param cropInstructFormPostVo
     * @return
     */
    public String fetchGroupKey(CropInstructFormPostVo cropInstructFormPostVo) {
        String gk = cropInstructFormPostVo.getCropCode() /*+ cropInstructFormPostVo.getCropTimes()*/ + cropInstructFormPostVo.getPartCode();
        return gk;
    }


    /**
     * 获取主身布种代码
     *
     * @param queryDto
     * @return
     */
    private Map<String, String> getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto queryDto) {
        return productModelColourGroupClient.queryArticleNoIndexPartCode(queryDto);
    }
}
