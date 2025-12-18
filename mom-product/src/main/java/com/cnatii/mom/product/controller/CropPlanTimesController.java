package com.cnatii.mom.product.controller;

import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.product.biz.CropPlanTimesBiz;
import com.cnatii.mom.common.product.dto.add.ProductCropPlanTimesAddDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import com.cnatii.mom.product.entity.CropPlan;
import com.cnatii.mom.product.entity.CropPlanTimes;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.CropPlanTimesMapper;
import com.cnatii.mom.product.service.CropPlanTimesService;
import com.cnatii.mom.product.vo.input.CropPlanTimesPostVo;
import com.cnatii.mom.product.vo.output.CropPlanTimesGetVo;
import com.cnatii.mom.product.vo.query.CropPlanTimesQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 裁剪计划裁次表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/cropPlanTimes")
@Tag(name = "裁剪计划裁次表")
public class CropPlanTimesController {

    private final CropPlanTimesBiz biz;

    private final CropPlanTimesService service;

    @Autowired(required = false)
    public CropPlanTimesController(CropPlanTimesBiz biz, CropPlanTimesService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 删除裁剪计划裁次表
     *
     * @param id 裁剪计划裁次表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁剪计划裁次表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("CropPlanTimesController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = service.deleteTimes(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁剪计划裁次表列表
     *
     * @param queryCropPlanTimesVo 查询裁剪计划裁次表vo
     * @return 裁剪计划裁次表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁剪计划裁次表列表")
    public RestResult<List<CropPlanTimesGetVo>> queryPage(@RequestBody @Valid CropPlanTimesQueryVo queryCropPlanTimesVo) {
        log.info("CropPlanTimesController#queryPage,请求参数信息为queryCropPlanTimesVo:{}", JsonUtils.toJsonString(queryCropPlanTimesVo));

        //1、信息转换处理
        ProductCropPlanTimesQueryDto queryCropPlanTimesDto = CropPlanTimesMapper.INSTANCE.queryVo2Dto(queryCropPlanTimesVo);

        //2、校验租户

        //3、查询处理
        PageInfo<ProductCropPlanTimesViewDto> pageInfo = biz.queryCropPlanTimesPage(queryCropPlanTimesDto);

        List<CropPlanTimesGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = CropPlanTimesMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁剪计划裁次表列表（不分页）
     *
     * @param queryCropPlanTimesVo 查询裁剪计划裁次表vo
     * @return 裁剪计划裁次表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁剪计划裁次表列表")
    public RestResult<List<CropPlanTimesGetVo>> queryList(@RequestBody @Valid CropPlanTimesQueryVo queryCropPlanTimesVo) {
        log.info("CropPlanTimesController#queryList,请求参数信息为queryCropPlanTimesVo:{}", JsonUtils.toJsonString(queryCropPlanTimesVo));

        //1、信息转换处理
        ProductCropPlanTimesQueryDto queryCropPlanTimesDto = CropPlanTimesMapper.INSTANCE.queryVo2Dto(queryCropPlanTimesVo);

        //2、校验租户

        //3、查询处理
        List<CropPlanTimes> viewDtoList = biz.queryList(queryCropPlanTimesDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<CropPlanTimesGetVo> getVoList = CropPlanTimesMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询裁剪计划裁次表详情
     *
     * @param id 裁剪计划裁次表ID
     * @return 裁剪计划裁次表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁剪计划裁次表ID查询裁剪计划裁次表详情")
    public RestResult<CropPlanTimesGetVo> queryById(@PathVariable String id) {
        log.info("CropPlanTimesController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        CropPlanTimes viewCropPlanTimesDto = biz.queryById(id);
        if (viewCropPlanTimesDto == null) {
            return RestResult.success(null);
        }

        CropPlanTimesGetVo getCropPlanTimesVo = CropPlanTimesMapper.INSTANCE.entity2Vo(viewCropPlanTimesDto);
        return RestResult.success(getCropPlanTimesVo);
    }

    //todo 下面的应该不用了，后面再删除
/*
    *//**
     * 通过工作指令单创建裁次
     *
     * @param postCropPlanTimesVo 参数
     * @return {@link RestResult}<{@link ?}>
     *//*
    @PostMapping("/addProp")
    @Operation(summary = "添加配比")
    @Log(title = "添加配比" , functionPath = "product:cropPlanTimes:addProp")
    public RestResult<String> addProp(@RequestBody CropPlanTimesPostVo postCropPlanTimesVo) {
        log.info("CropPlanTimesController#queryById,请求参数信息为postCropPlanTimesVo:{}", JSONUtil.toJsonStr(postCropPlanTimesVo));
        ProductCropPlanTimesAddDto addDto = CropPlanTimesMapper.INSTANCE.postVo2Dto(postCropPlanTimesVo);
        addDto.setStyleId(addDto.getModelId());
        Boolean createFlag = service.addProp(addDto);
        return createFlag ? RestResult.success("添加配比成功") : RestResult.fail("添加配比失败");
    }

    *//**
     * 新创建裁次
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link ?}>
     *//*
    @PostMapping("/newCreate")
    @Operation(summary = "创建裁次")
    @Log(title = "创建裁次", functionPath = "product:cropPlanTimes:createTimes")
    public RestResult<String> createTimes(@RequestBody CropPlanTimesPostVo postVo) {
        log.info("CropPlanTimesController#createTimes,请求参数信息为postVo:{}", JSONUtil.toJsonStr(postVo));
        ProductCropPlanTimesAddDto addDto = CropPlanTimesMapper.INSTANCE.postVo2Dto(postVo);
        Boolean timesFlag = service.createTimes(addDto);
        return timesFlag ? RestResult.success("创建成功") : RestResult.fail("创建失败");
    }

    *//**
     * 关联顺序号
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link ?}>
     *//*
    @PostMapping("/connectSortNumber")
    @Operation(summary = "关联顺序号")
    @Log(title = "关联顺序号", functionPath = "product:cropPlanTimes:connectSortNumber")
    public RestResult<String> connectSortNumber(@RequestBody CropPlanTimesPostVo postVo){
        log.info("CropPlanTimesController#connectSortNumber,请求参数信息为postVo:{}", JSONUtil.toJsonStr(postVo));
        ProductCropPlanTimesAddDto addDto = CropPlanTimesMapper.INSTANCE.postVo2Dto(postVo);
        Boolean connectFlag = service.connectSortNumber(addDto);
        return connectFlag? RestResult.success("关联成功") : RestResult.fail("关联失败");
    }*/

}
