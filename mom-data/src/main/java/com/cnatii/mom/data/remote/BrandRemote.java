package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.data.biz.BrandBiz;
import com.cnatii.mom.data.entity.Brand;
import com.cnatii.mom.data.mapper.BrandMapper;
import com.cnatii.mom.data.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 品牌表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@RestController
@RequestMapping("/remote/brand")
public class BrandRemote {

    private final BrandBiz brandBiz;
    private final BrandService brandService;

    @Autowired
    public BrandRemote(BrandBiz brandBiz, BrandService brandService) {
        this.brandBiz = brandBiz;
        this.brandService = brandService;
    }

    /**
     * 同步SAP数据
     *
     */
    @PostMapping("/syncSap")
    public void syncSap() {
        brandService.syncSap();
    }

    /**
     * 根据id查询品牌详情
     *
     * @param id 品牌id
     * @return 品牌信息
     */
    @GetMapping(value = "/queryById")
    public DataBrandViewDto queryById(@RequestParam("id") String id) {
        Brand brand = brandBiz.queryById(id);
        if (brand == null) {
            return null;
        }
        return BrandMapper.INSTANCE.entity2ViewDto(brand);
    }


    /**
     * 根据条件查询品牌信息
     *
     * @param queryDto 查询dto
     * @return 品牌详情
     */
    @PostMapping(value = "/queryByModel")
    public DataBrandViewDto queryByModel(@RequestBody DataBrandQueryDto queryDto) {
        Brand brand = brandBiz.queryByModel(queryDto);
        if (brand == null) {
            return null;
        }
        return BrandMapper.INSTANCE.entity2ViewDto(brand);
    }

    /**
     * 查询品牌列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DataBrandViewDto }>
     */
    @PostMapping(value = "/queryList")
    public List<DataBrandViewDto> queryList(@RequestBody DataBrandQueryDto queryDto) {
        List<Brand> brands = brandBiz.queryList(queryDto);
        if (CollUtil.isEmpty(brands)) {
            return null;
        }
        return BrandMapper.INSTANCE.entityList2ViewDtoList(brands);
    }
}
