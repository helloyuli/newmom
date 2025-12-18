package com.cnatii.mom.pdm.service.impl;


import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.DataProcessConfigType;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.pdm.DevelopOrderStatus;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskEmbroideryQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskEmbroideryViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.ModelDetailSizeBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskEmbroideryBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskProocessBiz;
import com.cnatii.mom.pdm.entity.ModelDetailSize;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskEmbroidery;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskProocess;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskEmbroideryMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskEmbroideryService;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskEmbroideryGetVo;
import com.cnatii.mom.pdm.vo.poi.EasyModelSamplingTaskEmbroideryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 开发订单印绣花任务表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-10
 */
@Service
@AllArgsConstructor
public class ModelSamplingTaskEmbroideryServiceImpl implements ModelSamplingTaskEmbroideryService {

    private final ModelSamplingTaskEmbroideryBiz biz;
    private final ModelSamplingTaskBiz modelSamplingTaskBiz;
    private final ModelSamplingTaskProocessBiz modelSamplingTaskProocessBiz;
    private final ModelDetailSizeBiz modelDetailSizeBiz;
    private final ProductModelClient productModelClient;

    @Resource
    private  DataDictionaryDetailClient dataDictionaryDetailClient;



    @Override
    public PageInfo<ModelSamplingTaskEmbroideryViewDto> queryModelSamplingTaskEmbroideryPage(ModelSamplingTaskEmbroideryQueryDto queryDto) {

        PageInfo<ModelSamplingTaskEmbroideryViewDto> pageInfo = biz.queryModelSamplingTaskEmbroideryPage(queryDto);
        if (pageInfo == null){
            return null;
        }
        //处理印绣花任务数据
        List<ModelSamplingTaskEmbroideryViewDto> list = pageInfo.getList();

        //初始化列表数据
        handleInitResult(list);

        return pageInfo;
    }

