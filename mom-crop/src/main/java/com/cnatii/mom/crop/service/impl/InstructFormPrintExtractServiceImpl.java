package com.cnatii.mom.crop.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.InstructFormPrintExtractAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintExtractQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintExtractViewDto;
import com.cnatii.mom.common.enums.crop.CropPrintType;
import com.cnatii.mom.crop.biz.InstructFormPrintBiz;
import com.cnatii.mom.crop.biz.InstructFormPrintExtractBiz;
import com.cnatii.mom.crop.biz.SupermarketBiz;
import com.cnatii.mom.crop.entity.InstructFormPrint;
import com.cnatii.mom.crop.entity.InstructFormPrintExtract;
import com.cnatii.mom.crop.entity.Supermarket;
import com.cnatii.mom.crop.service.InstructFormPrintExtractService;
import com.cnatii.mom.crop.service.SupermarketService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁片抽包记录 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-08-13
 */
@Service
public class InstructFormPrintExtractServiceImpl implements InstructFormPrintExtractService {

    @Resource
    private  InstructFormPrintExtractBiz biz;
    @Resource
    private InstructFormPrintBiz printBiz;
    @Resource
    private SupermarketBiz supermarketBiz;
    @Resource
    private SupermarketService supermarketService;


    /**
     * 查询裁片抽包记录列表
     * @param queryDto
     * @return
     */
    @Override
    public List<InstructFormPrintExtractViewDto> queryPrintList(InstructFormPrintExtractQueryDto queryDto) {

        //校验扫码菲票数据
        if (StrUtil.isBlank(queryDto.getInstructFormPrintId())){
            throw new ServiceException("扫码菲票主键未传");
        }
        //查询菲票
        InstructFormPrint instructFormPrint = printBiz.queryById(queryDto.getInstructFormPrintId());
        if (instructFormPrint == null){
            throw new ServiceException("查询不到菲票数据");
        }

        //查询历史抽包数据
        List<Integer> historyExtractCodeList = new ArrayList<>();
        List<InstructFormPrintExtract> printExtracts = biz.queryList(InstructFormPrintExtractQueryDto.builder()
                .modelId(instructFormPrint.getModelId())
                .bedNumber(instructFormPrint.getBedNumber())
                .countryId(instructFormPrint.getCountryIdJoint())
                .articleNo(instructFormPrint.getArticleNo())
                .measures(instructFormPrint.getMeasures())
                .measuresSort(instructFormPrint.getMeasuresSort())
                .partCode(instructFormPrint.getPartCode())
                .build());
        if(CollUtil.isNotEmpty(printExtracts)){
            printExtracts.forEach(printExtract -> {
                List<Integer> list = Arrays.stream(printExtract.getExtractCode().split("/")).map(Integer::parseInt).toList();
                historyExtractCodeList.addAll(list);
            });
        }

        //转换数据
        InstructFormPrintExtractViewDto printExtractViewDto = InstructFormPrintExtractViewDto
                .builder()
                .modelId(instructFormPrint.getModelId())
                .modelCode(instructFormPrint.getModelCode())
                .articleNo(instructFormPrint.getArticleNo())
                .color(instructFormPrint.getColor())
                .measures(instructFormPrint.getMeasures())
                .measuresSort(instructFormPrint.getMeasuresSort())
                .partCode(instructFormPrint.getPartCode())
                .styleClassifyName("")
                .bedNumber(instructFormPrint.getBedNumber())
                .countryId(instructFormPrint.getCountryIdJoint())
                .countryCode(instructFormPrint.getCountryCodeJoint())
                .countryName(instructFormPrint.getCountry())
                .instructFormPrintId(instructFormPrint.getId())
                .printType(instructFormPrint.getPrintType())
                .number(instructFormPrint.getNumber())
                .code(instructFormPrint.getCode())
                .pgNumber(instructFormPrint.getPgNumber())
                .minPgNumber(instructFormPrint.getMinPgNumber())
                .nextId(instructFormPrint.getNextId())
                .build();

        //处理抽取件数
        String[] codeSplit = instructFormPrint.getCode().split("-");
        int startCodeInt = Integer.parseInt(codeSplit[0]);
        int endCodeInt = Integer.parseInt(codeSplit[1]);
        //获取编号列表
        int i = endCodeInt - startCodeInt;
        //解析转换编码
        List<Integer> printCodeList = new ArrayList<>();
        for (int j = 0; j <= i; j++) {
            if (!historyExtractCodeList.contains(startCodeInt + j)){
                printCodeList.add(startCodeInt + j);
            }
        }
        //校验一下，实际不会这样
        if (CollUtil.isEmpty(printCodeList)){
            throw new ServiceException("该包次全部抽取完不可抽取");
        }
        printExtractViewDto.setPrintCodeList(printCodeList);

        return List.of(printExtractViewDto);
    }

