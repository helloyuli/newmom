package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketRegionAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketRegionModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketLocationQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketRegionQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketRegionViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.crop.biz.SupermarketLocationBiz;
import com.cnatii.mom.crop.biz.SupermarketRegionBiz;
import com.cnatii.mom.crop.entity.SupermarketLocation;
import com.cnatii.mom.crop.entity.SupermarketRegion;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.SupermarketLocationMapper;
import com.cnatii.mom.crop.mapper.SupermarketRegionMapper;
import com.cnatii.mom.crop.vo.input.SupermarketRegionPostVo;
import com.cnatii.mom.crop.vo.input.SupermarketRegionPutVo;
import com.cnatii.mom.crop.vo.output.SupermarketLocationCbGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketLocationGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketRegionGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketRegionLocationGetVo;
import com.cnatii.mom.crop.vo.query.SupermarketRegionQueryVo;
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
import java.util.stream.Collectors;

/**
 * <p>
 * 裁片超市区域 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/supermarket-region")
@Tag(name = "裁片超市区域")
public class SupermarketRegionController {

    private final SupermarketRegionBiz biz;

    private final SupermarketLocationBiz locationBiz;

    @Autowired(required = false)
    public SupermarketRegionController(SupermarketRegionBiz biz, SupermarketLocationBiz locationBiz) {
        this.biz = biz;
        this.locationBiz = locationBiz;
    }


    /**
     * 生成裁片超市区域
     *
     * @param postCropSupermarketRegionVo 生成裁片超市区域vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增裁片超市区域")
    public RestResult<String> add(@RequestBody @Valid SupermarketRegionPostVo postCropSupermarketRegionVo) {
        log.info("CropSupermarketRegionController#add,请求参数信息为postCropSupermarketRegionVo:{}", JsonUtils.toJsonString(postCropSupermarketRegionVo));
        // 1、校验区域是否重复
        CropSupermarketRegionQueryDto queryDto = CropSupermarketRegionQueryDto.builder()
                .eqRegName(postCropSupermarketRegionVo.getRegName())
                .build();
        List<SupermarketRegion> viewDtoList = biz.queryList(queryDto);

        if (CollUtil.isNotEmpty(viewDtoList) && !viewDtoList.isEmpty()){
            return RestResult.fail("区域名称已经存在");
        }

        // 2、新增处理
        CropSupermarketRegionAddDto addDto = SupermarketRegionMapper.INSTANCE.postVo2Dto(postCropSupermarketRegionVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新裁片超市区域
     *
     * @param putCropSupermarketRegionVo 更新裁片超市区域vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新裁片超市区域")
    public RestResult<String> update(@RequestBody @Valid SupermarketRegionPutVo putCropSupermarketRegionVo) {
        log.info("CropSupermarketRegionController#update,请求参数信息为putCropSupermarketRegionVo:{}", JsonUtils.toJsonString(putCropSupermarketRegionVo));

        // 1、校验区域是否重复
        CropSupermarketRegionQueryDto queryDto = CropSupermarketRegionQueryDto.builder()
                .eqRegName(putCropSupermarketRegionVo.getRegName())
                .build();
        List<SupermarketRegion> viewDtoList = biz.queryList(queryDto);

        if (CollUtil.isNotEmpty(viewDtoList) && viewDtoList.stream()
                .filter(region -> !StrUtil.equals(region.getId(), putCropSupermarketRegionVo.getId()))
                .anyMatch(region -> StrUtil.equals(region.getRegName(), putCropSupermarketRegionVo.getRegName()))){
            return RestResult.fail("区域名称已经存在");
        }

        // 1、更新处理
        CropSupermarketRegionModifyDto modifyDto = SupermarketRegionMapper.INSTANCE.putVo2Dto(putCropSupermarketRegionVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 删除裁片超市区域
     *
     * @param id 裁片超市区域Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁片超市区域")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("CropSupermarketRegionController#delete,请求参数信息为id:{}", id);
        Boolean deleteFlg = biz.delete(id);
        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁片超市区域列表
     *
     * @param queryCropSupermarketRegionVo 查询裁片超市区域vo
     * @return 裁片超市区域列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁片超市区域列表")
    public RestResult<List<SupermarketRegionGetVo>> queryPage(@RequestBody @Valid SupermarketRegionQueryVo queryCropSupermarketRegionVo) {
        log.info("CropSupermarketRegionController#queryPage,请求参数信息为queryCropSupermarketRegionVo:{}", JsonUtils.toJsonString(queryCropSupermarketRegionVo));

        //1、信息转换处理
        CropSupermarketRegionQueryDto queryCropSupermarketRegionDto = SupermarketRegionMapper.INSTANCE.queryVo2Dto(queryCropSupermarketRegionVo);

        //2、校验租户

        //3、查询处理
        PageInfo<CropSupermarketRegionViewDto> pageInfo = biz.queryCropSupermarketRegionPage(queryCropSupermarketRegionDto);

        List<SupermarketRegionGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SupermarketRegionMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁片超市区域列表（不分页）
     *
     * @param queryCropSupermarketRegionVo 查询裁片超市区域vo
     * @return 裁片超市区域列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁片超市区域列表")
    public RestResult<List<SupermarketRegionGetVo>> queryList(@RequestBody @Valid SupermarketRegionQueryVo queryCropSupermarketRegionVo) {
        log.info("CropSupermarketRegionController#queryList,请求参数信息为queryCropSupermarketRegionVo:{}", JsonUtils.toJsonString(queryCropSupermarketRegionVo));

        //1、信息转换处理
        CropSupermarketRegionQueryDto queryCropSupermarketRegionDto = SupermarketRegionMapper.INSTANCE.queryVo2Dto(queryCropSupermarketRegionVo);

        //2、校验租户

        //3、查询处理
        List<SupermarketRegion> viewDtoList = biz.queryList(queryCropSupermarketRegionDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SupermarketRegionGetVo> getVoList = SupermarketRegionMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 查询裁片超市区域所有库位
     *
     * @param queryRegionVo 查询裁片超市区域vo
     * @return 裁片超市区域列表
     */
    @PostMapping("/queryRegionLocationList")
    @Operation(summary = "根据条件查询裁片超市区域所有库位")
    public RestResult<List<SupermarketRegionLocationGetVo>> queryRegionLocationList(@RequestBody @Valid SupermarketRegionQueryVo queryRegionVo) {
        //1、信息转换处理
        CropSupermarketRegionQueryDto queryRegionDto = SupermarketRegionMapper.INSTANCE.queryVo2Dto(queryRegionVo);

        //2、查询处理
        List<SupermarketRegion> viewDtoList = biz.queryList(queryRegionDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        // 3、组装区域下的所有库位
        List<SupermarketRegionLocationGetVo> regionLocationGetVos = initRegionLocation(viewDtoList);
        return RestResult.success(regionLocationGetVos);
    }


    /**
     * 查询裁片超市区域详情
     *
     * @param id 裁片超市区域ID
     * @return 裁片超市区域信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁片超市区域ID查询裁片超市区域详情")
    public RestResult<SupermarketRegionGetVo> queryById(@PathVariable String id) {
        log.info("CropSupermarketRegionController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        SupermarketRegion viewSupermarketRegionDto = biz.queryById(id);
        if (viewSupermarketRegionDto == null) {
            return RestResult.success(null);
        }

        SupermarketRegionGetVo getCropSupermarketRegionVo = SupermarketRegionMapper.INSTANCE.entity2Vo(viewSupermarketRegionDto);
        return RestResult.success(getCropSupermarketRegionVo);
    }

    /**
     * 初始化组装区域库位对应信息
     *
     * @param regionVos
     * @return
     */
    private List<SupermarketRegionLocationGetVo> initRegionLocation(List<SupermarketRegion> regionVos){
        // 重新组装区域集合
        List<SupermarketRegionLocationGetVo> regionLocationGetVos = new ArrayList<>();
        for (SupermarketRegion region:regionVos){
            SupermarketRegionLocationGetVo regionLocationGetVo = SupermarketRegionLocationGetVo.builder()
                    .id(region.getId()).name(region.getRegName()).build();
            regionLocationGetVos.add(regionLocationGetVo);
        }

        // 重新组装区域对应所有库位(区域没有对应库位不回传前端区域)
        List<SupermarketRegionLocationGetVo> regionLocationVos = new ArrayList<>();
        for (SupermarketRegionLocationGetVo regionVo:regionLocationGetVos){
            // 查询库位信息
            CropSupermarketLocationQueryDto queryLocationDto = CropSupermarketLocationQueryDto.builder()
                    .eqRegId(regionVo.getId()).locationStatus(Boolean.TRUE).build();

            List<SupermarketLocation> locationList = locationBiz.queryList(queryLocationDto);

            if (CollUtil.isEmpty(locationList)){
                continue;
            }

            // 组装前端需要的库位信息
            List<SupermarketLocationCbGetVo> locationCbGetVos = new ArrayList<>();
            for (SupermarketLocation supermarketLocation:locationList){
                SupermarketLocationCbGetVo locationCbGetVo = SupermarketLocationCbGetVo.builder()
                        .id(supermarketLocation.getId()).name(supermarketLocation.getLocationName()).build();

                locationCbGetVos.add(locationCbGetVo);
            }

            // 赋值对应返回库位集合数据
            regionVo.setChildren(locationCbGetVos);

            // 筛选有库位的区域
            regionLocationVos.add(regionVo);
        }

        return regionLocationVos;
    }
}
