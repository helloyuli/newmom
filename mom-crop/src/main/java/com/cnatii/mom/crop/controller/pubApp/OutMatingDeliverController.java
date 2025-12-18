package com.cnatii.mom.crop.controller.pubApp;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.modify.MatingDeliverModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingDeliverMeasuresQueryDto;
import com.cnatii.mom.common.crop.dto.query.MatingDeliverQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingDeliverViewDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.crop.mapper.MatingDeliverMapper;
import com.cnatii.mom.crop.mapper.MatingDeliverMeasuresMapper;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.service.MatingDeliverService;
import com.cnatii.mom.crop.vo.input.MatingDeliverPutVo;
import com.cnatii.mom.crop.vo.output.MatingDeliverGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketMatingDeliverGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketMeasuresMatingDeliverGetVo;
import com.cnatii.mom.crop.vo.query.MatingDeliverMeasuresQueryVo;
import com.cnatii.mom.crop.vo.query.MatingDeliverQueryVo;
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
 * 配套交接表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/mating-deliver")
@Tag(name = "配套交接表")
public class OutMatingDeliverController {

    private final MatingDeliverService service;

    @Autowired(required = false)
    public OutMatingDeliverController(MatingDeliverService service) {
        this.service = service;
    }



    /**
     * 分页查询配套交接表列表
     *
     * @param queryMatingDeliverVo 查询配套交接表vo
     * @return 配套交接表列表
     */
    @PostMapping("/queryPage")
    @Operation(summary = "根据条件分页查询配套交接表列表")
    public RestResult<List<MatingDeliverGetVo>> queryPage(@RequestBody @Valid MatingDeliverQueryVo queryMatingDeliverVo) {

        //1、信息转换处理
        MatingDeliverQueryDto queryMatingDeliverDto = MatingDeliverMapper.INSTANCE.queryVo2Dto(queryMatingDeliverVo);

        //2、查询处理
        PageInfo<MatingDeliverViewDto> pageInfo = service.queryMatingDeliverPage(queryMatingDeliverDto);
        List<MatingDeliverGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MatingDeliverMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 新增或者编辑配套交接表
     * @param putVo
     * @return
     */
    @PostMapping("/saveOrUpdate")
    @Operation(summary = "新增或者编辑配套交接表")
    @RepeatSubmit
    public RestResult<String> saveOrUpdate(@RequestBody @Valid MatingDeliverPutVo putVo) {

        // 1、新增处理
        Boolean saveFlg = service.saveOrUpdate(putVo);

        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


    @PostMapping("/submit")
    @Operation(summary = "提交审核")
    public RestResult<String> submit(@RequestBody @Valid MatingDeliverPutVo putVo) {

        // 1、新增处理
        MatingDeliverModifyDto modifyDto = MatingDeliverMapper.INSTANCE.putVo2Dto(putVo);

        Boolean saveFlg = service.submit(modifyDto);

        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    @PostMapping("/audit")
    @Operation(summary = "审核")
    @RepeatSubmit
    public RestResult<String> audit(@RequestBody @Valid MatingDeliverPutVo putVo) {

        // 1、新增处理
        MatingDeliverModifyDto modifyDto = MatingDeliverMapper.INSTANCE.putVo2Dto(putVo);

        Boolean saveFlg = service.audit(modifyDto);

        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    /**
     * 删除配套交接表
     *
     * @param id 配套交接表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除配套交接表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 查询配套交接审批流程
     * @param queryMatingDeliverVo
     * @return
     */
    @PostMapping("/queryAuditList")
    @Operation(summary = "查询配套审核进度数据")
    public RestResult<List<JSONObject>> queryAuditProcessList(@RequestBody @Valid MatingDeliverQueryVo queryMatingDeliverVo) {
        //1、信息转换处理
        MatingDeliverQueryDto queryMatingDeliverDto = MatingDeliverMapper.INSTANCE.queryVo2Dto(queryMatingDeliverVo);
        //2、查询处理
        return RestResult.success(service.queryAuditProcessList(queryMatingDeliverDto));
    }


    @GetMapping("/queryDetailById/{id}")
    @Operation(summary = "查询配套详情数据")
    public RestResult<MatingDeliverGetVo> queryDetailById(@PathVariable String id) {

        //1、查询处理
        return RestResult.success(service.queryDetailById(id));
    }


    @PostMapping("/querySizeKitting")
    @Operation(summary = "查询尺码齐套列表")
    public RestResult<List<JSONObject>> querySizeKitting(@RequestBody @Valid MatingDeliverQueryVo queryMatingDeliverVo) {

        return RestResult.success(service.querySizeKitting(queryMatingDeliverVo));
    }

    @PostMapping("/querySizeKittingBySupermarket")
    @Operation(summary = "查询尺码齐套列表(根据扫码选中数据)")
    public RestResult<List<JSONObject>> querySizeKittingBySupermarket(@RequestBody @Valid List<SupermarketMatingDeliverGetVo.SupermarketSummaryInfo> supermarketSummaryList) {

        return RestResult.success(service.querySizeKittingBySupermarket(supermarketSummaryList));
    }


    /**
     * 查询尺码配套详情
     * @param queryVo
     * @return
     */
    @PostMapping("/queryMatingDetailListByMeasures")
    @Operation(summary = "查询尺码配套详情")
    public RestResult<List<SupermarketMeasuresMatingDeliverGetVo>> queryMatingDetailListByMeasures(@RequestBody MatingDeliverMeasuresQueryVo queryVo){
        MatingDeliverMeasuresQueryDto measuresQueryDto = MatingDeliverMeasuresMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(service.queryMatingDetailListByMeasures(measuresQueryDto));
    }


}
