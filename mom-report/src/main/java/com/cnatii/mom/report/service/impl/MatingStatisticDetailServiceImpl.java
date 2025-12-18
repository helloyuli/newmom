package com.cnatii.mom.report.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.report.MatingStatisticStatus;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.report.dto.add.MatingStatisticDetailAddDto;
import com.cnatii.mom.report.biz.MatingStatisticDetailBiz;
import com.cnatii.mom.report.entity.MatingStatisticDetail;
import com.cnatii.mom.report.service.MatingStatisticDetailService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 报工记录表 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@Service
@Slf4j
public class MatingStatisticDetailServiceImpl implements MatingStatisticDetailService {
    @Resource
    private MatingStatisticDetailBiz biz;
    @Resource
    private ProductModelWorkshopCourseClient workshopCourseClient;
    @Resource
    private DataWorkshopClient dataWorkshopClient;
    @Resource
    private ProductModelPartClient modelPartClient;
    @Resource
    private InstructFormCropSortClient instructFormCropSortClient;
    @Resource
    private ModelAnalysisProcessClient modelAnalysisProcessClient;

    @Override
    public Boolean addOrUpdate(List<MatingStatisticDetailAddDto> addMatingStatisticDetailDtoList) {

        List<MatingStatisticDetail> updateList = new ArrayList<>();
        for (List<MatingStatisticDetailAddDto> value : addMatingStatisticDetailDtoList.stream()
                .collect(Collectors.groupingBy(s -> s.getModelId()
                        + "-" + s.getTenantId()
                        + "-" + s.getInstructFormId()
                        + "-" + s.getWorkshopId()
                        + "-" + s.getModelPartId()
                        + "-" + s.getProcessId()
                        + "-" + s.getNextId())).values()) {
            MatingStatisticDetailAddDto addDto = value.get(0);
            MatingStatisticDetail matingStatisticDetail = biz.getOne(new LambdaQueryWrapper<MatingStatisticDetail>()
                    .eq(MatingStatisticDetail::getModelId, addDto.getModelId())
                    .eq(MatingStatisticDetail::getInstructFormId, addDto.getInstructFormId())
                    .eq(MatingStatisticDetail::getWorkshopId, addDto.getWorkshopId())
                    .eq(MatingStatisticDetail::getModelPartId, addDto.getModelPartId())
                    .eq(MatingStatisticDetail::getProcessId, addDto.getProcessId())
                    .eq(MatingStatisticDetail::getNextId, addDto.getNextId())
                    .last("LIMIT 1"), false);
            //获取当前数据
            if (matingStatisticDetail == null) {
                MatingStatisticDetail fireData = biz.getOne(new LambdaQueryWrapper<MatingStatisticDetail>()
                        .eq(MatingStatisticDetail::getModelId, addDto.getModelId())
                        .eq(MatingStatisticDetail::getInstructFormId, addDto.getInstructFormId())
                        .eq(MatingStatisticDetail::getWorkshopId, addDto.getWorkshopId())
                        .eq(MatingStatisticDetail::getModelPartId, addDto.getModelPartId())
                        .eq(MatingStatisticDetail::getProcessId, addDto.getProcessId())
                        .last("LIMIT 1"), false);
                //能找到其他顺序号，代表是新增的顺序号,只新增一条
                if (fireData != null) {
                    List<InstructFormCropSortViewDto> instructFormCropSortViewDtos = instructFormCropSortClient.queryList(InstructFormCropSortQueryDto.builder()
                            .instructFormId(fireData.getInstructFormId())
                            .serialNumber(addDto.getNextId()).build());
                    if (CollectionUtil.isEmpty(instructFormCropSortViewDtos)) {
                        log.error("新增配套统计数据发现有异常数据,找不到顺序号信息：instructFormId：" + fireData.getInstructFormId() + ";顺序号：" + addDto.getNextId());
                        continue;
                    }
                    fireData.setNextId(addDto.getNextId());
                    fireData.setNumber(0);
                    fireData.setId(null);
                    VOUtil.fillCreate(fireData);
                    biz.save(fireData);
                    matingStatisticDetail = fireData;
                } else {
                    //找不到就初始化，可能初始化工段，也可能初始化工序
                    matingStatisticDetail = initData(addDto);
                }
                //初始化后还找不到就是异常数据，看日志输出
                if (matingStatisticDetail == null) {
                    continue;
                }
            }
            matingStatisticDetail.setCropTaskCode(addDto.getCropTaskCode());
            //汇总计算
            int sum = value.stream().mapToInt(MatingStatisticDetailAddDto::getNumber).sum();
            matingStatisticDetail.setNumber(matingStatisticDetail.getNumber() + sum);
            if (matingStatisticDetail.getNumber().equals(matingStatisticDetail.getTotalQuality())) {
                matingStatisticDetail.setStatus(MatingStatisticStatus.COMPLETE.getCode());
            }
            //补全可能缺失的工序讯息
            matingStatisticDetail.setProcessName(addDto.getProcessName());
            matingStatisticDetail.setProcessCode(addDto.getProcessCode());
            updateList.add(matingStatisticDetail);
        }
        if (!updateList.isEmpty()) {
            VOUtil.fillUpdateListSpecial(updateList);
            biz.updateBatchById(updateList);
        }
        return true;
    }

