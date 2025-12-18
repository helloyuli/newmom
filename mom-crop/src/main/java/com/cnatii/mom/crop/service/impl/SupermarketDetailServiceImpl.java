package com.cnatii.mom.crop.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketDetailQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketDetailViewDto;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.crop.biz.InstructFormPrintBiz;
import com.cnatii.mom.crop.biz.SupermarketBiz;
import com.cnatii.mom.crop.biz.SupermarketDetailBiz;
import com.cnatii.mom.crop.entity.InstructFormPrint;
import com.cnatii.mom.crop.entity.Supermarket;
import com.cnatii.mom.crop.entity.SupermarketDetail;
import com.cnatii.mom.crop.mapper.SupermarketDetailMapper;
import com.cnatii.mom.crop.service.SupermarketDetailService;
import com.cnatii.mom.crop.vo.output.SupermarketDetailGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁片超市详情 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-11-10
 */
@Service
public class SupermarketDetailServiceImpl implements SupermarketDetailService {
    private final SupermarketDetailBiz biz;

    private final SupermarketBiz supermarketBiz;

    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private InstructFormPrintBiz instructFormPrintBiz;

    @Autowired
    public SupermarketDetailServiceImpl(SupermarketDetailBiz biz, SupermarketBiz supermarketBiz) {
        this.biz = biz;
        this.supermarketBiz = supermarketBiz;
    }

    /**
     * 分页查询出入库明细
     *
     * @param queryDto 查询dto
     * @return
     */
    @Override
    public PageInfo<CropSupermarketDetailViewDto> querySupermarketDetailPage(CropSupermarketDetailQueryDto queryDto) {
        queryInit(queryDto);
        PageInfo<CropSupermarketDetailViewDto> dtoPageInfo = biz.querySupermarketDetailPage(queryDto);
        if (dtoPageInfo == null){
            return null;
        }
        List<CropSupermarketDetailViewDto> dtoPageInfoList = dtoPageInfo.getList();
        List<Supermarket> supermarkets = supermarketBiz.queryList(CropSupermarketQueryDto.builder().idList(dtoPageInfoList.stream().map(CropSupermarketDetailViewDto::getSupermarketId).distinct().toList()).build());
        Map<String, Supermarket> supermarketMap = supermarkets.stream().collect(Collectors.toMap(Supermarket::getId, Function.identity()));


        //查询菲票
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder()
                .idList(dtoPageInfoList.stream().map(CropSupermarketDetailViewDto::getInstructFormPrintId).distinct().toList())
                .build());
        Map<String, InstructFormPrint> instructFormPrintMap = instructFormPrints.stream().collect(Collectors.toMap(InstructFormPrint::getId, Function.identity()));


        //查询子级菲票
        Map<String, List<InstructFormPrint>> parentIdGroup = new HashMap<>();
        List<InstructFormPrint> parentInstructPrintList = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().parentIdList(dtoPageInfoList.stream().map(CropSupermarketDetailViewDto::getInstructFormPrintId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(parentInstructPrintList)){
            parentIdGroup.putAll(parentInstructPrintList.stream().collect(Collectors.groupingBy(InstructFormPrint::getParentId)));
        }


        //查询款式
        Map<String, ModelViewDto> modelViewDtoMap = getStringModelViewDtoMap(supermarkets);

        dtoPageInfoList.forEach(dto -> {
            if (supermarketMap.containsKey(dto.getSupermarketId())){
                Supermarket supermarket = supermarketMap.get(dto.getSupermarketId());
                dto.setModelPartName(supermarket.getModelPartName());
                dto.setModelPartCode(supermarket.getModelPartCode());
                dto.setInOutTypeName(dto.getInOutType() == 1? "入库" : "出库");
                dto.setNextId(supermarket.getNextId());
                dto.setPackageNumber(supermarket.getPackageNumber());
                dto.setLocationName(supermarket.getLocationName());
                dto.setCarCode(supermarket.getCarCode());
                dto.setCarType(supermarket.getCarType());
                dto.setArticleNo(supermarket.getArticleNo());
                dto.setModelCode(supermarket.getModelCode());
                dto.setStyleClassifyName(supermarket.getStyleClassifyName());
                dto.setDeptName(supermarket.getDeptName());
                dto.setCountryName(supermarket.getCountryName());
                dto.setMeasuresSort(supermarket.getMeasuresSort());

                if (instructFormPrintMap.containsKey(dto.getInstructFormPrintId())){
                    InstructFormPrint instructFormPrint = instructFormPrintMap.get(dto.getInstructFormPrintId());
                    dto.setMeasuresSort(instructFormPrint.getMeasuresSort());
                }
                if (modelViewDtoMap.containsKey(supermarket.getModelId())){
                    ModelViewDto modelViewDto = modelViewDtoMap.get(supermarket.getModelId());
                    dto.setBrandName(modelViewDto.getBrandName());
                    dto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                }
            }

            List<InstructFormPrint> formPrints = parentIdGroup.get(dto.getInstructFormPrintId());
            if (CollUtil.isNotEmpty(formPrints)){
                dto.setMinPackageNum(formPrints.size());
                dto.setMinPackageNumberJoin(formPrints.stream().map(InstructFormPrint::getPackageNumber).distinct().collect(Collectors.joining(",")));

            }
        });

        return dtoPageInfo;
    }

    /**
     * 查询条件初始化
     *
     * @param queryDto 查询dto
     */
    private void queryInit(CropSupermarketDetailQueryDto queryDto) {
        if (StrUtil.isNotBlank(queryDto.getModelPartName()) ||
                StrUtil.isNotBlank(queryDto.getModelCode()) ||
                queryDto.getNextId() != null) {
            // 查询裁片超市
            List<Supermarket> supermarkets = supermarketBiz.queryList(CropSupermarketQueryDto
                    .builder()
                    .modelCode(queryDto.getModelCode())
                    .modelPartName(queryDto.getModelPartName())
                    .nextId(queryDto.getNextId())
                    .build());
            if (CollUtil.isNotEmpty(supermarkets)) {
                queryDto.setSupermarketIdList(supermarkets.stream().map(Supermarket::getId).distinct().toList());
            }
        }
    }

    /**
     * 导出excel
     * @param response
     * @param querySupermarketDetailDto
     */
    @Override
    public void exportXls(HttpServletResponse response, CropSupermarketDetailQueryDto querySupermarketDetailDto) {
        List<CropSupermarketDetailViewDto> supermarketDetails = biz.selectListComb(querySupermarketDetailDto);
        if (CollUtil.isEmpty(supermarketDetails)){
            throw new ServiceException("查询不到导出数据");
        }

        List<SupermarketDetailGetVo> getVoList = SupermarketDetailMapper.INSTANCE.viewDtoList2Vo(supermarketDetails);

        ExcelUtil.exportExcel(getVoList, "裁片出入库明细", SupermarketDetailGetVo.class, response);
    }

    private Map<String, ModelViewDto> getStringModelViewDtoMap(List<Supermarket> supermarkets) {
        Map<String, ModelViewDto> modelViewDtoMap;
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(supermarkets.stream().map(Supermarket::getModelId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(modelViewDtos)){
            modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }else {
            modelViewDtoMap = new HashMap<>();
        }
        return modelViewDtoMap;
    }
}
