package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.OrderColorPriceAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderColorPriceModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderColorPriceQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderColorPriceViewDto;
import com.cnatii.mom.product.biz.OrderColorPriceBiz;
import com.cnatii.mom.product.entity.OrderColorPrice;
import com.cnatii.mom.product.mapper.OrderColorPriceMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.OrderColorPriceService;
import com.cnatii.mom.product.vo.input.OrderColorPricePostVo;
import com.cnatii.mom.product.vo.input.OrderColorPricePutVo;
import com.cnatii.mom.product.vo.output.OrderColorPriceGetVo;
import com.cnatii.mom.product.vo.query.OrderColorPriceQueryVo;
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
 * 销售订单颜色金额表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/orderColorPrice")
@Tag(name = "销售订单颜色金额表")
public class OrderColorPriceController {

    private final OrderColorPriceBiz biz;

    private final OrderColorPriceService service;

    @Autowired(required = false)
    public OrderColorPriceController(OrderColorPriceBiz biz, OrderColorPriceService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成销售订单颜色金额表
     *
     * @param postOrderColorPriceVo 生成销售订单颜色金额表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增销售订单颜色金额表")
    public RestResult<String> add(@RequestBody @Valid OrderColorPricePostVo postOrderColorPriceVo) {
        log.info("OrderColorPriceController#add,请求参数信息为postOrderColorPriceVo:{}", JsonUtils.toJsonString(postOrderColorPriceVo));

        // 1、新增处理
        OrderColorPriceAddDto addDto = OrderColorPriceMapper.INSTANCE.postVo2Dto(postOrderColorPriceVo);


        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新销售订单颜色金额表
     *
     * @param putOrderColorPriceVo 更新销售订单颜色金额表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新销售订单颜色金额表")
    public RestResult<String> update(@RequestBody @Valid OrderColorPricePutVo putOrderColorPriceVo) {
        log.info("OrderColorPriceController#update,请求参数信息为putOrderColorPriceVo:{}", JsonUtils.toJsonString(putOrderColorPriceVo));

        // 1、更新处理
        OrderColorPriceModifyDto modifyDto = OrderColorPriceMapper.INSTANCE.putVo2Dto(putOrderColorPriceVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除销售订单颜色金额表
     *
     * @param id 销售订单颜色金额表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除销售订单颜色金额表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("OrderColorPriceController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询销售订单颜色金额表列表
     *
     * @param queryOrderColorPriceVo 查询销售订单颜色金额表vo
     * @return 销售订单颜色金额表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询销售订单颜色金额表列表")
    public RestResult<List<OrderColorPriceGetVo>> queryPage(@RequestBody @Valid OrderColorPriceQueryVo queryOrderColorPriceVo) {
        log.info("OrderColorPriceController#queryPage,请求参数信息为queryOrderColorPriceVo:{}", JsonUtils.toJsonString(queryOrderColorPriceVo));

        //1、信息转换处理
        OrderColorPriceQueryDto queryOrderColorPriceDto = OrderColorPriceMapper.INSTANCE.queryVo2Dto(queryOrderColorPriceVo);

        //2、校验租户

        //3、查询处理
        PageInfo<OrderColorPriceViewDto> pageInfo = service.queryPage(queryOrderColorPriceDto);

        List<OrderColorPriceGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OrderColorPriceMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询销售订单颜色金额表列表（不分页）
     *
     * @param queryOrderColorPriceVo 查询销售订单颜色金额表vo
     * @return 销售订单颜色金额表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询销售订单颜色金额表列表")
    public RestResult<List<OrderColorPriceGetVo>> queryList(@RequestBody @Valid OrderColorPriceQueryVo queryOrderColorPriceVo) {
        log.info("OrderColorPriceController#queryList,请求参数信息为queryOrderColorPriceVo:{}", JsonUtils.toJsonString(queryOrderColorPriceVo));

        //1、信息转换处理
        OrderColorPriceQueryDto queryOrderColorPriceDto = OrderColorPriceMapper.INSTANCE.queryVo2Dto(queryOrderColorPriceVo);

        List<OrderColorPriceViewDto> viewDtoList = service.queryList(queryOrderColorPriceDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<OrderColorPriceGetVo> getVoList = OrderColorPriceMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询销售订单颜色金额表详情
     *
     * @param id 销售订单颜色金额表ID
     * @return 销售订单颜色金额表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据销售订单颜色金额表ID查询销售订单颜色金额表详情")
    public RestResult<OrderColorPriceGetVo> queryById(@PathVariable String id) {
        log.info("OrderColorPriceController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        OrderColorPrice viewOrderColorPriceDto = biz.queryById(id);
        if (viewOrderColorPriceDto == null) {
            return RestResult.success(null);
        }

        OrderColorPriceGetVo getOrderColorPriceVo = OrderColorPriceMapper.INSTANCE.entity2Vo(viewOrderColorPriceDto);
        return RestResult.success(getOrderColorPriceVo);
    }

    /**
     * 修改税率
     *
     * @param putVo 把vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/changeTaxRate")
    @Operation(summary = "修改税率")
    public RestResult<String> changeTaxRate(@RequestBody OrderColorPricePutVo putVo){
        OrderColorPriceModifyDto modifyDto = OrderColorPriceMapper.INSTANCE.putVo2Dto(putVo);
        service.changeTaxRate(modifyDto);
        return RestResult.success("修改成功");
    }
}