    private MatingStatisticDetail initData(MatingStatisticDetailAddDto addDto) {
        List<MatingStatisticDetail> addList = new ArrayList<>();
        //获取顺序号
        List<InstructFormCropSortViewDto> instructFormCropSortViewDtos = instructFormCropSortClient.queryList(InstructFormCropSortQueryDto.builder()
                .instructFormId(addDto.getInstructFormId()).build());
        //获取工段信息
        DataWorkshopViewDto workshop = dataWorkshopClient.queryById(addDto.getWorkshopId());
        List<ModelAnalysisProcessViewDto> processList = getModelAnalysisProcessViewDtos(addDto);

        //查询工段下是否有数据
        long count = biz.count(new LambdaQueryWrapper<MatingStatisticDetail>()
                .eq(MatingStatisticDetail::getModelId, addDto.getModelId())
                .eq(MatingStatisticDetail::getInstructFormId, addDto.getInstructFormId())
                .eq(MatingStatisticDetail::getWorkshopId, addDto.getWorkshopId()));
        if (count > 0L) {
            //已经存在工段数据，那只有可能是新增工序
            //只要新工序的数据即可
            //也可能是加工方案新增裁片流转，目前先不处理这个
            processList = processList.stream().filter(s -> s.getProcessId().equals(addDto.getProcessId())).collect(Collectors.toList());
            if (CollectionUtil.isEmpty(processList)) {
                //工序找不到，代表是异常数据，记录后面排查
                log.error("新增配套统计数据发现有异常数据,找到工段数据:{}，又不是新增工序：{}", workshop.getName(), JSON.toJSONString(addDto));
                return null;
            }
        }
        //进行初始化
        //加工方案
        if (workshop.getCurrencyStatus()) {
            List<ModelWorkshopCourseViewDto> workshopCourseList = workshopCourseClient.queryList(ModelWorkshopCourseQueryDto.builder()
                    .eqModelId(addDto.getModelId())
                    .dataWorkshopId(addDto.getWorkshopId())
                    .status(true)
                    .tenantId(addDto.getTenantId())
                    .build());
            if (CollectionUtil.isEmpty(workshopCourseList)) {
                log.error("找不到加工方案，款号：{};工段：{}", addDto.getModelCode(), addDto.getWorkshopName());
                return null;
            }
            for (ModelWorkshopCourseViewDto courseViewDto : workshopCourseList) {
                for (InstructFormCropSortViewDto sortViewDto : instructFormCropSortViewDtos) {
                    //工段存在工序
                    if (CollectionUtil.isNotEmpty(processList)) {
                        //查看
                        List<ModelAnalysisProcessViewDto> processes = processList.stream().filter(s -> s.getArticleNo().equals(sortViewDto.getArticleNo())).toList();
                        for (ModelAnalysisProcessViewDto processLibViewDto : processes) {
                            MatingStatisticDetail data = getMatingStatisticDetail(addDto, sortViewDto, courseViewDto.getModelPartId(), courseViewDto.getPartName(), courseViewDto.getPartCode());
                            data.setProcessCode(processLibViewDto.getProcessCode());
                            data.setProcessId(processLibViewDto.getProcessId());
                            data.setProcessName(processLibViewDto.getProcessName());
                            addList.add(data);
                        }

                    } else {
                        addList.add(getMatingStatisticDetail(addDto, sortViewDto, courseViewDto.getModelPartId(), courseViewDto.getPartName(), courseViewDto.getPartCode()));
                    }
                }
            }

        } else {
            handle(addDto, instructFormCropSortViewDtos, processList, addList);
        }
        VOUtil.fillCreateListSpecial(addList);
        biz.saveBatch(addList);
        //返回初始化需要的同裁片，同顺序号，同工序的数据
        MatingStatisticDetail data = addList.stream().filter(s -> s.getProcessId().equals(addDto.getProcessId())
                && s.getNextId().equals(addDto.getNextId())
                && s.getModelPartId().equals(addDto.getModelPartId())).findFirst().orElse(null);
        //释放空间
        addList.clear();
        return data;
    }

