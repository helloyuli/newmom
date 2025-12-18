package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketLocationAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketLocationModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketLocationQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketLocationViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.crop.biz.SupermarketLocationBiz;
import com.cnatii.mom.crop.biz.SupermarketRegionBiz;
import com.cnatii.mom.crop.entity.SupermarketLocation;
import com.cnatii.mom.crop.entity.SupermarketRegion;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.SupermarketLocationMapper;
import com.cnatii.mom.crop.vo.input.SupermarketLocationPostVo;
import com.cnatii.mom.crop.vo.input.SupermarketLocationPutVo;
import com.cnatii.mom.crop.vo.output.SupermarketLocationGetVo;
import com.cnatii.mom.crop.vo.query.SupermarketLocationQueryVo;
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
import java.util.Optional;

/**
 * <p>
 * 裁片超市库位 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/supermarket-location")
@Tag(name = "裁片超市库位")
public class SupermarketLocationController {

    private final SupermarketLocationBiz biz;

    private final SupermarketRegionBiz regBiz;

    @Autowired(required = false)
    public SupermarketLocationController(SupermarketLocationBiz biz, SupermarketRegionBiz regBiz) {
        this.biz = biz;
        this.regBiz = regBiz;
    }


    /**
     * 生成裁片超市库位
     *
     * @param postCropSupermarketLocationVo 生成裁片超市库位vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增裁片超市库位")
    public RestResult<String> add(@RequestBody @Valid SupermarketLocationPostVo postCropSupermarketLocationVo) {
        log.info("CropSupermarketLocationController#add,请求参数信息为postCropSupermarketLocationVo:{}", JsonUtils.toJsonString(postCropSupermarketLocationVo));

        // 1、检验库位是否重复
        CropSupermarketLocationQueryDto queryDto = CropSupermarketLocationQueryDto.builder()
                .eqLocationName(postCropSupermarketLocationVo.getLocationName())
                .build();
        List<SupermarketLocation> viewDtoList = biz.queryList(queryDto);

        if (CollUtil.isNotEmpty(viewDtoList) && !viewDtoList.isEmpty()) {
            return RestResult.fail("库位名称已经存在");
        }

        // 2、新增处理
        CropSupermarketLocationAddDto addDto = SupermarketLocationMapper.INSTANCE.postVo2Dto(postCropSupermarketLocationVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新裁片超市库位
     *
     * @param putCropSupermarketLocationVo 更新裁片超市库位vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新裁片超市库位")
    public RestResult<String> update(@RequestBody @Valid SupermarketLocationPutVo putCropSupermarketLocationVo) {
        log.info("CropSupermarketLocationController#update,请求参数信息为putCropSupermarketLocationVo:{}", JsonUtils.toJsonString(putCropSupermarketLocationVo));
        // 1、检验库位是否重复
        CropSupermarketLocationQueryDto queryDto = CropSupermarketLocationQueryDto.builder()
                .eqLocationName(putCropSupermarketLocationVo.getLocationName()).build();
        List<SupermarketLocation> viewDtoList = biz.queryList(queryDto);

        if (CollUtil.isNotEmpty(viewDtoList) && viewDtoList.stream()
                .filter(location -> !StrUtil.equals(location.getId(), putCropSupermarketLocationVo.getId()))
                .anyMatch(location -> StrUtil.equals(location.getLocationName(), putCropSupermarketLocationVo.getLocationName()))) {
            return RestResult.fail("区域名称已经存在");
        }

        // 2、更新处理
        CropSupermarketLocationModifyDto modifyDto = SupermarketLocationMapper.INSTANCE.putVo2Dto(putCropSupermarketLocationVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除裁片超市库位
     *
     * @param id 裁片超市库位Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁片超市库位")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("CropSupermarketLocationController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁片超市库位列表
     *
     * @param queryCropSupermarketLocationVo 查询裁片超市库位vo
     * @return 裁片超市库位列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁片超市库位列表")
    public RestResult<List<SupermarketLocationGetVo>> queryPage(@RequestBody @Valid SupermarketLocationQueryVo queryCropSupermarketLocationVo) {
        log.info("CropSupermarketLocationController#queryPage,请求参数信息为queryCropSupermarketLocationVo:{}", JsonUtils.toJsonString(queryCropSupermarketLocationVo));

        //1、信息转换处理
        CropSupermarketLocationQueryDto queryCropSupermarketLocationDto = SupermarketLocationMapper.INSTANCE.queryVo2Dto(queryCropSupermarketLocationVo);

        //2、校验租户

        //3、查询处理
        PageInfo<CropSupermarketLocationViewDto> pageInfo = biz.queryCropSupermarketLocationPage(queryCropSupermarketLocationDto);

        //4、重新赋值区域名称
        List<SupermarketLocationGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null && CollUtil.isNotEmpty(pageInfo.getList())) {
            getVoList = SupermarketLocationMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());

            // 赋值区域名称
            for (SupermarketLocationGetVo getVO : getVoList) {
                SupermarketRegion regionDto = regBiz.queryById(getVO.getRegId());

                if (regionDto != null && Optional.ofNullable(regionDto).isPresent() && StrUtil.isNotBlank(regionDto.getRegName())) {
                    getVO.setRegName(regionDto.getRegName());
                }
            }
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁片超市库位列表（不分页）
     *
     * @param queryCropSupermarketLocationVo 查询裁片超市库位vo
     * @return 裁片超市库位列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁片超市库位列表")
    public RestResult<List<SupermarketLocationGetVo>> queryList(@RequestBody @Valid SupermarketLocationQueryVo queryCropSupermarketLocationVo) {
        log.info("CropSupermarketLocationController#queryList,请求参数信息为queryCropSupermarketLocationVo:{}", JsonUtils.toJsonString(queryCropSupermarketLocationVo));

        //1、信息转换处理
        CropSupermarketLocationQueryDto queryCropSupermarketLocationDto = SupermarketLocationMapper.INSTANCE.queryVo2Dto(queryCropSupermarketLocationVo);

        //2、校验租户

        //3、查询处理
        List<SupermarketLocation> viewDtoList = biz.queryList(queryCropSupermarketLocationDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        List<SupermarketLocationGetVo> getVoList = SupermarketLocationMapper.INSTANCE.entityList2VoList(viewDtoList);

        // 赋值区域名称
        for (SupermarketLocationGetVo getVO : getVoList) {
            SupermarketRegion regionDto = regBiz.queryById(getVO.getRegId());

            if (regionDto != null && Optional.ofNullable(regionDto).isPresent() && StrUtil.isNotBlank(regionDto.getRegName())) {
                getVO.setRegName(regionDto.getRegName());
            }
        }

        return RestResult.success(getVoList);
    }


    /**
     * 查询裁片超市库位详情
     *
     * @param id 裁片超市库位ID
     * @return 裁片超市库位信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁片超市库位ID查询裁片超市库位详情")
    public RestResult<SupermarketLocationGetVo> queryById(@PathVariable String id) {
        log.info("CropSupermarketLocationController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        SupermarketLocation viewSupermarketLocationDto = biz.queryById(id);
        if (viewSupermarketLocationDto == null) {
            return RestResult.success(null);
        }

        SupermarketLocationGetVo getLocationVo = SupermarketLocationMapper.INSTANCE.entity2Vo(viewSupermarketLocationDto);

        //2、赋值区域名称
        SupermarketRegion regionDto = regBiz.queryById(getLocationVo.getRegId());
        if (regionDto != null && Optional.ofNullable(regionDto).isPresent() && StrUtil.isNotBlank(regionDto.getRegName())) {
            getLocationVo.setRegName(regionDto.getRegName());
        }

        return RestResult.success(getLocationVo);
    }

}