    /**
     * 查询裁片抽包记录列表
     * @param queryDto
     * @return
     */
    @Override
    public PageInfo<InstructFormPrintExtractViewDto> queryInstructFormPrintExtractPage(InstructFormPrintExtractQueryDto queryDto) {

        PageInfo<InstructFormPrintExtractViewDto> pageInfo = biz.queryInstructFormPrintExtractPage(queryDto);
        if (pageInfo == null){
            return null;
        }

        List<String> list = pageInfo.getList().stream().map(InstructFormPrintExtractViewDto::getInstructFormPrintId).distinct().toList();
        List<InstructFormPrint> instructFormPrints = printBiz.queryList(InstructFormPrintQueryDto.builder().idList(list).build());
        Map<String, InstructFormPrint> instructFormPrintMap = instructFormPrints.stream().collect(Collectors.toMap(InstructFormPrint::getId, Function.identity()));


        pageInfo.getList().forEach(item -> {
            if (instructFormPrintMap.containsKey(item.getInstructFormPrintId())){
                item.setNextId(instructFormPrintMap.get(item.getInstructFormPrintId()).getNextId());
            }
        });



        return pageInfo;
    }

    /**
     * 新增裁片抽包记录
     * @param addDto
     * @return
     */
    @Override
    public Boolean add(InstructFormPrintExtractAddDto addDto) {

        //查询菲票数据进行填充
        InstructFormPrint instructFormPrint = printBiz.queryById(addDto.getInstructFormPrintId());
        if (instructFormPrint == null){
            throw new ServiceException("查询不到菲票数据");
        }

        if (CollUtil.isEmpty(addDto.getExtractCodeList()) && addDto.getExtractNumber() == null){
            throw new ServiceException("请选择抽取件数");
        }

        //转换数据
        InstructFormPrintExtractAddDto printExtractAddDto = InstructFormPrintExtractAddDto
                .builder()
                .modelId(instructFormPrint.getModelId())
                .modelCode(instructFormPrint.getModelCode())
                .articleNo(instructFormPrint.getArticleNo())
                .color(instructFormPrint.getColor())
                .measures(instructFormPrint.getMeasures())
                .measuresSort(instructFormPrint.getMeasuresSort())
                .partCode(instructFormPrint.getPartCode())
                .styleClassifyName("")
                .bedNumber(instructFormPrint.getBedNumber())
                .countryId(instructFormPrint.getCountryIdJoint())
                .countryCode(instructFormPrint.getCountryCodeJoint())
                .countryName(instructFormPrint.getCountry())
                .instructFormPrintId(instructFormPrint.getId())
                .printType(instructFormPrint.getPrintType())
                .number(instructFormPrint.getNumber())
                .code(instructFormPrint.getCode())
                .pgNumber(instructFormPrint.getPgNumber())
                .memo(addDto.getMemo())
                .build();


        if (addDto.getExtractCodeList() != null){
            //直接选中对应编号
            printExtractAddDto.setExtractNumber(addDto.getExtractCodeList().size());
            printExtractAddDto.setExtractCode(addDto.getExtractCodeList().stream().map(String::valueOf).collect(Collectors.joining("/")));
        }else if (addDto.getExtractNumber() != null){
            //直接填写数量
            printExtractAddDto.setExtractNumber(addDto.getExtractNumber());
            //没有选中对应的编号直接取最后的编号
            List<Integer> extractCodeList = addDto.getPrintCodeList().subList(addDto.getPrintCodeList().size() - addDto.getExtractNumber(), addDto.getPrintCodeList().size());
            printExtractAddDto.setExtractCode(extractCodeList.stream().map(String::valueOf).collect(Collectors.joining("/")));

            //下面用
            addDto.setExtractCodeList(extractCodeList);
        }

        //扣减全部菲票、库存对应包的数量
        //查询历史抽包数据
        List<InstructFormPrint> printList = printBiz.queryList(InstructFormPrintQueryDto.builder()
                .cropInstructFormBedId(instructFormPrint.getCropInstructFormBedId())
                .measures(instructFormPrint.getMeasures())
                .measuresSort(instructFormPrint.getMeasuresSort())
                .build());

        //过滤大包直接扣减
        List<InstructFormPrint> formPrints = printList.stream().filter(print -> print.getPrintType().equals(CropPrintType.CLOTH_PRINT.getValue())).toList();
        formPrints.forEach(f -> f.setNumber(f.getNumber() - printExtractAddDto.getExtractNumber()));
        printBiz.updateBatchById(formPrints);


        //校验当前传入的是小包还是大包(小包直接扣减对应的数量，如果是大包则需要校验对应的编码)
        if (instructFormPrint.getPrintType().equals(CropPrintType.MIN.getValue())){
            //过滤出小包直接扣减
            List<InstructFormPrint> minFormPrints = printList.stream()
                    .filter(print -> print.getPrintType().equals(CropPrintType.MIN.getValue())
                            && print.getCode().equals(instructFormPrint.getCode())).toList();
            minFormPrints.forEach(f -> f.setNumber(f.getNumber() - printExtractAddDto.getExtractNumber()));
            printBiz.updateBatchById(formPrints);
        }else {
            //大包(根据编码过滤对应的包次)

            //解析对应编号抽包了多少数量
            //过滤出小包直接扣减
            List<InstructFormPrint> minFormPrints = printList.stream()
                    .filter(print -> print.getPrintType().equals(CropPrintType.MIN.getValue())).toList();
            //编码code以及对应的数量
            List<String> list = minFormPrints.stream().map(InstructFormPrint::getCode).distinct().toList();
            //解析对应编号抽包了多少数量
            HashMap<String, Integer> codeAndExtractNumberMap = new HashMap<>();
            for (String code : list) {
                String[] codeSplitList = code.split("-");
                int startNum = Integer.parseInt(codeSplitList[0]);
                int endNum = Integer.parseInt(codeSplitList[1]);

                List<Integer> extractCodeList = addDto.getExtractCodeList();
                long count = extractCodeList.stream().filter(f -> f >= startNum && f <= endNum).count();
                if (count == 0){
                    continue;
                }
                //对应编号扣减数据
                codeAndExtractNumberMap.put(code, (int) count);
            }

            //过滤出小包直接扣减
            List<InstructFormPrint> instructFormPrints = minFormPrints.stream()
                    .filter(print -> codeAndExtractNumberMap.containsKey(print.getCode()))
                    .map(m -> m.setNumber(m.getNumber() - codeAndExtractNumberMap.get(m.getCode())))
                    .toList();
            if (CollUtil.isNotEmpty(instructFormPrints) && !instructFormPrints.isEmpty()){
                printBiz.updateBatchById(instructFormPrints);
            }
        }

        //查询裁片库存,如果已入库扣减对应库存
        List<Supermarket> supermarkets = supermarketBiz.queryList(CropSupermarketQueryDto.builder().instructFormPrintIdList(formPrints.stream().map(InstructFormPrint::getId).toList()).build());
        if (CollUtil.isNotEmpty(supermarkets)){
            List<CropSupermarketModifyDto> modifyDtos = supermarkets.stream().map(supermarket -> CropSupermarketModifyDto.builder().id(supermarket.getId())
                    .instructFormPrintId(instructFormPrint.getId())
                    .number(printExtractAddDto.getExtractNumber())
                    .build()).toList();
            supermarketService.batchUpdate(modifyDtos);
        }

        return biz.add(printExtractAddDto);
    }

}
