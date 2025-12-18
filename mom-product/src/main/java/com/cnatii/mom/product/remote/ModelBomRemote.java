
package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.product.dto.modify.ModelBomModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelBomItemQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomItemViewDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.product.biz.ModelBomBiz;
import com.cnatii.mom.product.biz.ModelBomItemBiz;
import com.cnatii.mom.product.entity.ModelBom;
import com.cnatii.mom.product.entity.ModelBomItem;
import com.cnatii.mom.product.mapper.ModelBomItemMapper;
import com.cnatii.mom.product.mapper.ModelBomMapper;
import com.cnatii.mom.product.service.ModelBomService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * <p>
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@RestController
@RequestMapping("/remote/productModelBom")
public class ModelBomRemote {

    private final ModelBomBiz modelBomBiz;
    private final ModelBomItemBiz modelBomItemBiz;

    private final ModelBomService modelBomService;

    public ModelBomRemote(ModelBomBiz modelBomBiz, ModelBomItemBiz modelBomItemBiz, ModelBomService modelBomService) {
        this.modelBomBiz = modelBomBiz;
        this.modelBomItemBiz = modelBomItemBiz;
        this.modelBomService = modelBomService;
    }


    /**
     * 根据条件查询款式bom列表
     *
     * @param modelBomQueryDto 查询dto
     * @return bom集合
     */
    @PostMapping(value = "/queryList")
    public List<ModelBomViewDto> queryList(@RequestBody ModelBomQueryDto modelBomQueryDto) {

        initQueryDto(modelBomQueryDto);


        List<ModelBom> modelBomList = modelBomBiz.queryList(modelBomQueryDto);
        if (modelBomList == null) {
            return null;
        }

        List<ModelBomViewDto> modelBomViewDtoList = ModelBomMapper.INSTANCE.entityList2ViewDtoList(modelBomList);
//        if (StrUtil.isNotBlank(modelBomQueryDto.getArticleNo())){
//
//            List<String> bomIdList = modelBomList.stream().map(ModelBom::getId).toList();
//            List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().bomIdList(bomIdList).colourArticleNo(modelBomQueryDto.getArticleNo()).build());
//            if (CollUtil.isNotEmpty(modelBomItems)){
//                List<ModelBomItemViewDto> modelBomItemViewDtos = ModelBomItemMapper.INSTANCE.entityList2ViewDtoList(modelBomItems);
//                Map<String, List<ModelBomItemViewDto>> bomItemColorMap = modelBomItemViewDtos.stream().collect(Collectors.groupingBy(ModelBomItemViewDto::getModelBomId));
//                for (ModelBomViewDto modelBomViewDto : modelBomViewDtoList) {
//                    List<ModelBomItemViewDto> itemViewDtos = bomItemColorMap.get(modelBomViewDto.getId());
//                    ModelBomItemViewDto item = itemViewDtos.get(0);
//                    modelBomViewDto.setItemColour(item.getItemColour());
//                    modelBomViewDto.setArticleNo(item.getColourArticleNo());
//                    modelBomViewDto.setColourDetails(item.getColourDetails());
//                    modelBomViewDto.setModelBomItemList(itemViewDtos);
//                }
//            }
//
//
//        }

//        List<String> bomIdList = modelBomList.stream().map(ModelBom::getId).toList();
        //查询全部的bom明细数据，在代码内存进行比对
        List<String> modelIdList = modelBomList.stream().map(ModelBom::getModelId).toList();
        List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelIdList(modelIdList).colourArticleNo(modelBomQueryDto.getArticleNo()).build());
        if (CollUtil.isNotEmpty(modelBomItems)) {
            List<ModelBomItemViewDto> modelBomItemViewDtos = ModelBomItemMapper.INSTANCE.entityList2ViewDtoList(modelBomItems);
            Map<String, List<ModelBomItemViewDto>> bomItemColorMap = modelBomItemViewDtos.stream().collect(Collectors.groupingBy(ModelBomItemViewDto::getModelBomId));
            for (ModelBomViewDto modelBomViewDto : modelBomViewDtoList) {
                if (!bomItemColorMap.containsKey(modelBomViewDto.getId())) {
                    modelBomViewDto.setModelBomItemList(new ArrayList<>());
                    continue;
                }
                List<ModelBomItemViewDto> itemViewDtos = bomItemColorMap.get(modelBomViewDto.getId());
                ModelBomItemViewDto item = itemViewDtos.get(0);
                modelBomViewDto.setItemColour(item.getItemColour());
                modelBomViewDto.setArticleNo(item.getColourArticleNo());
                modelBomViewDto.setOldArticleNo(item.getColourArticleNo());
                modelBomViewDto.setColourArticleNo(item.getColourArticleNo());
                modelBomViewDto.setColourDetails(item.getColourDetails());
                modelBomViewDto.setModelBomItemList(itemViewDtos);
            }
        }

        return modelBomViewDtoList;
    }


    /**
     * 根据条件查询款式bom 指令单 映射关系
     *
     * @param modelBomQueryDto 查询dto
     * @return 返回指令单映射数据
     */
    @PostMapping(value = "/queryModelBomInstructMap")
    public HashMap<String, HashMap<String, String>> queryModelBomInstructMap(@RequestBody ModelBomQueryDto modelBomQueryDto) {

        return modelBomService.getMapHashMap(modelBomQueryDto);

    }

    @PostMapping("/updateBatch")
    void updateBatch(@RequestBody List<ModelBomModifyDto> bomList) {
        bomList.forEach(modelBomBiz::update);
    }


    /**
     * 初始化查询DTO
     *
     * @param modelBomQueryDto 查询dto
     */
    private void initQueryDto(ModelBomQueryDto modelBomQueryDto) {
        if (StrUtil.isNotBlank(modelBomQueryDto.getArticleNo())) {
            String articleNo = modelBomQueryDto.getArticleNo();
            List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelId(modelBomQueryDto.getModelId()).colourArticleNo(articleNo).build());
            if (CollUtil.isNotEmpty(modelBomItems)) {
                List<String> modelBomIdList = modelBomItems.stream().map(ModelBomItem::getModelBomId).distinct().toList();
                modelBomQueryDto.setIdList(modelBomIdList);
            }
        }
    }


}
