package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.SystemUtils;
import com.cnatii.mom.common.crop.client.InstructFormPrintClient;
import com.cnatii.mom.common.crop.dto.add.InstructFormPrintAddDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.enums.crop.CropPrintType;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.enums.product.BiweeklyPlanStatus;
import com.cnatii.mom.common.enums.product.UsedStatus;
import com.cnatii.mom.common.enums.wms.Coefficient;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import com.cnatii.mom.common.product.dto.add.InstructFormCropSortAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructFormCropSortModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.InstructFormCropSortMapper;
import com.cnatii.mom.product.service.InstructFormCropSortService;
import com.cnatii.mom.product.vo.input.MergeVo;
import com.cnatii.mom.product.vo.input.poi.EasyPoiInstructFormSortBiweeklyExportVo;
import com.cnatii.mom.product.vo.output.*;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.net.URLEncoder;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 工作指令单裁剪顺序信息表 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Slf4j
@Transactional(rollbackFor = Exception.class)
@Service
public class InstructFormCropSortServiceImpl implements InstructFormCropSortService {

    @Resource
    private InstructFormBiz instructFormBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private ModelSizeBiz modelSizeBiz;

    @Resource
    private ModelPartBiz modelPartBiz;

    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    @Resource
    private InstructFormCropSortBiz instructFormCropSortBiz;

    @Resource
    private InstructFormCropInfoBiz instructFormCropInfoBiz;

    @Resource
    private InstructSettingSortBiz settingSortBiz;

    @Resource
    private InstructSettingOrderBiz settingOrderBiz;

    @Resource
    private DataSizeClient dataSizeClient;

    @Resource
    private ModelBomBiz modelBomBiz;

    @Resource
    private CropPlanBiz cropPlanBiz;

    @Resource
    private InstructFormPrintClient instructFormPrintClient;

    @Resource
    private BiweeklyPlanItemBiz biweeklyPlanItemBiz;

    private static Lock lock = new ReentrantLock();


    @Override
    public Boolean merge(String instructFormId, List<InstructFormCropSortAddDto> indexList) {

        List<InstructFormCropSort> sortList = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().idList(indexList.stream().map(InstructFormCropSortAddDto::getId).collect(Collectors.toList())).build());
        boolean anyMatch = sortList.stream().anyMatch(instructFormCropSort -> !instructFormCropSort.getTrainNextStatus());
        if (!anyMatch) {
            throw new ServiceException("培训样顺序号不能合并");
        }

        if (indexList.size() <= 1) {
            throw new ServiceException("合并数不能少于2个");
        }

        Map<String, List<InstructFormCropSortAddDto>> measuresList = indexList.stream().collect(Collectors.groupingBy(InstructFormCropSortAddDto::getMeasures));

        if (measuresList.size() > 1) {
            throw new ServiceException("只能合并相同尺码的顺序号");
        }

        //排序获取第一个元素
        List<InstructFormCropSortAddDto> instructFormCropSortAddDtoList = indexList.stream().sorted(Comparator.comparing(InstructFormCropSortAddDto::getSerialNumber)).collect(Collectors.toList());
        InstructFormCropSortAddDto first = instructFormCropSortAddDtoList.stream().findFirst().orElse(null);
        if (first == null) {
            throw new ServiceException("数据为空");
        }

        Integer sum = instructFormCropSortAddDtoList.stream().mapToInt(InstructFormCropSortAddDto::getQuality).sum();

        InstructForm instructForm = instructFormBiz.queryById(first.getInstructFormId());
        if (ObjUtil.isEmpty(instructForm)) {
            throw new ServiceException("工作指令单不存在");
        }

        if (UsedStatus.USED.getValue().equals(instructForm.getUsed())) {
            throw new ServiceException("工作指令单已被使用");
        }


        Integer number = first.getSerialNumber();
        String modelId = first.getModelId();

        instructFormCropSortAddDtoList.remove(0);

        LocalDateTime now = LocalDateTime.now();
        InstructFormCropSort instructFormCropSort = new InstructFormCropSort();
        instructFormCropSort.setId(first.getId());
        instructFormCropSort.setQuality(sum);
        instructFormCropSort.setUpdateTime(now);
        //合并件数更新
        boolean upsum = instructFormCropSortBiz.updateById(instructFormCropSort);
        if (!upsum) {
            throw new ServiceException("合并数据修改合并件数失败!");
        }

        //删除合并元素
        List<String> ids = instructFormCropSortAddDtoList.stream().map(InstructFormCropSortAddDto::getId).collect(Collectors.toList());
        boolean mergeData = instructFormCropSortBiz.removeBatchByIds(ids);
        if (!mergeData) {
            throw new ServiceException("合并数据删除失败!");
        }

        //获取要更新的数据
        LambdaQueryWrapper<InstructFormCropSort> lambdaQueryWrapper = new LambdaQueryWrapper();
        lambdaQueryWrapper.gt(InstructFormCropSort::getSerialNumber, number);
        lambdaQueryWrapper.eq(InstructFormCropSort::getModelId, modelId);
        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.getBaseMapper().selectList(lambdaQueryWrapper);

        if (CollectionUtil.isNotEmpty(instructFormCropSortList)) {
            List<InstructFormCropSort> instructFormCropSortLastList = instructFormCropSortList.stream().sorted(Comparator.comparing(InstructFormCropSort::getSerialNumber)).collect(Collectors.toList());
            log.info("instructFormCropSortLastList before:{}", JSONUtil.toJsonStr(instructFormCropSortLastList));

            AtomicReference<Integer> count = new AtomicReference<>(first.getSerialNumber());
            log.info("first: {}", JSONUtil.toJsonStr(first));
            instructFormCropSortLastList.stream().forEach(instructFormCropSort1 -> {
                count.getAndSet(count.get() + 1);
                LocalDateTime localDateTime = LocalDateTime.now();
                instructFormCropSort1.setSerialNumber(count.get());
                instructFormCropSort1.setUpdateTime(localDateTime);
            });

            log.info("instructFormCropSortLastList after:{}", JSONUtil.toJsonStr(instructFormCropSortLastList));

            //批量更新序号
            lock.lock();
            try {
                boolean upData = instructFormCropSortBiz.updateBatchByIds(instructFormCropSortLastList);
                if (!upData) {
                    throw new ServiceException("批量更新需要失败!");
                }
            } finally {
                lock.unlock();
            }

        }

        message(modelId, instructFormId);
        return true;
    }

    @Override
    public Boolean mergeTask(MergeVo mergeVo) {

        String instructFormId = mergeVo.getInstructFormId();

        Integer currentTaskId = mergeVo.getCurrentTaskId();

        Integer targetTaskId = mergeVo.getTargetTaskId();

        List<InstructFormCropSort> instructFormCropSortListCurrent = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().eqInstructFormId(instructFormId).sort(currentTaskId).build());

        List<InstructFormCropSort> instructFormCropSortListTarget = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().eqInstructFormId(instructFormId).sort(targetTaskId).build());


        if (CollectionUtil.isEmpty(instructFormCropSortListCurrent) || CollectionUtil.isEmpty(instructFormCropSortListTarget)) {
            throw new ServiceException("工作指令单下要合并的顺序号不存在");
        }

        if (instructFormCropSortListCurrent.size() != instructFormCropSortListTarget.size()) {
            throw new ServiceException("不同床下尺码不能合并");
        }

        instructFormCropSortListCurrent.forEach(instructFormCropSort -> {

            if (instructFormCropSortListTarget.stream().filter(instructFormCropSort1 -> instructFormCropSort1.getMeasures().equals(instructFormCropSort.getMeasures())).collect(Collectors.toList()).size() != 1) {
                throw new ServiceException("不同床下尺码不能合并");
            }
        });


        //集合最小顺序号
        InstructFormCropSort currentSerialNumber = instructFormCropSortListCurrent.stream().min(Comparator.comparing(InstructFormCropSort::getSerialNumber)).orElse(null);
        //集合最小顺序号
        InstructFormCropSort targetSerialNumber = instructFormCropSortListTarget.stream().min(Comparator.comparing(InstructFormCropSort::getSerialNumber)).orElse(null);
        if (currentSerialNumber == null || targetSerialNumber == null) {
            return Boolean.FALSE;
        }

        String modelId = currentSerialNumber.getModelId();

        if (currentSerialNumber.getSerialNumber() < targetSerialNumber.getSerialNumber()) {

            handle(instructFormCropSortListCurrent, instructFormCropSortListTarget, targetSerialNumber, modelId, instructFormId);

        } else {

            handle2(instructFormCropSortListTarget, instructFormCropSortListCurrent, currentSerialNumber, modelId, instructFormId);

        }

        message(modelId, instructFormId);
        return true;
    }

    private void handle2(List<InstructFormCropSort> instructFormCropSortListTarget, List<InstructFormCropSort> instructFormCropSortListCurrent, InstructFormCropSort currentSerialNumber, String modelId, String instructFormId) {
        instructFormCropSortListTarget.forEach(instructFormCropSort -> {
            instructFormCropSortListCurrent.forEach(instructFormCropSort1 -> {
                if (instructFormCropSort.getMeasures().equals(instructFormCropSort1.getMeasures())) {

                    Integer qualitySum = instructFormCropSort.getQuality() + instructFormCropSort1.getQuality();

                    Integer storeySum = instructFormCropSort.getStorey() + instructFormCropSort1.getStorey();
                    instructFormCropSort.setQuality(qualitySum);
                    instructFormCropSort.setStorey(storeySum);
                }
            });
        });

        //合计更新
        boolean up = instructFormCropSortBiz.updateBatchByIds(instructFormCropSortListTarget);
        if (!up) {
            throw new ServiceException("目标顺序号更新失败");
        }


        //删除大集合
        boolean del = instructFormCropSortBiz.removeBatchByIds(instructFormCropSortListCurrent);
        if (!del) {
            throw new ServiceException("当前顺序号删除失败");
        }

        Integer upSerialNumber = currentSerialNumber.getSerialNumber() - 1;

        LambdaQueryWrapper<InstructFormCropSort> lambdaQueryWrapper = new LambdaQueryWrapper();
        lambdaQueryWrapper.gt(InstructFormCropSort::getSerialNumber, upSerialNumber);
        lambdaQueryWrapper.eq(InstructFormCropSort::getModelId, modelId);
        lambdaQueryWrapper.eq(InstructFormCropSort::getInstructFormId, instructFormId);
        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.getBaseMapper().selectList(lambdaQueryWrapper);


        AtomicReference<Integer> count = new AtomicReference<>(upSerialNumber);
        log.info("upSerialNumber: {}", JSONUtil.toJsonStr(upSerialNumber));
        instructFormCropSortList.stream().forEach(instructFormCropSort1 -> {
            count.getAndSet(count.get() + 1);
            LocalDateTime localDateTime = LocalDateTime.now();
            instructFormCropSort1.setSerialNumber(count.get());
            instructFormCropSort1.setUpdateTime(localDateTime);
        });

        //更新序号
        boolean nextUp = instructFormCropSortBiz.updateBatchByIds(instructFormCropSortList);
        if (!nextUp) {
            throw new ServiceException("当前顺序号更新失败");
        }
    }

    private void handle(List<InstructFormCropSort> instructFormCropSortListCurrent, List<InstructFormCropSort> instructFormCropSortListTarget, InstructFormCropSort targetSerialNumber, String modelId, String instructFormId) {
        instructFormCropSortListCurrent.forEach(instructFormCropSort -> {
            instructFormCropSortListTarget.forEach(instructFormCropSort1 -> {
                if (instructFormCropSort.getMeasures().equals(instructFormCropSort1.getMeasures())) {

                    Integer qualitySum = instructFormCropSort.getQuality() + instructFormCropSort1.getQuality();

                    Integer storeySum = instructFormCropSort.getStorey() + instructFormCropSort1.getStorey();
                    instructFormCropSort.setQuality(qualitySum);
                    instructFormCropSort.setStorey(storeySum);
                }
            });
        });

        //合计更新
        boolean up = instructFormCropSortBiz.updateBatchByIds(instructFormCropSortListCurrent);
        if (!up) {
            throw new ServiceException("当前顺序号更新失败");
        }


        //删除大集合
        boolean del = instructFormCropSortBiz.removeBatchByIds(instructFormCropSortListTarget);
        if (!del) {
            throw new ServiceException("目标顺序号删除失败");
        }

        Integer upSerialNumber = targetSerialNumber.getSerialNumber() - 1;

        LambdaQueryWrapper<InstructFormCropSort> lambdaQueryWrapper = new LambdaQueryWrapper();
        lambdaQueryWrapper.gt(InstructFormCropSort::getSerialNumber, upSerialNumber);
        lambdaQueryWrapper.eq(InstructFormCropSort::getModelId, modelId);
        lambdaQueryWrapper.eq(InstructFormCropSort::getInstructFormId, instructFormId);
        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.getBaseMapper().selectList(lambdaQueryWrapper);


        AtomicReference<Integer> count = new AtomicReference<>(upSerialNumber);
        log.info("upSerialNumber: {}", JSONUtil.toJsonStr(upSerialNumber));
        instructFormCropSortList.stream().forEach(instructFormCropSort1 -> {
            count.getAndSet(count.get() + 1);
            LocalDateTime localDateTime = LocalDateTime.now();
            instructFormCropSort1.setSerialNumber(count.get());
            instructFormCropSort1.setUpdateTime(localDateTime);
        });

        //更新序号
        boolean nextUp = instructFormCropSortBiz.updateBatchByIds(instructFormCropSortList);
        if (!nextUp) {
            throw new ServiceException("目标顺序号更新失败");
        }
    }

    @Override
    public Boolean split(String instructFormId, List<InstructFormCropSortAddDto> indexList) {

        List<InstructFormCropSortAddDto> checkBlankList = indexList.stream().filter(i -> Boolean.FALSE.equals(i.getTrainNextStatus()) && StrUtil.isBlank(i.getInstructFormCropInfoId())).toList();
        if (CollUtil.isNotEmpty(checkBlankList)) {
            throw new ServiceException("工作指令单设置主键不能为空");
        }

        List<InstructFormCropSort> sortList = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().idList(indexList.stream().map(InstructFormCropSortAddDto::getId).distinct().collect(Collectors.toList())).build());
        boolean trainNextStatusFlag = sortList.stream().anyMatch(instructFormCropSort -> !instructFormCropSort.getTrainNextStatus());
