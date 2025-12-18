package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.pdm.dto.query.ModelBarcodeQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelBarcodeViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.ModelBarcodeBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.entity.ModelBarcode;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.mapper.ModelBarcodeMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.ModelBarcodeService;
import com.cnatii.mom.pdm.vo.output.ModelBarcodeGetVo;
import com.cnatii.mom.pdm.vo.query.ModelBarcodeQueryVo;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款条码码表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@RequiredArgsConstructor
public class ModelBarcodeServiceImpl implements ModelBarcodeService {
    private final ModelBarcodeBiz biz;
    private final ModelSamplingTaskBiz taskBiz;
    private final ProductModelClient productModelClient;

    @Override
    public RestResult<List<ModelBarcodeGetVo>> queryPage(ModelBarcodeQueryVo queryModelBarcodeVo) {


        //1、信息转换处理
        ModelBarcodeQueryDto queryModelBarcodeDto = ModelBarcodeMapper.INSTANCE.queryVo2Dto(queryModelBarcodeVo);

        //2、查询处理
        PageInfo<ModelBarcodeViewDto> pageInfo = biz.queryModelBarcodePage(queryModelBarcodeDto);
        if (pageInfo == null) {
            return RestResult.success(null);
        }
        List<ModelBarcodeGetVo> getVoList = ModelBarcodeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        initListResult(getVoList);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);

    }

    @Override
    public List<ModelBarcodeGetVo> queryList(ModelBarcodeQueryVo queryModelBarcodeVo) {

        //1、信息转换处理
        ModelBarcodeQueryDto queryModelBarcodeDto = ModelBarcodeMapper.INSTANCE.queryVo2Dto(queryModelBarcodeVo);

        //2、查询处理
        List<ModelBarcode> viewDtoList = biz.queryList(queryModelBarcodeDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return null;
        }
        List<ModelBarcodeGetVo> getVoList = ModelBarcodeMapper.INSTANCE.entityList2VoList(viewDtoList);
        initListResult(getVoList);

        return getVoList;
    }

    /**
     * 领料缝制扫码-领料缝制查询款条码数据
     * @param queryModelBarcodeDto
     * @return
     */
    @Override
    public ModelBarcodeGetVo queryModelBarcode(ModelBarcodeQueryDto queryModelBarcodeDto) {
        //校验id是否为空字符串
        if (StrUtil.isBlank(queryModelBarcodeDto.getId())){
            throw new ServiceException("款条码主键未传");
        }
        ModelBarcode modelBarcode = biz.queryById(queryModelBarcodeDto.getId());
        if (ObjectUtil.isEmpty(modelBarcode)){
            throw new ServiceException("当前二维码不存在,请查看是否被删除");
        }
        ModelBarcodeGetVo barcodeGetVo = ModelBarcodeMapper.INSTANCE.entity2Vo(modelBarcode);



        initListResult(Collections.singletonList(barcodeGetVo));


        return barcodeGetVo;
    }


    private void initListResult(List<ModelBarcodeGetVo> getVoList) {
        //查询款组装数据
        List<String> modelIdList = getVoList.stream().map(ModelBarcodeGetVo::getModelId).distinct().toList();
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));

        Map<String, ModelSamplingTask> modelSamplingTaskMap;
        List<String> sampleingTaskIdList = getVoList.stream().map(ModelBarcodeGetVo::getSampleingTaskId).filter(ObjectUtil::isNotEmpty).distinct().toList();
        if (CollectionUtil.isNotEmpty(sampleingTaskIdList)) {
            List<ModelSamplingTask> modelSamplingTasks = taskBiz.queryList(ModelSamplingTaskQueryDto.builder().idList(sampleingTaskIdList).build());
            modelSamplingTaskMap = modelSamplingTasks.stream().collect(Collectors.toMap(ModelSamplingTask::getId, Function.identity()));
        } else {
            modelSamplingTaskMap = new HashMap<>();
        }

        //返回列表组装
        getVoList.forEach(f -> {
            ModelViewDto modelViewDto = modelViewDtoMap.get(f.getModelId());
            if (ObjectUtil.isNotEmpty(modelViewDto)){
                ModelSamplingTask modelSamplingTask = modelSamplingTaskMap.getOrDefault(f.getSampleingTaskId(), new ModelSamplingTask());
                //填充对应的款式数据
                f.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                f.setBrandName(modelViewDto.getBrandName());
                f.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                f.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName() + Optional.ofNullable(modelSamplingTask.getFrequency()).filter(of -> --of > 0).map(om -> "(" + --om + ")").orElse(""));
                f.setSexDictionaryDetailName(modelViewDto.getSexDictionaryDetailName());
                f.setUdClothingDictionaryDetailName(modelViewDto.getUdClothingDictionaryDetailName());
                f.setKnitWovenDictionaryDetailName(modelViewDto.getKnitWovenDictionaryDetailName());
                f.setDeliveryDate(modelViewDto.getDeliveryDate());
                f.setUrgentFlag(modelViewDto.getUrgentFlag());
                f.setImgUrlList(modelViewDto.getImgUrlList());
            }
            f.setQrCode(ScanCodeType.KT.getCode()+f.getId());
        });
    }
}
