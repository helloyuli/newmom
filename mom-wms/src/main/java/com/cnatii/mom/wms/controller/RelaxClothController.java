package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.client.ShippingOrderDetailsClient;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.common.wms.dto.view.RelaxClothDetailViewDto;
import com.cnatii.mom.wms.biz.RelaxClothBiz;
import com.cnatii.mom.common.wms.dto.add.RelaxClothAddDto;
import com.cnatii.mom.common.wms.dto.modify.RelaxClothModifyDto;
import com.cnatii.mom.common.wms.dto.query.RelaxClothQueryDto;
import com.cnatii.mom.common.wms.dto.view.RelaxClothViewDto;
import com.cnatii.mom.wms.entity.RelaxCloth;
import com.cnatii.mom.wms.entity.RelaxClothDetail;
import com.cnatii.mom.wms.mapper.InReceiptMapper;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.RelaxClothDetailMapper;
import com.cnatii.mom.wms.mapper.RelaxClothMapper;
import com.cnatii.mom.wms.service.RelaxClothService;
import com.cnatii.mom.wms.vo.input.RelaxClothPostVo;
import com.cnatii.mom.wms.vo.input.RelaxClothPutVo;
import com.cnatii.mom.wms.vo.output.RelaxClothDetailGetVo;
import com.cnatii.mom.wms.vo.output.RelaxClothGetVo;
import com.cnatii.mom.wms.vo.query.RelaxClothQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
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
 * WMS松布管理 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/relax-cloth")
@Tag(name = "WMS松布管理")
public class RelaxClothController {

    private final RelaxClothBiz biz;

    private final RelaxClothService service;

    @Autowired(required = false)
    public RelaxClothController(RelaxClothBiz biz, RelaxClothService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成WMS松布管理
     *
     * @param postRelaxClothVo 生成WMS松布管理vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增WMS松布管理")
    public RestResult<String> add(@RequestBody @Valid RelaxClothPostVo postRelaxClothVo) {

        // 1、新增处理
        RelaxClothAddDto addDto = RelaxClothMapper.INSTANCE.postVo2Dto(postRelaxClothVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新WMS松布管理
     *
     * @param putRelaxClothVo 更新WMS松布管理vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新WMS松布管理")
    public RestResult<String> update(@RequestBody @Valid RelaxClothPutVo putRelaxClothVo) {

        // 1、更新处理
        RelaxClothModifyDto modifyDto = RelaxClothMapper.INSTANCE.putVo2Dto(putRelaxClothVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 松布管理确认
     *
     * @param putRelaxClothVo 松布管理确认vo
     * @return 更新结果
     */
    @PutMapping("/confirmRelaxCloth")
    @Operation(summary = "松布管理确认")
    public RestResult<String> confirmRelaxCloth(@RequestBody @Valid RelaxClothPutVo putRelaxClothVo) {

        // 1、更新处理
        RelaxClothModifyDto modifyDto = RelaxClothMapper.INSTANCE.putVo2Dto(putRelaxClothVo);

        Boolean updateFlg = service.confirmRelaxCloth(modifyDto);

        return updateFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }


    /**
     * 删除WMS松布管理
     *
     * @param id WMS松布管理Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除WMS松布管理")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询WMS松布管理列表
     *
     * @param queryRelaxClothVo 查询WMS松布管理vo
     * @return WMS松布管理列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询WMS松布管理列表")
    public RestResult<List<RelaxClothGetVo>> queryPage(@RequestBody @Valid RelaxClothQueryVo queryRelaxClothVo) {

        //1、信息转换处理
        RelaxClothQueryDto queryRelaxClothDto = RelaxClothMapper.INSTANCE.queryVo2Dto(queryRelaxClothVo);

        //2、查询处理
        PageInfo<RelaxClothViewDto> pageInfo = service.queryRelaxClothPage(queryRelaxClothDto);

        List<RelaxClothGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = RelaxClothMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 扫描拉布信息
     *
     * @param queryRelaxClothVo 查询松弛布vo
     * @return {@link RestResult }<{@link List }<{@link RelaxClothGetVo }>>
     * @author lifuhao
     * @date 2024/07/25 20:20:20
     */
//    @PostMapping("/scanRelaxCloth")
//    @Operation(summary = "扫描拉布信息")
//    public RestResult<List<RelaxClothGetVo>> scanRelaxCloth(@RequestBody @Valid RelaxClothQueryVo queryRelaxClothVo) {
//
//        //1、信息转换处理
//        RelaxClothQueryDto queryRelaxClothDto = RelaxClothMapper.INSTANCE.queryVo2Dto(queryRelaxClothVo);
//
//        //2、查询处理
//        PageInfo<RelaxClothDetailViewDto> pageInfo = service.scanRelaxCloth(queryRelaxClothDto);
//
//        List<RelaxClothDetailGetVo> getVoList = new ArrayList<>();
//        if (pageInfo != null) {
//            getVoList = RelaxClothMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
//        }
//
//        Page page = PageMapper.INSTANCE.mapping(pageInfo);
//        return RestResult.success(getVoList, page);
//    }

//
//    @PostMapping("/export")
//    @Operation(summary = "导出WMS松布管理列表")
//    public void export(@RequestBody @Valid RelaxClothQueryVo queryRelaxClothVo, HttpServletResponse response) {
//       service.export(RelaxClothMapper.INSTANCE.queryVo2Dto(queryRelaxClothVo), response);
//    }

    /**
     * 查询WMS松布管理列表（不分页）
     *
     * @param queryRelaxClothVo 查询WMS松布管理vo
     * @return WMS松布管理列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询WMS松布管理列表")
    public RestResult<List<RelaxClothGetVo>> queryList(@RequestBody @Valid RelaxClothQueryVo queryRelaxClothVo) {

        //1、信息转换处理
        RelaxClothQueryDto queryRelaxClothDto = RelaxClothMapper.INSTANCE.queryVo2Dto(queryRelaxClothVo);

        //2、查询处理
        List<RelaxClothViewDto> viewDtoList = service.queryList(queryRelaxClothDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<RelaxClothGetVo> getVoList = RelaxClothMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询WMS松布管理详情
     *
     * @param id WMS松布管理ID
     * @return WMS松布管理信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据WMS松布管理ID查询WMS松布管理详情")
    public RestResult<RelaxClothGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        RelaxCloth viewRelaxClothDto = biz.queryById(id);
        if (viewRelaxClothDto == null) {
            return RestResult.success(null);
        }

        RelaxClothGetVo getRelaxClothVo = RelaxClothMapper.INSTANCE.entity2Vo(viewRelaxClothDto);
        return RestResult.success(getRelaxClothVo);
    }


    /**
     * 扫描码查询
     *
     * @param queryRelaxClothVo 查询松弛布vo
     * @return {@link ShippingOrderDetailsViewDto }
     * @author lifuhao
     * @date 2024/07/23 16:04:49
     */
    @GetMapping("/scanCodeQuery")
    @Operation(summary = "pad端松布管理按id扫描码查询")
    public ShippingOrderDetailsViewDto scanCodeQuery(@RequestBody @Valid RelaxClothQueryVo queryRelaxClothVo) {

        //1、查询处理
        RelaxClothQueryDto queryRelaxClothDto = RelaxClothMapper.INSTANCE.queryVo2Dto(queryRelaxClothVo);
        ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = service.scanCodeQuery(queryRelaxClothDto);
        return shippingOrderDetailsViewDto;
    }




}
