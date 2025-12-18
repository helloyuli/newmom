package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.crop.client.CropInstructFormClient;
import com.cnatii.mom.common.product.client.ProductModelBomClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingHeaderQueryDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingHeaderViewDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingViewDto;
import com.cnatii.mom.wms.biz.FabricPickingBiz;
import com.cnatii.mom.wms.biz.FabricPickingHeaderBiz;
import com.cnatii.mom.wms.biz.OutReceiptBiz;
import com.cnatii.mom.wms.entity.FabricPicking;
import com.cnatii.mom.wms.service.FabricPickingHeaderService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jodd.util.StringUtil;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 面料领料单主表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-08-09
 */
@Service
public class FabricPickingHeaderServiceImpl implements FabricPickingHeaderService {

    @Resource
    private FabricPickingHeaderBiz biz;

    @Resource
    private FabricPickingBiz fabricPickingBiz;

    @Resource
    private CropInstructFormClient cropInstructFormClient;

    @Resource
    private OutReceiptBiz outReceiptBiz;


    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;

    @Resource
    private ProductModelBomClient productModelBomClient;

    @Resource
    private ProductModelClient modelClient;



    /**
     * 查询面料拣选首页
     *
     * @param queryFabricPickingHeaderDto 查询织物拣选头dto
     * @return {@link PageInfo }<{@link FabricPickingHeaderViewDto }>
     * @author lifuhao
     * @date 2024/08/12 09:50:47
     */
    @Override
    public PageInfo<FabricPickingHeaderViewDto> queryFabricPickingHeaderPage(FabricPickingHeaderQueryDto queryFabricPickingHeaderDto) {
        if (StringUtil.isNotBlank(queryFabricPickingHeaderDto.getCropTaskCode())||StringUtil.isNotBlank(queryFabricPickingHeaderDto.getPartCode())){
            List<FabricPicking> fabricPickings = fabricPickingBiz.queryList(FabricPickingQueryDto.builder()
                    .cropCode(queryFabricPickingHeaderDto.getCropTaskCode())
                    .partCode(queryFabricPickingHeaderDto.getPartCode()).build());
            if (CollUtil.isEmpty(fabricPickings)){
                return null;
            }
            List<String> headIdList = fabricPickings.stream().map(FabricPicking::getFabricPickingHeaderId).distinct().collect(Collectors.toList());
            queryFabricPickingHeaderDto.setIdList(headIdList);
        }
        PageInfo<FabricPickingHeaderViewDto> fabricPickingHeaderViewDtoPageInfo = biz.queryFabricPickingHeaderPage(queryFabricPickingHeaderDto);

        if (fabricPickingHeaderViewDtoPageInfo == null){
           return null;
        }
        List<FabricPickingHeaderViewDto> fabricPickingHeaderViewDtos = fabricPickingHeaderViewDtoPageInfo.getList();
        List<String> modelIdList = fabricPickingHeaderViewDtos.stream().map(FabricPickingHeaderViewDto::getModelId).collect(Collectors.toList());

        List<ModelViewDto> modelViewDtos = modelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelViewDtos)){
            modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getModelId, Function.identity()));
        }

        HashMap<String, String> articleNoAndSuit = new HashMap<>();
        List<ModelColourGroupViewDto> modelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelColourGroupViewDtos)){
            articleNoAndSuit.putAll(modelColourGroupViewDtos.stream().map(m -> m.setSuit(StrUtil.isBlank(m.getSuit())?"":m.getSuit())).collect(Collectors.toMap(m -> m.getModelId() + "-" + m.getColourArticleNo(), ModelColourGroupViewDto::getSuit, (k1, k2) -> k2)));
        }

//        List<String> fabricPickingHeaderIds = fabricPickingHeaderViewDtos.stream().map(FabricPickingHeaderViewDto::getId).collect(Collectors.toList());
//
//        List<OutReceipt> outReceipts = outReceiptBiz.queryList(OutReceiptQueryDto.builder().fabricPickingHeaderIdList(fabricPickingHeaderIds).build());
//        Map<String, OutReceipt> outReceiptMap = new HashMap<>();
//        if (CollUtil.isNotEmpty(outReceipts)){
//            outReceiptMap = outReceipts.stream().collect(Collectors.toMap(OutReceipt::getFabricPickingHeaderId, Function.identity()));
//        }


