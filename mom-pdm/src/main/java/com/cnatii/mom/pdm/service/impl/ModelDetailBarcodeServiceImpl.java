package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.data.DataProcessConfigType;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.enums.pdm.StockStatus;
import com.cnatii.mom.common.enums.product.SampleFactoryEnum;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.pdm.dto.view.ModelDetailBarcodeViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.mapper.ModelDetailBarcodeMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.ModelDetailBarcodeService;
import com.cnatii.mom.pdm.vo.output.ModelDetailBarcodeGetVo;
import com.cnatii.mom.pdm.vo.query.ModelDetailBarcodeQueryVo;
import com.github.pagehelper.PageInfo;
import com.github.xiaoymin.knife4j.core.util.StrUtil;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款详情条码详情表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@RequiredArgsConstructor
public class ModelDetailBarcodeServiceImpl implements ModelDetailBarcodeService {
    @Resource
    private ModelDetailBarcodeBiz biz;

    @Resource
    private SampleClothingLocalBiz sampleClothingLocalBiz;

    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private ModelBarcodeBiz modelBarcodeBiz;

    @Resource
    private ModelDevelopOrderGroupBiz modelDevelopOrderGroupBiz;

    @Resource
    private ModelSamplingTaskBiz modelSamplingTaskBiz;

    @Resource
    private ModelSamplingTaskProocessBiz modelSamplingTaskProocessBiz;

    @Resource
    private ModelSamplingTaskQualityMeasureBiz modelSamplingTaskQualityMeasureBiz;


    @Override
    public List<ModelDetailBarcodeGetVo> stockQueryList(ModelDetailBarcodeQueryVo queryModelDetailBarcodeVo) {
        //校验扫码数据
        if (StrUtil.isBlank(queryModelDetailBarcodeVo.getModelCode())
                && StrUtil.isBlank(queryModelDetailBarcodeVo.getSampleNo())) {
            throw new ServiceException("款号未输入或者样衣未扫码");
        }
        //只查询未入库的状态二维码
        queryModelDetailBarcodeVo.setStockStuts(Boolean.FALSE);

        if (StrUtil.isNotBlank(queryModelDetailBarcodeVo.getSampleNo())) {
            ModelDetailBarcode modelDetailBarcode = biz.queryByModel(ModelDetailBarcodeQueryDto.builder()
                    .sampleNo(queryModelDetailBarcodeVo.getSampleNo())
                    .build());
            if (ObjectUtil.isEmpty(modelDetailBarcode)) {
                throw new ServiceException("当前二维码已被删除");
            }

            SampleClothingLocal clothingLocal = sampleClothingLocalBiz.queryByModel(SampleClothingLocalQueryDto.builder()
                    .sampleNo(queryModelDetailBarcodeVo.getSampleNo())
                    .build());
            //入库操作(出库|报废|借出状态)
            if (ObjectUtil.isNotEmpty(clothingLocal) && (!Objects.equals(clothingLocal.getStatus(), StockStatus.OUTBOUND.getCode())
                    && !Objects.equals(StockStatus.SCRAP.getCode(), clothingLocal.getStatus())
                    && !Objects.equals(StockStatus.LEND.getCode(), clothingLocal.getStatus()))) {
                throw new ServiceException("请核对样衣状态不符合入库操作");
            }

            //如果针对特点的样衣，则不需要查询对应的状态
            queryModelDetailBarcodeVo.setStockStuts(null);
        }

        return this.queryList(queryModelDetailBarcodeVo);
    }


