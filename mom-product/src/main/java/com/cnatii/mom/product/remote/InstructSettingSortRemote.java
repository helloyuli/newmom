package com.cnatii.mom.product.remote;

import com.cnatii.mom.common.product.dto.query.InstructSettingSortQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingSortViewDto;
import com.cnatii.mom.product.biz.InstructSettingSortBiz;
import com.cnatii.mom.product.entity.InstructSettingSort;
import com.cnatii.mom.product.mapper.InstructSettingSortMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @ClassName InstructSettingSortRemote
 */


@RestController
@RequestMapping("/remote/product_instruct_setting_sort")
public class InstructSettingSortRemote {


    @Resource
    private InstructSettingSortBiz instructSettingSortBiz;

    @PostMapping("/queryList")
    public List<InstructSettingSortViewDto> queryList(@RequestBody InstructSettingSortQueryDto queryDto){
        List<InstructSettingSort> instructSettingSorts = instructSettingSortBiz.queryList(queryDto);

        return InstructSettingSortMapper.INSTANCE.entityList2ViewDtoList(instructSettingSorts);
    }



}