//        List<FabricPicking> fabricPickings = fabricPickingBiz.queryList(FabricPickingQueryDto.builder().fabricPickingHeaderIdList(fabricPickingHeaderIds).build());
//
//        Map<String, List<FabricPicking>> fabricPickingMap = new HashMap<>();
//        Map<String, List<CropInstructFormViewDto>> cropInstructFormViewDtoMap = new HashMap<>();
//        if (CollUtil.isNotEmpty(fabricPickings)){
//            List<String> instructFormIdList = fabricPickings.stream().map(FabricPicking::getInstructFormId).distinct().collect(Collectors.toList());
//            List<CropInstructFormViewDto> formViewDtos = cropInstructFormClient.queryInitList(CropInstructFormQueryDto.builder().idList(instructFormIdList).build());
//            if (CollUtil.isNotEmpty(formViewDtos)){
//                cropInstructFormViewDtoMap = formViewDtos.stream().collect(Collectors.groupingBy(CropInstructFormViewDto::getId));
//            }
//            fabricPickingMap = fabricPickings.stream().filter(f ->StringUtil.isNotBlank(f.getFabricPickingHeaderId()))
//                    .collect(Collectors.groupingBy(FabricPicking::getFabricPickingHeaderId));
//        }


        Map<String, List<ModelBomViewDto>> modelBomViewDtoMap = new HashMap<>();
        List<ModelBomViewDto> modelBomViewDtos = productModelBomClient.queryList(ModelBomQueryDto.builder()
                .modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelBomViewDtos)){
            modelBomViewDtoMap = modelBomViewDtos.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getMaterialCode() + "-" + s.getPartCode()));
        }

//        Map<String, List<FabricPicking>> finalFabricPickingMap = fabricPickingMap;
//        Map<String, List<CropInstructFormViewDto>> finalCropInstructFormViewDtoMap = cropInstructFormViewDtoMap;
//        Map<String, OutReceipt> finalOutReceiptMap = outReceiptMap;
        Map<String, List<ModelBomViewDto>> finalModelBomViewDtoMap = modelBomViewDtoMap;
        Map<String, ModelViewDto> finalModelViewDtoMap = modelViewDtoMap;
        fabricPickingHeaderViewDtos.forEach(fabricPickingHeaderViewDto -> {
//            if (finalFabricPickingMap.containsKey(fabricPickingHeaderViewDto.getId())){
//                List<FabricPicking> fabricPickingList = finalFabricPickingMap.get(fabricPickingHeaderViewDto.getId());
//                List<String> cropCodes = fabricPickingList.stream().map(FabricPicking::getCropCode).distinct().collect(Collectors.toList());
//                List<String> partCodes = fabricPickingList.stream().map(FabricPicking::getPartCode).distinct().collect(Collectors.toList());
//                fabricPickingHeaderViewDto.setCropTaskCode(String.join("/", cropCodes));
//                fabricPickingHeaderViewDto.setPartCode(String.join("/", partCodes));
//                if(finalCropInstructFormViewDtoMap.containsKey(fabricPickingList.get(0).getInstructFormId())){
//                    List<CropInstructFormViewDto> cropInstructFormViewDtos = finalCropInstructFormViewDtoMap.get(fabricPickingList.get(0).getInstructFormId());
//                    fabricPickingHeaderViewDto.setStageDictionaryDetailName(cropInstructFormViewDtos.get(0).getStageDictionaryDetailName());
//                }
//            }
//            if (finalOutReceiptMap.containsKey(fabricPickingHeaderViewDto.getId())){
//                OutReceipt outReceipt = finalOutReceiptMap.get(fabricPickingHeaderViewDto.getId());
//                fabricPickingHeaderViewDto.setOutReceiptCode(outReceipt.getOutReceiptCode());
//            }

            if (finalModelViewDtoMap.containsKey(fabricPickingHeaderViewDto.getModelId())){
                ModelViewDto modelViewDto = finalModelViewDtoMap.get(fabricPickingHeaderViewDto.getModelId());
                fabricPickingHeaderViewDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                fabricPickingHeaderViewDto.setModelCode(modelViewDto.getModelCode());
            }

            String key = fabricPickingHeaderViewDto.getModelId() + "-" + fabricPickingHeaderViewDto.getMaterialCode()+ "-" + fabricPickingHeaderViewDto.getPartCode();
            if (finalModelBomViewDtoMap.containsKey(key)){
                ModelBomViewDto modelBomViewDto = finalModelBomViewDtoMap.get(key).get(0);
                fabricPickingHeaderViewDto.setFabricFunctionality(modelBomViewDto.getFabricFunctionality());
                fabricPickingHeaderViewDto.setFabricFinish(modelBomViewDto.getFabricFinish());
                fabricPickingHeaderViewDto.setInventoryUnit(modelBomViewDto.getUnit());
                fabricPickingHeaderViewDto.setPartCode(modelBomViewDto.getPartCode());
            }

            fabricPickingHeaderViewDto.setSuit(articleNoAndSuit.get(fabricPickingHeaderViewDto.getModelId() + "-" + fabricPickingHeaderViewDto.getArticleNo()));
        });

        return fabricPickingHeaderViewDtoPageInfo;
    }
}