//        if (!anyMatch) {
//            throw new ServiceException("培训样顺序号不能拆分");
//        }


        if (indexList.size() <= 1) {
            throw new ServiceException("拆分数提交数据不能少于2个");
        }
        //降序排序
        List<InstructFormCropSortAddDto> instructFormCropSortAddDtoList = indexList.stream().sorted(Comparator.comparing(InstructFormCropSortAddDto::getSerialNumber)).collect(Collectors.toList());

        InstructFormCropSortAddDto instructFormCropSortAddDto = instructFormCropSortAddDtoList.stream().findFirst().orElse(null);
        if (instructFormCropSortAddDto == null) {
            return Boolean.FALSE;
        }

        InstructForm instructForm = instructFormBiz.queryById(instructFormCropSortAddDto.getInstructFormId());
        if (ObjUtil.isEmpty(instructForm)) {
            throw new ServiceException("工作指令单不存在");
        }

        if (UsedStatus.USED.getValue().equals(instructForm.getUsed())) {
            throw new ServiceException("工作指令单已被使用");
        }

        Integer number = getNumber(indexList, instructFormCropSortAddDto);
        //移除第一个要拆分对象
        instructFormCropSortAddDtoList.remove(0);
        //获取所有对象
        LambdaQueryWrapper<InstructFormCropSort> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.gt(InstructFormCropSort::getSerialNumber, number);
        lambdaQueryWrapper.eq(InstructFormCropSort::getModelId, instructFormCropSortAddDto.getModelId());
        lambdaQueryWrapper.eq(InstructFormCropSort::getInstructFormId, instructFormId);
        List<InstructFormCropSort> instructFormCropSorts = instructFormCropSortBiz.getBaseMapper().selectList(lambdaQueryWrapper);


        boolean first = instructFormCropSortBiz.update(InstructFormCropSortModifyDto.builder().id(instructFormCropSortAddDto.getId()).quality(instructFormCropSortAddDto.getQuality()).build());

        if (!first) {
            throw new ServiceException("更新首次失败");
        }

        //获取拆分后第一个对象，最后一个对象
        Integer firstNumber = number;
        Integer lastNumber = instructFormCropSortAddDtoList.get(instructFormCropSortAddDtoList.size() - 1).getSerialNumber();
        //判断后续顺序号是否需要根据拆分的顺序号顺延
        if (!CollectionUtil.isEmpty(instructFormCropSorts)) {
            //更新顺序号" + lastNumber + "后面的数据失败
            handle(instructFormCropSorts, lastNumber);
        }
        //拆分对象组装并添加
        List<InstructFormCropSortAddDto> addInstructFormCropSortDtoList = new ArrayList<>();
        AtomicReference<Integer> ctLast = new AtomicReference<>(firstNumber);
        instructFormCropSortAddDtoList.forEach(instructFormCropSortAddDto1 -> {
            ctLast.getAndSet(ctLast.get() + 1);
            addInstructFormCropSortDtoList.add(InstructFormCropSortAddDto.builder()
                    .sort(instructFormCropSortAddDto1.getSort())
                    .storey(instructFormCropSortAddDto1.getStorey())
                    .instructFormCropInfoId(instructFormCropSortAddDto1.getInstructFormCropInfoId())
                    .modelId(instructFormCropSortAddDto1.getModelId()).beginNumber(instructFormCropSortAddDto1.getSerialNumber())
                    .endNumber(instructFormCropSortAddDto1.getSerialNumber())
                    .sequenceNumber(instructFormCropSortAddDto1.getSequenceNumber())
                    .colour(instructFormCropSortAddDto1.getColour()).measures(instructFormCropSortAddDto1.getMeasures())
                    .quality(instructFormCropSortAddDto1.getQuality()).articleNo(instructFormCropSortAddDto1.getArticleNo())
                    .markerProp(instructFormCropSortAddDto1.getMarkerProp())
                    .storey(instructFormCropSortAddDto1.getStorey())
                    .instructFormId(instructFormCropSortAddDto1.getInstructFormId())
                    .serialNumber(ctLast.get()).build());

        });
        if (!trainNextStatusFlag) {
            for (InstructFormCropSortAddDto formCropSortAddDto : addInstructFormCropSortDtoList) {
                formCropSortAddDto.setTrainNextStatus(Boolean.TRUE);
            }
        }

        boolean add = instructFormCropSortBiz.batchAdd(addInstructFormCropSortDtoList);
        if (!add) {
            throw new ServiceException("批量添加失败!");
        }

        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().eqInstructFormId(instructFormId).eqInstructFormCropInfoId(instructFormCropSortAddDto.getInstructFormCropInfoId()).build());

        if (CollectionUtil.isNotEmpty(instructFormCropSortList)) {
            Integer max = instructFormCropSortList.stream().max(Comparator.comparing(InstructFormCropSort::getSerialNumber)).get().getSerialNumber();

            Integer min = instructFormCropSortList.stream().min(Comparator.comparing(InstructFormCropSort::getSerialNumber)).get().getSerialNumber();

            instructFormCropSortList.forEach(instructFormCropSort -> {

                boolean be = instructFormCropSortBiz.update(InstructFormCropSortModifyDto.builder().id(instructFormCropSort.getId())
                        .beginNumber(min).endNumber(max).build());
                if (!be) {
                    throw new ServiceException("更新开始结束序号");
                }
            });

        }
        message(instructFormCropSortAddDto.getModelId(), instructFormId);
        return true;
    }

    private void handle(List<InstructFormCropSort> instructFormCropSorts, Integer lastNumber) {
        List<InstructFormCropSort> instructFormCropSortsLast = instructFormCropSorts.stream().sorted(Comparator.comparing(InstructFormCropSort::getSerialNumber)).collect(Collectors.toList());
        AtomicReference<Integer> ct = new AtomicReference<>(lastNumber);
        instructFormCropSortsLast.forEach(instructFormCropSort -> {
            ct.getAndSet(ct.get() + 1);
            LocalDateTime localDateTime = LocalDateTime.now();
            instructFormCropSort.setSerialNumber(ct.get());
            instructFormCropSort.setUpdateTime(localDateTime);
        });
        //组装更新需要并更新
        //批量更新序号
        lock.lock();
        try {
            boolean uspl = instructFormCropSortBiz.updateBatchByIds(instructFormCropSortsLast);
            if (!uspl) {
                throw new ServiceException("更新顺序号" + lastNumber + "后面的数据失败!");
            }
        } finally {
            lock.unlock();
        }
    }

    private Integer getNumber(List<InstructFormCropSortAddDto> indexList, InstructFormCropSortAddDto instructFormCropSortAddDto) {
        Integer sum = indexList.stream().mapToInt(InstructFormCropSortAddDto::getQuality).sum();

        Integer number = instructFormCropSortAddDto.getSerialNumber();


        InstructFormCropSort instructFormCropSortNew = instructFormCropSortBiz.queryById(instructFormCropSortAddDto.getId());
        if (ObjUtil.isEmpty(instructFormCropSortNew)) {
            throw new ServiceException("要拆分数据不存在");
        }

        Integer oldNum = instructFormCropSortNew.getQuality();

        if (!oldNum.equals(sum)) {
            throw new ServiceException("拆分后件数与被拆分件数不相同");
        }
        return number;
    }

    @Override
    public Long queryModelMaxNexNumber(String modelId) {

        LambdaQueryWrapper<InstructSettingSort> lambdaQueryWrapperSetting = new QueryWrapper<InstructSettingSort>().lambda()
                .eq(InstructSettingSort::getModelId, modelId)
                .orderByDesc(InstructSettingSort::getCreateTime)
                .last("LIMIT 1");

        InstructSettingSort instructSettingSort = settingSortBiz.getBaseMapper().selectOne(lambdaQueryWrapperSetting);
        if (ObjUtil.isEmpty(instructSettingSort) || ObjUtil.isEmpty(instructSettingSort.getMaxNumber())) {

            LambdaQueryWrapper<InstructFormCropSort> lambdaQueryWrapper = new QueryWrapper<InstructFormCropSort>().lambda()
                    .eq(InstructFormCropSort::getModelId, modelId)
                    .orderByDesc(InstructFormCropSort::getSerialNumber)
                    .last("LIMIT 1");

            InstructFormCropSort instructFormCropSort = instructFormCropSortBiz.getBaseMapper().selectOne(lambdaQueryWrapper);

            if (ObjUtil.isNotEmpty(instructFormCropSort)) {
                Integer nextMax = instructFormCropSort.getSerialNumber();
                return Long.valueOf(nextMax);
            } else {
                return Long.valueOf("0");
            }
        } else {
            LocalDateTime date = instructSettingSort.getCreateTime();

            LambdaQueryWrapper<InstructFormCropSort> lambdaQueryWrapper = new QueryWrapper<InstructFormCropSort>().lambda()
                    .eq(InstructFormCropSort::getModelId, modelId)
                    .ge(InstructFormCropSort::getCreateTime, date)
                    .orderByDesc(InstructFormCropSort::getSerialNumber)
                    .last("LIMIT 1");

            InstructFormCropSort instructFormCropSort = instructFormCropSortBiz.getBaseMapper().selectOne(lambdaQueryWrapper);

            if (ObjUtil.isNotEmpty(instructFormCropSort)) {
                Integer nextMax = instructFormCropSort.getSerialNumber();
                return Long.valueOf(nextMax);
            } else {
                return Long.valueOf(instructSettingSort.getMaxNumber());
            }
        }

    }

    @Override
    public ColorMeasureList queryColorMeasureByModelId(String modelId) {

        List<InstructForm> instructFormList = instructFormBiz.queryList(InstructFormQueryDto.builder().styleId(modelId).build());
        if (CollectionUtil.isEmpty(instructFormList)) {
            return null;
        }

        List<InstructFormCropSort> instructFormCropSortList = new ArrayList<>();
        instructFormList.stream().forEach(instructForm -> {
            instructFormCropSortList.addAll(instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().instructFormId(instructForm.getId()).build()));
        });

        List<String> colorList = instructFormCropSortList.stream().map(InstructFormCropSort::getColour).distinct().collect(Collectors.toList());

        List<String> measureList = instructFormCropSortList.stream().map(InstructFormCropSort::getMeasures).distinct().collect(Collectors.toList());

        List<ColorMeasure> colorMeasureList = new ArrayList<>();
        for (int i = 0; i < colorList.size(); i++) {
            colorMeasureList.add(ColorMeasure.builder().code(colorList.get(i)).name(colorList.get(i)).build());
        }

        List<ColorMeasure> mapMeasureAllList = new ArrayList<>();
        for (int i = 0; i < measureList.size(); i++) {
            mapMeasureAllList.add(ColorMeasure.builder().code(measureList.get(i)).name(measureList.get(i)).build());
        }

        List<ColorMeasure> suitList = new ArrayList<>();
        Model model = modelBiz.queryById(modelId);
        if (model.getSuitFlag()) {
            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(modelId).build());
            suitList.addAll(modelColourGroups.stream().map(ModelColourGroup::getSuit).distinct().sorted().map(suit -> ColorMeasure.builder().code(suit).name(suit).build()).toList());
        }

        return ColorMeasureList.builder().colorList(colorMeasureList).measureList(mapMeasureAllList).suitList(suitList).build();
    }

    @Override
    public InstructFormCropSortTaskVo queryByInstructFormId(InstructFormCropSortQueryDto queryInstructFormCropSortDto) {
        InstructForm instructForm = instructFormBiz.queryById(queryInstructFormCropSortDto.getInstructFormId());

        if (instructForm == null) {
            return null;
        }

        //培训样查询(工作指令单tab切换查询，需要区分培训样顺序号)
        if (StrUtil.isNotBlank(queryInstructFormCropSortDto.getArticleNo())) {
            if (queryInstructFormCropSortDto.getArticleNo().equals("trainNext")) {
                queryInstructFormCropSortDto.setArticleNo(null);
                queryInstructFormCropSortDto.setTrainNextStatus(Boolean.TRUE);
            } else {
                queryInstructFormCropSortDto.setTrainNextStatus(Boolean.FALSE);
            }
        }


        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(queryInstructFormCropSortDto);

        if (CollectionUtil.isEmpty(instructFormCropSortList)) {
            return null;
        }

        int taskNum = (int) instructFormCropInfoBiz.queryCount(InstructFormCropInfoQueryDto.builder().instructFormId(queryInstructFormCropSortDto.getInstructFormId()).build());


        List<InstructFormCropSort> instructFormCropSortListSort = instructFormCropSortList.stream().sorted(Comparator.comparing(InstructFormCropSort::getSerialNumber)).collect(Collectors.toList());


        List<InstructFormCropSortGetVo> getVoList = InstructFormCropSortMapper.INSTANCE.entityList2VoList(instructFormCropSortListSort);

        InstructFormSortVO instructFormSortVO = InstructFormSortVO.builder().sortNum(instructFormCropSortList.size()).taskNum(taskNum).build();


        //兼容老数据
//       if (getVoList.stream().findFirst().get().getSort() == null){
//
//           instructFormSortVO = InstructFormSortVO.builder().sortNum(instructFormCropSortList.size()).taskNum(0).build();
//       }else {
//            //获取顺序号数量，序号数量
//           Map<Object,List<InstructFormCropSortGetVo>> map = getVoList.stream().collect(Collectors.groupingBy(this::fetchGroupKey));
//           //取当前列表最大任务数即可
////           int taskNum = map.keySet().stream().mapToInt(m -> Integer.parseInt(m.toString())).max().orElse(0);
//           instructFormSortVO = InstructFormSortVO.builder().sortNum(getVoList.size()).taskNum(map.size()).build();
//       }


        getVoList.forEach(f -> {
            String measuresMarkerProp = f.getMeasures() + ":" + f.getMarkerProp();
            f.setMeasuresMarkerProp(measuresMarkerProp);
            f.setSort_cellConfig(RowSpanVo.builder().rowSpan(1).build());

            if (f.getHistoryStandardQuality() == null || f.getHistoryStandardQuality() == 0) {
                f.setHistoryStandardQuality(f.getQuality());
            }
            f.setDiffQuantity(f.getHistoryStandardQuality() - f.getQuality());
        });

//        LinkedHashMap<Integer, List<InstructFormCropSortGetVo>> linkedHashMap = getVoList.stream().collect(Collectors.groupingBy(InstructFormCropSortGetVo::getSort, LinkedHashMap::new, Collectors.toList()));
//        for (Map.Entry<Integer, List<InstructFormCropSortGetVo>> entry : linkedHashMap.entrySet()) {
//            //按序号分组之后的数据
//            List<InstructFormCropSortGetVo> sortGetVos = entry.getValue();
//            if (sortGetVos.size() == 1){
//                //只有一条 的情况下直接塞数据
//                sortGetVos.get(0).setSort_cellConfig(RowSpanVo.builder().rowSpan(sortGetVos.size()).build());
//            }else {
//                sortGetVos.forEach(f -> {
//                    String measuresMarkerProp = f.getMeasures()+":"+f.getMarkerProp();
//                    f.setMeasuresMarkerProp(measuresMarkerProp);
//                    f.setSort_cellConfig(RowSpanVo.builder().rowSpan(0).build());
//                });
//                //多处理一遍，直接第一条给对应的合并值
//                sortGetVos.get(0).setSort_cellConfig(RowSpanVo.builder().rowSpan(sortGetVos.size()).build());
//            }
//
//        }

//        getVoList.stream().forEach(instructFormCropSortGetVo -> {
//            String measuresMarkerProp = instructFormCropSortGetVo.getMeasures()+":"+instructFormCropSortGetVo.getMarkerProp();
//            instructFormCropSortGetVo.setMeasuresMarkerProp(measuresMarkerProp);
//            instructFormCropSortGetVo.setSort_cellConfig(RowSpanVo.builder().rowSpan(1).build());
//        });

        return InstructFormCropSortTaskVo.builder().instructFormSortVO(instructFormSortVO).getVoList(getVoList).build();
    }

    @Override
    public void exportXls(HttpServletResponse response, InstructFormCropSortQueryDto queryInstructFormCropSortDto) {


        InstructForm instructForm = instructFormBiz.queryById(queryInstructFormCropSortDto.getInstructFormId());

        if (instructForm == null) {
            log.warn("工作指令单不存在");
            return;
        }
        if (queryInstructFormCropSortDto.getTrainNextStatus() != null && !queryInstructFormCropSortDto.getTrainNextStatus()) {
            queryInstructFormCropSortDto.setTrainNextStatus(null);
        }

        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(queryInstructFormCropSortDto);
        List<InstructFormCropSort> instructFormCropSorts = instructFormCropSortList.stream().sorted(Comparator.comparing(InstructFormCropSort::getSerialNumber)).toList();
        if (CollUtil.isEmpty(instructFormCropSortList)) {
            return;
        }

        List<InstructFormSortExportVo> instructFormSortExportVoList = new ArrayList<>();

        instructFormCropSorts.forEach(instructFormCropSort -> {

            String mark = String.valueOf(instructFormCropSort.getMarkerProp());
            String measure = instructFormCropSort.getMeasures();

            String mkm = measure + ":" + mark;

            instructFormSortExportVoList.add(InstructFormSortExportVo.builder()
                    .sort(instructFormCropSort.getSort())
                    .markerPropMeasure(mkm)
                    .serialNumber(instructFormCropSort.getSerialNumber())
                    .colour(instructFormCropSort.getColour())
                    .measures(instructFormCropSort.getMeasures())
                    .quality(instructFormCropSort.getQuality())
                    .build());
        });
        //sheet2需要导出的内容
        List<List<String>> tableHeader = new ArrayList<>();
        List<List<Object>> tableBody = new ArrayList<>();
        InstructSettingSort instructSettingSort = settingSortBiz.queryByModel(InstructSettingSortQueryDto.builder()
                .instructFormId(queryInstructFormCropSortDto.getInstructFormId()).build());
        if (instructSettingSort != null) {
            List<InstructSettingOrder> settingOrderList = settingOrderBiz.queryList(InstructSettingOrderQueryDto.builder()
                    .eqInstructSettingSortId(instructSettingSort.getId()).build());
            if (CollUtil.isNotEmpty(settingOrderList)) {
                //获取对应的尺码
                List<String> sortBeforeSize = settingOrderList.stream().map(InstructSettingOrder::getMeasures).distinct().toList();
                //通过尺码类型拿到对应的尺码表
                DataSizeQueryDto selectParam = DataSizeQueryDto.builder().nameList(sortBeforeSize).build();
                selectParam.setSortColumn("+sort");
                List<DataSizeViewDto> dataSize = dataSizeClient.querySizeList(selectParam);
                List<String> sizeHeader = new ArrayList<>();
                //第一次的表头
                if (CollUtil.isNotEmpty(dataSize)) {
                    sizeHeader.addAll(dataSize.stream().sorted(Comparator.comparing(DataSizeViewDto::getSort)).map(DataSizeViewDto::getName).distinct().toList());
                }
                //如果settingOrder里存在基础表里没有的尺码放最后
                List<String> notExistSizeList = sortBeforeSize.stream().filter(i -> CollUtil.isNotEmpty(sizeHeader) && !sizeHeader.contains(i)).toList();
                if (CollUtil.isNotEmpty(notExistSizeList)) {
                    sizeHeader.addAll(notExistSizeList);
                }
                //确认表头
                tableHeader = initHeader(sizeHeader);
                //写入数据
                initTableBody(settingOrderList, sizeHeader, tableBody);
            }
        }


        try {

            String path = getPath("/xls");
            //将Excel写到服务器本地
            String fileNamea = (path + "/instructForm.xls").toString();
            String fileName = "instructFormNext.xls";
            fileName = new String(fileName.getBytes("gbk"), "iso8859-1");
            //sheet1
            ExcelWriter excelWriter = EasyExcel.write(fileNamea).build();
            WriteSheet mainSheet = EasyExcel.writerSheet(0, "工作指令单顺序号")
                    .head(InstructFormSortExportVo.class).build();
            //sheet2
            WriteSheet orderSheet = EasyExcel.writerSheet(1, "订单信息")
                    .head(tableHeader).build();

            excelWriter.write(instructFormSortExportVoList, mainSheet);
            excelWriter.write(tableBody, orderSheet);
            excelWriter.finish();
            // 下载本地文件
            // 读到流中
            InputStream inStream = new FileInputStream(fileNamea);
            // 文件的存放路径
            // 设置输出的格式
            response.reset();
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.addHeader("Content-Disposition", "attachment; filename=" + fileName);
            // 循环取出流中的数据
            byte[] b = new byte[100];
            int len;

            while ((len = inStream.read(b)) > 0) {
                response.getOutputStream().write(b, 0, len);
            }
            inStream.close();
        } catch (
                Exception e) {
            log.error("工作指令单顺序号导出失败:", e);
            throw new ServiceException("工作指令单顺序号导出失败");
        }

    }

    /**
     * 组装导出表格
     *
     * @param settingOrderList 设置订单列表
     * @param sizeHeader       大小标题
     * @param tableBody        桌体
     */
    private  void initTableBody(List<InstructSettingOrder> settingOrderList, List<String> sizeHeader, List<List<Object>> tableBody) {
        settingOrderList.stream().collect(Collectors.groupingBy(InstructSettingOrder::getArticleNo)).forEach((articleNo, articleNoList)->{
            //订单信息
            List<Object> dataRow = new ArrayList<>();
            dataRow.add(articleNo);
            dataRow.add("订单数量");
            for (String size : sizeHeader) {
                InstructSettingOrder tmpOrder = articleNoList.stream().filter(i -> Objects.equals(i.getMeasures(), size)).findFirst().orElse(null);
                if (tmpOrder != null) {
                    dataRow.add(tmpOrder.getOrderNum());
                }else {
                    dataRow.add(0);
                }
            }
            dataRow.add(articleNoList.stream().filter(i->i.getOrderNum() != null).mapToInt(InstructSettingOrder::getOrderNum).sum());
            tableBody.add(dataRow);
            //加裁数量
            dataRow = new ArrayList<>();
            dataRow.add(articleNo);
            dataRow.add("加裁数量");
            for (String size : sizeHeader) {
                InstructSettingOrder tmpOrder = articleNoList.stream().filter(i -> Objects.equals(i.getMeasures(), size)).findFirst().orElse(null);
                if (tmpOrder != null) {
                    dataRow.add(tmpOrder.getCutNum());
                }else {
                    dataRow.add(0);
                }
            }
            dataRow.add(articleNoList.stream().filter(i->i.getCutNum() != null).mapToInt(InstructSettingOrder::getCutNum).sum());
            tableBody.add(dataRow);
            //培训样数量
            dataRow = new ArrayList<>();
            dataRow.add(articleNo);
            dataRow.add("培训样数量");
            for (String size : sizeHeader) {
                InstructSettingOrder tmpOrder = articleNoList.stream().filter(i -> Objects.equals(i.getMeasures(), size)).findFirst().orElse(null);
                if (tmpOrder != null) {
                    dataRow.add(tmpOrder.getTrainNum());
                }else {
                    dataRow.add(0);
                }
            }
            dataRow.add(articleNoList.stream().filter(i->i.getTrainNum() != null).mapToInt(InstructSettingOrder::getTrainNum).sum());
            tableBody.add(dataRow);
            //合计数量
            dataRow = new ArrayList<>();
            dataRow.add(articleNo);
            dataRow.add("合计数量");
            for (String size : sizeHeader) {
                InstructSettingOrder tmpOrder = articleNoList.stream().filter(i -> Objects.equals(i.getMeasures(), size)).findFirst().orElse(null);
                if (tmpOrder != null) {
                    dataRow.add(tmpOrder.getSumNum());
                }else {
                    dataRow.add(0);
                }
            }
            dataRow.add(articleNoList.stream().filter(i->i.getSumNum() != null).mapToInt(InstructSettingOrder::getSumNum).sum());
            tableBody.add(dataRow);
        });
    }


    /**
     * 初始化导出表头
     *
     * @param sizeHeadList 设置订单列表
     * @return {@link List }<{@link List }<{@link String }>>
     */
    private List<List<String>> initHeader(List<String> sizeHeadList) {
        List<List<String>> headerList = new ArrayList<>();
        if (CollUtil.isNotEmpty(sizeHeadList)) {

            //货号
            List<String> firstHeaderList = new ArrayList<>();
            firstHeaderList.add("货号");
            headerList.add(firstHeaderList);

            //尺码
            firstHeaderList = new ArrayList<>();
            firstHeaderList.add("尺码");
            headerList.add(firstHeaderList);

            //具体尺码
            for (String size : sizeHeadList) {
                firstHeaderList = new ArrayList<>();
                firstHeaderList.add(size);
                headerList.add(firstHeaderList);
            }

            //尺码
            firstHeaderList = new ArrayList<>();
            firstHeaderList.add("合计");
            headerList.add(firstHeaderList);
        }
        return headerList;
    }

    /**
     * 编辑顺序号-数量
     *
     * @param sortModifyDto
     */
    @Override
    public Boolean editSortNum(InstructFormCropSortModifyDto sortModifyDto) {

        //编辑顺序号-仅能编辑顺序号
        InstructFormCropSort formCropSort = instructFormCropSortBiz.queryById(sortModifyDto.getId());
        if (sortModifyDto.getSerialNumber() != null && !sortModifyDto.getSerialNumber().equals(formCropSort.getSerialNumber())) {

            if (formCropSort.getTrainNextStatus()) {
                throw new ServiceException("培训样不可更改顺序号");
            }

            Boolean updateSerialNumber = instructFormCropSortBiz.update(InstructFormCropSortModifyDto.builder().id(sortModifyDto.getId()).serialNumber(sortModifyDto.getSerialNumber()).build());


            //更新顺序号-顺序号顺延
            InstructFormCropSortQueryDto sortQueryDto = InstructFormCropSortQueryDto.builder().instructFormId(formCropSort.getInstructFormId()).build();
            sortQueryDto.setSortColumn("+serialNumber,+id");
            List<InstructFormCropSort> instructFormCropSorts = instructFormCropSortBiz.queryList(sortQueryDto);

            InstructSettingSort instructSettingSort = settingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().instructFormId(formCropSort.getInstructFormId()).build());

            AtomicInteger count = new AtomicInteger(1);
            if (instructSettingSort.getMaxNumber() != null) {
                count.set(instructSettingSort.getMaxNumber() + 1);
            }

            List<InstructFormCropSort> sortList = instructFormCropSorts.stream()
                    .collect(Collectors.groupingBy(InstructFormCropSort::getSerialNumber))
                    .entrySet()
                    .stream()
                    .sorted(Map.Entry.comparingByKey())
                    .map(m -> {
                        List<InstructFormCropSort> formCropSorts = m.getValue();
                        int andIncrement = count.getAndIncrement();
                        formCropSorts.forEach(f -> f.setSerialNumber(andIncrement));
                        return m;
                    })
                    .flatMap(m -> m.getValue().stream())
                    .toList();
            instructFormCropSortBiz.updateBatchByIds(sortList);

            return updateSerialNumber;
        }

        InstructFormCropSort instructFormCropSort = instructFormCropSortBiz.queryById(sortModifyDto.getId());
        //校验工作指令单是否被裁剪任务使用，否则不支持修改

        InstructForm instructForm = instructFormBiz.queryById(instructFormCropSort.getInstructFormId());
        if (ObjUtil.isEmpty(instructForm)) {
            throw new ServiceException("工作指令单不存在");
        }
        if (UsedStatus.USED.getValue().equals(instructForm.getUsed())) {
            throw new ServiceException("工作指令单已被使用");
        }


        if (sortModifyDto.getQuality() <= 0) {
            throw new ServiceException("修改数量必须大于0");
        }
        if (instructFormCropSort.getHistoryStandardQuality() == null || instructFormCropSort.getHistoryStandardQuality() == 0) {
            if (sortModifyDto.getQuality() > instructFormCropSort.getQuality()) {
                throw new ServiceException("修改数量必须小于原数量，请重新输入");
            }
            //没有标准历史数量可以更新进去
            sortModifyDto.setHistoryStandardQuality(instructFormCropSort.getQuality());
        } else {
            if (sortModifyDto.getQuality() > instructFormCropSort.getHistoryStandardQuality()) {
                throw new ServiceException("修改数量必须小于原历史数量，请重新输入");
            }
        }

        Boolean editSortNumFlg = instructFormCropSortBiz.update(sortModifyDto);
        if (editSortNumFlg) {
            //更新裁剪计划中的顺序数据
            message(instructFormCropSort.getModelId(), instructFormCropSort.getInstructFormId());
        }

        return editSortNumFlg;
    }

    /**
     * 检查编辑排序编号
     *
     * @param sortModifyDto 排序修改数据
     * @return {@link String }
     */
    @Override
    public String checkEditSortNum(InstructFormCropSortModifyDto sortModifyDto) {
        InstructFormCropSort formCropSort = instructFormCropSortBiz.queryById(sortModifyDto.getId());
        if (sortModifyDto.getSerialNumber() != null && !sortModifyDto.getSerialNumber().equals(formCropSort.getSerialNumber())) {
            if (formCropSort.getTrainNextStatus()) {
                throw new ServiceException("培训样不可更改顺序号");
            }

            List<InstructFormCropSort> modifyList = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder()
                    .eqInstructFormId(formCropSort.getInstructFormId()).serialNumber(sortModifyDto.getSerialNumber()).build());
            if (CollUtil.isNotEmpty(modifyList)) {
                String message = "";
                for (InstructFormCropSort instructFormCropSort : modifyList) {
                    if (!ObjectUtil.equal(formCropSort.getMeasures(), instructFormCropSort.getMeasures())) {
                        throw new CheckedException("修改的顺序号的记录和当前记录的尺码不同，不能合并");
                    }
                    if (!ObjectUtil.equal(formCropSort.getMarkerProp(), instructFormCropSort.getMarkerProp())) {
                        message = "修改的顺序号属于不同的唛架，可能影响车间拉布裁剪，是否继续合并";
                    }
                }
                return message;
            }
        }
        return "";
    }

    /**
     * 双周计划导出顺序号
     *
     * @param response
     * @param cropSortQueryDto
     */
    @Override
    public void biweePlanExportXls(HttpServletResponse response, InstructFormCropSortQueryDto cropSortQueryDto) {


        InstructForm instructForm = instructFormBiz.queryById(cropSortQueryDto.getInstructFormId());

        if (instructForm == null) {
            log.warn("工作指令单不存在");
            return;
        }

        Model model = modelBiz.queryById(instructForm.getStyleId());

        cropSortQueryDto.setSortColumn("+serialNumber");
        cropSortQueryDto.setPlanStatus(BiweeklyPlanStatus.WAIT_SCHEDULING.getCode());
        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(cropSortQueryDto);

        if (CollectionUtil.isEmpty(instructFormCropSortList)) {
            log.warn("顺序号为空");
            return;
        }

        //拷贝数据
        List<InstructFormSortBiweeklyExportVo> sortBiweeklyExportVos = BeanUtil.copyToList(instructFormCropSortList, InstructFormSortBiweeklyExportVo.class);
        sortBiweeklyExportVos.forEach(f -> f.setSortNum(f.getSerialNumber()));


        //获取表头
        List<ExcelExportEntity> headList = new ArrayList<>();
        headList.add(new ExcelExportEntity("款号", "modelCode"));
        headList.add(new ExcelExportEntity("货号", "articleNo"));
//        headList.add(new ExcelExportEntity("顺序号", "serialNumber"));
        headList.add(new ExcelExportEntity("序号", "serialNumber"));
        headList.add(new ExcelExportEntity("颜色", "colour"));
        headList.add(new ExcelExportEntity("尺码", "measures"));
        headList.add(new ExcelExportEntity("件数", "quality"));
        headList.add(new ExcelExportEntity("烫画部位裁出时间", "thDateTime"));
        headList.add(new ExcelExportEntity("印绣花片回厂时间", "yxhDateTime"));
//        headList.add(new ExcelExportEntity("顺序号Id勿动", "id"));

        //处理集合数据
        //先填充对应的尺码类型

        List<Map<String, Object>> datas = sortBiweeklyExportVos.stream().map(m -> {
            Map<String, Object> map = new HashMap<>();
            map.put("modelCode", model.getModelCode());
            map.put("articleNo", m.getArticleNo());
            map.put("serialNumber", m.getSerialNumber());
//            map.put("sortNum", m.getSortNum());
            map.put("colour", m.getColour());
            map.put("measures", m.getMeasures());
            map.put("quality", m.getQuality());
            map.put("thDateTime", "");
            map.put("yxhDateTime", "");
//            map.put("id", m.getId());
            return map;
        }).collect(Collectors.toList());


        try {
//            ExportParams exportParams = new ExportParams(model.getModelCode()+"款印花裁片裁剪计划安排表（限印绣花部位，裁剪配套按日、周计划）", "顺序号导出");
            ExportParams exportParams = new ExportParams(model.getModelCode() + "生产顺序排定表", "顺序号导出");

            Workbook workbook = ExcelExportUtil.exportExcel(exportParams, headList, datas);
            // 设置响应头
//            String fileName = model.getModelCode() + "_款印花裁片裁剪计划安排表" + System.currentTimeMillis() + ".xls";
            String fileName = model.getModelCode() + "_生产顺序排定表" + System.currentTimeMillis() + ".xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "utf-8"));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            String message = e.getMessage();
            try {
                response.setHeader("Content-type", "text/html;charset=UTF-8");
                response.setCharacterEncoding("UTF-8");
                PrintWriter pw = response.getWriter();
                pw.write("导出文件异常！");
            } catch (IOException ex) {
            }

        }


/*
        try {

            ExportParams exportParams = new ExportParams(model.getModelCode()+"款印花裁片裁剪计划安排表（限印绣花部位，裁剪配套按日、周计划）", "销售订单导出");
            EasyPoiExcelUtil.exportExcel(sortBiweeklyExportVos, InstructFormSortBiweeklyExportVo.class,model.getModelCode()+"_款印花裁片裁剪计划安排表", exportParams, response);

        }catch (IOException e){
            throw new ServiceException("导出失败");
        }




        try {

            String path = getPath("/xls");
            //将Excel写到服务器本地
            String fileNamea = (path + "/instructForm.xls").toString();
            String fileName = "instructFormNext.xls";
            fileName = new String(fileName.getBytes("gbk"), "iso8859-1");
            ExcelWriter excelWriter = EasyExcel.write(fileNamea).build();
            WriteSheet mainSheet = EasyExcel.writerSheet(0, "工作指令单双周计划顺序号").head(InstructFormSortBiweeklyExportVo.class).build();
            excelWriter.write(sortBiweeklyExportVos, mainSheet);
            excelWriter.finish();
            // 下载本地文件
            // 读到流中
            InputStream inStream = new FileInputStream(fileNamea);
            // 文件的存放路径
            // 设置输出的格式
            response.reset();
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.addHeader("Content-Disposition", "attachment; filename=" + fileName);
            // 循环取出流中的数据
            byte[] b = new byte[100];
            int len;

            while ((len = inStream.read(b)) > 0) {
                response.getOutputStream().write(b, 0, len);
            }
            inStream.close();
        } catch (Exception e) {
            log.error("工作指令单顺序号导出失败:", e);
            throw new ServiceException("工作指令单顺序号导出失败");
        }*/

    }

    /**
     * 双周计划导入顺序号
     *
     * @param file
     * @return
     */
    @Override
    public RestResult<List<EasyPoiInstructFormSortBiweeklyExportVo>> biweePlanImportSort(MultipartFile file, String productInstructFormId) {


        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }

        ImportParams params = new ImportParams();

        params.setTitleRows(1);
        params.setHeadRows(1);

        List<EasyPoiInstructFormSortBiweeklyExportVo> importList = new ArrayList<>();
        try {
            importList = ExcelImportUtil.importExcel(file.getInputStream(), EasyPoiInstructFormSortBiweeklyExportVo.class, params);

        } catch (Exception e) {
            log.error("款式导入失败：" + e.getMessage());
            return RestResult.fail("导入Excel出错");
        }

        if (CollUtil.isEmpty(importList)) {
            return RestResult.success();
        }

        InstructForm instructForm = instructFormBiz.queryById(productInstructFormId);
        if (ObjectUtil.isEmpty(instructForm)) {
            throw new ServiceException("查询不到工作指令单数据");
        }
        Model model = modelBiz.queryById(instructForm.getStyleId());


        //顺序号列表
        List<Integer> serialNumberList = importList.stream().map(EasyPoiInstructFormSortBiweeklyExportVo::getSerialNumber).toList();


        List<InstructFormCropSort> instructFormCropSorts = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().instructFormId(productInstructFormId).serialNumberList(serialNumberList).planStatus(BiweeklyPlanStatus.WAIT_SCHEDULING.getCode()).build());
        if (CollUtil.isEmpty(instructFormCropSorts)) {
            throw new ServiceException("导入数据查不到待排数据");
        }
        Map<Integer, List<InstructFormCropSort>> serialNumberCropSortMap = instructFormCropSorts.stream().collect(Collectors.groupingBy(InstructFormCropSort::getSerialNumber));


        int sortNum = 1;
        List<EasyPoiInstructFormSortBiweeklyExportVo> formSortBiweeklyExportVos = new ArrayList<>();
        List<InstructFormCropSort> sortList = new ArrayList<>();
        for (EasyPoiInstructFormSortBiweeklyExportVo biweeklyExportVo : importList) {

            //校验
            if (biweeklyExportVo.getSerialNumber() == null
                    || StrUtil.isBlank(biweeklyExportVo.getColour())
                    || StrUtil.isBlank(biweeklyExportVo.getMeasures())
                    || biweeklyExportVo.getQuality() == null) {
                throw new ServiceException("数据不可有空");
            }

            //顺序号会更改，所以有相同的
            List<InstructFormCropSort> instructFormCropSortList = serialNumberCropSortMap.get(biweeklyExportVo.getSerialNumber());
            if (CollUtil.isNotEmpty(instructFormCropSortList)) {
                //遍历顺序号数据
                for (InstructFormCropSort instructFormCropSort : instructFormCropSortList) {
                    //如果尺码相同，则设置数序号id,只需要循取一条就行，匹配到了符合条件的，则删除当前顺序号里面符合条件的数据，进行下一轮处理，防止数据重复
                    if (instructFormCropSort.getMeasures().equals(biweeklyExportVo.getMeasures())) {
                        BeanUtil.copyProperties(instructFormCropSort, biweeklyExportVo);
                        biweeklyExportVo.setModelCode(model.getModelCode());
                        biweeklyExportVo.setBiweeklyPlanSortNum(sortNum);
                        biweeklyExportVo.setNumber(instructFormCropSort.getQuality());
                        formSortBiweeklyExportVos.add(biweeklyExportVo);
                        //更新导入顺序排序
                        sortList.add(InstructFormCropSort.builder().id(instructFormCropSort.getId()).biweeklyPlanSortNum(sortNum).build());
                        break;
                    }
                }
                instructFormCropSortList.remove(instructFormCropSortList.get(0));

                if (CollUtil.isEmpty(instructFormCropSortList)) {
                    serialNumberCropSortMap.remove(biweeklyExportVo.getSerialNumber());
                }
            }
//            if (ObjectUtil.isNotEmpty(instructFormCropSort)){
//
//                BeanUtil.copyProperties(instructFormCropSort,biweeklyExportVo);
//                biweeklyExportVo.setModelCode(model.getModelCode());
//                biweeklyExportVo.setBiweeklyPlanSortNum(sortNum);
//                biweeklyExportVo.setNumber(instructFormCropSort.getQuality());
//                formSortBiweeklyExportVos.add(biweeklyExportVo);
//
//                //更新导入顺序排序
//                sortList.add(InstructFormCropSort.builder().id(instructFormCropSort.getId()).biweeklyPlanSortNum(sortNum).build());
//            }

            sortNum++;
        }

        //更新导入排序
        instructFormCropSortBiz.updateBatchById(sortList);

        return RestResult.success(formSortBiweeklyExportVos);

    }


    /**
     * 根据条件查询顺序号列表
     *
     * @param objectNode
     * @return
     */
    @Override
    public Object querySerialNumberList(ObjectNode objectNode) {
        // 检查必要参数
        String modelCode = objectNode.has("modelCode") ? objectNode.get("modelCode").asText() : null;
        String modelId = objectNode.has("modelId") ? objectNode.get("modelId").asText() : null;

        if (StrUtil.isBlank(modelCode) && StrUtil.isBlank(modelId)) {
            throw new ServiceException("款号必填");
        }

        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().id(modelId).eqModelCode(modelCode).build());
        if (CollUtil.isEmpty(models)) {
            return null;
        }

        List<String> modelIdList = models.stream().map(Model::getId).toList();

        List<InstructFormCropSort> cropSorts = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(cropSorts)) {
            return null;
        }

        return cropSorts.stream().map(InstructFormCropSort::getSerialNumber).distinct().sorted().map(m -> {
            ObjectNode node = JsonUtils.createJson();
            node.put("name", m);
            node.put("code", m);
            return node;
        }).toList();
    }

    /**
     * 查询尺码列表
     *
     * @param objectNode 对象节点
     * @return {@link Object }
     */
    @Override
    public Object queryMeasureList(ObjectNode objectNode) {
        String modelCode = objectNode.has("modelCode") ? objectNode.get("modelCode").asText() : null;
        String modelId = objectNode.has("modelId") ? objectNode.get("modelId").asText() : null;

        if (StrUtil.isBlank(modelCode) && StrUtil.isBlank(modelId)) {
            throw new ServiceException("款号必填");
        }

        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().id(modelId).eqModelCode(modelCode).build());
        if (CollUtil.isEmpty(models)) {
            return null;
        }

        List<String> modelIdList = models.stream().map(Model::getId).toList();

        List<InstructFormCropSort> cropSorts = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(cropSorts)) {
            return null;
        }

        return cropSorts.stream().map(InstructFormCropSort::getMeasures).distinct().sorted().map(m -> {
            ObjectNode node = JsonUtils.createJson();
            node.put("name", m);
            node.put("code", m);
            return node;
        }).toList();
    }

    /**
     * @param idList
     * @return
     */
    @Override
    public Boolean biweePlanToppingSort(List<String> idList) {

        InstructFormCropSort formCropSort = instructFormCropSortBiz.queryById(idList.get(0));
        if (formCropSort == null) {
            throw new ServiceException("数据不存在");
        }

        InstructFormCropSortQueryDto cropSortQueryDto = InstructFormCropSortQueryDto.builder().instructFormId(formCropSort.getInstructFormId()).planStatus(BiweeklyPlanStatus.WAIT_SCHEDULING.getCode()).build();
        cropSortQueryDto.setSortColumn("+serialNumber");
        List<InstructFormCropSort> formCropSorts = instructFormCropSortBiz.queryList(cropSortQueryDto);
        if (CollUtil.isEmpty(formCropSorts)) {
            throw new ServiceException("没有待排的顺序号");
        }
        List<String> filterFormCropSortIdList = formCropSorts.stream().map(InstructFormCropSort::getId).filter(idList::contains).toList();
        if (idList.size() != filterFormCropSortIdList.size()) {
            throw new ServiceException("选择置顶的顺序号存在已被排产的");
        }

        //排序(顺序号默认初始双周的顺序是0，如果双周计划没有导入排序，则这些数据不会变更，或者导入部分则排序部分数据)
        List<InstructFormCropSort> sortViewDtos = formCropSorts.stream().filter(f -> f.getBiweeklyPlanSortNum() == 0).toList();
        List<InstructFormCropSort> formCropSortViewDtos = formCropSorts.stream().filter(f -> f.getBiweeklyPlanSortNum() > 0).sorted(Comparator.comparing(InstructFormCropSort::getBiweeklyPlanSortNum)).collect(Collectors.toList());
        //未排序的往后面放
        List<InstructFormCropSort> viewDtos = new ArrayList<>(formCropSorts.size());
        if (CollUtil.isNotEmpty(formCropSortViewDtos)) {
            viewDtos.addAll(formCropSortViewDtos);
        }
        if (CollUtil.isNotEmpty(sortViewDtos)) {
            viewDtos.addAll(sortViewDtos);
        }


        //将所有的顺序号id放入集合
        List<String> filterIdList = viewDtos.stream().map(InstructFormCropSort::getId).filter(id -> !idList.contains(id)).toList();
        if (CollUtil.isNotEmpty(filterIdList)) {
            idList.addAll(filterIdList);
        }

        //判断是否之前进行双周计划顺序号导入排序，如果没有则重新生成序号
        int biweeklyPlanSortNum = 0;
        boolean newNumBoolean = false;
        if (viewDtos.get(0).getBiweeklyPlanSortNum() == null || viewDtos.get(0).getBiweeklyPlanSortNum() == 0) {
            newNumBoolean = true;
        }

        //遍历需要的顺序号
        List<InstructFormCropSort> instructFormCropSorts = new ArrayList<>(idList.size());
        for (int i = 0; i < idList.size(); i++) {
            //如果顺序号为空，则重新赋值序号
            if (newNumBoolean) {
                biweeklyPlanSortNum++;
                InstructFormCropSort updateEntity = InstructFormCropSort.builder().id(idList.get(i)).biweeklyPlanSortNum(biweeklyPlanSortNum).build();
                instructFormCropSorts.add(updateEntity);
            } else {
                InstructFormCropSort cropSort = viewDtos.get(i);
                InstructFormCropSort updateEntity = InstructFormCropSort.builder().id(idList.get(i)).biweeklyPlanSortNum(cropSort.getBiweeklyPlanSortNum()).build();
                instructFormCropSorts.add(updateEntity);
            }
        }

        return instructFormCropSortBiz.updateBatchById(instructFormCropSorts);
    }

    /**
     * 拖拽排序
     *
     * @param idList
     * @return
     */
    @Override
    public Boolean biweePlanDragSort(List<String> idList) {
        InstructFormCropSort formCropSort = instructFormCropSortBiz.queryById(idList.get(0));
        if (formCropSort == null) {
            throw new ServiceException("数据不存在");
        }
        InstructFormCropSortQueryDto cropSortQueryDto = InstructFormCropSortQueryDto.builder().instructFormId(formCropSort.getInstructFormId()).idList(idList).build();
        cropSortQueryDto.setSortColumn("+serialNumber");
        List<InstructFormCropSort> formCropSorts = instructFormCropSortBiz.queryList(cropSortQueryDto);


        //排序(顺序号默认初始双周的顺序是0，如果双周计划没有导入排序，则这些数据不会变更，或者导入部分则排序部分数据)
        List<InstructFormCropSort> sortViewDtos = formCropSorts.stream().filter(f -> f.getBiweeklyPlanSortNum() == 0).toList();
        List<InstructFormCropSort> formCropSortViewDtos = formCropSorts.stream().filter(f -> f.getBiweeklyPlanSortNum() > 0).sorted(Comparator.comparing(InstructFormCropSort::getBiweeklyPlanSortNum)).collect(Collectors.toList());
        //未排序的往后面放
        List<InstructFormCropSort> viewDtos = new ArrayList<>(formCropSorts.size());
        if (CollUtil.isNotEmpty(formCropSortViewDtos)) {
            viewDtos.addAll(formCropSortViewDtos);
        }
        if (CollUtil.isNotEmpty(sortViewDtos)) {
            viewDtos.addAll(sortViewDtos);
        }


        //判断是否之前进行双周计划顺序号导入排序，如果没有则重新生成序号
        int biweeklyPlanSortNum = 0;
        boolean newNumBoolean = viewDtos.get(0).getBiweeklyPlanSortNum() == null || viewDtos.get(0).getBiweeklyPlanSortNum() == 0;

        //遍历需重新排序的顺序号
        List<InstructFormCropSort> instructFormCropSorts = new ArrayList<>(idList.size());
        for (int i = 0; i < idList.size(); i++) {
            //如果顺序号为空，则重新赋值序号
            if (newNumBoolean) {
                biweeklyPlanSortNum++;
                InstructFormCropSort updateEntity = InstructFormCropSort.builder().id(idList.get(i)).biweeklyPlanSortNum(biweeklyPlanSortNum).build();
                instructFormCropSorts.add(updateEntity);
            } else {
                InstructFormCropSort cropSort = viewDtos.get(i);
                InstructFormCropSort updateEntity = InstructFormCropSort.builder().id(idList.get(i)).biweeklyPlanSortNum(cropSort.getBiweeklyPlanSortNum()).build();
                instructFormCropSorts.add(updateEntity);
            }
        }

        return instructFormCropSortBiz.updateBatchById(instructFormCropSorts);
    }

    /**
     * 基础数据尺码查询
     *
     * @param queryDto 查询条件
     * @return
     */
    @Override
    public List<ObjectNode> dataSizeQuery(InstructFormCropSortQueryDto queryDto) {

        InstructForm instructForm = instructFormBiz.queryById(queryDto.getInstructFormId());
        if (ObjectUtil.isEmpty(instructForm)) {
            return null;
        }
        List<ModelSize> modelSizeList = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelId(instructForm.getStyleId()).build());
        if (CollUtil.isEmpty(modelSizeList)) {
            return null;
        }
        DataSizeQueryDto dataSizeQueryDto = DataSizeQueryDto.builder().idList(modelSizeList.stream().map(ModelSize::getDataSizeId).toList()).build();
        dataSizeQueryDto.setSortColumn("+sort");
        List<DataSizeViewDto> dataSizeViewDtoList = dataSizeClient.querySizeList(dataSizeQueryDto);
        if (CollUtil.isEmpty(dataSizeViewDtoList)) {
            return null;
        }
        return dataSizeViewDtoList.stream().map(dataSizeViewDto -> JsonUtils.createJson().put("id", dataSizeViewDto.getId()).put("dataSizeName", dataSizeViewDto.getName())).toList();
    }

    /**
     * 双周计划尺码排序
     *
     * @param param
     * @return
     */
    @Override
    public Boolean biweeSizePlanDragSort(String param) {

        JSONObject object = JSONObject.parseObject(param);
        boolean instructFormIdHas = object.containsKey("instructFormId");
        boolean dataSizeIdListHas = object.containsKey("dataSizeNameList");
        if (!instructFormIdHas || !dataSizeIdListHas) {
            throw new ServiceException("工作指令单instructFormId和尺码dataSizeNameList未传");
        }
        //查询顺序号
        InstructFormCropSortQueryDto cropSortQueryDto = InstructFormCropSortQueryDto.builder().instructFormId(object.getString("instructFormId")).build();
        cropSortQueryDto.setSortColumn("+biweeklyPlanSortNum,+serialNumber");
        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(cropSortQueryDto);
        if (CollUtil.isEmpty(instructFormCropSortList)) {
            throw new ServiceException("查询不到顺序号");
        }

        //查询尺码
        List<ModelSize> modelSizeList = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelId(instructFormCropSortList.get(0).getModelId()).build());
        if (CollUtil.isEmpty(modelSizeList)) {
            throw new ServiceException("查询不到货号");
        }
        //这里不用 A\B 匹配，因为款式尺码下面尺码是唯一的，如果出现多个就是有问题的需要排查
        Map<String, ModelSize> modelSizeMap = modelSizeList.stream().collect(Collectors.toMap(ModelSize::getDataSizeName, Function.identity()));
        Map<String, Map<String, List<InstructFormCropSort>>> articleNoAndMeasuresGroup = instructFormCropSortList.stream().collect(Collectors.groupingBy(InstructFormCropSort::getArticleNo, Collectors.groupingBy(InstructFormCropSort::getMeasures, Collectors.toList())));

        AtomicInteger measuresSort = new AtomicInteger(1);
        AtomicInteger biweeklySort = new AtomicInteger(1);
        List<String> dataSizeNameList = object.getJSONArray("dataSizeNameList").toJavaList(String.class);

        //双周计划进行重新排序
        articleNoAndMeasuresGroup.forEach((articleNo, measuresGroup) -> dataSizeNameList.forEach(dataSizeName -> {
            List<InstructFormCropSort> formCropSorts = measuresGroup.get(dataSizeName);
            if (formCropSorts != null) {
                formCropSorts.forEach(formCropSort -> formCropSort.setBiweeklyPlanSortNum(biweeklySort.getAndIncrement()));
            }
        }));
        //尺码排序重新排序
        dataSizeNameList.forEach(dataSizeName -> {

            ModelSize modelSize = modelSizeMap.get(dataSizeName);
            if (modelSize != null) {
                modelSize.setBiweeklySort(measuresSort.getAndIncrement());
            }
        });

        //更新
        boolean updateFlag1 = modelSizeBiz.updateBatchById(modelSizeList);
        boolean updateFlag2 = instructFormCropSortBiz.updateBatchById(instructFormCropSortList);

        return updateFlag1 && updateFlag2;
    }

    /**
     * 款式颜色货号查询
     *
     * @param queryDto
     * @return
     */
    @Override
    public List<ObjectNode> modelColorQuery(InstructFormCropSortQueryDto queryDto) {

        InstructForm instructForm = instructFormBiz.queryById(queryDto.getInstructFormId());
        if (ObjectUtil.isEmpty(instructForm)) {
            return null;
        }

        ModelColourGroupQueryDto groupQueryDto = ModelColourGroupQueryDto.builder().build();
        groupQueryDto.setModelId(instructForm.getStyleId());
        groupQueryDto.setSortColumn("+biweeklySort,+sort");
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(groupQueryDto);
        if (CollUtil.isEmpty(modelColourGroups)) {
            return null;
        }
        return modelColourGroups.stream().map(modelColourGroup -> JsonUtils.createJson().put("id", modelColourGroup.getId()).put("articleNo", modelColourGroup.getColourArticleNo()).put("colourDetails", modelColourGroup.getColourDetails())).toList();
    }

    /**
     * 颜色货号排序
     *
     * @param param
     * @return
     */
    @Override
    public Boolean biweeColorPlanDragSort(String param) {

        //校验
        JSONObject object = JSONObject.parseObject(param);
        boolean instructFormIdHas = object.containsKey("instructFormId");
        boolean dataSizeIdListHas = object.containsKey("articleNoList");
        if (!instructFormIdHas || !dataSizeIdListHas) {
            throw new ServiceException("工作指令单instructFormId和尺码articleNoList未传");
        }
        //查询顺序号
        InstructFormCropSortQueryDto cropSortQueryDto = InstructFormCropSortQueryDto.builder().instructFormId(object.getString("instructFormId")).build();
        cropSortQueryDto.setSortColumn("+biweeklyPlanSortNum,+serialNumber");
        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(cropSortQueryDto);
        if (CollUtil.isEmpty(instructFormCropSortList)) {
            throw new ServiceException("查询不到顺序号");
        }
        //查询货号
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(instructFormCropSortList.get(0).getModelId()).build());
        if (CollUtil.isEmpty(modelColourGroups)) {
            throw new ServiceException("查询不到货号");
        }
        //这里不用 A\B 匹配，因为款式货号下面尺码是唯一的，如果出现多个就是有问题的需要排查
        Map<String, ModelColourGroup> modelColourGroupMap = modelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, Function.identity()));
        Map<String, List<InstructFormCropSort>> sortGroup = instructFormCropSortList.stream().collect(Collectors.groupingBy(InstructFormCropSort::getArticleNo));

        //将导入顺序号重新设置
        AtomicInteger sort = new AtomicInteger(1);
        AtomicInteger biweeklySort = new AtomicInteger(1);
        //获取货号并转换
        List<String> articleNoList = object.getJSONArray("articleNoList").toJavaList(String.class);
        articleNoList.forEach(articleNo -> {
            //顺序号
            List<InstructFormCropSort> instructFormCrops = sortGroup.get(articleNo);
            if (instructFormCrops != null) {
                instructFormCrops.forEach(instructFormCrop -> instructFormCrop.setBiweeklyPlanSortNum(sort.getAndIncrement()));
            }

            //货号顺序号
            ModelColourGroup modelColourGroup = modelColourGroupMap.get(articleNo);
            if (modelColourGroup != null) {
                modelColourGroup.setBiweeklySort(biweeklySort.getAndIncrement());
            }

        });


        //更新
        boolean updateFlag1 = modelColourGroupBiz.updateBatchById(modelColourGroups);
        boolean updateFlag2 = instructFormCropSortBiz.updateBatchById(instructFormCropSortList);

        return updateFlag1 && updateFlag2;
    }

    /**
     * 查询-双周多选顺序号指定排序
     *
     * @param param
     * @return
     */
    @Override
    public List<InstructFormCropSortViewDto> biweeQueryAppointSort(String param) {
        JSONObject object = JSONObject.parseObject(param);
        boolean instructFormIdHas = object.containsKey("instructFormId");
        boolean idListHas = object.containsKey("idList");
        if (!instructFormIdHas || !idListHas) {
            throw new ServiceException("工作指令单instructFormId和顺序号主键idList未传");
        }
        //顺序号主键id
        List<String> idList = object.getJSONArray("idList").toJavaList(String.class);

        //查询顺序号
        InstructFormCropSortQueryDto cropSortQueryDto = InstructFormCropSortQueryDto.builder().instructFormId(object.getString("instructFormId")).build();
        cropSortQueryDto.setPlanStatus(BiweeklyPlanStatus.WAIT_SCHEDULING.getCode());
        cropSortQueryDto.setSortColumn("+biweeklyPlanSortNum,+serialNumber");
        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(cropSortQueryDto);
        if (CollUtil.isEmpty(instructFormCropSortList)) {
            throw new ServiceException("查询不到顺序号");
        }
        List<InstructFormCropSort> formCropSorts = instructFormCropSortList.stream().filter(f -> !idList.contains(f.getId())).toList();

        return InstructFormCropSortMapper.INSTANCE.entityList2ViewDtoList(formCropSorts);
    }

    /**
     * 保存-双周顺序号指定排序
     *
     * @param param
     * @return
     */
    @Override
    public Boolean biweeSaveAppointSort(String param) {

        JSONObject object = JSONObject.parseObject(param);
        boolean instructFormIdHas = object.containsKey("instructFormId");
        boolean dataSizeIdListHas = object.containsKey("idList");
        boolean idHas = object.containsKey("id");
        if (!instructFormIdHas || !dataSizeIdListHas || !idHas) {
            throw new ServiceException("工作指令单instructFormId和顺序号主键idList和选择指定的id未传");
        }
        //选择的顺序号主键id
        List<String> idList = object.getJSONArray("idList").toJavaList(String.class);
        String id = object.getString("id");

        //查询顺序号
        InstructFormCropSortQueryDto cropSortQueryDto = InstructFormCropSortQueryDto.builder().instructFormId(object.getString("instructFormId")).build();
        cropSortQueryDto.setSortColumn("+biweeklyPlanSortNum,+serialNumber");
        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(cropSortQueryDto);
        if (CollUtil.isEmpty(instructFormCropSortList)) {
            throw new ServiceException("查询不到顺序号");
        }


        //过滤出数据
        List<String> updateIdList = instructFormCropSortList.stream().map(InstructFormCropSort::getId).filter(fId -> !idList.contains(fId)).collect(Collectors.toList());
        //找出索引
        int indexOf = updateIdList.indexOf(id) + 1;
        //插入数据
        updateIdList.addAll(indexOf, idList);
        //重新更新顺序号数据
        AtomicInteger atomicInteger = new AtomicInteger(1);
        List<InstructFormCropSort> formCropSorts = updateIdList.stream().map(m -> InstructFormCropSort.builder().id(m).biweeklyPlanSortNum(atomicInteger.getAndIncrement()).build()).toList();

        return instructFormCropSortBiz.updateBatchById(formCropSorts);
    }

    /**
     * 设置生成培训样菲票
     *
     * @param param
     * @return
     */
    @Override
    public Boolean generateTrainPrint(String param) {

        JSONObject object = JSONObject.parseObject(param);
        boolean instructFormIdHas = object.containsKey("instructFormId");
        if (!instructFormIdHas) {
            throw new ServiceException("当前款工作指令单未生成");
        }

        InstructForm instructForm = instructFormBiz.queryById(object.getString("instructFormId"));
        if (ObjectUtil.isEmpty(instructForm)) {
            throw new ServiceException("当前指令单不存在");
        }
        //获取款式的信息
        Model model = modelBiz.queryById(instructForm.getStyleId());
        if (ObjectUtil.isEmpty(model)) {
            throw new CheckedException("当前指令单的款式数据异常，请查验");
        }
        //获取款式色域
        Map<String, ModelColourGroup> colorMap = getStringModelColourGroupMap(model);
        //获取款式的bom
        Map<String, List<ModelBomViewDto>> bomMap = getBomMap(model);
        //获取款式部位
        Map<String, List<ModelPart>> partMap = getPartMap(model);
        InstructFormCropSortQueryDto formCropSortQueryDto = InstructFormCropSortQueryDto.builder()
                .trainNextStatus(Boolean.TRUE).instructFormId(object.getString("instructFormId")).build();
        formCropSortQueryDto.setSortColumn("+serialNumber");
        List<InstructFormCropSort> formCropSorts = instructFormCropSortBiz.queryList(formCropSortQueryDto);
        if (CollUtil.isEmpty(formCropSorts)) {
            throw new ServiceException("当前指令单培训样顺序号不存在");
        }
        //校验是否重复生成
        List<InstructFormPrintViewDto> printList = instructFormPrintClient.queryList(InstructFormPrintQueryDto.builder()
                .modelCode(instructForm.getModelCode()).articleNoList(formCropSorts.stream()
                        .map(InstructFormCropSort::getArticleNo).distinct()
                        .collect(Collectors.toList()))
                .nextIdList(formCropSorts.stream().map(InstructFormCropSort::getSerialNumber)
                        .collect(Collectors.toList())).build());
        if (CollUtil.isNotEmpty(printList)) {
            throw new CheckedException("当前指令单培训样顺序号已生成手工打菲,不可重复生成");
        }
        //修改培训样的存储位置
        List<InstructFormPrintAddDto> batchPrintSaveList = new ArrayList<>();
        for (InstructFormCropSort formCropSort : formCropSorts) {
            InstructFormPrintAddDto tmpAdd = new InstructFormPrintAddDto();
            tmpAdd.setTenantId(formCropSort.getTenantId());
            tmpAdd.setInstructFormId(formCropSort.getInstructFormId());
            tmpAdd.setModelId(model.getId());
            tmpAdd.setModelCode(model.getModelCode());
            tmpAdd.setArticleNo(formCropSort.getArticleNo());
            if (CollUtil.isNotEmpty(colorMap) && colorMap.containsKey(formCropSort.getArticleNo())) {
                ModelColourGroup modelColourGroup = colorMap.get(formCropSort.getArticleNo());
                initColor(formCropSort, bomMap, modelColourGroup, tmpAdd);
                initPart(partMap, modelColourGroup, tmpAdd);
            }
            tmpAdd.setMeasures(formCropSort.getMeasures());
            tmpAdd.setNextId(formCropSort.getSerialNumber());
            tmpAdd.setNumber(formCropSort.getQuality());
            tmpAdd.setPrintType(CropPrintType.MIN.getValue());
            tmpAdd.setTrainFlag(BooleanEnum.YES.getIntCode());
            tmpAdd.setCropTimes(1);
            tmpAdd.setBedNumber(1);
            tmpAdd.setPackageNumber("1/1");
            tmpAdd.setPgNumber("1/1");
            tmpAdd.setSort(1);
            tmpAdd.setCode("1-" + formCropSort.getQuality());
            tmpAdd.setPrintMemo("培训样");
            batchPrintSaveList.add(tmpAdd);
        }


        return instructFormPrintClient.batchSave(batchPrintSaveList);
    }

    /**
     * 异步设置生成培训样菲票
     * @param param
     */
    @Async("asyncTaskExecutor")
    public void asyncGenerateTrainPrint(String param) {
        generateTrainPrint(param);
    }

    private static void initPart(Map<String, List<ModelPart>> partMap, ModelColourGroup modelColourGroup, InstructFormPrintAddDto tmpAdd) {
        if (CollUtil.isNotEmpty(partMap) && partMap.containsKey(modelColourGroup.getIndexPartCode())) {
            List<ModelPart> tmpPartList = partMap.get(modelColourGroup.getIndexPartCode());
            ModelPart modelPart = tmpPartList.stream().sorted(Comparator.comparing(BaseEntity::getCreateTime)).findFirst().orElse(null);
            if (modelPart != null) {
                tmpAdd.setModelPartCode(modelPart.getPartCode());
                tmpAdd.setPartCode(modelPart.getPartCode());
                tmpAdd.setModelPartName(modelPart.getPartName());
                tmpAdd.setModelPartId(modelPart.getId());
            }
        }
    }

    private static void initColor(InstructFormCropSort formCropSort, Map<String, List<ModelBomViewDto>> bomMap, ModelColourGroup modelColourGroup, InstructFormPrintAddDto tmpAdd) {
        if (CollUtil.isNotEmpty(bomMap) && bomMap.containsKey(formCropSort.getArticleNo())) {
            List<ModelBomViewDto> tmpBomList = bomMap.get(formCropSort.getArticleNo());
            ModelBomViewDto tmpBom = tmpBomList.stream().filter(i -> i.getPartCode().equals(modelColourGroup.getIndexPartCode())).findFirst().orElse(null);
            if (tmpBom != null) {
                tmpAdd.setColor(tmpBom.getColourDetails());
                tmpAdd.setItemColour(tmpBom.getItemColour());
            }
        }
    }

    private Map<String, List<ModelPart>> getPartMap(Model model) {
        List<ModelPart> modelParts = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(model.getId()).build());
        Map<String, List<ModelPart>> partMap = null;
        if (CollUtil.isNotEmpty(modelParts)) {
            partMap = modelParts.stream().collect(Collectors.groupingBy(ModelPart::getPartCode));
        }
        return partMap;
    }

    private Map<String, List<ModelBomViewDto>> getBomMap(Model model) {
        List<ModelBomViewDto> bomList = modelBomBiz.selectFabricByModelIdList(CollUtil.toList(model.getId()), null);
        Map<String, List<ModelBomViewDto>> bomMap = null;
        if (CollUtil.isNotEmpty(bomList)) {
            bomMap = bomList.stream().collect(Collectors.groupingBy(ModelBomViewDto::getArticleNo));
        }
        return bomMap;
    }

    private Map<String, ModelColourGroup> getStringModelColourGroupMap(Model model) {
        Map<String, ModelColourGroup> colorMap = null;
        List<ModelColourGroup> colorList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(model.getId()).build());
        if (CollUtil.isNotEmpty(colorList)) {
            colorMap = colorList.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, Function.identity()));
        }
        return colorMap;
    }

    /**
     * 查询tab切换工作指令单序号排序
     *
     * @param param
     * @return
     */
    @Override
    public List<JSONObject> queryTabSort(String param) {
        JSONObject object = JSONObject.parseObject(param);
        boolean instructFormIdHas = object.containsKey("instructFormId");
        if (!instructFormIdHas) {
            throw new ServiceException("当前款工作指令单未生成");
        }
        InstructForm instructForm = instructFormBiz.queryById(object.getString("instructFormId"));
        if (ObjectUtil.isEmpty(instructForm)) {
            throw new ServiceException("当前指令单不存在");
        }
        ModelColourGroupQueryDto colourGroupQueryDto = ModelColourGroupQueryDto.builder().modelId(instructForm.getStyleId()).build();
        colourGroupQueryDto.setSortColumn("+suit,+colourArticleNo");
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(colourGroupQueryDto);
        List<JSONObject> tabArray = new ArrayList<>();
        modelColourGroups.forEach(f -> {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("label", f.getColourArticleNo());
            jsonObject.put("key", f.getColourArticleNo());
            tabArray.add(jsonObject);
        });

        //套装
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("label", "培训样");
        jsonObject.put("key", "trainNext");
        tabArray.add(jsonObject);

        return tabArray;
    }

    /**
     * 查询培训样菲票数据
     *
     * @param param
     * @return
     */
    @Override
    public List<JSONObject> queryTrainPrint(String param) {
        List<JSONObject> returnArray = new ArrayList<>();

        JSONObject object = JSONObject.parseObject(param);
        boolean instructFormIdHas = object.containsKey("instructFormId");
        if (!instructFormIdHas) {
            throw new ServiceException("当前款工作指令单未生成");
        }
        InstructForm instructForm = instructFormBiz.queryById(object.getString("instructFormId"));
        if (ObjectUtil.isEmpty(instructForm)) {
            throw new ServiceException("当前指令单不存在");
        }

        Model model = modelBiz.queryById(instructForm.getStyleId());
        InstructSettingSort instructSettingSort = settingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().modelId(instructForm.getStyleId()).instructFormId(instructForm.getId()).build());

        InstructFormCropSortQueryDto formCropSortQueryDto = InstructFormCropSortQueryDto.builder()
                .trainNextStatus(Boolean.TRUE).instructFormId(object.getString("instructFormId")).build();
        formCropSortQueryDto.setSortColumn("+serialNumber");
        List<InstructFormCropSort> formCropSorts = instructFormCropSortBiz.queryList(formCropSortQueryDto);
        if (CollUtil.isEmpty(formCropSorts)) {
            throw new ServiceException("当前指令单培训样顺序号不存在");
        }
        List<InstructFormPrintViewDto> printList = instructFormPrintClient.queryList(InstructFormPrintQueryDto.builder()
                .modelCode(instructForm.getModelCode()).articleNoList(formCropSorts.stream()
                        .map(InstructFormCropSort::getArticleNo).distinct()
                        .collect(Collectors.toList()))
                .nextIdList(formCropSorts.stream().map(InstructFormCropSort::getSerialNumber)
                        .collect(Collectors.toList())).build());
        if (CollUtil.isEmpty(printList)) {
            return returnArray;
        }
        List<InstructFormPrintViewDto> resultPrintList = printList.stream().sorted(Comparator.comparing(InstructFormPrintViewDto::getNextId)).toList();
        for (InstructFormPrintViewDto tmpPrint : resultPrintList) {
            JSONObject jsonObject = new JSONObject();
            returnArray.add(jsonObject);
            jsonObject.put("minCode", ScanCodeType.FP.getCode() + tmpPrint.getId());
            jsonObject.put("id", tmpPrint.getId());
            jsonObject.put("modelCode", tmpPrint.getModelCode());
            //季度
            jsonObject.put("quarter", model.getQuarterDictionaryDetailName());
            //品牌
            jsonObject.put("brandName", model.getBrandName());
            //品名
            jsonObject.put("styleClassifyName", model.getStyleClassifyName());
            //国家
            jsonObject.put("country", instructSettingSort.getCountryNameJoint());
            jsonObject.put("articleNo", tmpPrint.getArticleNo());
            jsonObject.put("measures", tmpPrint.getMeasures());
            jsonObject.put("color", tmpPrint.getColor());
            jsonObject.put("nextId", "培-" + tmpPrint.getNextId());
            jsonObject.put("number", tmpPrint.getNumber());
            jsonObject.put("printMemo", tmpPrint.getPrintMemo());
        }

        return returnArray;
    }

    /**
     * 通过工作指令单查询顺序号下拉
     *
     * @param id 主键
     * @return {@link List }<{@link JSONObject }>
     */
    @Override
    public List<JSONObject> optionsSortNum(String id) {
        // 查询对应的顺序信息表
        InstructFormCropSortQueryDto queryDto = InstructFormCropSortQueryDto
                .builder().instructFormId(id).build();
        queryDto.setSortColumn("+serial_number");
        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(queryDto);
        if (CollUtil.isEmpty(instructFormCropSortList)) {
            return new ArrayList<>();
        }

        // 提取工作指令单顺序号信息
        Map<String, String> biweeklyPlanItemMap = getPlanItemMap(id);
        return instructFormCropSortList.stream().map(f -> {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("sortNum", f.getSerialNumber());
            jsonObject.put("modelId", f.getModelId());
            jsonObject.put("articleNo", f.getArticleNo());
            jsonObject.put("measures", f.getMeasures());
            jsonObject.put("deptId", biweeklyPlanItemMap.get(f.getId()));
            return jsonObject;
        }).toList();
    }

    /**
     *  获取计划项
     *
     * @param instructFormId 工作指令单顺序号列表
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getPlanItemMap(String instructFormId) {
        List<BiweeklyPlanItem> biweeklyPlanItemList = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto
                .builder().productInstructFormId(instructFormId).build());
        if (CollUtil.isEmpty(biweeklyPlanItemList)) {
            return new HashMap<>();
        }

        return biweeklyPlanItemList.stream().collect(Collectors
                .toMap(BiweeklyPlanItem::getInstructFormCropSortId, BiweeklyPlanItem::getDeptId, (key1, key2) -> key1));

    }


    /**
     * 双周计划查询顺序号
     *
     * @param queryDto
     * @return
     */
    @Override
    public List<InstructFormCropSortViewDto> querySortList(InstructFormCropSortQueryDto queryDto) {
        InstructForm instructForm = instructFormBiz.queryById(queryDto.getInstructFormId());
        if (instructForm == null) {
            return null;
        }


        if (StrUtil.isNotBlank(queryDto.getSuit())) {
            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(instructForm.getStyleId()).suit(queryDto.getSuit()).build());
            if (CollUtil.isEmpty(modelColourGroups)) {
                return new ArrayList<>();
            }
            //按照套装标识查询顺序号
            if (StrUtil.isBlank(queryDto.getArticleNo())) {
                queryDto.setArticleNoList(modelColourGroups.stream().map(ModelColourGroup::getColourArticleNo).collect(Collectors.toList()));
            }
        }

        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(queryDto);
        if (CollectionUtil.isEmpty(instructFormCropSortList)) {
            return null;
        }

        List<InstructFormCropSortViewDto> cropSortViewDtos = InstructFormCropSortMapper.INSTANCE.entityList2ViewDtoList(instructFormCropSortList);
        Model model = modelBiz.queryById(instructForm.getStyleId());

        List<ModelColourGroup> modelColourGroupsSuit = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(model.getId()).build());
        Map<String, String> articleAndSuitMap = modelColourGroupsSuit.stream().map(m -> {
            if (m.getSuit() == null) {
                m.setSuit("");
            }
            return m;
        }).collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getSuit, (o1, o2) -> o1));


        cropSortViewDtos.forEach(f -> {
            f.setModelCode(model.getModelCode());
            //套装标识
            f.setSuit(articleAndSuitMap.get(f.getArticleNo()));
        });

        //如果没有排序，则按照导入双周顺序进行排序
        if (StrUtil.isBlank(queryDto.getSortColumn())) {
            List<InstructFormCropSortViewDto> sortViewDtos = cropSortViewDtos.stream().filter(f -> f.getBiweeklyPlanSortNum() == 0).sorted(Comparator.comparing(InstructFormCropSortViewDto::getBiweeklyPlanSortNum)).toList();
            List<InstructFormCropSortViewDto> formCropSortViewDtos = cropSortViewDtos.stream().filter(f -> f.getBiweeklyPlanSortNum() > 0).sorted(Comparator.comparing(InstructFormCropSortViewDto::getBiweeklyPlanSortNum).thenComparingInt(InstructFormCropSortViewDto::getSerialNumber)).collect(Collectors.toList());

            //未排序的往后面放
            List<InstructFormCropSortViewDto> viewDtos = new ArrayList<>(cropSortViewDtos.size());

            if (CollUtil.isNotEmpty(formCropSortViewDtos)) {
                viewDtos.addAll(formCropSortViewDtos);
            }
            if (CollUtil.isNotEmpty(sortViewDtos)) {
                viewDtos.addAll(sortViewDtos);
            }
            return viewDtos;
        }
        //顺序号排序，颜色和尺码排序处理 (因为没有关联表,所以需要特殊处理一下)
        if (StrUtil.isNotBlank(queryDto.getSortColumn()) && queryDto.getSortColumn().contains("colour")) {
            return getInstructFormCropSortViewDtos(queryDto, instructForm, cropSortViewDtos);
        } else if (StrUtil.isNotBlank(queryDto.getSortColumn()) && queryDto.getSortColumn().contains("measures")) {
            //查询顺序号(颜色、尺码排序特殊处理)
            return getFormCropSortViewDtos(queryDto, instructForm, cropSortViewDtos);
        }
        return cropSortViewDtos;
    }

    @Override
    public PageInfo<InstructFormCropSortViewDto> queryInstructFormCropSortPage(InstructFormCropSortQueryDto queryDto) {
        PageInfo<InstructFormCropSortViewDto> instructFormCropSortViewDtoPageInfo = instructFormCropSortBiz.queryInstructFormCropSortPage(queryDto);
        return instructFormCropSortViewDtoPageInfo;
    }

    @Override
    public List<InstructFormCropSortViewDto> queryList(InstructFormCropSortQueryDto queryDto) {
        List<InstructFormCropSort> instructFormCropSorts = instructFormCropSortBiz.queryList(queryDto);
        if (CollUtil.isEmpty(instructFormCropSorts)){
            return null;
        }
        return InstructFormCropSortMapper.INSTANCE.entityList2ViewDtoList(instructFormCropSorts);
    }

    private List<InstructFormCropSortViewDto> getFormCropSortViewDtos(InstructFormCropSortQueryDto queryDto, InstructForm instructForm, List<InstructFormCropSortViewDto> cropSortViewDtos) {
        ModelSizeQueryDto modelSizeQueryDto = ModelSizeQueryDto.builder().modelId(instructForm.getStyleId()).build();
        if (queryDto.getSortColumn().contains("+measures")) {
            modelSizeQueryDto.setSortColumn("+biweekly_sort,+sort");
        }
        if (queryDto.getSortColumn().contains("-measures")) {
            modelSizeQueryDto.setSortColumn("-biweekly_sort,-sort");
        }
        List<ModelSize> modelSizeList = modelSizeBiz.queryList(modelSizeQueryDto);

        //按照尺码分组，然后再进行尺码顺序排序
        Map<String, List<InstructFormCropSortViewDto>> measureGroup = cropSortViewDtos.stream().collect(Collectors.groupingBy(InstructFormCropSortViewDto::getMeasures));
        List<InstructFormCropSortViewDto> measureSortViews = new ArrayList<>(cropSortViewDtos.size());

        //设置尺码排序
        for (ModelSize modelSize : modelSizeList) {
            List<InstructFormCropSortViewDto> dtos = measureGroup.get(modelSize.getDataSizeName());
            if (dtos != null) {
                measureSortViews.addAll(dtos);
            }
        }
        //返回进行尺码排序的顺序号数据
        return measureSortViews;
    }

    private List<InstructFormCropSortViewDto> getInstructFormCropSortViewDtos(InstructFormCropSortQueryDto queryDto, InstructForm instructForm, List<InstructFormCropSortViewDto> cropSortViewDtos) {
        ModelColourGroupQueryDto colourGroupQueryDto = ModelColourGroupQueryDto.builder().modelId(instructForm.getStyleId()).build();
        colourGroupQueryDto.setModelId(instructForm.getStyleId());
        if (queryDto.getSortColumn().contains("+colour")) {
            colourGroupQueryDto.setSortColumn("+biweekly_sort,+sort");
        }
        if (queryDto.getSortColumn().contains("-colour")) {
            colourGroupQueryDto.setSortColumn("-biweekly_sort,-sort");
        }
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(colourGroupQueryDto);


        //按照尺码分组，然后再进行尺码顺序排序
        Map<String, List<InstructFormCropSortViewDto>> articleNoGroup = cropSortViewDtos.stream().collect(Collectors.groupingBy(InstructFormCropSortViewDto::getArticleNo));
        List<InstructFormCropSortViewDto> articleNoSortViews = new ArrayList<>(cropSortViewDtos.size());

        for (ModelColourGroup modelColourGroup : modelColourGroups) {
            List<InstructFormCropSortViewDto> formCropSortViewDtos = articleNoGroup.get(modelColourGroup.getColourArticleNo());
            if (formCropSortViewDtos != null) {
                articleNoSortViews.addAll(formCropSortViewDtos);
            }
        }
        //返回进行尺码排序的顺序号数据
        return articleNoSortViews;
    }


    /**
     * 根据裁剪单号，裁次，布种 分组
     *
     * @param instructFormCropSortGetVo
     * @return
     */
    public String fetchGroupKey(InstructFormCropSortGetVo instructFormCropSortGetVo) {
        String gk = String.valueOf(instructFormCropSortGetVo.getSort());
        return gk;
    }


    /**
     * 按照尺码顺序 排序右侧设置顺序
     *
     * @param measures
     * @param targetList
     */
    private static void setListOrder(List<String> measures, List<InstructFormCropSort> targetList) {
        // 按照 list 里的 name 来排序 targetList
        Collections.sort(targetList, ((o1, o2) -> {
            int io1 = measures.indexOf(o1.getMeasures());
            int io2 = measures.indexOf(o2.getMeasures());
            if (io1 != -1) {
                io1 = targetList.size() - io1;
            }
            if (io2 != -1) {
                io2 = targetList.size() - io2;
            }
            return io2 - io1;
        }));
    }


    /**
     * 变更通知裁剪计划
     *
     * @param modelId
     * @param instructId
     */
    public void message(String modelId, String instructId) {

        //校验裁剪计划是否存在，如果存在，则不能对工作指令单进行相关的操作修改
        CropPlan cropPlan = cropPlanBiz.queryByModel(ProductCropPlanQueryDto.builder().modelId(modelId).instructFormId(instructId).build());
        if (!Objects.isNull(cropPlan)) {
            throw new ServiceException("裁剪计划已生成不可更新工作指令单,如需要请撤销");
        }


        /*ProductCropPlanModifyDto productCropPlanModifyDto = ProductCropPlanModifyDto.builder().modelId(modelId).instructFormId(instructId).build();
        log.info("调用修改裁剪入参:{}", JSONUtil.toJsonStr(productCropPlanModifyDto));
        boolean fs = cropPlanService.updateAutoCropPlan(productCropPlanModifyDto);
        if (!fs) {
            throw new ServiceException("生成裁剪计划失败");
        }
        log.info("监听修改下发裁剪计划完成");*/
    }

    public String getPath(String ph) {
        String path = null;
        if (SystemUtils.isWindows()) {

            path = Coefficient.WPATH.getValue() + ph + "/";
            File file = new File(path);
            if (!file.exists()) {
                try {
                    org.apache.commons.io.FileUtils.forceMkdir(new File(path));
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
                    org.apache.commons.io.FileUtils.forceMkdir(new File(path));
                } catch (IOException e) {
                    log.error(e.getMessage(), e);
                    throw new ServiceException(e.getMessage());
                }
            }
        }
        return path;
    }

}


