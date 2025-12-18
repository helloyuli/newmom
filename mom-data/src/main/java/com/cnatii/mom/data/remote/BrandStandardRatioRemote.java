package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.dto.query.BrandStandardRatioQueryDto;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.BrandStandardRatioViewDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.data.biz.BrandBiz;
import com.cnatii.mom.data.biz.BrandStandardRatioBiz;
import com.cnatii.mom.data.entity.Brand;
import com.cnatii.mom.data.entity.BrandStandardRatio;
import com.cnatii.mom.data.mapper.BrandMapper;
import com.cnatii.mom.data.mapper.BrandStandardRatioMapper;
import com.cnatii.mom.data.service.BrandService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 品牌订单标准比例表
 * </p>
 *
 * @author lfh
 * @since 2025-04-03
 */
@RestController
@RequestMapping("/remote/data_brand_standard_ratio")
@RequiredArgsConstructor
public class BrandStandardRatioRemote {

    private final BrandStandardRatioBiz biz;

    @PostMapping(value = "/queryList")
    public List<BrandStandardRatioViewDto> queryList(@RequestBody BrandStandardRatioQueryDto queryDto) {
        List<BrandStandardRatio> brandStandardRatioList = biz.queryList(queryDto);
        return BrandStandardRatioMapper.INSTANCE.entityList2ViewDtoList(brandStandardRatioList);
    }
}
