package com.cnatii.mom.crop.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.DispatchReturnSupplierAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructFormPrintAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.query.DispatchReturnSupplierQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.view.DispatchReturnSupplierViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.data.client.DataCustomerClient;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.enums.crop.CropPrintType;
import com.cnatii.mom.crop.biz.DispatchBiz;
import com.cnatii.mom.crop.biz.DispatchReturnSupplierBiz;
import com.cnatii.mom.crop.biz.InstructFormPrintBiz;
import com.cnatii.mom.crop.biz.SupermarketBiz;
import com.cnatii.mom.crop.entity.Dispatch;
import com.cnatii.mom.crop.entity.DispatchReturnSupplier;
import com.cnatii.mom.crop.entity.InstructFormPrint;
import com.cnatii.mom.crop.entity.Supermarket;
import com.cnatii.mom.crop.mapper.InstructFormPrintMapper;
import com.cnatii.mom.crop.service.DispatchReturnSupplierService;
import com.cnatii.mom.crop.service.SupermarketService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁片验片退供应商 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Service
public class DispatchReturnSupplierServiceImpl implements DispatchReturnSupplierService {

    @Resource
    private InstructFormPrintBiz instructFormPrintBiz;

    @Resource
    private DispatchReturnSupplierBiz dispatchReturnSupplierBiz;

    @Resource
    private DataCustomerClient dataCustomerClient;

    @Resource
    private SupermarketService supermarketService;
    @Resource
    private SupermarketBiz supermarketBiz;

