package com.cnatii.mom.crop.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketAddDto;
import com.cnatii.mom.common.crop.dto.add.InspectAddDto;
import com.cnatii.mom.common.crop.dto.add.InspectRelationAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropDispatchModifyDto;
import com.cnatii.mom.common.crop.dto.modify.MatingKittingProgressModifyDto;
import com.cnatii.mom.common.crop.dto.query.*;
import com.cnatii.mom.common.crop.dto.view.InspectViewDto;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.entity.vo.ColumnsDTO;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.entity.vo.TableConfigDTO;
import com.cnatii.mom.common.enums.crop.CropPrintType;
import com.cnatii.mom.common.enums.crop.InspectTypeEnum;
import com.cnatii.mom.common.enums.crop.MeteStatusEnum;
import com.cnatii.mom.common.enums.crop.PartCodeStatus;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.add.ReportRecordAddDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.entity.*;
import com.cnatii.mom.crop.mapper.InspectMapper;
import com.cnatii.mom.crop.mapper.QualityTestProjectMapper;
import com.cnatii.mom.crop.mapper.QualityTestTypeMapper;
import com.cnatii.mom.crop.service.InspectService;
import com.cnatii.mom.crop.service.MatingKittingProgressService;
import com.cnatii.mom.crop.service.QualityTestTypeService;
import com.cnatii.mom.crop.service.SupermarketService;
import com.cnatii.mom.crop.vo.output.InspectReportVo;
import com.cnatii.mom.crop.vo.output.QualityTestProjectGetVo;
import com.cnatii.mom.crop.vo.output.QualityTestTypeGetVo;
import com.cnatii.mom.crop.vo.query.InspectQueryReportVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁剪检验 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@Service
@Slf4j
public class InspectServiceImpl implements InspectService {

    @Resource
    private InspectBiz inspectBiz;

    @Resource
    private InspectRelationBiz relationBiz;

    @Resource
    private InstructFormPrintBiz instructFormPrintBiz;

    @Resource
    private ReportRecordClient reportRecordClient;

    @Resource
    private DataWorkshopClient dataWorkshopClient;

    @Resource
    private ProductModelWorkshopCourseClient workshopCourseClient;

    @Resource
    private QualityTestTypeService qualityTestTypeService;

    @Resource
    private QualityTestProjectBiz qualityTestProjectBiz;

    @Resource
    private DataWorkshopClient workshopClient;

    @Resource
    private ProductCropPlanClient productCropPlanClient;

    @Resource
    private ProductModelPartClient modelPartClient;

    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;

    @Resource
    private InstructFormMarkerPropBiz instructFormMarkerPropBiz;
    @Resource
    private ProductModelPartClient productModelPartClient;

    @Resource
    private MatingKittingProgressService matingKittingProgressService;

    @Resource
    private SupermarketService supermarketService;

    @Resource
    private DispatchBiz dispatchBiz;

    @Resource
    private SupermarketCarBiz carBiz;

    @Resource
    private SupermarketRegionBiz regionBiz;

    @Resource
    private SupermarketLocationBiz locationBiz;
    @Qualifier("com.cnatii.mom.common.product.client.ProductModelBomClient")
    @Autowired
    private ProductModelBomClient productModelBomClient;
    @Qualifier("com.cnatii.mom.common.product.client.InstructCropClient")
    @Autowired
    private InstructCropClient instructCropClient;
    @Autowired
    private InspectRelationBiz inspectRelationBiz;


    @Override
    public List<MatingStatisticViewDto> matingStatistic(MatingStatisticQueryDto queryDto) {
        List<MatingStatisticViewDto> list = new ArrayList<>();
        //按照验片的创建时间来
        List<Inspect> dataList = inspectBiz.list(new LambdaQueryWrapper<Inspect>()
                .gt(Inspect::getCreateTime, queryDto.getStartCreateTime())
                .le(Inspect::getCreateTime, queryDto.getEndCreateTime()));
        if (CollectionUtil.isEmpty(dataList)) {
            return list;
        }
        DataWorkshopViewDto workshopCJYP = workshopClient.queryByCode(WorkshopCodeEnum.CJYP.getCode());
        if (workshopCJYP == null) {
            throw new ServiceException("数据异常:找不到工段：" + WorkshopCodeEnum.CJYP.getName());
        }
        DataWorkshopViewDto workshopYXHYP = workshopClient.queryByCode(WorkshopCodeEnum.YXHYP.getCode());
        if (workshopYXHYP == null) {
            throw new ServiceException("数据异常:找不到工段：" + WorkshopCodeEnum.YXHYP.getName());
        }
        for (Inspect data : dataList) {
            DataWorkshopViewDto workshop = data.getType().equals(Byte.parseByte("1")) ? workshopCJYP : workshopYXHYP;
            InstructFormPrint printViewDto = instructFormPrintBiz.queryByModel(InstructFormPrintQueryDto.builder()
                    .id(data.getInstructFormPrintId()).build());
            ProductCropPlanViewDto cropPlan = productCropPlanClient.queryByModel(ProductCropPlanQueryDto.builder()
                    .eqModelId(data.getModelId())
                    .cropCode(printViewDto.getCropCode())
                    .build());

            list.add(MatingStatisticViewDto.builder()
                    .modelCode(data.getModelCode())
                    .modelId(data.getModelId())
                    .instructFormCode(cropPlan.getInstructFormCode())
                    .instructFormId(cropPlan.getInstructFormId())
                    .number(printViewDto.getNumber())
                    .workshopId(workshop.getId())
                    .workshopCode(workshop.getCode())
                    .workshopName(workshop.getName())
                    .printId(data.getInstructFormPrintId())
                    .articleNo(data.getArticleNo())
                    .color(printViewDto.getColor())
                    .size(printViewDto.getMeasures())
                    .nextId(printViewDto.getNextId())
                    .modelPartId(printViewDto.getModelPartId())
                    .modelPartName(printViewDto.getModelPartName())
                    .partCode(printViewDto.getPartCode())
                    .tenantId(data.getTenantId())
                    .processCode("")
                    .processId("")
                    .processName("")
                    .build());
        }
        return list;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean add(InspectAddDto addDto) {

        InstructFormPrint formPrint = instructFormPrintBiz.queryById(addDto.getInstructFormPrintId());
        if (Objects.isNull(formPrint)) {
            throw new ServiceException("包次id不存在:" + addDto.getInstructFormPrintId());
        }
        List<Inspect> inspectList = inspectBiz.queryList(InspectQueryDto.builder().eqInstructFormPrintId(addDto.getInstructFormPrintId()).type(addDto.getType()).build());
        if (CollectionUtil.isNotEmpty(inspectList)) {
            throw new ServiceException("该裁片包已经有人提交过了");
        }
        DataWorkshopViewDto dataWorkshopViewDto = null;
        // 1裁片检验是根据工段进行校验，多个工段可校验多次,2印绣花检验；校验该裁片包是否已经被人提交。
        if (1 == addDto.getType()) {
            if (!Objects.equals(formPrint.getPrintType(), CropPrintType.MAX.getValue())) {
                throw new ServiceException("裁片验片仅支持扫码大包码进行报工");
            }
            dataWorkshopViewDto = dataWorkshopClient.queryById(addDto.getWorkshopId());
            if (dataWorkshopViewDto == null) {
                throw new ServiceException("工段ID 不存在; " + addDto.getWorkshopId());
            }
        } else if (2 == addDto.getType()) {
            List<DataWorkshopViewDto> workshopViewDtoList = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().name(InspectTypeEnum.getNameByCode(addDto.getType())).build());
            if (CollectionUtil.isEmpty(workshopViewDtoList)) {
                throw new ServiceException(InspectTypeEnum.getNameByCode(addDto.getType()) + "工段 不存在; 请先在 基础数据-工段管理 配置相关工段");
            }
            dataWorkshopViewDto = workshopViewDtoList.iterator().next();
            this.checkPrintTypeReport(formPrint, addDto.getType());
        } else {
            throw new ServiceException("检验类型不正确");
        }
        DataProcessLibViewDto processLibViewDto = this.buildProcessLib(dataWorkshopViewDto);

        //报工
        Boolean flag = reportRecordClient.add(this.buildReportRecordAddDto(processLibViewDto, formPrint, addDto.getType()));
        if (!Boolean.TRUE.equals(flag)) {
            throw new ServiceException("报工出错");
        }
        addDto.setWorkshopId(dataWorkshopViewDto.getId());
        addDto.setWorkshopCode(dataWorkshopViewDto.getCode());
        addDto.setWorkshopName(dataWorkshopViewDto.getName());
        addDto.setModelId(formPrint.getModelId());
        addDto.setModelCode(formPrint.getModelCode());
        addDto.setColourDetails(formPrint.getColor());
        addDto.setArticleNo(formPrint.getArticleNo());
        addDto.setInstructFormPrintId(formPrint.getId());
        addDto.setModelPartName(formPrint.getModelPartName());
        addDto.setNextId(formPrint.getNextId());
        addDto.setArticleNo(formPrint.getArticleNo());
        addDto.setBedNumber(formPrint.getBedNumber());
        addDto.setPartCode(formPrint.getPartCode());
        addDto.setMeasures(formPrint.getMeasures());
//
//        if (StringUtils.isEmpty(addDto.getInspectSn())) {
//            addDto.setStatus(MeteStatusEnum.METED.getCode());
//        }
        String id = inspectBiz.add(addDto);
        if (CommonStringUtils.isEmpty(id)) {
            return false;
        }
        //新增检验项目关联表
        List<InspectRelationAddDto> inspectRelationList = addDto.getInspectRelationList();
        if (CollectionUtil.isNotEmpty(inspectRelationList)) {
            inspectRelationList.forEach(i -> i.setInspectId(id));
            flag = relationBiz.batchAdd(inspectRelationList);
            if (!Boolean.TRUE.equals(flag)) {
                throw new ServiceException("新增检验项目关联表出错");
            }
        }
        return flag;

    }

