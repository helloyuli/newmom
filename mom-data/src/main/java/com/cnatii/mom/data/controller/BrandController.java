package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataBrandAddDto;
import com.cnatii.mom.common.data.dto.modify.DataBrandModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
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
@RequestMapping("/brand")
@Tag(name = "品牌表")
public class BrandController {

    private final BrandBiz biz;

    private final BrandService brandService;

    @Autowired(required = false)
    public BrandController(BrandBiz biz, BrandService brandService) {
        this.biz = biz;
        this.brandService = brandService;
    }


    /**
     * 生成品牌表
     *
     * @param postBrandVo 生成品牌表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增品牌表")
    public RestResult<String> add(@RequestBody @Valid BrandPostVo postBrandVo) {
        log.info("BrandController#add,请求参数信息为postBrandVo:{}", JsonUtils.toJsonString(postBrandVo));

        // 1、新增处理
        DataBrandAddDto addDto = BrandMapper.INSTANCE.postVo2Dto(postBrandVo);
        addDto.setSource(Source.INSERT.getCode());


        Boolean addFlg = brandService.createBrand(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 同步SAP品牌数据
     *
     * @return 新增结果
     */
    @PostMapping("/syncSap")
    @Operation(summary = "同步SAP品牌数据")
    public RestResult<String> sync() {
        brandService.syncSap();
        return RestResult.success("同步成功");
    }


    /**
     * 更新品牌表
     *
     * @param putBrandVo 更新品牌表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新品牌表")
    public RestResult<String> update(@RequestBody @Valid BrandPutVo putBrandVo) {
        log.info("BrandController#update,请求参数信息为putBrandVo:{}", JsonUtils.toJsonString(putBrandVo));

        // 1、更新处理
        DataBrandModifyDto modifyDto = BrandMapper.INSTANCE.putVo2Dto(putBrandVo);

        Boolean updateFlg = brandService.modifyBrand(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除品牌表
     *
     * @param id 品牌表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除品牌表")
    public RestResult<String> delete(@PathVariable String id) {
        Boolean deleteFlg = brandService.delete(id);
        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询品牌表列表
     *
     * @param queryBrandVo 查询品牌表vo
     * @return 品牌表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询品牌表列表")
    public RestResult<List<BrandGetVo>> queryPage(@RequestBody @Valid BrandQueryVo queryBrandVo) {
        log.info("BrandController#queryPage,请求参数信息为queryBrandVo:{}", JsonUtils.toJsonString(queryBrandVo));

        //1、信息转换处理
        DataBrandQueryDto queryBrandDto = BrandMapper.INSTANCE.queryVo2Dto(queryBrandVo);
        queryBrandDto.setSortColumn("+sort");

        //3、查询处理
        PageInfo<DataBrandViewDto> pageInfo = brandService.queryPage(queryBrandDto);

        List<BrandGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = BrandMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询品牌表列表（不分页）
     *
     * @param queryBrandVo 查询品牌表vo
     * @return 品牌表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询品牌表列表")
    public RestResult<List<BrandGetVo>> queryList(@RequestBody @Valid BrandQueryVo queryBrandVo) {
        log.info("BrandController#queryList,请求参数信息为queryBrandVo:{}", JsonUtils.toJsonString(queryBrandVo));

        //1、信息转换处理
        DataBrandQueryDto queryBrandDto = BrandMapper.INSTANCE.queryVo2Dto(queryBrandVo);
        queryBrandDto.setSortColumn("+sort");
        queryBrandDto.setEnableFlag(BooleanEnum.YES.getIntCode());

        //3、查询处理
        List<DataBrandViewDto> viewDtoList = brandService.queryList(queryBrandDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<BrandGetVo> getVoList = BrandMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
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
        dataBrandQueryDto.setEnableFlag(BooleanEnum.YES.getIntCode());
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


    /**
     * 查询品牌表详情
     *
     * @param id 品牌表ID
     * @return 品牌表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据品牌表ID查询品牌表详情")
    public RestResult<BrandGetVo> queryById(@PathVariable String id) {
        log.info("BrandController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        Brand viewBrandDto = biz.queryById(id);
        if (viewBrandDto == null) {
            return RestResult.success(null);
        }

        BrandGetVo getBrandVo = BrandMapper.INSTANCE.entity2Vo(viewBrandDto);
        return RestResult.success(getBrandVo);
    }


    /**
     * 品牌大类下拉框接口
     *
     * @return {@link RestResult}<{@link List}<{@link CommonSelectVo}>>
     */
    @PostMapping("/brandCategoriesSelect/queryList")
    @Operation(summary = "品牌大类下拉框接口")
    public RestResult<List<CommonSelectVo>> brandCategoriesSelect(@RequestBody @Valid BrandQueryVo queryBrandVo) {
        DataBrandQueryDto dataBrandQueryDto = BrandMapper.INSTANCE.queryVo2Dto(queryBrandVo);
        dataBrandQueryDto.setSortColumn("+sort");
        dataBrandQueryDto.setEnableFlag(BooleanEnum.YES.getIntCode());
        List<Brand> brands = biz.queryList(dataBrandQueryDto);
        if (CollUtil.isEmpty(brands)) {
            return RestResult.success(null);
        }
        List<String> brandCategoriesList = brands.stream().map(Brand::getBrandCategories).filter(StrUtil::isNotBlank).distinct().toList();
        List<CommonSelectVo> commonSelect = new ArrayList<>();
        for (String brandCategories : brandCategoriesList) {
            CommonSelectVo vo = new CommonSelectVo();
            vo.setCode(brandCategories);
            vo.setName(brandCategories);
            commonSelect.add(vo);
        }
        return RestResult.success(commonSelect);
    }
}
