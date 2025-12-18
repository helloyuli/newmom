package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.crop.InspectTypeEnum;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.client.YieldDayClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.cnatii.mom.common.product.dto.add.ReportGroupPrintAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportGroupPrintModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.ReportGroupPrintQueryDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelColourGroup;
import com.cnatii.mom.product.entity.ReportGroupPrint;
import com.cnatii.mom.product.entity.ReportRecord;
import com.cnatii.mom.product.service.ReportGroupPrintService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 报工汇总查询表 服务实现类
 * </p>
 *
 * @author LiYang
 * @since 2024-06-17
 */
@RequiredArgsConstructor
@Service
@Slf4j
public class ReportGroupPrintServiceImpl implements ReportGroupPrintService {

    private final ReportGroupPrintBiz biz;
    private final ReportRecordBiz recordBiz;
    private final ModelColourGroupBiz modelColourGroupBiz;
    private final ModelBiz modelBiz;

    @Resource
    private AccountUserClient userClient;
    @Resource
    private HangerLineClient lineClient;
    @Resource
    private YieldDayClient yieldDayClient;
    @Resource
    private DataWorkshopClient workshopClient;



    @Transactional(rollbackFor = Exception.class)
    @Override
    public boolean recordGroup(String date) {
        // 汇总当天的报工数据
        List<ReportRecord> recordList = recordBiz.groupByData(date, true);
        if (CollectionUtil.isEmpty(recordList)) {
            return false;
        }
        List<ReportRecord> addRecordList = new ArrayList<>();
        // 遍历报工数据,如果已经有的数据,需要更新, 如果没有的数据,需要新增,
        recordList.forEach(i -> {
            ReportGroupPrintQueryDto queryDto = ReportGroupPrintQueryDto.builder().tenantId(i.getTenantId()).eqArticleNo(i.getArticleNo())
                    .processLibId(i.getProcessLibId()).workshopId(i.getWorkshopId()).productLineId(i.getProductLineId()).userId(i.getUserId()).eqMeasures(i.getMeasures())
                    .eqReportDate(i.getReportDate()).printNextId(i.getPrintNextId()).build();
            ReportGroupPrint print = biz.queryByModel(queryDto);
            if (Objects.isNull(print)) {
                addRecordList.add(i);
            } else {
                biz.update(this.buildReportGroupPrintModifyDto(print, i.getReportCount()));
            }
        });
        if (CollectionUtil.isEmpty(addRecordList)) {
            return Boolean.TRUE;
        }

        //获取所有的用户信息
        List<AccountUserViewDto> userViewDtoList = userClient.getAllInfo(addRecordList.stream().map(ReportRecord::getUserId).toList());
        Map<String, AccountUserViewDto> userViewDtoMap = userViewDtoList.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));
        //获取所有的款式信息
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(addRecordList.stream().map(ReportRecord::getModelId).toList()).build());
        Map<String, Model> modelMap = modelList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
        //获取所有颜色信息
        List<ModelColourGroup> colourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder()
                .idList(addRecordList.stream().map(ReportRecord::getModelColourGroupId).toList()).build());
        Map<String, ModelColourGroup> colourGroupMap = colourGroupList.stream().collect(Collectors.toMap(ModelColourGroup::getId, Function.identity()));

        List<HangerLineViewDto> lineList = lineClient.queryList(HangerLineQueryDto.builder().idList(addRecordList.stream().map(ReportRecord::getProductLineId).toList()).build());
        Map<String, String> lineMap = lineList.stream().collect(Collectors.toMap(HangerLineViewDto::getId, HangerLineViewDto::getLineName));

        List<ReportGroupPrintAddDto> addDtoList = new ArrayList<>();
        addRecordList.forEach(i -> {
            addDtoList.add(this.buildReportGroupPrintAddDto(i, userViewDtoMap.getOrDefault(i.getUserId(), new AccountUserViewDto()),
                    modelMap.getOrDefault(i.getModelId(), new Model()), colourGroupMap.getOrDefault(i.getModelColourGroupId(), new ModelColourGroup()), lineMap.get(i.getProductLineId())));
        });
        return biz.batchAdd(addDtoList);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public boolean recordGroupInner(String date) {
        List<YieldDayViewDto> yieldDayList = yieldDayClient.queryGroupList(date);
        if (CollectionUtil.isEmpty(yieldDayList)) {
            return false;
        }
        List<YieldDayViewDto> addList = new ArrayList<>();
        // 遍历报工数据,如果已经有的数据,需要更新, 如果没有的数据,需要新增,
        yieldDayList.forEach(i -> {
            ReportGroupPrintQueryDto queryDto = ReportGroupPrintQueryDto.builder().tenantId(i.getTenantId()).eqArticleNo(i.getArticleNo())
                    .processLibId(i.getProcessLibId()).productLineId(i.getLineId()).userId(i.getUserId()).eqMeasures(i.getMeasures())
                    .eqReportDate(CommonDateUtils.parseDateToStr(i.getDayDate())).build();
            ReportGroupPrint print = biz.queryByModel(queryDto);
            if (Objects.isNull(print)) {
                addList.add(i);
            } else {
                biz.update(this.buildReportGroupPrintModifyDto(print, i.getDayNum()));
            }
        });
        if (CollectionUtil.isEmpty(addList)) {
            return Boolean.TRUE;
        }
        List<ReportGroupPrintAddDto> addDtoList = new ArrayList<>();
        DataWorkshopViewDto workshopViewDto = workshopClient.queryByCode(WorkshopCodeEnum.DG.getCode());
        if (Objects.isNull(workshopViewDto)) {
            throw new ServiceException("未查询到吊挂工段");
        }
        addList.forEach(i -> {
            addDtoList.add(this.buildReportGroupPrintAddDto(i, workshopViewDto));
        });
        return biz.batchAdd(addDtoList);
    }

    private ReportGroupPrintAddDto buildReportGroupPrintAddDto(YieldDayViewDto i, DataWorkshopViewDto workshopViewDto) {
        ReportGroupPrintAddDto addDto = new ReportGroupPrintAddDto();
        addDto.setIsAutoFillSpecial(Boolean.TRUE);
        addDto.setTenantId(i.getTenantId());
        addDto.setModelId(i.getModelId());
        addDto.setModelCode(i.getModelCode());
        addDto.setColourDetails(i.getColor());
        addDto.setArticleNo(i.getArticleNo());
        addDto.setMeasures(i.getMeasures());
        addDto.setProcessLibId(i.getProcessLibId());
        addDto.setProcessLibCode(i.getProcessLibCode());
        addDto.setProcessLibName(i.getProcessLibName());
        addDto.setWorkshopId(workshopViewDto.getId());
        addDto.setWorkshopCode(workshopViewDto.getCode());
        addDto.setWorkshopName(workshopViewDto.getName());
        addDto.setReportType(InspectTypeEnum.HANGER_LINE_INNER.getCode());
        addDto.setUserId(i.getUserId());
        addDto.setWorkNo(i.getWorkNo());
        addDto.setUserName(i.getUserName());
        addDto.setProductLineId(i.getLineId());
        addDto.setLineName(i.getLineName());
        addDto.setReportCount(i.getDayNum());
        addDto.setReportDate(CommonDateUtils.parseDateToStr(i.getDayDate()));
        return addDto;
    }

    private ReportGroupPrintAddDto buildReportGroupPrintAddDto(ReportRecord i, AccountUserViewDto user, Model model, ModelColourGroup colourGroup, String s) {
        ReportGroupPrintAddDto addDto = new ReportGroupPrintAddDto();
        addDto.setIsAutoFillSpecial(Boolean.TRUE);
        addDto.setTenantId(i.getTenantId());
        addDto.setModelId(model.getId());
        addDto.setModelCode(model.getModelCode());
        addDto.setColourDetails(colourGroup.getColourDetails());
        addDto.setArticleNo(colourGroup.getColourArticleNo());
        addDto.setMeasures(i.getMeasures());
        addDto.setPrintNextId(i.getPrintNextId());
        addDto.setProcessLibId(i.getProcessLibId());
        addDto.setProcessLibCode(i.getProcessLibCode());
        addDto.setProcessLibName(i.getProcessLibName());
        addDto.setWorkshopId(i.getWorkshopId());
        addDto.setWorkshopCode(i.getWorkshopCode());
        addDto.setWorkshopName(i.getWorkshopName());
        addDto.setUserId(user.getId());
        addDto.setWorkNo(user.getWorkNo());
        addDto.setUserName(user.getName());
        addDto.setProductLineId(i.getProductLineId());
        addDto.setLineName(s);
        addDto.setReportCount(i.getReportCount());
        addDto.setReportDate(i.getReportDate());
        addDto.setReportType(InspectTypeEnum.HANGER_LINE_OUT.getCode());
        return addDto;
    }

    private ReportGroupPrintModifyDto buildReportGroupPrintModifyDto(ReportGroupPrint print, Integer count) {
        ReportGroupPrintModifyDto dto = new ReportGroupPrintModifyDto();
        dto.setId(print.getId());
        dto.setReportCount(count);
        dto.setIsAutoFillSpecial(Boolean.TRUE);
        return dto;
    }

}
