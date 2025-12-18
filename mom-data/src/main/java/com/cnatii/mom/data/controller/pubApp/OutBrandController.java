package com.cnatii.mom.data.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataBrandAddDto;
import com.cnatii.mom.common.data.dto.modify.DataBrandModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.data.biz.BrandBiz;
import com.cnatii.mom.data.entity.Brand;
import com.cnatii.mom.data.mapper.BrandMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.BrandService;
import com.cnatii.mom.data.vo.input.BrandPostVo;
import com.cnatii.mom.data.vo.input.BrandPutVo;
import com.cnatii.mom.data.vo.output.BrandGetVo;
import com.cnatii.mom.data.vo.output.CommonSelectVo;
import com.cnatii.mom.data.vo.query.BrandQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 品牌表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/brand")
@Tag(name = "app-品牌表")
public class OutBrandController {

    private final BrandBiz biz;

    private final BrandService brandService;

    @Autowired(required = false)
    public OutBrandController(BrandBiz biz, BrandService brandService) {
        this.biz = biz;
        this.brandService = brandService;
    }


    /**
     * 提供给前端的公共下拉选择接口
     *
     * @return {@link RestResult}<{@link List}<{@link CommonSelectVo}>>
     */
    @PostMapping("/commonSelect/queryList")
    @Operation(summary = "品牌下拉接口")
    public RestResult<List<CommonSelectVo>> querySelectList(@RequestBody @Valid BrandQueryVo queryBrandVo) {
        DataBrandQueryDto dataBrandQueryDto = BrandMapper.INSTANCE.queryVo2Dto(queryBrandVo);
        dataBrandQueryDto.setSortColumn("+sort");
        List<Brand> brands = biz.queryList(dataBrandQueryDto);
        if (CollUtil.isEmpty(brands)) {
            return RestResult.success(null);
        }
        List<CommonSelectVo> commonSelect = new ArrayList<>();
        for (Brand brand : brands) {
            CommonSelectVo vo = new CommonSelectVo();
            vo.setCode(brand.getId());
            vo.setName(brand.getBrandName());
            commonSelect.add(vo);
        }
        return RestResult.success(commonSelect);
    }

}