    private void checkPrintTypeReport(InstructFormPrint printViewDto, Byte type) {

        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(printViewDto.getModelId()).colourArticleNoList(Collections.singletonList(printViewDto.getArticleNo())).build());


        /**
         * 4. 线外报工:
         *     4.1 如果一开始用大包报工了, 后面在扫该大包下的小包 or 卷包 都提示已经有过大包的报工记录, 请用大包码报工
         *     4.2 如果一开始用小包 or 卷包报工了, 后面在扫该小包所属的大包码 报工时, 提示请用小包码报工
         */
        List<Inspect> list = null;
        List<InstructFormPrint> printViewDtoList = null;
        // 如果是大包码
        if (CropPrintType.MAX.getValue().equals(printViewDto.getPrintType())) {
            // 查询该大包下的所有小包 or 卷包
            printViewDtoList = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().parentId(printViewDto.getId()).build());
            if (CollUtil.isEmpty(printViewDtoList)) {
                // 兼容老的数据没有parentId的情况
                InstructFormPrintQueryDto queryDto = InstructFormPrintQueryDto.builder()
                        .modelId(printViewDto.getModelId()).eqArticleNo(printViewDto.getArticleNo()).measures(printViewDto.getMeasures()).nextId(printViewDto.getNextId())
                        .cropTimes(printViewDto.getCropTimes()).bedNumber(printViewDto.getBedNumber()).partCode(printViewDto.getPartCode())
                        .build();
                if (articleNoIndexPartCode.getOrDefault(printViewDto.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(printViewDto.getPartCode())) {
                    queryDto.setPrintType(CropPrintType.MIN.getValue());
                } else {
                    //非A 布种直接查询卷包数据
                    queryDto.setPrintType(CropPrintType.CLOTH_PRINT.getValue());
                }
                printViewDtoList = instructFormPrintBiz.queryList(queryDto);
                if (CollUtil.isEmpty(printViewDtoList)) {
                    return;
                }
            }
            // 查询 所有的小包 or 卷包 是否报工过
            list = inspectBiz.queryList(InspectQueryDto.builder()
                    .instructFormPrintIdList(printViewDtoList.stream().map(InstructFormPrint::getId).toList()).type(type)
                    .build());
            if (CollUtil.isNotEmpty(list)) {
                throw new ServiceException("已经有小包或卷包的报工记录, 不能用大包码报工");
            }
        } else { // 如果是小包码 or 卷包码
            // 小包 or 卷包, 查询是否有大包的报工记录
            if (CommonStringUtils.isNotEmpty(printViewDto.getParentId())) {
                list = inspectBiz.queryList(InspectQueryDto.builder().eqInstructFormPrintId(printViewDto.getParentId()).type(type).build());
            } else {
                // 兼容老的数据没有parentId的情况
                InstructFormPrintQueryDto queryDto = InstructFormPrintQueryDto.builder()
                        .modelId(printViewDto.getModelId()).eqArticleNo(printViewDto.getArticleNo()).measures(printViewDto.getMeasures()).nextId(printViewDto.getNextId())
                        .cropTimes(printViewDto.getCropTimes()).bedNumber(printViewDto.getBedNumber()).partCode(printViewDto.getPartCode()).printType(CropPrintType.MAX.getValue())
                        .build();
                printViewDtoList = instructFormPrintBiz.queryList(queryDto);
                if (CollUtil.isNotEmpty(printViewDtoList)) {
                    list = inspectBiz.queryList(InspectQueryDto.builder()
                            .instructFormPrintIdList(printViewDtoList.stream().map(InstructFormPrint::getId).toList()).type(type)
                            .build());
                }
            }
            if (CollUtil.isNotEmpty(list)) {
                throw new ServiceException("已经有大包的报工记录, 不能用小包码或卷包码报工");
            }
        }
    }

    @Override
    public Boolean updateStatus(List<String> idList) {
        return inspectBiz.updateStatus(idList, MeteStatusEnum.METED.getCode());
    }

    @Override
    public PageInfo<InspectViewDto> queryInspectPage(InspectQueryDto queryInspectDto) {
        PageInfo<InspectViewDto> pageInfo = inspectBiz.queryInspectPage(queryInspectDto);
        if (Objects.isNull(pageInfo)) {
            return new PageInfo<>();
        }
        List<InspectViewDto> list = pageInfo.getList();
        /*// 换片查询排除换片编号为空的数据
        list = list.stream().filter(item -> StrUtil.isNotEmpty(item.getInspectSn())).collect(Collectors.toList());
        if (CollUtil.isEmpty(list)) {
            return new PageInfo<>();
        }*/

        //获取瑕疵数量
        Map<String, Integer> inspectRelationMap;
        List<InspectRelation> inspectRelations = relationBiz.queryList(InspectRelationQueryDto.builder().inspectIdList(list.stream().map(InspectViewDto::getId).toList()).build());
        if (CollUtil.isNotEmpty(inspectRelations)) {
            inspectRelationMap = inspectRelations.stream().collect(Collectors.groupingBy(InspectRelation::getInspectId, Collectors.summingInt(InspectRelation::getNumber)));
        } else {
            inspectRelationMap = new HashMap<>();
        }

        List<InstructFormPrint> printList = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().idList(list.stream()
                .map(InspectViewDto::getInstructFormPrintId).toList()).build());
        Map<String, InstructFormPrint> printMap = printList.stream().collect(Collectors.toMap(InstructFormPrint::getId, Function.identity()));
        list.forEach(i -> {
            InstructFormPrint print = printMap.getOrDefault(i.getInstructFormPrintId(), new InstructFormPrint());
            i.setCropTimes(print.getCropTimes());
            i.setPiecesCopy(print.getPiecesCopy());
            i.setNextId(print.getNextId());
            i.setMeasures(print.getMeasures());
            i.setPackageNumber(StrUtil.blankToDefault(print.getPackageNumber(), print.getPgNumber()));
            i.setNumber(print.getNumber());
            i.setCode(print.getCode());
            //
            i.setBedNumber(print.getBedNumber());
            i.setPartCode(print.getPartCode());
            i.setCountryName(print.getCountry());
            i.setFlowDirection(print.getFlowDirection());
            i.setCustomerName(print.getCustomerName());
            i.setInspectRelationNum(inspectRelationMap.get(i.getId()));
            //裁片尺码验片完成
            i.setSubmitCompleteTypeName(i.getSubmitCompleteType() != null && i.getSubmitCompleteType() ? "尺码验片完成" : null);
        });
        pageInfo.setList(list);
        return pageInfo;
    }

    @Override
    public PageInfo<InspectReportVo> queryReportPage(InspectQueryReportVo queryInspectDto) {

        if (queryInspectDto.getCreateTimeList() != null && queryInspectDto.getCreateTimeList().size() == 2) {
            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String startCreateTime = queryInspectDto.getCreateTimeList().get(0) + " 00:00:00";
            String endCreateTime = queryInspectDto.getCreateTimeList().get(1) + " 23:59:59";
            queryInspectDto.setStartCreateTime(LocalDateTime.parse(startCreateTime, dateTimeFormatter));
            queryInspectDto.setEndCreateTime(LocalDateTime.parse(endCreateTime, dateTimeFormatter));
        }
        if (queryInspectDto.getUpdateTimeList() != null && queryInspectDto.getUpdateTimeList().size() == 2) {
            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String startTime = queryInspectDto.getUpdateTimeList().get(0) + " 00:00:00";
            String endTime = queryInspectDto.getUpdateTimeList().get(1) + " 23:59:59";
            queryInspectDto.setStartUpdateTime(LocalDateTime.parse(startTime, dateTimeFormatter));
            queryInspectDto.setEndUpdateTime(LocalDateTime.parse(endTime, dateTimeFormatter));

            queryInspectDto.setStatus(MeteStatusEnum.METED.getCode());
        }

        PageInfo<InspectViewDto> pageInfo = inspectBiz.queryInspectPage(InspectMapper.INSTANCE.vo2Dto(queryInspectDto));
        if (Objects.isNull(pageInfo)) {
            return new PageInfo<>();
        }
        PageInfo<InspectReportVo> list = InspectMapper.INSTANCE.inspectViewPage2ReportPage(pageInfo);

        fillData(list.getList());
        return list;
    }

    private void fillData(List<InspectReportVo> list) {
        List<InstructFormPrint> printList = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().idList(list.stream()
                .map(InspectReportVo::getInstructFormPrintId).distinct().toList()).build());
        Map<String, InstructFormPrint> printMap = printList.stream().collect(Collectors.toMap(InstructFormPrint::getId, Function.identity()));
        for (InspectReportVo data : list) {
            InstructFormPrint print = printMap.getOrDefault(data.getInstructFormPrintId(), new InstructFormPrint());
            if (print != null) {
                data.setCropTimes(print.getCropTimes());
                data.setPiecesCopy(print.getPiecesCopy());
                data.setNextId(print.getNextId());
                data.setMeasures(print.getMeasures());
                data.setPackageNumber(StrUtil.blankToDefault(print.getPackageNumber(), print.getPgNumber()));
                data.setNumber(print.getNumber());
                data.setPartCode(print.getPartCode());
                data.setCode(print.getCode());
                data.setBedNumber(print.getBedNumber());
            }
            List<InspectRelation> inspectRelations = relationBiz.list(new LambdaQueryWrapper<InspectRelation>()
                    .eq(InspectRelation::getInspectId, data.getId()));
            if (CollUtil.isNotEmpty(inspectRelations)) {
                int sum = inspectRelations.stream().mapToInt(InspectRelation::getNumber).sum();
                data.setChangeNum(sum);
//                data.setChangeTime(CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD, inspectRelations.get(0).getCreateTime()));
                String question = "";
                for (InspectRelation relation : inspectRelations) {
                    question = question + relation.getQualityTestProjectName() + ";";
                }
                data.setQuestion(question);
            }

            //之前逻辑有问题，换片时间应该写更新时间，确认换片会变更状态
            if (data.getStatus().equals(MeteStatusEnum.METED.getCode())) {
                data.setChangeTime(CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD, data.getUpdateTime()));
            }
        }
    }

    @Override
    public void exportReport(InspectQueryReportVo queryInspectDto, HttpServletResponse response) {

        if (queryInspectDto.getCreateTimeList() != null && queryInspectDto.getCreateTimeList().size() == 2) {
            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String startCreateTime = queryInspectDto.getCreateTimeList().get(0) + " 00:00:00";
            String endCreateTime = queryInspectDto.getCreateTimeList().get(1) + " 23:59:59";
            queryInspectDto.setStartCreateTime(LocalDateTime.parse(startCreateTime, dateTimeFormatter));
            queryInspectDto.setEndCreateTime(LocalDateTime.parse(endCreateTime, dateTimeFormatter));
        }
        if (queryInspectDto.getUpdateTimeList() != null && queryInspectDto.getUpdateTimeList().size() == 2) {
            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String startTime = queryInspectDto.getUpdateTimeList().get(0) + " 00:00:00";
            String endTime = queryInspectDto.getUpdateTimeList().get(1) + " 23:59:59";
            queryInspectDto.setStartUpdateTime(LocalDateTime.parse(startTime, dateTimeFormatter));
            queryInspectDto.setEndUpdateTime(LocalDateTime.parse(endTime, dateTimeFormatter));

            queryInspectDto.setStatus(MeteStatusEnum.METED.getCode());
        }

        List<Inspect> inspects = inspectBiz.queryList(InspectMapper.INSTANCE.vo2Dto(queryInspectDto));
        if (CollUtil.isEmpty(inspects)) {
            throw new CheckedException("无数据，无法导出");
        }
        List<InspectReportVo> list = InspectMapper.INSTANCE.entityList2ReportList(inspects);
        fillData(list);
        ExcelUtil.exportExcel(list, "InspectReport", InspectReportVo.class, response);
    }

    /**
     * @describe 根据加工方案获取裁片部位下的开启的工段以及质检工序
     * @author sxm
     * @date 2023/11/29 10:23
     **/
    @Override
    public RestResult<List<QualityTestTypeGetVo>> queryPartWorkshop(String instructFormPrintId) {
        InstructFormPrint formPrint = instructFormPrintBiz.queryById(instructFormPrintId);
        if (Objects.isNull(formPrint)) {
            throw new ServiceException("包次id不存在:" + instructFormPrintId);
        }
        /** 1、根据部位主键获取加工方案下开启的工段 */
        List<ModelWorkshopCourseViewDto> workshopCourseViewDtoList = workshopCourseClient.queryList(ModelWorkshopCourseQueryDto.builder().modelPartId(formPrint.getModelPartId()).status(Boolean.TRUE).build());
        if (CollUtil.isEmpty(workshopCourseViewDtoList)) {
            throw new ServiceException("当前裁片部位所属的款式加工方案未开启工段");
        }
        List<String> dataWorkshopIdList = workshopCourseViewDtoList.stream().map(ModelWorkshopCourseViewDto::getDataWorkshopId).filter(Objects::nonNull).collect(Collectors.toList());
        List<DataWorkshopViewDto> workshopViewDtoList = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().idList(dataWorkshopIdList).build());

        /** 2、根据包次id获取质检数据 */
        List<Inspect> inspectList = inspectBiz.queryList(InspectQueryDto.builder().eqInstructFormPrintId(instructFormPrintId).build());

        /** 3、去掉已校验工段 */
        if (CollUtil.isNotEmpty(inspectList)) {
            workshopViewDtoList = workshopViewDtoList.stream().filter(item -> !inspectList.stream().map(Inspect::getWorkshopId).toList().contains(item.getId())).collect(Collectors.toList());
            if (CollUtil.isEmpty(workshopViewDtoList)) {
                throw new ServiceException("当前裁片所有工段都已质检");
            }
        }

        /** 4、根据工段主键获取工段对应质检分类下质检工序，并组装返回 */
        return initResult(workshopViewDtoList);
    }

    /**
     * 验片明细报表详情
     *
     * @param queryInspectVo
     * @return
     */
    @Override
    public List<Object> queryDetailByReport(InspectQueryReportVo queryInspectVo) {

        //查询数据前置校验处理
        List<Inspect> inspectList = inspectBiz.queryList((InspectMapper.INSTANCE.vo2Dto(queryInspectVo)));

        if (CollUtil.isEmpty(inspectList)) {
            return null;
        }
        List<String> inspectIdList = inspectList.stream().map(Inspect::getId).toList();
        List<InspectRelation> inspectRelations = relationBiz.queryList(InspectRelationQueryDto.builder().inspectIdList(inspectIdList).build());
        Map<String, List<InspectRelation>> inspectRelationGroupMap = null;
        if (CollUtil.isNotEmpty(inspectRelations)) {
            inspectRelationGroupMap = inspectRelations.stream().collect(Collectors.groupingBy(InspectRelation::getInspectId));
        }

        List<String> instructFormPrintIdList = inspectList.stream().map(Inspect::getInstructFormPrintId).toList();
        if (CollUtil.isEmpty(instructFormPrintIdList)) {
            throw new ServiceException("查询不到关联菲票");
        }

        List<InstructFormPrint> instructFormPrintList = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().idList(instructFormPrintIdList).build());
        if (CollUtil.isEmpty(instructFormPrintList)) {
            throw new ServiceException("查询不到关联菲票");
        }
        Map<String, InstructFormPrint> instructFormPrintMap = instructFormPrintList.stream().collect(Collectors.toMap(InstructFormPrint::getId, Function.identity()));


        //处理数据
        List<Object> reList = new ArrayList<>();
        //合计对象
        Map<String, Object> totalMap = new LinkedHashMap<>();
        totalMap.put("spreaderName", "合并");
        ObjectNode jsonNodes = JsonUtils.createJson();
        jsonNodes.put("colSpan", 6);
        totalMap.put("spreaderName_cellconfig", jsonNodes);

        //跟据顺序号分组
        for (List<Inspect> value : inspectList.stream().collect(Collectors
                .groupingBy(Inspect::getNextId, LinkedHashMap::new, Collectors.toList())).values()) {
            Inspect fire = value.get(0);
            Map<String, String> map = new HashMap<String, String>();
            reList.add(map);
            //拉布机
            map.put("spreaderName", "拉布机1");
            //款号
            map.put("modelCode", fire.getModelCode());
            //货号
            map.put("articleNo", fire.getArticleNo());
            //尺码
            map.put("measures", fire.getMeasures());
            //顺序号
            map.put("serialNumber", fire.getNextId().toString());

            //验片数量
            map.put("totalQuality", fire.getNumber().toString());


            //--->  换片数量
            int quality = 0;
            if (inspectRelationGroupMap != null) {
                List<String> inspectIdItemList = value.stream().map(Inspect::getId).toList();
                for (String inspectId : inspectIdItemList) {
                    List<InspectRelation> inspectRelationList = inspectRelationGroupMap.get(inspectId);
                    if (CollUtil.isNotEmpty(inspectRelationList)) {
                        int sum = inspectRelationList.stream().mapToInt(InspectRelation::getNumber).sum();
                        quality = quality + sum;
                    }
                }
            }

            map.put("quality", quality + "件");

            //合计数量统计
            Object qualityNumObj = totalMap.get("quality");
            if (ObjectUtil.isNotEmpty(qualityNumObj)) {
                int qualityNum = Integer.parseInt(qualityNumObj.toString());
                int totalQualityNum = quality + qualityNum;
                totalMap.put("quality", totalQualityNum);
            } else {
                totalMap.put("quality", quality);
            }

            for (Inspect data : value) {
                InstructFormPrint instructFormPrint = instructFormPrintMap.get(data.getInstructFormPrintId());

                map.put(data.getPartCode() + instructFormPrint.getModelPartId(), data.getNumber() + "件");

                //合计数量统计
                Object numObj = totalMap.get(data.getPartCode());
                if (ObjectUtil.isNotEmpty(numObj)) {
                    int num = Integer.parseInt(numObj.toString());
                    int totalNum = data.getNumber() + num;
                    totalMap.put(data.getPartCode() + instructFormPrint.getModelPartId(), totalNum);
                } else {
                    totalMap.put(data.getPartCode() + instructFormPrint.getModelPartId(), data.getNumber());
                }
            }
        }

        //合计数量
        reList.add(totalMap);

        return reList;
    }

    @Override
    public DynamicTableTitleVo queryDetailTableTitleByReport(InspectQueryReportVo queryInspectVo) {
        List<ColumnsDTO> columnsList = new ArrayList<>();
        TableConfigDTO vo = TableConfigDTO.builder()
                .isHideOperation(true)
                .isHidePagination(true)
                .rowKey(queryInspectVo.getModelId())
                .columns(columnsList)
                .build();
        columnsList.add(ColumnsDTO.builder().title("拉布机").dataIndex("spreaderName").build());
        columnsList.add(ColumnsDTO.builder().title("款号").dataIndex("modelCode").build());
        columnsList.add(ColumnsDTO.builder().title("货号").dataIndex("articleNo").build());
        columnsList.add(ColumnsDTO.builder().title("尺码").dataIndex("measures").build());
        columnsList.add(ColumnsDTO.builder().title("顺序号").dataIndex("serialNumber").build());
        columnsList.add(ColumnsDTO.builder().title("顺序号件数").dataIndex("totalQuality").build());
        columnsList.add(ColumnsDTO.builder().title("已配件数").dataIndex("quality").build());
        List<ModelPartViewDto> modelPartViewDtoList = modelPartClient.queryList(ModelPartQueryDto.builder()
                .modelId(queryInspectVo.getModelId())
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
    @Transactional(rollbackFor = Exception.class)
    public Boolean addBatch(InspectAddDto addDto) {

        List<InstructFormPrint> formPrintList = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder()
                .idList(addDto.getBagIdList())
                .build());
        //验片校验
        checkInspect(addDto, formPrintList);

        List<Inspect> inspectList = inspectBiz.queryList(InspectQueryDto.builder()
                .instructFormPrintIdList(addDto.getBagIdList())
                .type(addDto.getType())
                .build());
        if (CollectionUtil.isNotEmpty(inspectList)) {
            throw new ServiceException("该裁片包已经有人提交验片过了");
        }
        List<DataWorkshopViewDto> workshopViewDtoList = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder()
                .name(InspectTypeEnum.getNameByCode(addDto.getType()))
                .build());
        if (CollectionUtil.isEmpty(workshopViewDtoList)) {
            throw new ServiceException(InspectTypeEnum.getNameByCode(addDto.getType()) + "工段 不存在; 请先在 基础数据-工段管理 配置相关工段");
        }
        DataWorkshopViewDto dataWorkshopViewDto = workshopViewDtoList.get(0);
        DataProcessLibViewDto processLibViewDto = this.buildProcessLib(dataWorkshopViewDto);

        List<ReportRecordAddDto> reportRecordAddDtoList = new ArrayList<>();
        formPrintList.forEach(i -> {
            reportRecordAddDtoList.add(this.buildReportRecordAddDto(processLibViewDto, i, addDto.getType()));
            InspectAddDto inspectAddDto = this.buildInspectAddDto(addDto, dataWorkshopViewDto, i);
            String id = inspectBiz.add(inspectAddDto);
            if (CommonStringUtils.isEmpty(id)) {
                throw new ServiceException("新增检验项目出错");
            }
            //新增检验项目关联表
            List<InspectRelationAddDto> inspectRelationList = addDto.getInspectRelationList();
            if (CollectionUtil.isNotEmpty(inspectRelationList)) {
                inspectRelationList.forEach(j -> j.setInspectId(id));
                if (!Objects.equals(Boolean.TRUE, relationBiz.batchAdd(inspectRelationList))) {
                    throw new ServiceException("新增检验项目关联表出错");
                }
            }
        });

        //处理验片或者印绣花验片
        Boolean returnFlag = handleInspectAndYXH(addDto, formPrintList, reportRecordAddDtoList);
        if (returnFlag != null) {
            return returnFlag;
        }

        //报工
        Boolean flag = reportRecordClient.addBatch(reportRecordAddDtoList);
        if (!Objects.equals(Boolean.TRUE, flag)) {
            throw new ServiceException("报工出错");
        }
        return true;
    }

    private void checkInspect(InspectAddDto addDto, List<InstructFormPrint> formPrintList) {
        if (CollUtil.isEmpty(formPrintList)) {
            throw new ServiceException("包次id不存在:" + addDto.getBagIdList());
        }
        formPrintList.forEach(i -> {
            if (Objects.equals(i.getPrintType(), CropPrintType.MAX.getValue())) {
                throw new ServiceException("不支持扫码大包码进行报工");
            }
        });

        //校验新逻辑，裁片验片传入包码数据
        if (StrUtil.isNotBlank(formPrintList.get(0).getCropInstructFormMarkerPropId())
                && !formPrintList.get(0).getPrintType().equals(CropPrintType.CLOTH_PRINT.getValue())
            /*&& addDto.getType() != 1*/) {
            throw new ServiceException("裁片检验|印绣花验片,只允许传入大包码数据");
        }


        if (addDto.getType() == 2 && StrUtil.isNotBlank(formPrintList.get(0).getCropInstructFormMarkerPropId())) {
            //校验裁片是否外发过，未外发不可验片
            List<Dispatch> dispatches = dispatchBiz.queryList(CropDispatchQueryDto.builder().instructFormPrintIdList(addDto.getBagIdList()).build());
            if (CollUtil.isEmpty(dispatches)) {
                throw new ServiceException("未外发不可印绣花验片");
            }
        }
    }

    private Boolean handleInspectAndYXH(InspectAddDto addDto, List<InstructFormPrint> formPrintList, List<ReportRecordAddDto> reportRecordAddDtoList) {
        Boolean returnFlag = null;
        //确认后同时将对应裁片回收报工，在【裁片收发统计】记录；
        // 自动裁片入库，默认入虚拟仓库；如果选择库位＆裁片车，则直接默认入对应库位和裁片车
        if (StrUtil.isNotBlank(formPrintList.get(0).getCropInstructFormMarkerPropId())) {

            //裁片验片、印绣花校验
            syncInspectMatingKittingProgress(addDto, formPrintList);

            if (addDto.getType() == 2) {
                //处理裁片回收
                handleDispatchReceive(formPrintList);
                //裁片入库自动
                handleSupermarketAdd(addDto, formPrintList);
                returnFlag = true;
                //查询是否已报工过，如已报工则不进行报工
                List<ReportRecordViewDto> reportRecordViewDtos = reportRecordClient.queryList(ReportRecordQueryDto.builder().reportType(addDto.getType()).instructFormPrintId(formPrintList.get(0).getId()).build());
                if (CollUtil.isEmpty(reportRecordViewDtos)) {
                    //报工
                    returnFlag = reportRecordClient.addBatch(reportRecordAddDtoList);
                    if (!Objects.equals(Boolean.TRUE, returnFlag)) {
                        throw new ServiceException("报工出错");
                    }
                }
            }
        }
        return returnFlag;
    }

    /**
     * 更新裁片验片、印绣花验片同步配套进度数据
     */
    private void syncInspectMatingKittingProgress(InspectAddDto addDto, List<InstructFormPrint> formPrintList) {

        //修改数据
        List<MatingKittingProgressModifyDto> progressModifyDtos = new ArrayList<>();

        //货号特殊处理(如果是多色合裁的，这个货号是异常的，需要拆分)
        formPrintList = formPrintList.stream().map(m -> {
            List<InstructFormPrint> formPrints = new ArrayList<>();
            String[] articleNoList = m.getArticleNo().split("/");
            for (String articleNo : articleNoList) {
                InstructFormPrint instructFormPrint = BeanUtil.copyProperties(m, InstructFormPrint.class);
                instructFormPrint.setArticleNo(articleNo);
                formPrints.add(instructFormPrint);
            }
            return formPrints;
        }).flatMap(Collection::stream).toList();


        Map<String, List<InstructFormPrint>> articleNoGroup = formPrintList.stream().collect(Collectors.groupingBy(InstructFormPrint::getArticleNo));

        articleNoGroup.forEach((articleNo, v) -> {
            InstructFormPrint instructFormPrint = v.get(0);

            InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(instructFormPrint.getCropInstructFormMarkerPropId());
            //1、查询款式裁片看有多少裁片需要外发
            List<ModelPartViewDto> modelPartViewDtos = productModelPartClient.queryList(ModelPartQueryDto.builder().modelId(instructFormPrint.getModelId()).suit(markerProp.getSuit()).build());

            //裁片验片
            List<String> filterPartIdList;
            if (addDto.getType() == 2) {
                //印绣花验片
                filterPartIdList = modelPartViewDtos.stream()
                        .filter(f -> StrUtil.isNotBlank(f.getCraftDictionaryDetailCode()) || StrUtil.isNotBlank(f.getCustomerName())).map(ModelPartViewDto::getId).toList();
                modelPartViewDtos = modelPartViewDtos.stream()
                        .filter(f -> StrUtil.isNotBlank(f.getCraftDictionaryDetailCode()) || StrUtil.isNotBlank(f.getCustomerName())).toList();
            } else {
                filterPartIdList = modelPartViewDtos.stream().map(ModelPartViewDto::getId).toList();
            }

            if (CollUtil.isNotEmpty(filterPartIdList)) {
                //2、校验该裁剪指令单下，对应的裁片是否全部回收了
                List<Inspect> inspects = inspectBiz.queryList(InspectQueryDto.builder()
                        .modelId(instructFormPrint.getModelId())
                        .likeArticleNo(articleNo)
                        .productInstructCropId(instructFormPrint.getProductInstructCropId())
                        .type(addDto.getType())
                        .build());

                if (CollUtil.isNotEmpty(inspects)) {

                    //如果时套装,判断一下是否有合裁数据
//                    inspects.addAll(getInspectList(addDto, instructFormPrint, markerProp, modelPartViewDtos));

                    //对应款号、季度、货号、国家、尺码的所有需要外发部件外发报工数最小值
                    Map<String, List<Inspect>> articleNoAndMeasuresGroup = inspects.stream().collect(Collectors.groupingBy(g -> /*g.getArticleNo() + "_" + */g.getMeasures()));
                    //3、全部回收之后，发送配套进度表(取最小值计算)
                    progressModifyDtos.addAll(getMatingKittingProgressModifyDtoList(addDto, articleNoAndMeasuresGroup, filterPartIdList, instructFormPrint, markerProp));
                }
            }

        });


        //批量修改数量
        if (CollUtil.isNotEmpty(progressModifyDtos)) {
            matingKittingProgressService.batchModifyNum(progressModifyDtos);
        }
    }

    private static List<MatingKittingProgressModifyDto> getMatingKittingProgressModifyDtoList(InspectAddDto addDto, Map<String, List<Inspect>> articleNoAndMeasuresGroup, List<String> filterPartIdList, InstructFormPrint instructFormPrint, InstructFormMarkerProp markerProp) {
        List<MatingKittingProgressModifyDto> progressModifyDtos = new ArrayList<>();
        articleNoAndMeasuresGroup.forEach((articleNoAndMeasures, inspectDtoList) -> {
            //将所有裁片数量统计出来
            Map<String, Integer> partIdGroup = inspectDtoList
                    .stream().collect(Collectors.groupingBy(Inspect::getModelPartId, Collectors.summingInt(Inspect::getNumber)));

            Set<String> modelPartIdSet = partIdGroup.keySet();
            //裁片验片，完工提交不需要交易全部裁片状态（校验如果是验片、且完工提交、且是这个尺码的）
            if (modelPartIdSet.containsAll(filterPartIdList)
                    || (addDto.getType() == 1
                    && (addDto.getSubmitCompleteType() != null && addDto.getSubmitCompleteType())
                    && inspectDtoList.get(0).getMeasures().equals(instructFormPrint.getMeasures()))) {
                //取最小数量
                int minNum = partIdGroup.values().stream().min(Integer::compareTo).orElse(0);
                //更新外发数量
                //3、全部外发之后，发送配套进度表
                MatingKittingProgressModifyDto progressModifyDto = MatingKittingProgressModifyDto
                        .builder()
                        .productInstructCropId(markerProp.getProductInstructCropId())
                        .productInstructCropCode(markerProp.getProductInstructCropCode())
                        .articleNo(instructFormPrint.getArticleNo())
                        .measures(inspectDtoList.get(0).getMeasures())
                        .modelId(instructFormPrint.getModelId())
                        .build();

                //根据印绣花、裁片验片设置数量
                if (addDto.getType() == 1) {
                    progressModifyDto.setInspectNum(minNum);
                } else {
                    progressModifyDto.setDispatchInspectNum(minNum);
                    progressModifyDto.setDispatchStatus(Boolean.TRUE);
                }

                progressModifyDtos.add(progressModifyDto);
            }
        });
        return progressModifyDtos;
    }
