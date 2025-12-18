package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketCarAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketCarModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketCarQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketCarViewDto;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.crop.biz.SupermarketCarBiz;
import com.cnatii.mom.crop.biz.SupermarketLocationBiz;
import com.cnatii.mom.crop.biz.SupermarketRegionBiz;
import com.cnatii.mom.crop.entity.SupermarketCar;
import com.cnatii.mom.crop.entity.SupermarketLocation;
import com.cnatii.mom.crop.entity.SupermarketRegion;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.SupermarketCarMapper;
import com.cnatii.mom.crop.service.SupermarketCarService;
import com.cnatii.mom.crop.vo.input.SupermarketCarPostVo;
import com.cnatii.mom.crop.vo.input.SupermarketCarPutVo;
import com.cnatii.mom.crop.vo.output.SupermarketCarGetVo;
import com.cnatii.mom.crop.vo.query.SupermarketCarQueryVo;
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
import java.util.Objects;
import java.util.Optional;

/**
 * <p>
 * 裁片车管理 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/supermarket-car")
@Tag(name = "裁片车管理")
public class SupermarketCarController {

    private final SupermarketCarBiz biz;

    private final SupermarketLocationBiz locationBiz;

    private final SupermarketRegionBiz regionBiz;
    private final SupermarketCarService service;

    @Autowired(required = false)
    public SupermarketCarController(SupermarketCarBiz biz, SupermarketLocationBiz locationBiz,
                                    SupermarketRegionBiz regionBiz, SupermarketCarService service) {
        this.biz = biz;
        this.locationBiz = locationBiz;
        this.regionBiz = regionBiz;
        this.service = service;
    }


    /**
     * 生成裁片车管理
     *
     * @param postCropSupermarketCarVo 生成裁片车管理vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增裁片车管理")
    public RestResult<String> add(@RequestBody @Valid SupermarketCarPostVo postCropSupermarketCarVo) {
        log.info("CropSupermarketCarController#add,请求参数信息为postCropSupermarketCarVo:{}", JsonUtils.toJsonString(postCropSupermarketCarVo));
        // 1、校验编号是否重复
        CropSupermarketCarQueryDto queryCarDto = CropSupermarketCarQueryDto.builder()
                .eqCarCode(postCropSupermarketCarVo.getCarCode()).build();
        List<SupermarketCar> viewDtoList = biz.queryList(queryCarDto);

        if (CollUtil.isNotEmpty(viewDtoList) && viewDtoList.size() > 0) {
            return RestResult.fail("裁片车编号已经存在");
        }

        // 2、新增处理
        CropSupermarketCarAddDto addDto = SupermarketCarMapper.INSTANCE.postVo2Dto(postCropSupermarketCarVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新裁片车管理
     *
     * @param putCropSupermarketCarVo 更新裁片车管理vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新裁片车管理")
    public RestResult<String> update(@RequestBody @Valid SupermarketCarPutVo putCropSupermarketCarVo) {
        log.info("CropSupermarketCarController#update,请求参数信息为putCropSupermarketCarVo:{}", JsonUtils.toJsonString(putCropSupermarketCarVo));

        // 1、校验编号是否重复
        CropSupermarketCarQueryDto queryCarDto = CropSupermarketCarQueryDto.builder()
                .eqCarCode(putCropSupermarketCarVo.getCarCode()).build();
        List<SupermarketCar> viewDtoList = biz.queryList(queryCarDto);

        if (CollUtil.isNotEmpty(viewDtoList) && viewDtoList.stream()
                .filter(car -> !StrUtil.equals(car.getId(), putCropSupermarketCarVo.getId()))
                .anyMatch(car -> StrUtil.equals(car.getCarCode(), putCropSupermarketCarVo.getCarCode()))) {
            return RestResult.fail("裁片车编号已经存在");
        }

        // 2、更新处理
        CropSupermarketCarModifyDto modifyDto = SupermarketCarMapper.INSTANCE.putVo2Dto(putCropSupermarketCarVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除裁片车管理
     *
     * @param id 裁片车管理Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁片车管理")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("CropSupermarketCarController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁片车管理列表
     *
     * @param queryCropSupermarketCarVo 查询裁片车管理vo
     * @return 裁片车管理列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁片车管理列表")
    public RestResult<List<SupermarketCarGetVo>> queryPage(@RequestBody @Valid SupermarketCarQueryVo queryCropSupermarketCarVo) {
        log.info("CropSupermarketCarController#queryPage,请求参数信息为queryCropSupermarketCarVo:{}", JsonUtils.toJsonString(queryCropSupermarketCarVo));

        //1、信息转换处理
        CropSupermarketCarQueryDto queryCropSupermarketCarDto = SupermarketCarMapper.INSTANCE.queryVo2Dto(queryCropSupermarketCarVo);

        //2、校验租户

        //3、查询处理
        PageInfo<CropSupermarketCarViewDto> pageInfo = biz.queryCropSupermarketCarPage(queryCropSupermarketCarDto);

        //4、重新封装库位区域
        List<SupermarketCarGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null && CollUtil.isNotEmpty(pageInfo.getList())) {
            getVoList = SupermarketCarMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());

            for (SupermarketCarGetVo carDto : getVoList) {
                // 赋值打印扫码类型
                carDto.setScanCodeType(ScanCodeType.CB.getValue());

                // 查询对应的库位名称
                SupermarketLocation locationDto = locationBiz.queryById(carDto.getLocationId());
                if (ObjectUtil.isEmpty(locationDto)){
                    continue;
                }

                // 查询对应的区域名称
                SupermarketRegion regionDto = regionBiz.queryById(locationDto.getRegId());
                if (regionDto == null || StrUtil.isBlank(regionDto.getRegName())) {
                    // 区域为空只赋值库位名称
                    carDto.setLocationName(locationDto.getLocationName());
                } else {
                    // 组合区域库位名称
                    carDto.setLocationName(regionDto.getRegName() + "-" + locationDto.getLocationName());
                    carDto.setRegId(regionDto.getId());
                    carDto.setRegName(regionDto.getRegName());
                }
            }
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁片车管理列表（不分页）
     *
     * @param queryCropSupermarketCarVo 查询裁片车管理vo
     * @return 裁片车管理列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁片车管理列表")
    public RestResult<List<SupermarketCarGetVo>> queryList(@RequestBody @Valid SupermarketCarQueryVo queryCropSupermarketCarVo) {
        log.info("CropSupermarketCarController#queryList,请求参数信息为queryCropSupermarketCarVo:{}", JsonUtils.toJsonString(queryCropSupermarketCarVo));

        //1、信息转换处理
        CropSupermarketCarQueryDto queryCropSupermarketCarDto = SupermarketCarMapper.INSTANCE.queryVo2Dto(queryCropSupermarketCarVo);

        //2、校验租户

        //3、查询处理
        List<SupermarketCar> viewDtoList = biz.queryList(queryCropSupermarketCarDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        List<SupermarketCarGetVo> getVoList = SupermarketCarMapper.INSTANCE.entityList2VoList(viewDtoList);

        //4、重新封装库位区域
        for (SupermarketCarGetVo carDto : getVoList) {
            // 赋值打印扫码类型
            carDto.setScanCodeType(ScanCodeType.CB.getValue());

            // 查询对应的库位名称
            SupermarketLocation locationDto = locationBiz.queryById(carDto.getLocationId());
            if (Objects.isNull(locationDto)) {
                continue;
            }

            // 查询对应的区域名称
            SupermarketRegion regionDto = regionBiz.queryById(locationDto.getRegId());
            if (regionDto == null || StrUtil.isBlank(regionDto.getRegName())) {
                // 区域为空只赋值库位名称
                carDto.setLocationName(locationDto.getLocationName());
            } else {
                // 组合区域库位名称
                carDto.setLocationName(regionDto.getRegName() + "-" + locationDto.getLocationName());
            }
        }

        return RestResult.success(getVoList);
    }

    /**
     * 查询裁片车管理详情
     *
     * @param id 裁片车管理ID
     * @return 裁片车管理信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁片车管理ID查询裁片车管理详情")
    public RestResult<SupermarketCarGetVo> queryById(@PathVariable String id) {
        log.info("CropSupermarketCarController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        SupermarketCar viewSupermarketCarDto = biz.queryById(id);
        if (viewSupermarketCarDto == null) {
            return RestResult.success(null);
        }

        SupermarketCarGetVo getCropSupermarketCarVo = SupermarketCarMapper.INSTANCE.entity2Vo(viewSupermarketCarDto);

        // 查询对应的库位名称
        SupermarketLocation locationDto = locationBiz.queryById(getCropSupermarketCarVo.getLocationId());
        if (Objects.isNull(locationDto)) {
            return RestResult.success(getCropSupermarketCarVo);
        }

        // 查询对应的区域名称
        SupermarketRegion regionDto = regionBiz.queryById(locationDto.getRegId());
        if (regionDto == null || StrUtil.isBlank(regionDto.getRegName())) {
            // 区域为空只赋值库位名称
            getCropSupermarketCarVo.setLocationName(locationDto.getLocationName());
        } else {
            // 组合区域库位名称
            getCropSupermarketCarVo.setLocationName(regionDto.getRegName() + "-" + locationDto.getLocationName());
        }

        return RestResult.success(getCropSupermarketCarVo);
    }

}
