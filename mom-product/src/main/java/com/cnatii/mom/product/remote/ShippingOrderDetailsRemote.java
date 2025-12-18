package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.email.EmailUtils;
import com.cnatii.mom.common.data.client.DataBasicInfoConfigClient;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.common.enums.data.BasicInfoConfigCodeEnum;
import com.cnatii.mom.common.product.dto.add.ShippingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.ShippingOrderDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.product.biz.PurchaseOrderDetailBiz;
import com.cnatii.mom.product.biz.ShippingOrderBiz;
import com.cnatii.mom.product.biz.ShippingOrderDetailsBiz;
import com.cnatii.mom.product.entity.PurchaseOrderDetail;
import com.cnatii.mom.product.entity.ShippingOrder;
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
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 发货单详情 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/productShippingOrderDetails")
public class ShippingOrderDetailsRemote {

    private final ShippingOrderDetailsBiz biz;

    private final ShippingOrderBiz shippingOrderBiz;

    private final ShippingOrderDetailsService service;

    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private PurchaseOrderDetailBiz purchaseOrderDetailBiz;


    /**
     * 查询发货单详情详情
     *
     * @param id 发货单详情ID
     * @return 发货单详情信息
     */
    @GetMapping("/queryById/{id}")
    public ShippingOrderDetailsViewDto queryById(@PathVariable String id) {
        //1、查询处理
        ShippingOrderDetails viewShippingOrderDetailsDto = biz.queryById(id);
        if (viewShippingOrderDetailsDto == null) {
            return null;
        }
        ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = ShippingOrderDetailsMapper.INSTANCE.entity2ViewDto(viewShippingOrderDetailsDto);
        return shippingOrderDetailsViewDto;
    }


    /**
     * 查询发货单详情列表（不分页）
     *
     * @param shippingOrderDetailsQueryDto 查询发货单详情vo
     * @return 发货单详情列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询发货单详情列表")
    public List<ShippingOrderDetailsViewDto> queryList(@RequestBody ShippingOrderDetailsQueryDto shippingOrderDetailsQueryDto) {
        return service.queryList(shippingOrderDetailsQueryDto);
    }


    /**
     * 更新发货单详情
     *
     * @param shippingOrderDetailsViewDto 更新发货单详情vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新发货单详情")
    public Boolean update(@RequestBody ShippingOrderDetailsViewDto shippingOrderDetailsViewDto) {
        return biz.update(ShippingOrderDetailsMapper.INSTANCE.viewDto2Dto(shippingOrderDetailsViewDto));
    }


    /**
     * 到货日期提前一条通知仓储负责人和采购负责人 （定时筛选执行）
     *
     * @author lifuhao
     * @date 2024/11/26 19:31:58
     */
    @PutMapping("/arrivalDateScheduledTasks")
    @Operation(summary = "到货日期提前通知")
    void arrivalDateScheduledTasks(){
        service.arrivalDateScheduledTasks();
    }

    /**
     * 更新发货单详情
     *
     * @param shippingOrderDetailsAddDtoList 更新发货单详情vo
     * @return 更新结果
     */
    @PostMapping("/batchUpdatesupplierQrCode")
    @Operation(summary = "供应商回传供应商二维码")
    public RestResult<String> batchUpdatesupplierQrCode(@RequestBody List<ShippingOrderDetailsAddDto> shippingOrderDetailsAddDtoList) {
        return service.batchUpdatesupplierQrCode(ShippingOrderDetailsMapper.INSTANCE.addDtoList2ModifyDtoList(shippingOrderDetailsAddDtoList));
    }
}
