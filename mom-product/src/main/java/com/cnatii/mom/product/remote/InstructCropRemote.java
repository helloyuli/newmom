package com.cnatii.mom.product.remote;

import com.cnatii.mom.common.product.dto.query.InstructCropQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructCropViewDto;
import com.cnatii.mom.product.biz.InstructCropBiz;
import com.cnatii.mom.product.biz.ModelPartBiz;
import com.cnatii.mom.product.entity.InstructCrop;
import com.cnatii.mom.product.mapper.InstructCropMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 裁剪指令单远程接口
 */

@RestController
@RequestMapping("/remote/product_instruct_crop")
public class InstructCropRemote {

    @Resource
    private InstructCropBiz instructCropBiz;

    @PostMapping("/queryList")
    public List<InstructCropViewDto> queryList(@RequestBody InstructCropQueryDto queryDto){
        List<InstructCrop> instructCrops = instructCropBiz.queryList(queryDto);
        return InstructCropMapper.INSTANCE.entityList2ViewDtoList(instructCrops);
    }
}
