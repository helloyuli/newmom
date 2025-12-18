package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.product.dto.query.PreSampleMaterialManagementQueryDto;
import com.cnatii.mom.common.product.dto.view.PreSampleMaterialManagementViewDto;
import com.cnatii.mom.product.biz.PreSampleMaterialManagementBiz;
import com.cnatii.mom.product.entity.PreSampleMaterialManagement;
import com.cnatii.mom.product.mapper.PreSampleMaterialManagementMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("/remote/product_pre_sample_material_management")
public class PreSampleMaterialManagementRemote {


    @Resource
    PreSampleMaterialManagementBiz preSampleMaterialManagementBiz;

    @PostMapping("/queryList")
    List<PreSampleMaterialManagementViewDto> queryList(@RequestBody PreSampleMaterialManagementQueryDto queryDto){
        List<PreSampleMaterialManagement> sampleMaterialManagements = preSampleMaterialManagementBiz.queryList(queryDto);
        if (CollUtil.isEmpty(sampleMaterialManagements)){
            return null;
        }
        return PreSampleMaterialManagementMapper.INSTANCE.entityList2ViewDtoList(sampleMaterialManagements);
    }
}