    private void handleInitResult(List<ModelSamplingTaskEmbroideryViewDto> list) {
        //任务id
        List<String> taskIdList = list.stream().map(ModelSamplingTaskEmbroideryViewDto::getSampleingTaskId).distinct().toList();
        //查询细码数据
        Map<String, Integer> totalSumMap = new HashMap<>();
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskIdList(taskIdList).build());
        if (CollUtil.isNotEmpty(modelDetailSizes)){
            totalSumMap = modelDetailSizes.stream().collect(Collectors.groupingBy(g -> g.getSampleingTaskId() + "_" + g.getArticleNo(),  Collectors.summingInt(ModelDetailSize::getQuantity)));
        }else {
            totalSumMap = new HashMap<>();
        }
        //查询样衣数据
        Map<String, ModelSamplingTask> samplingTaskMap;
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().idList(taskIdList).build());
        if (CollUtil.isNotEmpty(modelSamplingTasks)){
            samplingTaskMap = modelSamplingTasks.stream().collect(Collectors.toMap(ModelSamplingTask::getId, Function.identity()));
        }else {
            samplingTaskMap = new HashMap<>();
        }
        //查询样衣裁剪流程数据
        Map<String, List<ModelSamplingTaskProocess>> processGroup;
        List<ModelSamplingTaskProocess> samplingTaskProocesses = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskIdList(taskIdList).processCode(DataProcessConfigType.CROP.getCode()).build());
        if (CollUtil.isNotEmpty(samplingTaskProocesses)){
            processGroup = samplingTaskProocesses.stream().collect(Collectors.groupingBy(ModelSamplingTaskProocess::getSampleingTaskId));
        }else {
            processGroup = new HashMap<>();
        }

        //查询款式
        Map<String, ModelViewDto> modelIdMap = new HashMap<>();
        ModelQueryDto build = ModelQueryDto.builder().build();
        List<String> modelIdList = list.stream().map(ModelSamplingTaskEmbroideryViewDto::getModelId).distinct().toList();
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(build.setIdList(modelIdList));
        if (CollUtil.isNotEmpty(modelViewDtos)){
            modelIdMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }else {
            modelIdMap = new HashMap<>();
        }

        for (ModelSamplingTaskEmbroideryViewDto embroideryViewDto : list) {
            //数量设置
            embroideryViewDto.setTotalArticleNoQuantity(totalSumMap.getOrDefault(embroideryViewDto.getSampleingTaskId() + "_" + embroideryViewDto.getArticleNo(),  0));
            //裁剪时间设置
            List<ModelSamplingTaskProocess> taskProocesses = processGroup.get(embroideryViewDto.getSampleingTaskId());
            if (taskProocesses != null){
                LocalDateTime actualFinishTime = taskProocesses.get(0).getActualFinishTime();
                embroideryViewDto.setCropActualFinishTime(actualFinishTime);
            }
            //回收状态
            if (embroideryViewDto.getActualRecycleTime() != null && !embroideryViewDto.getActualRecycleTime().isAfter(LocalDate.now())){
                embroideryViewDto.setRecycleName("已回收");
            }else {
                embroideryViewDto.setRecycleName("待回收");
            }
            //交期
            ModelSamplingTask modelSamplingTask = samplingTaskMap.get(embroideryViewDto.getSampleingTaskId());
            if (modelSamplingTask == null){
                //任务为空，下面没必要进行处理了，数据已经不对
                continue;
            }
            embroideryViewDto.setDeliveryTime(modelSamplingTask.getDeliveryTime());

            ModelViewDto modelViewDto = modelIdMap.get(embroideryViewDto.getModelId());
            //品名
            embroideryViewDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
            //品牌
            embroideryViewDto.setBrandName(embroideryViewDto.getBrandName());
            //季度
            embroideryViewDto.setQuarterDetailName(embroideryViewDto.getQuarterDictionaryDetailName());
            // 业务板块
            embroideryViewDto.setBusinessPieceName(modelViewDto.getBusinessPieceName());
            // 系列
            embroideryViewDto.setSeriesName(modelViewDto.getSeriesName());
            //阶段
            embroideryViewDto.setStageDetailName(modelViewDto.getStageDictionaryDetailName() + Optional.ofNullable(modelSamplingTask.getFrequency()).filter(of -> of != null && --of > 0).map(om -> "(" + --om + ")").orElse(""));
            //主题
            embroideryViewDto.setTopicName(modelViewDto.getTopicName());
            // 针梭织编号
            embroideryViewDto.setKnitWovenCode(embroideryViewDto.getKnitWovenCode());
            // 针梭织名称
            embroideryViewDto.setKnitWovenName(embroideryViewDto.getKnitWovenName());

            //订单状态
            embroideryViewDto.setDevelopOrderStatusName(DevelopOrderStatus.getNameByCode(modelSamplingTask.getDevelopOrderStatus()));

        }
    }

    /**
     * 初始化查询款式条件
     *
     * @param queryDto 查询dto
     * @return boolean
     */
    private boolean initQuery(ModelSamplingTaskEmbroideryQueryDto queryDto) {
        if (StrUtil.isNotBlank(queryDto.getSeriesId()) ||
                StrUtil.isNotBlank(queryDto.getBusinessPieceId())) {
            List<String> dictCodeList = new ArrayList<>();
            List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto
                    .builder()
                    .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode())
                    .memo("1").build());
            if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
                dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
            }

            List<ModelViewDto> modelViewDtoList = productModelClient.queryList(ModelQueryDto.builder()
                    .seriesId(queryDto.getSeriesId())
                    .businessPieceId(queryDto.getBusinessPieceId())
                    .stageDictionaryDetailCodeList(dictCodeList)
                    .build());
            if (CollUtil.isEmpty(modelViewDtoList)) {
                return true;
            }
            queryDto.setModelIdList(modelViewDtoList.stream().map(ModelViewDto::getId).distinct().toList());
            queryDto.setSeriesId(null);
            queryDto.setBusinessPieceId(null);
        }
        return false;
    }




    /**
     * 批量删除开发订单印绣花任务表详情
     *
     * @param idList id列表
     * @return {@link Boolean }
     */
    @Override
    public Boolean batchDelete(List<String> idList) {
        if (CollUtil.isEmpty(idList)) {
            throw new ServiceException("请选择要删除的数据");
        }
        return biz.remove(new LambdaQueryWrapper<ModelSamplingTaskEmbroidery>().
                in(ModelSamplingTaskEmbroidery::getId, idList));
    }

    /**
     * 批量修改日期信息
     *
     * @param idList            id列表
     * @param sendOutTime       送出时间字符串（可选，空字符串表示清空）
     * @param expectRecycleTime 预计回期字符串（可选，空字符串表示清空）
     * @param actualRecycleTime 实际回期字符串（可选，空字符串表示清空）
     * @return {@link Boolean }
     */
    @Override
    public Boolean batchUpdateDates(List<String> idList, String sendOutTime, String expectRecycleTime, String actualRecycleTime) {
        // 参数校验
        if (CollUtil.isEmpty(idList)) {
            throw new ServiceException("请选择要修改的数据");
        }

        // 至少需要有一个日期字段不为空（包括空字符串也算，因为空字符串表示清空操作）
        if (sendOutTime == null && expectRecycleTime == null && actualRecycleTime == null) {
            throw new ServiceException("至少需要提供一个日期字段进行修改");
        }

        // 使用 UpdateWrapper 进行更新，确保空值也能被更新
        LambdaUpdateWrapper<ModelSamplingTaskEmbroidery> updateWrapper = new LambdaUpdateWrapper<ModelSamplingTaskEmbroidery>()
                .in(ModelSamplingTaskEmbroidery::getId, idList);

        // 处理每个日期字段
        if (sendOutTime != null) {
            if (CharSequenceUtil.isBlank(sendOutTime)) {
                updateWrapper.set(ModelSamplingTaskEmbroidery::getSendOutTime, null);
            } else {
                try {
                    updateWrapper.set(ModelSamplingTaskEmbroidery::getSendOutTime, LocalDate.parse(sendOutTime));
                } catch (Exception e) {
                    throw new ServiceException("送出时间格式不正确，请使用yyyy-MM-dd格式");
                }
            }
        }

        if (expectRecycleTime != null) {
            if (CharSequenceUtil.isBlank(expectRecycleTime)) {
                updateWrapper.set(ModelSamplingTaskEmbroidery::getExpectRecycleTime, null);
            } else {
                try {
                    updateWrapper.set(ModelSamplingTaskEmbroidery::getExpectRecycleTime, LocalDate.parse(expectRecycleTime));
                } catch (Exception e) {
                    throw new ServiceException("预计回期格式不正确，请使用yyyy-MM-dd格式");
                }
            }
        }

        if (actualRecycleTime != null) {
            if (CharSequenceUtil.isBlank(actualRecycleTime)) {
                updateWrapper.set(ModelSamplingTaskEmbroidery::getActualRecycleTime, null);
            } else {
                try {
                    updateWrapper.set(ModelSamplingTaskEmbroidery::getActualRecycleTime, LocalDate.parse(actualRecycleTime));
                } catch (Exception e) {
                    throw new ServiceException("实际回期格式不正确，请使用yyyy-MM-dd格式");
                }
            }
        }

        return biz.update(updateWrapper);
    }

    /**
     * 导出开发订单印绣花任务表详情
     *
     * @param queryVo2Dto 查询参数
     * @param response 响应
     */
    @Override
    public void export(ModelSamplingTaskEmbroideryQueryDto queryVo2Dto, HttpServletResponse response) {

        //阶段和季度必填
        if (StrUtil.isBlank(queryVo2Dto.getStageDictionaryDetailCode()) || StrUtil.isBlank(queryVo2Dto.getQuarterDictionaryDetailCode())){
            throw new ServiceException("阶段和季度不能为空");
        }

        List<ModelSamplingTaskEmbroidery> samplingTaskEmbroideries = biz.queryList(queryVo2Dto);

        List<ModelSamplingTaskEmbroideryViewDto> embroideryViewDtos = ModelSamplingTaskEmbroideryMapper.INSTANCE.entityList2ViewDtoList(samplingTaskEmbroideries);
        handleInitResult(embroideryViewDtos);

        List<EasyModelSamplingTaskEmbroideryVo> embroideryVos = BeanUtil.copyToList(embroideryViewDtos, EasyModelSamplingTaskEmbroideryVo.class);

        ExcelUtil.exportExcel(embroideryVos, "印绣花任务", EasyModelSamplingTaskEmbroideryVo.class, response);

    }

}
