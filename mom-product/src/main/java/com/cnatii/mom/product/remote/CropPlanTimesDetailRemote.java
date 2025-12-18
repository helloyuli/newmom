package com.cnatii.mom.product.remote;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.dto.query.InstructSettingSortQueryDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesDetailQueryDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingSortViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesDetailViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import com.cnatii.mom.product.biz.CropPlanBiz;
import com.cnatii.mom.product.biz.CropPlanTimesBiz;
import com.cnatii.mom.product.biz.CropPlanTimesDetailBiz;
import com.cnatii.mom.product.biz.InstructSettingSortBiz;
import com.cnatii.mom.product.entity.CropPlan;
import com.cnatii.mom.product.entity.CropPlanTimesDetail;
import com.cnatii.mom.product.entity.InstructSettingSort;
import com.cnatii.mom.product.mapper.CropPlanTimesDetailMapper;
import com.cnatii.mom.product.mapper.InstructSettingSortMapper;
import com.cnatii.mom.product.service.CropPlanTimesService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/remote/productCropPlanTimesDetail")
public class CropPlanTimesDetailRemote {

    @Resource
    CropPlanTimesDetailBiz biz;


    @PostMapping("/queryList")
    public List<ProductCropPlanTimesDetailViewDto> queryList(@RequestBody ProductCropPlanTimesDetailQueryDto queryDto) {
        List<CropPlanTimesDetail> cropPlanTimesDetails = biz.queryList(queryDto);
        return CropPlanTimesDetailMapper.INSTANCE.entityList2ViewDtoList(cropPlanTimesDetails);
    }


}