    @Override
    public RestResult<List<ModelDetailBarcodeGetVo>> queryModelDetailBarcodePage(ModelDetailBarcodeQueryVo queryModelDetailBarcodeVo) {
        //1、信息转换处理
        ModelDetailBarcodeQueryDto queryModelDetailBarcodeDto = ModelDetailBarcodeMapper.INSTANCE.queryVo2Dto(queryModelDetailBarcodeVo);

        if (StrUtil.isNotBlank(queryModelDetailBarcodeVo.getSampleingTaskId()) || queryModelDetailBarcodeVo.getChaseOrder() != null){
            List<ModelBarcode> modelBarcodes = modelBarcodeBiz.queryList(ModelBarcodeQueryDto.builder()
                    .sampleingTaskId(queryModelDetailBarcodeVo.getSampleingTaskId())
                    .modelId(queryModelDetailBarcodeVo.getModelId())
                    .chaseOrder(queryModelDetailBarcodeVo.getChaseOrder()).build());
            if (CollUtil.isEmpty(modelBarcodes)){
                return RestResult.success(null);
            }
            List<String> barcoodeIdList = modelBarcodes.stream().map(ModelBarcode::getId).collect(Collectors.toList());
            queryModelDetailBarcodeDto.setModelBarcodeIdList(barcoodeIdList);
            queryModelDetailBarcodeDto.setQuantity(null);
        }

        if (CollectionUtil.isNotEmpty(queryModelDetailBarcodeVo.getIdList())) {
            // 批量选择
            List<ModelDevelopOrderGroup> developOrderGroupList = modelDevelopOrderGroupBiz.listByIds(queryModelDetailBarcodeVo.getIdList());
            if (CollectionUtil.isEmpty(developOrderGroupList)) {
                throw new ServiceException("未查询到选中的数据");
            }

            Long count = developOrderGroupList.stream().filter(f -> f.getConfirmStatus()).count();
            if (count == 0) {
                throw new ServiceException("有未确认状态的订单");
            }

            List<ModelBarcode> modelBarcodes = modelBarcodeBiz.queryList(ModelBarcodeQueryDto.builder()
                    .sampleingTaskIdList(developOrderGroupList.stream().filter(f -> f.getConfirmStatus()).map(ModelDevelopOrderGroup::getSampleingTaskId).distinct().collect(Collectors.toList()))
                    .modelIdList(developOrderGroupList.stream().filter(f -> f.getConfirmStatus()).map(ModelDevelopOrderGroup::getModelId).distinct().collect(Collectors.toList()))
                    .articleNoList(developOrderGroupList.stream().filter(f -> f.getConfirmStatus()).map(ModelDevelopOrderGroup::getArticleNo).distinct().collect(Collectors.toList()))
                    .build());
            if (CollUtil.isEmpty(modelBarcodes)) {
                throw new ServiceException("没有查询到数据");
            }

            // 重置查询条件
            queryModelDetailBarcodeDto = ModelDetailBarcodeQueryDto.builder()
                    .modelBarcodeIdList(modelBarcodes.stream().map(ModelBarcode::getId).collect(Collectors.toList()))
                    .index(queryModelDetailBarcodeVo.getIndex())
                    .size(queryModelDetailBarcodeVo.getSize())
                    .build();
            //sql注入
            queryModelDetailBarcodeDto.setSortColumn(queryModelDetailBarcodeVo.getSortColumn());
            if (StrUtil.isNotBlank(queryModelDetailBarcodeVo.getMeasure())) {
                queryModelDetailBarcodeDto.setMeasure(queryModelDetailBarcodeVo.getMeasure());
            }
            if (StrUtil.isNotBlank(queryModelDetailBarcodeVo.getColorName())) {
                queryModelDetailBarcodeDto.setColorName(queryModelDetailBarcodeVo.getColorName());
            }
        }

        //2、查询处理
        PageInfo<ModelDetailBarcodeViewDto> pageInfo = biz.queryModelDetailBarcodePage(queryModelDetailBarcodeDto);

        if (pageInfo == null) {
            return RestResult.success(null);
        }
        List<ModelDetailBarcodeGetVo> getVoList = ModelDetailBarcodeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        initListResult(getVoList);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @Override
    public List<ModelDetailBarcodeGetVo> queryList(ModelDetailBarcodeQueryVo queryModelDetailBarcodeVo) {
        //1、信息转换处理
        ModelDetailBarcodeQueryDto queryModelDetailBarcodeDto = ModelDetailBarcodeMapper.INSTANCE.queryVo2Dto(queryModelDetailBarcodeVo);
//        //只查询未入库的状态二维码
//        queryModelDetailBarcodeDto.setStockStuts(Boolean.FALSE);

        //2、查询处理
        List<ModelDetailBarcode> viewDtoList = biz.queryList(queryModelDetailBarcodeDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            throw new ServiceException("查询不到二维码数据,当前尺码或已被删除");
        }

        List<ModelDetailBarcodeGetVo> getVoList = ModelDetailBarcodeMapper.INSTANCE.entityList2VoList(viewDtoList);

        initListResult(getVoList);

        return getVoList;
    }

    @Override
    public List<ModelDetailBarcodeGetVo> queryMeasureList(ModelDetailBarcodeQueryVo queryVo) {
        ModelDetailBarcodeQueryDto queryDto = ModelDetailBarcodeMapper.INSTANCE.queryVo2Dto(queryVo);

        queryDto.setEqMeasure(queryDto.getMeasure());
        queryDto.setMeasure(null);
        List<ModelDetailBarcode> modelDetailBarcodes = biz.queryList(queryDto);

        if (CollUtil.isEmpty(modelDetailBarcodes)) {
            return Collections.emptyList();
        }
        List<String> sampleNoList = modelDetailBarcodes.stream().map(ModelDetailBarcode::getSampleNo).distinct().collect(Collectors.toList());
        List<ModelSamplingTaskQualityMeasure> samplingTaskQualityMeasures = modelSamplingTaskQualityMeasureBiz.queryList(ModelSamplingTaskQualityMeasureQueryDto.builder()
                .sampleingTaskId(queryDto.getSampleingTaskId())
                .measure(queryDto.getMeasure())
                .colorName(queryDto.getColorName())
                .articleNo(queryDto.getArticleNo())
                .suit(queryVo.getSuit())
                .suitList(queryVo.getSuitList())
                .build());
        // 提取已报工的样衣编号集合
        Set<String> reportedSampleNos = samplingTaskQualityMeasures.stream()
                .map(ModelSamplingTaskQualityMeasure::getSampleNo)
                .collect(Collectors.toSet());

        // 过滤掉已报工的样衣，计算剩余可报工的样衣数量
        long availableCount = sampleNoList.stream()
                .filter(sampleNo -> !reportedSampleNos.contains(sampleNo))
                .count();
        // 创建一个结果对象，设置查询到的样衣总数量
        ModelDetailBarcodeGetVo vo = new ModelDetailBarcodeGetVo();
        vo.setQuantity((int) availableCount);

        // 如果需要返回其他基本信息，可以从第一个对象中复制
        if (!modelDetailBarcodes.isEmpty()) {
            ModelDetailBarcode first = modelDetailBarcodes.get(0);
            vo.setModelId(first.getModelId());
            vo.setModelCode(first.getModelCode());
            vo.setArticleNo(first.getArticleNo());
            vo.setColorName(first.getColorName());
            vo.setMeasure(first.getMeasure());
            // 可以根据需要复制其他字段
        }

        return Collections.singletonList(vo);
    }


    private void initListResult(List<ModelDetailBarcodeGetVo> getVoList) {
        //查询款组装数据
        List<String> modelIdList = getVoList.stream().map(ModelDetailBarcodeGetVo::getModelId).distinct().toList();
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        //查询流程配置版师
        Map<String, ModelSamplingTaskProocess> samplingTaskProocessMap;
        List<String> taskIdList = getVoList.stream().map(ModelDetailBarcodeGetVo::getSampleingTaskId).toList();
        List<ModelSamplingTaskProocess> samplingTaskProocesses = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskIdList(taskIdList).processCode(DataProcessConfigType.PATTERN_MAKER.getCode()).build());
        if (CollUtil.isNotEmpty(samplingTaskProocesses)){
            samplingTaskProocessMap = samplingTaskProocesses.stream().collect(Collectors.toMap(ModelSamplingTaskProocess::getSampleingTaskId, Function.identity(),(k1,k2)->k2));
        }else {
            samplingTaskProocessMap = new HashMap<>();
        }

        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().idList(taskIdList).build());
        Map<String, ModelSamplingTask> modelSamplingTaskMap = Optional.ofNullable(modelSamplingTasks).orElseGet(List::of)
                .stream().collect(Collectors.toMap(ModelSamplingTask::getId, Function.identity()));

