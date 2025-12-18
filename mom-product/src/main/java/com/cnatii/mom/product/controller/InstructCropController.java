package com.cnatii.mom.product.controller;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson2.JSON;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.InstructCropBiz;
import com.cnatii.mom.common.product.dto.add.InstructCropAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructCropModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructCropQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructCropViewDto;
import com.cnatii.mom.product.entity.InstructCrop;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.InstructCropMapper;
import com.cnatii.mom.product.service.InstructCropService;
import com.cnatii.mom.product.vo.input.InstructCropPostVo;
import com.cnatii.mom.product.vo.input.InstructCropPutVo;
import com.cnatii.mom.product.vo.output.InstructCropGetNewVo;
import com.cnatii.mom.product.vo.output.InstructCropGetVo;
import com.cnatii.mom.product.vo.output.ProductionBindOrderGetVo;
import com.cnatii.mom.product.vo.query.InstructCropQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 裁剪指令单主表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-crop")
@Tag(name = "裁剪指令单主表")
public class InstructCropController {

    private final InstructCropBiz biz;
    private final InstructCropService service;

    @Autowired(required = false)
    public InstructCropController(InstructCropBiz biz, InstructCropService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成裁剪指令单主表
     *
     * @param postInstructCropVo 生成裁剪指令单主表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增裁剪指令单主表")
    public RestResult<String> add(@RequestBody @Valid InstructCropPostVo postInstructCropVo) {

        // 1、新增处理
        InstructCropAddDto addDto = InstructCropMapper.INSTANCE.postVo2Dto(postInstructCropVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新裁剪指令单主表
     *
     * @param putInstructCropVo 更新裁剪指令单主表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新裁剪指令单主表")
    public RestResult<String> update(@RequestBody @Valid InstructCropPutVo putInstructCropVo) {

        // 1、更新处理
        InstructCropModifyDto modifyDto = InstructCropMapper.INSTANCE.putVo2Dto(putInstructCropVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除裁剪指令单主表
     *
     * @param id 裁剪指令单主表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁剪指令单主表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁剪指令单主表列表
     *
     * @param queryInstructCropVo 查询裁剪指令单主表vo
     * @return 裁剪指令单主表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁剪指令单主表列表")
    public RestResult<List<InstructCropGetVo>> queryPage(@RequestBody @Valid InstructCropQueryVo queryInstructCropVo) {

        //1、信息转换处理
        InstructCropQueryDto queryInstructCropDto = InstructCropMapper.INSTANCE.queryVo2Dto(queryInstructCropVo);

        //2、查询处理
        PageInfo<InstructCropViewDto> pageInfo = service.queryInstructCropPage(queryInstructCropDto);

        List<InstructCropGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = InstructCropMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }



    /**
     * 查询裁剪指令单主表详情
     *
     * @param id 裁剪指令单主表ID
     * @return 裁剪指令单主表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁剪指令单主表ID查询裁剪指令单主表详情")
    public RestResult<InstructCropGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        InstructCrop viewInstructCropDto = biz.queryById(id);
        if (viewInstructCropDto == null) {
            return RestResult.success(null);
        }

        InstructCropGetVo getInstructCropVo = InstructCropMapper.INSTANCE.entity2Vo(viewInstructCropDto);
        return RestResult.success(getInstructCropVo);
    }


    /**
     * 取消裁剪
     * @param putInstructCropVo
     * @return
     */
    @PostMapping("/cancelCrop")
    @Operation(summary = "取消裁剪")
    public RestResult<String> cancelCrop(@RequestBody InstructCropPutVo putInstructCropVo) {
        InstructCropModifyDto modifyDto = InstructCropMapper.INSTANCE.putVo2Dto(putInstructCropVo);
        Boolean cancelCropFlg = service.cancelCrop(modifyDto);
        return cancelCropFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");

    }


    @PostMapping("/queryArticleList")
    @Operation(summary = "根据条件查询唛架配比货号列表")
    public RestResult<InstructCropGetNewVo> queryArticleList(@RequestBody InstructCropQueryVo queryVo) {
        //1、信息转换处理
        InstructCropQueryDto cropQueryDto = InstructCropMapper.INSTANCE.queryVo2Dto(queryVo);
        //3、查询处理
        InstructCropGetNewVo getVoNew = service.queryArticleList(cropQueryDto);
        return RestResult.success(getVoNew);
    }



    /**
     * {
     * "instructFormId":"指令单id",
     * "modelId":"款式id"
     * }
     * 根据条件获取订单信息
     *
     * @param queryVo 请求条件
     * @return 返回列表数据
     */
    @Operation(summary = "查询裁剪指令单-订单")
    @PostMapping("/taQueryOrderInfoList")
    public RestResult<InstructCropGetNewVo> taQueryOrderInfoList(@RequestBody InstructCropQueryVo queryVo) {
        InstructCropQueryDto cropQueryDto = InstructCropMapper.INSTANCE.queryVo2Dto(queryVo);
        InstructCropGetNewVo result = service.taQueryOrderInfoList(cropQueryDto);
        return RestResult.success(result);
    }


    /**
     * (同安)保存裁剪指令单订单信息数据
     *
     * @param cropGetNewVoStr 请求条件
     * @return 返回列表数据
     */
    @Operation(summary = "保存当前指令单的订单数据")
    @PostMapping("/taSaveInstructFormOrderInfo")
    public RestResult<String> taSaveInstructFormOrderInfo(@RequestBody String cropGetNewVoStr) {
        //这边传过来的用， 字符串接收，然后用InstructCropGetNewVo转换，实际上重要的字段是orderInfoList，id,productionOrderId
        //直接用InstructCropGetNewVo 接收一直报错误，所以先转成字符串，再转成InstructCropGetNewVo
        InstructCropGetNewVo cropGetNewVo = JSON.parseObject(cropGetNewVoStr, InstructCropGetNewVo.class);
        return RestResult.success(service.taSaveInstructFormOrderInfo(cropGetNewVo) ?  "保存成功" : "保存失败");
    }

    @Operation(summary = "查询生产订单关联销售订单")
    @PostMapping("/queryProductionBindOrderList")
    public RestResult<List<ProductionBindOrderGetVo>> queryProductionBindOrderList(@RequestBody InstructCropQueryVo queryVo) {
        return RestResult.success(service.queryProductionBindOrderList(queryVo));
    }
}
