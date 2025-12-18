package com.cnatii.mom.product.remote;

import com.cnatii.mom.common.product.dto.query.InstructFormCropSortQueryDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingSortQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingSortViewDto;
import com.cnatii.mom.product.biz.InstructFormCropSortBiz;
import com.cnatii.mom.product.biz.InstructSettingSortBiz;
import com.cnatii.mom.product.entity.InstructFormCropSort;
import com.cnatii.mom.product.entity.InstructSettingSort;
import com.cnatii.mom.product.mapper.InstructFormCropSortMapper;
import com.cnatii.mom.product.mapper.InstructSettingSortMapper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @ClassName InstructFormCropSortRemote
 * @Description TODO
 * @Author fyname
 * @Date 2023-10-19 14:41
 * @Version 1.0
 */


@RestController
@RequestMapping("/remote/product_instruct_form_crop_sort")
public class InstructFormCropSortRemote {

    @Resource
    private InstructFormCropSortBiz instructFormCropSortBiz;

    @Resource
    private InstructSettingSortBiz instructSettingSortBiz;

    @PostMapping("/queryList")
    public List<InstructFormCropSortViewDto> queryList(@RequestBody InstructFormCropSortQueryDto queryDto){
        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(queryDto);

        List<InstructFormCropSortViewDto> instructFormCropSortViewDtoList = InstructFormCropSortMapper.INSTANCE.entityList2ViewDtoList(instructFormCropSortList);
        return instructFormCropSortViewDtoList;
    }

    @PostMapping("/queryCountry")
    public InstructSettingSortViewDto queryCountry(@RequestBody InstructFormCropSortQueryDto queryDto){
        InstructFormCropSort instructFormCropSort = instructFormCropSortBiz.queryByModel(queryDto);

        InstructSettingSort instructSettingSort = instructSettingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().instructFormId(instructFormCropSort.getInstructFormId()).build());

        return InstructSettingSortMapper.INSTANCE.entity2ViewDto(instructSettingSort);
    }

    @PostMapping("/page")
    public PageInfo<InstructFormCropSortViewDto> page(@RequestBody InstructFormCropSortQueryDto queryDto){
        return instructFormCropSortBiz.queryInstructFormCropSortPage(queryDto);
    }

    /**
     * 通过款式主键查询各个款式的数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link InstructFormCropSortViewDto }>
     */
    @PostMapping("/querySumQualityByModelId")
    public List<InstructFormCropSortViewDto> querySumQualityByModelId(@RequestBody InstructFormCropSortQueryDto queryDto){
        List<InstructFormCropSort> instructFormCropSorts = instructFormCropSortBiz.querySumQualityByModelId(queryDto);
        return InstructFormCropSortMapper.INSTANCE.entityList2ViewDtoList(instructFormCropSorts);
    }

}