    private void handle(MatingStatisticDetailAddDto addDto, List<InstructFormCropSortViewDto> instructFormCropSortViewDtos, List<ModelAnalysisProcessViewDto> processList, List<MatingStatisticDetail> addList) {
        List<ModelPartViewDto> modelPartViewDtos = modelPartClient.queryList(ModelPartQueryDto.builder()
                .modelId(addDto.getModelId())
                .tenantId(addDto.getTenantId())
                .build());
        for (ModelPartViewDto partViewDto : modelPartViewDtos) {
            for (InstructFormCropSortViewDto sortViewDto : instructFormCropSortViewDtos) {
                //工段存在工序
                if (CollectionUtil.isNotEmpty(processList)) {
                    //查看
                    List<ModelAnalysisProcessViewDto> processes = processList.stream().filter(s -> s.getArticleNo().equals(sortViewDto.getArticleNo())).toList();
                    for (ModelAnalysisProcessViewDto processLibViewDto : processes) {
                        MatingStatisticDetail data = getMatingStatisticDetail(addDto, sortViewDto, partViewDto.getId(), partViewDto.getPartName(), partViewDto.getPartCode());
                        data.setProcessCode(processLibViewDto.getProcessCode());
                        data.setProcessId(processLibViewDto.getProcessId());
                        data.setProcessName(processLibViewDto.getProcessName());
                        addList.add(data);
                    }

                } else {
                    addList.add(getMatingStatisticDetail(addDto, sortViewDto, partViewDto.getId(), partViewDto.getPartName(), partViewDto.getPartCode()));
                }


            }
        }
    }

    private List<ModelAnalysisProcessViewDto> getModelAnalysisProcessViewDtos(MatingStatisticDetailAddDto addDto) {
        //工序信息
        List<ModelAnalysisProcessViewDto> processList = modelAnalysisProcessClient.queryProcessList(ModelAnalysisProcessQueryDto.builder()
                .eqModelId(addDto.getModelId())
                .workshop(addDto.getWorkshopId()).build());
        if (processList == null) {
            processList = new ArrayList<>();
        }
        return processList;
    }

    private MatingStatisticDetail getMatingStatisticDetail(MatingStatisticDetailAddDto fire, InstructFormCropSortViewDto sortViewDto, String modelPartId, String modelPartName, String partCode) {
        MatingStatisticDetail build = MatingStatisticDetail.builder()
                .modelId(fire.getModelId())
                .modelCode(fire.getModelCode())
                .instructFormCode(fire.getInstructFormCode())
                .instructFormId(fire.getInstructFormId())
                .nextId(sortViewDto.getSerialNumber())
                .totalQuality(sortViewDto.getQuality())
                .colour(sortViewDto.getColour())
                .measures(sortViewDto.getMeasures())
                .articleNo(sortViewDto.getArticleNo())
                .workshopCode(fire.getWorkshopCode())
                .workshopId(fire.getWorkshopId())
                .workshopName(fire.getWorkshopName())
                .modelPartId(modelPartId)
                .modelPartName(modelPartName)
                .partCode(partCode)
                .number(0)
                .processCode("")
                .processId("")
                .processName("")
                .status(MatingStatisticStatus.INIT.getCode())
                .build();
        build.setTenantId(fire.getTenantId());
        return build;
    }
}
