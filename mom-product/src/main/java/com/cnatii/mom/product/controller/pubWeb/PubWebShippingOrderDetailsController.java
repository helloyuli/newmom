package com.cnatii.mom.product.controller.pubWeb;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.ShippingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.ShippingOrderDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.product.biz.ShippingOrderDetailsBiz;
import com.cnatii.mom.product.entity.ShippingOrderDetails;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ShippingOrderDetailsMapper;
import com.cnatii.mom.product.service.ShippingOrderDetailsService;
import com.cnatii.mom.product.vo.input.ShippingOrderDetailsPostVo;
import com.cnatii.mom.product.vo.input.ShippingOrderDetailsPutVo;
import com.cnatii.mom.product.vo.output.ShippingOrderDetailsGetVo;
import com.cnatii.mom.product.vo.query.ShippingOrderDetailsQueryVo;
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
 * 发货单详情 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_WEB_ROUTE + "/shipping-order-details")
@Tag(name = "发货单详情")
public class PubWebShippingOrderDetailsController {

    private final ShippingOrderDetailsBiz biz;

    private final ShippingOrderDetailsService service;

    @Autowired(required = false)
    public PubWebShippingOrderDetailsController(ShippingOrderDetailsBiz biz, ShippingOrderDetailsService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成发货单详情
     *
     * @param postShippingOrderDetailsVo 生成发货单详情vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增发货单详情")
    public RestResult<String> add(@RequestBody @Valid ShippingOrderDetailsPostVo postShippingOrderDetailsVo) {

        // 1、新增处理
        ShippingOrderDetailsAddDto addDto = ShippingOrderDetailsMapper.INSTANCE.postVo2Dto(postShippingOrderDetailsVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新二维码打印次数
     *
     * @param putShippingOrderDetailsVo 更新二维码打印次数vo
     * @return 更新结果
     */
    @PutMapping("/updatePrintingFrequency")
    @Operation(summary = "更新二维码打印次数")
    public RestResult<String> updatePrintingFrequency(@RequestBody @Valid ShippingOrderDetailsPutVo putShippingOrderDetailsVo) {

        // 1、更新处理
        ShippingOrderDetailsModifyDto modifyDto = ShippingOrderDetailsMapper.INSTANCE.putVo2Dto(putShippingOrderDetailsVo);

        Boolean updateFlg = service.updatePrintingFrequency(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 订单管理发货单发货
     *
     * @param putShippingOrderDetailsVo 订单管理发货单发货详情vo集合
     * @return 结果
     */
    @PostMapping("/orderDelivery")
    @Operation(summary = "订单管理发货单发货")
    public RestResult<String> orderDelivery(@RequestBody @Valid ShippingOrderDetailsPutVo putShippingOrderDetailsVo) {

        // 1、更新处理
        ShippingOrderDetailsModifyDto modifyDto = ShippingOrderDetailsMapper.INSTANCE.putVo2Dto(putShippingOrderDetailsVo);

        boolean updateFlg = service.orderDelivery(modifyDto);

        return updateFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }


    /**
     * 删除发货单详情
     *
     * @param id 发货单详情Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除发货单详情")
    public RestResult<String> delete(@PathVariable String id) {

        QueryWrapper<ShippingOrderDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id);
        queryWrapper.eq("del_flag", 1);
        Boolean deleteFlg = biz.update(queryWrapper);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询发货单详情列表
     *
     * @param queryShippingOrderDetailsVo 查询发货单详情vo
     * @return 发货单详情列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询发货单详情列表")
    public RestResult<List<ShippingOrderDetailsGetVo>> queryPage(@RequestBody @Valid ShippingOrderDetailsQueryVo queryShippingOrderDetailsVo) {

        //1、信息转换处理
        ShippingOrderDetailsQueryDto queryShippingOrderDetailsDto = ShippingOrderDetailsMapper.INSTANCE.queryVo2Dto(queryShippingOrderDetailsVo);

        //2、查询处理
        PageInfo<ShippingOrderDetailsViewDto> pageInfo = service.queryShippingOrderDetailsPage(queryShippingOrderDetailsDto);

        List<ShippingOrderDetailsGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ShippingOrderDetailsMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询发货单详情列表（不分页）
     *
     * @param queryShippingOrderDetailsVo 查询发货单详情vo
     * @return 发货单详情列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询发货单详情列表")
    public RestResult<List<ShippingOrderDetailsGetVo>> queryList(@RequestBody @Valid ShippingOrderDetailsQueryVo queryShippingOrderDetailsVo) {

        //1、信息转换处理
        ShippingOrderDetailsQueryDto queryShippingOrderDetailsDto = ShippingOrderDetailsMapper.INSTANCE.queryVo2Dto(queryShippingOrderDetailsVo);

        //2、查询处理
        List<ShippingOrderDetails> viewDtoList = biz.queryList(queryShippingOrderDetailsDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ShippingOrderDetailsGetVo> getVoList = ShippingOrderDetailsMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询发货单详情详情
     *
     * @param id 发货单详情ID
     * @return 发货单详情信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据发货单详情ID查询发货单详情详情")
    public RestResult<ShippingOrderDetailsGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ShippingOrderDetails viewShippingOrderDetailsDto = biz.queryById(id);
        if (viewShippingOrderDetailsDto == null) {
            return RestResult.success(null);
        }

        ShippingOrderDetailsGetVo getShippingOrderDetailsVo = ShippingOrderDetailsMapper.INSTANCE.entity2Vo(viewShippingOrderDetailsDto);
        return RestResult.success(getShippingOrderDetailsVo);
    }

}