        //返回列表组装
        String sponsorshipFlag = "赞助";
        getVoList.forEach(f -> {
            ModelViewDto modelViewDto = modelViewDtoMap.get(f.getModelId());
            if (ObjectUtil.isNotEmpty(modelViewDto)) {
                String brandName = Optional.ofNullable(modelViewDto.getBrandName()).orElse("");
                ModelSamplingTask modelSamplingTask = modelSamplingTaskMap.get(f.getSampleingTaskId());

                f.setModelCode(modelViewDto.getModelCode());
                f.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                f.setBrandName(brandName);
                // 样衣工厂: 品牌名称包含赞助则ANTA_SPORTS, 否则ANTA_ENTITY
                f.setSampleFactoryName(brandName.contains(sponsorshipFlag) ? SampleFactoryEnum.ANTA_SPORTS.getName() : SampleFactoryEnum.ANTA_ENTITY.getName());
                f.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                if (modelSamplingTask != null){
                    f.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName() + Optional.ofNullable(modelSamplingTask.getFrequency()).filter(of -> --of > 0).map(om -> "(" + --om + ")").orElse(""));
                    f.setDeliveryDate(modelSamplingTask.getDeliveryTime());
                }
                f.setSexDictionaryDetailName(modelViewDto.getSexDictionaryDetailName());
                f.setUdClothingDictionaryDetailName(modelViewDto.getUdClothingDictionaryDetailName());
                f.setKnitWovenDictionaryDetailName(modelViewDto.getKnitWovenDictionaryDetailName());
                f.setImgUrlList(modelViewDto.getImgUrlList());
            }
            f.setQrCode(ScanCodeType.YY.getCode() + f.getSampleNo());
            ModelSamplingTaskProocess samplingTaskProocess = samplingTaskProocessMap.get(f.getSampleingTaskId());
            if (samplingTaskProocess != null){
                f.setMarkerName(samplingTaskProocess.getConfirmUserName());
            }
        });
    }
}
