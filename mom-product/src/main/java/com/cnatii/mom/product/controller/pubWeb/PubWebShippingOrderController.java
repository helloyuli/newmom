package com.cnatii.mom.product.controller.pubWeb;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.product.dto.add.ShippingOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.ShippingOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderViewDto;
import com.cnatii.mom.product.biz.ShippingOrderBiz;
import com.cnatii.mom.product.entity.ShippingOrder;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ShippingOrderMapper;
import com.cnatii.mom.product.service.ShippingOrderService;
import com.cnatii.mom.product.vo.input.ShippingOrderPostVo;
import com.cnatii.mom.product.vo.input.ShippingOrderPutVo;
import com.cnatii.mom.product.vo.output.ShippingOrderGetVo;
import com.cnatii.mom.product.vo.query.ShippingOrderQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 发货单主表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_WEB_ROUTE +"/shipping-order")
@Tag(name = "发货单主表")
public class PubWebShippingOrderController {

    private final ShippingOrderBiz biz;

    private final ShippingOrderService service;

    @Autowired(required = false)
    public PubWebShippingOrderController(ShippingOrderBiz biz, ShippingOrderService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成发货单主表
     *
     * @param postShippingOrderVo 生成发货单主表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增发货单主表")
    public RestResult<String> add(@RequestBody @Valid ShippingOrderPostVo postShippingOrderVo) {

        // 1、新增处理
        ShippingOrderAddDto addDto = ShippingOrderMapper.INSTANCE.postVo2Dto(postShippingOrderVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新发货单主表
     *
     * @param putShippingOrderVo 更新发货单主表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新发货单主表")
    public RestResult<String> update(@RequestBody @Valid ShippingOrderPutVo putShippingOrderVo) {

        // 1、更新处理
        ShippingOrderModifyDto modifyDto = ShippingOrderMapper.INSTANCE.putVo2Dto(putShippingOrderVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除发货单主表
     *
     * @param id 发货单主表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除发货单主表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询发货单主表列表
     *
     * @param queryShippingOrderVo 查询发货单主表vo
     * @return 发货单主表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询发货单主表列表")
    public RestResult<List<ShippingOrderGetVo>> queryPage(@RequestBody @Valid ShippingOrderQueryVo queryShippingOrderVo) {

        //1、信息转换处理
        ShippingOrderQueryDto queryShippingOrderDto = ShippingOrderMapper.INSTANCE.queryVo2Dto(queryShippingOrderVo);

        //2、查询处理
        PageInfo<ShippingOrderViewDto> pageInfo = service.queryShippingOrderPage(queryShippingOrderDto);

        List<ShippingOrderGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ShippingOrderMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        BigDecimal materialQuantitySum = getVoList.stream()
                .filter(ShippingOrderGetVo -> ShippingOrderGetVo.getMaterialQuantity() != null)
                .map(ShippingOrderGetVo -> ShippingOrderGetVo.getMaterialQuantity())
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);

        List<TotalVO> totalList = new ArrayList<>(1);
        totalList.add(TotalVO.builder().title("数量合计").number(String.valueOf(materialQuantitySum)).build());

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page,totalList);
    }


    /**
     * 查询发货单主表列表（不分页）
     *
     * @param queryShippingOrderVo 查询发货单主表vo
     * @return 发货单主表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询发货单主表列表")
    public RestResult<List<ShippingOrderGetVo>> queryList(@RequestBody @Valid ShippingOrderQueryVo queryShippingOrderVo) {

        //1、信息转换处理
        ShippingOrderQueryDto queryShippingOrderDto = ShippingOrderMapper.INSTANCE.queryVo2Dto(queryShippingOrderVo);

        //2、查询处理
        List<ShippingOrder> viewDtoList = biz.queryList(queryShippingOrderDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ShippingOrderGetVo> getVoList = ShippingOrderMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询发货单主表详情
     *
     * @param id 发货单主表ID
     * @return 发货单主表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据发货单主表ID查询发货单主表详情")
    public RestResult<ShippingOrderGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ShippingOrderViewDto viewShippingOrderDto = service.queryById(id);
        if (viewShippingOrderDto == null) {
            return RestResult.success(null);
        }

        ShippingOrderGetVo getShippingOrderVo = ShippingOrderMapper.INSTANCE.viewDto2Vo(viewShippingOrderDto);
        return RestResult.success(getShippingOrderVo);
    }

    /**
     * 发货单主表信息通过excel批量导入
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @RepeatSubmit
    @PostMapping("/importExcel")
    @Operation(summary = "发货单主表信息通过excel批量导入")
    public RestResult<String> importExcel(@Valid MultipartFile file) {
        return service.importExcel(file);
    }


    /**
     * 发货单主表信息通过excel批量导入二次提示
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @RepeatSubmit
    @PostMapping("/importExcelPrompt")
    @Operation(summary = "发货单主表信息通过excel批量导入")
    public RestResult<ObjectNode> importExcelPrompt(@Valid MultipartFile file) {
        return service.importExcelPrompt(file);
    }



    /**
     * 发货单主表信息通过excel批量导出
     *
     * @param param 请求 参数
     * @param response 响应
     */
    @PostMapping("/batchExport")
    @Operation(summary = "发货单主表信息通过excel批量导出")
    public void batchExport(@RequestBody @Valid ShippingOrderQueryVo param, HttpServletResponse response) {
        service.export( ShippingOrderMapper.INSTANCE.queryVo2Dto(param), response);
    }

    /**
     * 根据条件自动匹配导入生成发货信息
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @RepeatSubmit
    @PostMapping("/autoImportExcelPrompt")
    @Operation(summary = "根据条件自动匹配导入生成发货信息")
    public RestResult<String> autoImportExcelPrompt(@Valid MultipartFile file) {
        return service.autoImportExcelPrompt(file);
    }


}