//
//    private List<Inspect> getInspectList(InspectAddDto addDto, InstructFormPrint instructFormPrint, InstructFormMarkerProp markerProp, List<ModelPartViewDto> modelPartViewDtos) {
//        List<Inspect> inspects = new ArrayList<>();
//        if (StrUtil.isNotBlank(instructFormPrint.getSuit())) {
//
//            //查询款式是否有套装合裁
//            List<ModelBomViewDto> bomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder().modelId(instructFormPrint.getModelId()).articleNo(markerProp.getArticleNo()).suitType(instructFormPrint.getSuit()).build());
//            List<ModelBomViewDto> modelBomViewDtos = bomViewDtoList.stream()
//                    .filter(f -> StrUtil.isNotBlank(f.getPartCode())
//                            && (f.getKittingSettingStatus() == null || f.getKittingSettingStatus()))
//                    .filter(f -> f.getSuitType().split(",").length > 1).toList();
//
//            if (CollUtil.isNotEmpty(modelBomViewDtos)) {
//                List<String> mergeSuitPartCode = modelBomViewDtos.stream()
//                        .filter(f -> StrUtil.isNotBlank(f.getPartCode())
//                                && (f.getKittingSettingStatus() == null || f.getKittingSettingStatus()))
//                        .map(ModelBomViewDto::getPartCode).toList();
//                List<String> mergeSuitPartIdList = modelPartViewDtos.stream().filter(f -> mergeSuitPartCode.contains(f.getPartCode())).map(ModelPartViewDto::getId).toList();
//                if (CollUtil.isNotEmpty(mergeSuitPartIdList)) {
//                    //查询其他裁剪指令单的裁片验片
//                    //查询其他的套装生产单号 todo (其他生产单待定 )
//                    //todo  ---------------------------------------------------------------
//                    // --------------------------------------------
//                    String otherProductionNumber = "productionNumber";
//                    List<InstructCropViewDto> instructCrops = instructCropClient.queryList(InstructCropQueryDto.builder().productionNumber(otherProductionNumber).build());
//                    List<Inspect> inspectList = inspectBiz.queryList(InspectQueryDto.builder()
//                            .modelId(instructFormPrint.getModelId())
//                            .productInstructCropIdList(instructCrops.stream().map(InstructCropViewDto::getId).toList())
//                            .modelPartIdList(mergeSuitPartIdList)
//                            .type(addDto.getType())
//                            .build());
//                    if (CollUtil.isNotEmpty(inspectList)) {
//                        inspects.addAll(inspectList);
//                    }
//                }
//            }
//
//        }
//        return inspects;
//    }

    private void handleDispatchReceive(List<InstructFormPrint> formPrintList) {
        //裁片回收
        List<String> printIdList = formPrintList.stream().map(InstructFormPrint::getId).toList();
        List<Dispatch> dispatchList = dispatchBiz.queryList(CropDispatchQueryDto.builder().receiveStatus(false).deliveryStatus(true).instructFormPrintIdList(printIdList).build());
        if (CollUtil.isNotEmpty(dispatchList)) {
            //裁片回收(外发多少回收多少数量)
            List<CropDispatchModifyDto> dispatchModifyDtos = dispatchList.stream().map(dispatch -> CropDispatchModifyDto.builder().id(dispatch.getId()).receiveStatus(true).receiveNumber(dispatch.getNumber()).build()).toList();
            dispatchBiz.batchUpdate(dispatchModifyDtos);

            //校验是否需要发送配套进度表
            updateSyncMatingKittingProgress(formPrintList);
        }

    }

    private void updateSyncMatingKittingProgress(List<InstructFormPrint> formPrintList) {
        //修改数据
        List<MatingKittingProgressModifyDto> progressModifyDtos = new ArrayList<>();


        //多色合裁的时候(菲票货号可能会存在 货号1/货号2 这种情况，需要拆分一下做统计处理)
        formPrintList =   formPrintList.stream().map(m -> {
            List<InstructFormPrint> formPrints = new ArrayList<>();
            String[] articleNoList = m.getArticleNo().split("/");
            for (String articleNo : articleNoList) {
                InstructFormPrint instructFormPrint = BeanUtil.copyProperties(m, InstructFormPrint.class);
                instructFormPrint.setArticleNo(articleNo);
                formPrints.add(instructFormPrint);
            }
            return formPrints;
        }).flatMap(Collection::stream).toList();

        Map<String, List<InstructFormPrint>> articleNoGroup = formPrintList.stream().collect(Collectors.groupingBy(InstructFormPrint::getArticleNo));


        articleNoGroup.forEach((articleNo, v) -> {
            InstructFormPrint instructFormPrint = v.get(0);

            InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(instructFormPrint.getCropInstructFormMarkerPropId());
            //1、查询款式裁片看有多少裁片需要外发
            List<ModelPartViewDto> modelPartViewDtos = productModelPartClient.queryList(ModelPartQueryDto.builder().modelId(instructFormPrint.getModelId()).suit(markerProp.getSuit()).build());
            List<ModelPartViewDto> filterPartList = modelPartViewDtos.stream()
                    .filter(f -> StrUtil.isNotBlank(f.getCraftDictionaryDetailCode()) || StrUtil.isNotBlank(f.getCustomerName())).toList();
            if (CollUtil.isNotEmpty(filterPartList)) {
                List<String> filterPartIdList = filterPartList.stream().map(ModelPartViewDto::getId).toList();
                //2、校验该裁剪指令单下，对应的裁片是否全部回收了
                List<Dispatch> dispatches = dispatchBiz.queryList(CropDispatchQueryDto.builder()
                        .modelId(instructFormPrint.getModelId())
                        .productInstructCropId(instructFormPrint.getProductInstructCropId())
                        .articleNo(instructFormPrint.getArticleNo())
                        .receiveStatus(Boolean.TRUE).build());
                if (CollUtil.isNotEmpty(dispatches)) {
//                    //如果时套装,判断一下是否有合裁数据
//                    if (StrUtil.isNotBlank(instructFormPrint.getSuit())) {
//                        //查询款式是否有套装合裁
//                        List<ModelBomViewDto> bomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder().modelId(instructFormPrint.getModelId()).articleNo(markerProp.getArticleNo()).suitType(instructFormPrint.getSuit()).build());
//                        List<ModelBomViewDto> modelBomViewDtos = bomViewDtoList.stream().filter(f -> f.getSuitType().split(",").length > 1).toList();
//
//                        if (CollUtil.isNotEmpty(modelBomViewDtos)) {
//                            List<String> mergeSuitPartCode = modelBomViewDtos.stream()
//                                    .filter(f -> StrUtil.isNotBlank(f.getPartCode())
//                                            && (f.getKittingSettingStatus() == null || f.getKittingSettingStatus()))
//                                    .map(ModelBomViewDto::getPartCode).toList();
//                            List<String> mergeSuitPartIdList = filterPartList.stream().filter(f -> mergeSuitPartCode.contains(f.getPartCode())).map(ModelPartViewDto::getId).toList();
//                            if (CollUtil.isNotEmpty(mergeSuitPartIdList)) {
//                                //查询其他裁剪指令单的裁片验片
//                                //查询其他的套装生产单号 todo (其他生产单待定 )
//                                //todo  ---------------------------------------------------------------
//                                // --------------------------------------------
//                                String otherProductionNumber = "productionNumber";
//                                List<InstructCropViewDto> instructCrops = instructCropClient.queryList(InstructCropQueryDto.builder().productionNumber(otherProductionNumber).build());
//
//
//                                List<Dispatch> dispatchList = dispatchBiz.queryList(CropDispatchQueryDto.builder()
//                                        .modelId(instructFormPrint.getModelId())
//                                        .productInstructCropIdList(instructCrops.stream().map(InstructCropViewDto::getId).toList())
//                                        .modelPartIdList(mergeSuitPartIdList)
//                                        .receiveStatus(Boolean.TRUE).build());
//
//
//                                if (CollUtil.isNotEmpty(dispatchList)) {
//                                    dispatches.addAll(dispatchList);
//                                }
//                            }
//                        }
//
//                    }

                    //对应款号、季度、货号、国家、尺码的所有需要外发部件外发报工数最小值
                    Map<String, List<Dispatch>> articleNoAndMeasuresGroup = dispatches.stream().collect(Collectors.groupingBy(g -> g.getArticleNo() + "_" + g.getMeasures()));
                    //3、全部回收之后，发送配套进度表(取最小值计算)
                    articleNoAndMeasuresGroup.forEach((articleNoAndMeasures, dispatchList) -> {
                        Map<String, Integer> partIdGroup = dispatchList.stream().collect(Collectors.groupingBy(Dispatch::getModelPartId, Collectors.summingInt(Dispatch::getReceiveNumber)));
                        Set<String> modelPartIdSet = partIdGroup.keySet();
                        if (modelPartIdSet.containsAll(filterPartIdList)) {
                            //取最小数量
                            int minNum = partIdGroup.values().stream().min(Integer::compareTo).orElse(0);
                            //更新外发数量
                            //3、全部外发之后，发送配套进度表
                            MatingKittingProgressModifyDto progressModifyDto = MatingKittingProgressModifyDto
                                    .builder()
                                    .productInstructCropId(markerProp.getProductInstructCropId())
                                    .productInstructCropCode(markerProp.getProductInstructCropCode())
                                    .articleNo(instructFormPrint.getArticleNo())
                                    .measures(dispatchList.get(0).getMeasures())
                                    .modelId(markerProp.getModelId())
                                    .dispatchInNum(minNum)
                                    .dispatchStatus(Boolean.TRUE)
                                    .build();
                            progressModifyDtos.add(progressModifyDto);
                        }
                    });
                }
            }

        });


        //批量修改数量
        if (CollUtil.isNotEmpty(progressModifyDtos)) {
            matingKittingProgressService.batchModifyNum(progressModifyDtos);
        }
    }

    private void handleSupermarketAdd(InspectAddDto addDto, List<InstructFormPrint> formPrintList) {

        List<CropSupermarketAddDto> cropSupermarketAddDtos = new ArrayList<>();
        for (InstructFormPrint instructFormPrint : formPrintList) {
            //组装裁片超市
            InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(instructFormPrint.getCropInstructFormMarkerPropId());
            //处理新增数据
            CropSupermarketAddDto supermarketAddDto = CropSupermarketAddDto
                    .builder()
                    .instructFormPrintId(instructFormPrint.getId())
                    .modelPartId(instructFormPrint.getModelPartId())
                    .modelPartCode(instructFormPrint.getModelPartCode())
                    .modelPartName(instructFormPrint.getModelPartName())
                    .modelId(instructFormPrint.getModelId())
                    .modelCode(instructFormPrint.getModelCode())
                    .articleNo(instructFormPrint.getArticleNo())
                    .measures(instructFormPrint.getMeasures())
                    .measuresSort(instructFormPrint.getMeasuresSort())
                    .color(instructFormPrint.getColor())
                    .partCode(instructFormPrint.getPartCode())
                    .materialCode(markerProp.getMaterialCode())
                    .materialName(markerProp.getMaterialName())
                    .styleClassifyName(markerProp.getStyleClassifyName())
                    .bedNumber(instructFormPrint.getBedNumber())
                    .number(instructFormPrint.getNumber())
                    .nextId(instructFormPrint.getNextId())
                    .packageNumber(instructFormPrint.getPackageNumber())
                    .piecesCopy(instructFormPrint.getPiecesCopy())
                    .pgNumber(instructFormPrint.getPgNumber())
                    .quarterDictionaryDetailCode(markerProp.getQuarterDictionaryDetailCode())
                    .quarterDictionaryDetailName(markerProp.getQuarterDictionaryDetailName())
                    .countryId(instructFormPrint.getCountryIdJoint())
                    .countryCode(instructFormPrint.getCountryCodeJoint())
                    .countryName(instructFormPrint.getCountry())
                    .code(instructFormPrint.getCode())
                    .build();

            if (StrUtil.isNotBlank(addDto.getCarCode()) && StrUtil.isNotBlank(addDto.getLocationId())) {
                SupermarketLocation location = locationBiz.queryById(addDto.getLocationId());
                SupermarketCar supermarketCar = carBiz.queryByModel(CropSupermarketCarQueryDto.builder().carCode(addDto.getCarCode()).build());
                //库位
                supermarketAddDto.setLocationId(location.getId());
                supermarketAddDto.setLocationName(location.getLocationName());
                //车
                supermarketAddDto.setCarId(supermarketCar.getId());
                supermarketAddDto.setCarCode(supermarketCar.getCarCode());
                //区位
                supermarketAddDto.setRegId(location.getRegId());
                SupermarketRegion region = regionBiz.queryById(location.getRegId());
                supermarketAddDto.setRegName(region.getRegName());
            } else {
                //查询虚拟区、虚拟库位、虚拟车
                SupermarketRegion region = regionBiz.queryByModel(CropSupermarketRegionQueryDto.builder().regName("虚拟区").build());
                SupermarketLocation location = locationBiz.queryByModel(CropSupermarketLocationQueryDto.builder().eqLocationName("虚拟库位").build());
                SupermarketCar supermarketCar = carBiz.queryByModel(CropSupermarketCarQueryDto.builder().carCode("虚拟车").build());
                if (region == null || location == null || supermarketCar == null) {
                    throw new ServiceException("编号报工请先维护虚拟区、虚拟库位、虚拟车");
                }
                supermarketAddDto.setLocationId(location.getId());
                supermarketAddDto.setLocationName(location.getLocationName());
                supermarketAddDto.setCarId(supermarketCar.getId());
                supermarketAddDto.setCarCode(supermarketCar.getCarCode());
                supermarketAddDto.setRegId(region.getId());
                supermarketAddDto.setRegName(region.getRegName());
            }

            cropSupermarketAddDtos.add(supermarketAddDto);
        }

        //插入裁片超市数据
        supermarketService.batchAdd(cropSupermarketAddDtos);
    }

    private InspectAddDto buildInspectAddDto(InspectAddDto dto, DataWorkshopViewDto dataWorkshopViewDto, InstructFormPrint formPrint) {
        InspectAddDto addDto = new InspectAddDto();
        BeanUtils.copyProperties(dto, addDto);
        addDto.setWorkshopId(dataWorkshopViewDto.getId());
        addDto.setWorkshopCode(dataWorkshopViewDto.getCode());
        addDto.setWorkshopName(dataWorkshopViewDto.getName());
        addDto.setModelId(formPrint.getModelId());
        addDto.setModelCode(formPrint.getModelCode());
        addDto.setColourDetails(formPrint.getColor());
        addDto.setArticleNo(formPrint.getArticleNo());
        addDto.setInstructFormPrintId(formPrint.getId());
        addDto.setModelPartName(formPrint.getModelPartName());
        addDto.setNextId(formPrint.getNextId());
        addDto.setArticleNo(formPrint.getArticleNo());
        addDto.setBedNumber(formPrint.getBedNumber());
        addDto.setNumber(formPrint.getNumber());
        addDto.setPartCode(formPrint.getPartCode());
        addDto.setMeasures(formPrint.getMeasures());
        addDto.setInstructFormMarkerPropId(formPrint.getCropInstructFormMarkerPropId());
        addDto.setProductInstructCropId(formPrint.getProductInstructCropId());
        addDto.setModelPartId(formPrint.getModelPartId());
        addDto.setModelPartCode(formPrint.getModelPartCode());
        addDto.setModelPartName(formPrint.getModelPartName());
        addDto.setSubmitCompleteType(dto.getSubmitCompleteType());
        //todo 这里等一下给一个菲票类型
//        if (StringUtils.isEmpty(addDto.getInspectSn())) {
//            addDto.setStatus(MeteStatusEnum.METED.getCode());
//        }
        return addDto;
    }

    /**
     * @describe 根据工段主键获取工段对应质检分类下质检工序
     * @author sxm
     * @date 2023/11/29 10:23
     **/
    private RestResult<List<QualityTestTypeGetVo>> initResult(List<DataWorkshopViewDto> workshopViewDtoList) {
        List<String> workshopIdList = workshopViewDtoList.stream().map(DataWorkshopViewDto::getId).collect(Collectors.toList());
        List<QualityTestType> qualityTestTypeList = qualityTestTypeService.queryList(QualityTestTypeQueryDto.builder().workshopIdList(workshopIdList).build());
        if (CollUtil.isEmpty(qualityTestTypeList)) {
            List<String> workshopNameList = workshopViewDtoList.stream().map(DataWorkshopViewDto::getName).toList();
            throw new ServiceException("当前裁片工段:" + workshopNameList + "未关联质检分类，无法获取质检工序");
        }
        List<String> qualityTestTypeIdList = qualityTestTypeList.stream().map(QualityTestType::getId).collect(Collectors.toList());
        List<QualityTestProject> testProjectList = qualityTestProjectBiz.queryList(QualityTestProjectQueryDto.builder().typeIdList(qualityTestTypeIdList).foreignFlag(Boolean.TRUE).status(Boolean.TRUE).build());

        List<QualityTestTypeGetVo> qualityTestTypeGetVoList = QualityTestTypeMapper.INSTANCE.entityList2VoList(qualityTestTypeList);
        if (CollUtil.isNotEmpty(testProjectList)) {
            List<QualityTestProjectGetVo> testProjectGetVoList = QualityTestProjectMapper.INSTANCE.entityList2VoList(testProjectList);
            Map<String, List<QualityTestProjectGetVo>> testProjectMap = testProjectGetVoList.stream().collect(Collectors.groupingBy(QualityTestProjectGetVo::getTypeId));
            qualityTestTypeGetVoList.forEach(item -> item.setTestProjectGetVoList(testProjectMap.get(item.getId())));
        }
        return RestResult.success(qualityTestTypeGetVoList);
    }


    private DataProcessLibViewDto buildProcessLib(DataWorkshopViewDto dto) {
        DataProcessLibViewDto processLibViewDto = new DataProcessLibViewDto();
        processLibViewDto.setId("");
        processLibViewDto.setProcessCode("");
        processLibViewDto.setProcessName("");
        processLibViewDto.setWorkshop(dto.getId());
        processLibViewDto.setWorkshopName(dto.getName());
        processLibViewDto.setWorkshopCode(dto.getCode());
        return processLibViewDto;
    }

    private ReportRecordAddDto buildReportRecordAddDto(DataProcessLibViewDto processLibViewDto, InstructFormPrint formPrint, Byte reportType) {
        ReportRecordAddDto dto = new ReportRecordAddDto();
        dto.setBedNumber(formPrint.getBedNumber());
        dto.setModelPartCode(formPrint.getModelPartCode());
        dto.setModelPartName(formPrint.getModelPartName());
        dto.setPrintId(formPrint.getId());
        dto.setPrintCropTimes(formPrint.getCropTimes());
        dto.setPrintPartCode(formPrint.getPartCode());
        dto.setPrintNextId(formPrint.getNextId());
        dto.setPrintPackageNumber(formPrint.getPackageNumber());
        dto.setPrintNumber(formPrint.getNumber());
        dto.setPrintPiecesCopy(formPrint.getPiecesCopy());
        dto.setPrintPgNumber(formPrint.getPgNumber());
        dto.setPrintFlowDirection(formPrint.getFlowDirection());
        dto.setPrintSort(formPrint.getSort());
        dto.setPrintCode(formPrint.getCode());
        String bagUnique = formPrint.getInstructFormId() + "," + formPrint.getBedNumber() + "," + formPrint.getNextId() + "," + formPrint.getModelPartId();
        if (StrUtil.isNotBlank(formPrint.getCropInstructFormMarkerPropId())) {
            //新业务逻辑
            bagUnique = formPrint.getCropInstructFormMarkerPropId() + "," + formPrint.getBedNumber() + "," + formPrint.getMeasures() + "," + formPrint.getModelPartId();
        }
        dto.setBagUnique(bagUnique);


        dto.setProcessLibId(processLibViewDto.getId());
        dto.setProcessLibCode(processLibViewDto.getProcessCode());
        dto.setProcessLibName(processLibViewDto.getProcessName());
        dto.setWorkshopId(processLibViewDto.getWorkshop());
        dto.setWorkshopName(processLibViewDto.getWorkshopName());
        dto.setWorkshopCode(processLibViewDto.getWorkshopCode());
        dto.setCropCode(formPrint.getCropCode());
        dto.setModelId(formPrint.getModelId());
        dto.setDeptId(LoginHelper.getDeptId());
        dto.setUserId(LoginHelper.getUserId());
        dto.setWorkNo(LoginHelper.getUsername());
        dto.setUserName(LoginHelper.getLoginUser().getNickname());
        dto.setMeasures(formPrint.getMeasures());
        dto.setReportCount(formPrint.getNumber());
        dto.setReportDate(CommonDateUtils.getDate());
        dto.setFinished((byte) 1);
        dto.setReportType(reportType);
        dto.setInstructFormId(formPrint.getInstructFormId());
        //裁剪任务id
        dto.setInstructFormMarkerPropId(formPrint.getCropInstructFormMarkerPropId());
        dto.setProductInstructCropId(formPrint.getProductInstructCropId());

        dto.setItemColour(formPrint.getItemColour());
        return dto;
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
