package com.cnatii.mom.pdm.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.pdm.biz.SampleClothingCostBiz;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingCostAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingCostModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingCostQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingCostViewDto;
import com.cnatii.mom.pdm.entity.SampleClothingCost;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.SampleClothingCostMapper;
import com.cnatii.mom.pdm.service.SampleClothingCostService;
import com.cnatii.mom.pdm.vo.input.SampleClothingCostPostVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingCostPutVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingCostGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingCostQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 样衣核算成本 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-10-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/sample-clothing-cost")
@Tag(name = "样衣核算成本")
public class SampleClothingCostController {

    private final SampleClothingCostBiz biz;
    private final SampleClothingCostService service;

    @Autowired(required = false)
    public SampleClothingCostController(SampleClothingCostBiz biz, SampleClothingCostService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成样衣核算成本
     *
     * @param postSampleClothingCostVo 生成样衣核算成本vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增样衣核算成本")
    public RestResult<String> add(@RequestBody @Valid SampleClothingCostPostVo postSampleClothingCostVo) {

        // 1、新增处理
        Boolean addFlg = service.add(postSampleClothingCostVo);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新样衣核算成本
     *
     * @param putSampleClothingCostVo 更新样衣核算成本vo
     * @return 更新结果
     */
    @PostMapping("/update")
    @Operation(summary = "更新样衣核算成本")
    public RestResult<String> update(@RequestBody @Valid SampleClothingCostPutVo putSampleClothingCostVo) {

        // 1、更新处理
        Boolean updateFlg = service.update(putSampleClothingCostVo);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除样衣核算成本
     *
     * @param id 样衣核算成本Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除样衣核算成本")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询样衣核算成本列表
     *
     * @param querySampleClothingCostVo 查询样衣核算成本vo
     * @return 样衣核算成本列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询样衣核算成本列表")
    public RestResult<List<SampleClothingCostGetVo>> queryPage(@RequestBody @Valid SampleClothingCostQueryVo querySampleClothingCostVo) {

        //1、信息转换处理
        SampleClothingCostQueryDto querySampleClothingCostDto = SampleClothingCostMapper.INSTANCE.queryVo2Dto(querySampleClothingCostVo);

        //2、查询处理
        PageInfo<SampleClothingCostViewDto> pageInfo = biz.querySampleClothingCostPage(querySampleClothingCostDto);

        List<SampleClothingCostGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SampleClothingCostMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }



    /**
     * 查询样衣核算成本详情
     *特殊方法，前端要改post请求
     * @return 样衣核算成本信息
     */
    @PostMapping("queryById")
    @Operation(summary = "根据样衣核算成本ID查询样衣核算成本详情")
    public RestResult<SampleClothingCostGetVo> queryById(@RequestBody String param) {
        JSONObject parseObject = JSON.parseObject(param);
        String id = parseObject.getString("id");
        return RestResult.success(service.queryById(id));
    }


    @PostMapping("/queryModelPage")
    @Operation(summary = "款式分页查询数据")
    public RestResult<List<JSONObject>> queryModelPage(@RequestBody ModelQueryDto modelQueryDto){

        return service.queryModelPage(modelQueryDto);
    }


    @PostMapping("/addQueryModelTab")
    @Operation(summary = "新增成本核算查询tab切换数据")
    public RestResult<SampleClothingCostGetVo> addQueryModelTab(@RequestBody String param) {

        return RestResult.success(service.addQueryModelTab(param));
    }

}