    @Resource
    private DispatchBiz dispatchBiz;
    /**
     * 查询需要退供应商的菲票数据
     * @param queryDispatchReturnSupplierDto
     * @return
     */
    @Override
    public List<InstructFormPrintViewDto> queryPrintList(DispatchReturnSupplierQueryDto queryDispatchReturnSupplierDto) {

        if (StrUtil.isBlank(queryDispatchReturnSupplierDto.getInstructFormPrintId())){
            throw new ServiceException("菲票码必填");
        }

        //查询菲票
        InstructFormPrint instructFormPrint = instructFormPrintBiz.queryById(queryDispatchReturnSupplierDto.getInstructFormPrintId());
        if (instructFormPrint == null || StrUtil.isBlank(instructFormPrint.getCropInstructFormMarkerPropId())){
            throw new ServiceException("查询不到菲票数据");
        }
        //如果是扫码小包，则查询父级菲票
        if (instructFormPrint.getPrintType().equals(CropPrintType.MIN.getValue())){
            instructFormPrint = instructFormPrintBiz.queryById(instructFormPrint.getParentId());
        }

        //校验是否外发过，入外发不退供
        Dispatch dispatch = dispatchBiz.queryByModel(CropDispatchQueryDto.builder().instructFormPrintId(instructFormPrint.getId()).build());
        if (dispatch == null){
            throw new ServiceException("当前裁片未外发过不可退供应商");
        }

        if (StrUtil.isBlank(dispatch.getCustomerId())){
            //如果没有供应商，直接返回
            List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().parentId(instructFormPrint.getId()).build());
            if (CollUtil.isNotEmpty(instructFormPrints)){
                instructFormPrint.setMinPgNumber(instructFormPrints.size());
            }
            //查询是否已退供
            DispatchReturnSupplier dispatchReturnSupplier = dispatchReturnSupplierBiz.queryByModel(DispatchReturnSupplierQueryDto.builder().fallbackStatus(Boolean.FALSE).instructFormPrintId(instructFormPrint.getId()).build());
            if (dispatchReturnSupplier != null){
                throw new ServiceException("该包次已退供应商");
            }
            //转换数据
            InstructFormPrintViewDto formPrintViewDto = InstructFormPrintMapper.INSTANCE.entity2ViewDto(instructFormPrint);

            return List.of(formPrintViewDto);
        }else {
            //有供应商查询关联该供应商的数据
            List<Dispatch> dispatches = dispatchBiz.queryList(CropDispatchQueryDto
                    .builder()
                    .modelId(dispatch.getModelId())
                    .articleNo(dispatch.getArticleNo())
                    .customerId(dispatch.getCustomerId())
                    .startDeliveryTime(LocalDateTime.of(LocalDate.from(dispatch.getDeliveryTime()), LocalDateTime.MIN.toLocalTime()))
                    .endDeliveryTime(LocalDateTime.of(LocalDate.from(dispatch.getDeliveryTime()), LocalDateTime.MAX.toLocalTime()))
                    .build());

            List<String> printIdList = dispatches.stream().map(Dispatch::getInstructFormPrintId).distinct().toList();

            //查询是否已退供
            List<DispatchReturnSupplier> dispatchReturnSupplierList = dispatchReturnSupplierBiz.queryList(DispatchReturnSupplierQueryDto
                    .builder()
                    .fallbackStatus(Boolean.FALSE)
                    .instructFormPrintIdList(printIdList)
                    .build());
            //过滤已经退供
            if (CollUtil.isNotEmpty(dispatchReturnSupplierList)){
                List<String> fileterPrintIdList = dispatchReturnSupplierList.stream().map(DispatchReturnSupplier::getInstructFormPrintId).toList();
                printIdList = printIdList.stream().filter(f -> !fileterPrintIdList.contains(f)).toList();
            }

            //查询剩余需要带出来的菲票数据
            List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().idList(printIdList).build());
            Map<String, Long> childCountMap;
            List<InstructFormPrint> childInstructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().parentIdList(printIdList).build());
            if (CollUtil.isNotEmpty(childInstructFormPrints)){
                childCountMap = childInstructFormPrints.stream().collect(Collectors.groupingBy(InstructFormPrint::getParentId, Collectors.counting()));
            }else {
                childCountMap = new HashMap<>();
            }
            List<InstructFormPrintViewDto> formPrintViewDtos = InstructFormPrintMapper.INSTANCE.entityList2ViewDtoList(instructFormPrints);
            formPrintViewDtos.forEach(f->{
                f.setMinPgNumber(childCountMap.getOrDefault(f.getId(), 0L).intValue());
            });
            return formPrintViewDtos;
        }
    }


    /**
     * 查询退供记录
     * @param queryDispatchReturnSupplierDto
     * @return
     */
    @Override
    public PageInfo<DispatchReturnSupplierViewDto> queryDispatchReturnSupplierPage(DispatchReturnSupplierQueryDto queryDispatchReturnSupplierDto) {

        PageInfo<DispatchReturnSupplierViewDto> viewDtoPageInfo = dispatchReturnSupplierBiz.queryDispatchReturnSupplierPage(queryDispatchReturnSupplierDto);
        if (viewDtoPageInfo == null){
            return null;
        }

        List<String> printIdList = viewDtoPageInfo.getList().stream().map(DispatchReturnSupplierViewDto::getInstructFormPrintId).distinct().toList();
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().idList(printIdList).build());
        if (CollUtil.isEmpty(instructFormPrints)){
            //菲票被删了查询不到不做处理
            return viewDtoPageInfo;
        }
        Map<String, InstructFormPrint> instructFormPrintMap = instructFormPrints.stream().collect(Collectors.toMap(InstructFormPrint::getId, Function.identity()));

        //查询小包数
        Map<String, Long> parentIdCountGroup;
        List<InstructFormPrint> instructFormPrints1 = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().parentIdList(printIdList).build());
        if (CollUtil.isNotEmpty(instructFormPrints1)){
            parentIdCountGroup = instructFormPrints1.stream().collect(Collectors.groupingBy(InstructFormPrint::getParentId, Collectors.counting()));
        }else {
            parentIdCountGroup = new HashMap<>();
        }

        viewDtoPageInfo.getList().forEach(f ->{
            if (instructFormPrintMap.containsKey(f.getInstructFormPrintId())){
                InstructFormPrint instructFormPrint = instructFormPrintMap.get(f.getInstructFormPrintId());
                //菲票数据
                f.setCountryName(instructFormPrint.getCountry());
                f.setCountry(instructFormPrint.getCountry());
                f.setPrintCustomerName(instructFormPrint.getCustomerName());
                f.setFlowDirection(instructFormPrint.getFlowDirection());
                //小包数量
                Long aLong = parentIdCountGroup.get(f.getInstructFormPrintId());
                f.setMinPgNumber(aLong == null ? 0 : aLong.intValue());
            }

        });


        return viewDtoPageInfo;
    }

    /**
     * 批量新增退供应商
     * @param batchAddList
     * @return
     */
    @Override
    public Boolean batchAddList(List<DispatchReturnSupplierAddDto> batchAddList) {

        //查询供应商
        String customerId = batchAddList.get(0).getCustomerId();
        DataCustomerViewDto dataCustomerViewDto = dataCustomerClient.queryById(customerId);
        if (dataCustomerViewDto == null){
            throw new ServiceException("供应商不存在");
        }

        //查询菲票
        InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto.builder()
                .idList(batchAddList.stream().map(DispatchReturnSupplierAddDto::getInstructFormPrintId).toList())
                .build();
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(printQueryDto);
        if (CollUtil.isEmpty(instructFormPrints)){
            throw new ServiceException("查询不到菲票数据");
        }
        Map<String, InstructFormPrint> instructFormPrintMap = instructFormPrints.stream().collect(Collectors.toMap(InstructFormPrint::getId, Function.identity()));


        //查询裁片数据
        Map<String, Supermarket> supermarketMap;
        List<Supermarket> supermarkets = supermarketBiz.queryList(CropSupermarketQueryDto.builder().instructFormPrintIdList(instructFormPrints.stream().map(InstructFormPrint::getId).toList()).build());
        if (supermarkets != null){
            supermarketMap = supermarkets.stream().collect(Collectors.toMap(Supermarket::getInstructFormPrintId, Function.identity(),(k1,k2)-> k1));
        }else {
            supermarketMap = new HashMap<>();
        }

        //扣减库存
        List<CropSupermarketModifyDto> modifyDtos = new ArrayList<>();
        //退供新增处理
        for (DispatchReturnSupplierAddDto supplierAddDto : batchAddList) {
            //新增退供应商数据
            InstructFormPrint instructFormPrint = instructFormPrintMap.get(supplierAddDto.getInstructFormPrintId());

            supplierAddDto.setArticleNo(instructFormPrint.getArticleNo())
                    .setMeasures(instructFormPrint.getMeasures())
                    .setColor(instructFormPrint.getColor())
                    .setModelPartId(instructFormPrint.getModelPartId())
                    .setModelPartCode(instructFormPrint.getModelPartCode())
                    .setModelPartName(instructFormPrint.getModelPartName())
                    .setModelId(instructFormPrint.getModelId())
                    .setModelCode(instructFormPrint.getModelCode())
                    .setPartCode(instructFormPrint.getPartCode())
                    .setNextId(instructFormPrint.getNextId())
                    .setNumber(instructFormPrint.getNumber())
                    .setBedNumber(instructFormPrint.getBedNumber())
                    .setCode(instructFormPrint.getCode())
                    .setFallbackStatus(Boolean.FALSE)
                    .setCustomerName(dataCustomerViewDto.getName());

            //裁片出库
            Supermarket supermarket = supermarketMap.get(supplierAddDto.getInstructFormPrintId());
            if (supermarket != null && supermarket.getNumber() > 0){
                modifyDtos.add(CropSupermarketModifyDto.builder().id(supermarket.getId())
                        .instructFormPrintId(instructFormPrint.getId())
                        .number(supermarket.getNumber())
                        .build());
            }
        }

        //裁片退供应商，库存扣减(出库)
        if (CollUtil.isNotEmpty(modifyDtos)){
            supermarketService.batchUpdate(modifyDtos);
        }
        return dispatchReturnSupplierBiz.batchAdd(batchAddList);
    }
}
