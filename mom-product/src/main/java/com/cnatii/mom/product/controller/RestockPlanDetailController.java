package com.cnatii.mom.product.controller;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.RestockPlanDetailBiz;
import com.cnatii.mom.common.product.dto.add.RestockPlanDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.RestockPlanDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.RestockPlanDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.RestockPlanDetailViewDto;
import com.cnatii.mom.product.entity.RestockPlanDetail;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.RestockPlanDetailMapper;
import com.cnatii.mom.product.service.RestockPlanDetailService;
import com.cnatii.mom.product.vo.input.RestockPlanDetailPostVo;
import com.cnatii.mom.product.vo.input.RestockPlanDetailPutVo;
import com.cnatii.mom.product.vo.output.CropPlanRestockGetVo;
import com.cnatii.mom.product.vo.output.RestockPlanDetailGetVo;
import com.cnatii.mom.product.vo.query.RestockPlanDetailQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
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
 * 补裁计划明细表 前端控制器
 * </p>
 *
 * @author zyj
 * @since 2025-09-22
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/restock-plan-detail")
@Tag(name = "补裁计划明细表")
public class RestockPlanDetailController {

    private final RestockPlanDetailBiz biz;

    @Resource
    private RestockPlanDetailService service;

    @Autowired(required = false)
    public RestockPlanDetailController(RestockPlanDetailBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成补裁计划明细表
     *
     * @param postRestockPlanDetailVo 生成补裁计划明细表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增补裁计划明细表")
    public RestResult<String> add(@RequestBody @Valid RestockPlanDetailPostVo postRestockPlanDetailVo) {

        // 1、新增处理
        RestockPlanDetailAddDto addDto = RestockPlanDetailMapper.INSTANCE.postVo2Dto(postRestockPlanDetailVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新补裁计划明细表
     *
     * @param putRestockPlanDetailVo 更新补裁计划明细表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新补裁计划明细表")
    public RestResult<String> update(@RequestBody @Valid RestockPlanDetailPutVo putRestockPlanDetailVo) {

        // 1、更新处理
        RestockPlanDetailModifyDto modifyDto = RestockPlanDetailMapper.INSTANCE.putVo2Dto(putRestockPlanDetailVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除补裁计划明细表
     *
     * @param id 补裁计划明细表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除补裁计划明细表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询补裁计划明细表列表
     *
     * @param queryRestockPlanDetailVo 查询补裁计划明细表vo
     * @return 补裁计划明细表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询补裁计划明细表列表")
    public RestResult<List<RestockPlanDetailGetVo>> queryPage(@RequestBody @Valid RestockPlanDetailQueryVo queryRestockPlanDetailVo) {

        //1、信息转换处理
        RestockPlanDetailQueryDto queryRestockPlanDetailDto = RestockPlanDetailMapper.INSTANCE.queryVo2Dto(queryRestockPlanDetailVo);

        //2、查询处理
        PageInfo<RestockPlanDetailViewDto> pageInfo = biz.queryRestockPlanDetailPage(queryRestockPlanDetailDto);

        List<RestockPlanDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RestockPlanDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询补裁计划明细表列表（不分页）
     *
     * @param queryRestockPlanDetailVo 查询补裁计划明细表vo
     * @return 补裁计划明细表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询补裁计划明细表列表")
    public RestResult<List<RestockPlanDetailGetVo>> queryList(@RequestBody @Valid RestockPlanDetailQueryVo queryRestockPlanDetailVo) {

        //1、信息转换处理
        RestockPlanDetailQueryDto queryRestockPlanDetailDto = RestockPlanDetailMapper.INSTANCE.queryVo2Dto(queryRestockPlanDetailVo);

        //2、查询处理
        List<RestockPlanDetail> viewDtoList = biz.queryList(queryRestockPlanDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RestockPlanDetailGetVo> getVoList = RestockPlanDetailMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询补裁计划明细表详情
     *
     * @param queryVo 查询补裁计划明细表vo
     * @return 补裁计划明细表信息
     */
    @PostMapping("/queryByDetail")
    @Operation(summary = "根据补裁计划明细表ID查询补裁计划明细表详情")
    public RestResult<CropPlanRestockGetVo> queryById(@RequestBody @Valid RestockPlanDetailQueryVo queryVo) {

        // 1、信息转换处理
        RestockPlanDetailQueryDto queryDto = RestockPlanDetailMapper.INSTANCE.queryVo2Dto(queryVo);
        if (StrUtil.isBlank(queryDto.getCropPlanId())) {
            return RestResult.success(null);
        }

        CropPlanRestockGetVo cropPlanRestockGetVo = service.queryByDetail(queryDto.getCropPlanId());
        if (cropPlanRestockGetVo == null) {
            return RestResult.success(null);
        }
        return RestResult.success(cropPlanRestockGetVo);
    }

}
