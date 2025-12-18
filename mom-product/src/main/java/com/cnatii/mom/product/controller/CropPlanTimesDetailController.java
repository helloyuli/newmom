package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.product.biz.CropPlanTimesDetailBiz;
import com.cnatii.mom.common.product.dto.modify.ProductCropPlanTimesDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesDetailViewDto;
import com.cnatii.mom.product.entity.CropPlanTimesDetail;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.CropPlanTimesDetailMapper;
import com.cnatii.mom.product.service.CropPlanTimesDetailService;
import com.cnatii.mom.product.vo.input.CropPlanTimesDetailPutVo;
import com.cnatii.mom.product.vo.output.CropPlanTimesDetailGetVo;
import com.cnatii.mom.product.vo.query.CropPlanTimesDetailQueryVo;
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
 * 裁剪计划裁次详情表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/cropPlanTimesDetail")
@Tag(name = "裁剪计划裁次详情表")
public class CropPlanTimesDetailController {

    private final CropPlanTimesDetailBiz biz;

    private final CropPlanTimesDetailService service;

    @Autowired(required = false)
    public CropPlanTimesDetailController(CropPlanTimesDetailBiz biz, CropPlanTimesDetailService service) {
        this.biz = biz;
        this.service = service;
    }



    /**
     * 更新顺序号
     *
     * @param putCropPlanTimesDetailVo 更新裁剪计划裁次详情表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新顺序号")
    public RestResult<String> update(@RequestBody @Valid CropPlanTimesDetailPutVo putCropPlanTimesDetailVo) {
        log.info("CropPlanTimesDetailController#update,请求参数信息为putCropPlanTimesDetailVo:{}" , JsonUtils.toJsonString(putCropPlanTimesDetailVo));

        // 1、更新处理
        ProductCropPlanTimesDetailModifyDto modifyDto = CropPlanTimesDetailMapper.INSTANCE.putVo2Dto(putCropPlanTimesDetailVo);
        modifyDto.setId(putCropPlanTimesDetailVo.getCropPlanTimesDetailId());
        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除裁剪计划裁次详情表
     *
     * @param id 裁剪计划裁次详情表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁剪计划裁次详情表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("CropPlanTimesDetailController#delete,请求参数信息为id:{}" , id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁剪计划裁次详情表列表
     *
     * @param queryCropPlanTimesDetailVo 查询裁剪计划裁次详情表vo
     * @return 裁剪计划裁次详情表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁剪计划裁次详情表列表")
    public RestResult<List<CropPlanTimesDetailGetVo>> queryPage(@RequestBody @Valid CropPlanTimesDetailQueryVo queryCropPlanTimesDetailVo) {
        log.info("CropPlanTimesDetailController#queryPage,请求参数信息为queryCropPlanTimesDetailVo:{}" , JsonUtils.toJsonString(queryCropPlanTimesDetailVo));

        //1、信息转换处理
        ProductCropPlanTimesDetailQueryDto queryCropPlanTimesDetailDto = CropPlanTimesDetailMapper.INSTANCE.queryVo2Dto(queryCropPlanTimesDetailVo);

        //2、校验租户

        //3、查询处理
        PageInfo<ProductCropPlanTimesDetailViewDto> pageInfo = biz.queryCropPlanTimesDetailPage(queryCropPlanTimesDetailDto);

        List<CropPlanTimesDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = CropPlanTimesDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁剪计划裁次详情表列表（不分页）
     *
     * @param queryCropPlanTimesDetailVo 查询裁剪计划裁次详情表vo
     * @return 裁剪计划裁次详情表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁剪计划裁次详情表列表")
    public RestResult<List<CropPlanTimesDetailGetVo>> queryList(@RequestBody @Valid CropPlanTimesDetailQueryVo queryCropPlanTimesDetailVo) {
        log.info("CropPlanTimesDetailController#queryList,请求参数信息为queryCropPlanTimesDetailVo:{}" , JsonUtils.toJsonString(queryCropPlanTimesDetailVo));

        //1、信息转换处理
        ProductCropPlanTimesDetailQueryDto queryCropPlanTimesDetailDto = CropPlanTimesDetailMapper.INSTANCE.queryVo2Dto(queryCropPlanTimesDetailVo);

        //2、校验租户

        //3、查询处理
        List<CropPlanTimesDetail> viewDtoList = biz.queryList(queryCropPlanTimesDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<CropPlanTimesDetailGetVo> getVoList = CropPlanTimesDetailMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询裁剪计划裁次详情表详情
     *
     * @param id 裁剪计划裁次详情表ID
     * @return 裁剪计划裁次详情表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁剪计划裁次详情表ID查询裁剪计划裁次详情表详情")
    public RestResult<CropPlanTimesDetailGetVo> queryById(@PathVariable String id) {
        log.info("CropPlanTimesDetailController#queryById,请求参数信息为id:{}" , id);

        //1、查询处理
        CropPlanTimesDetail viewCropPlanTimesDetailDto = biz.queryById(id);
        if (viewCropPlanTimesDetailDto == null) {
            return RestResult.success(null);
        }

        CropPlanTimesDetailGetVo getCropPlanTimesDetailVo = CropPlanTimesDetailMapper.INSTANCE.entity2Vo(viewCropPlanTimesDetailDto);
        return RestResult.success(getCropPlanTimesDetailVo);
    }

}
