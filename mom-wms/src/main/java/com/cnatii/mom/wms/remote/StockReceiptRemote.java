package com.cnatii.mom.wms.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.wms.dto.add.DeliveryReceiptAddDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.StockReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.DeliveryReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.StockReceiptViewDto;
import com.cnatii.mom.wms.biz.DeliveryReceiptBiz;
import com.cnatii.mom.wms.biz.StockReceiptBiz;
import com.cnatii.mom.wms.entity.DeliveryReceipt;
import com.cnatii.mom.wms.entity.StockReceipt;
import com.cnatii.mom.wms.mapper.DeliveryReceiptMapper;
import com.cnatii.mom.wms.mapper.StockReceiptMapper;
import com.cnatii.mom.wms.service.DeliveryReceiptService;
import com.cnatii.mom.wms.service.StockReceiptService;
import com.cnatii.mom.wms.vo.output.StockReceiptGetVo;
import com.cnatii.mom.wms.vo.query.StockReceiptQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName DeliveryReceiptRemote
 * @Description
 * @Author lfh
 * @Date 2024-06-04 10:33
 * @Version 1.0
 */
@Slf4j
@RestController
@RequestMapping("/remote/wms_stock_receipt")
public class StockReceiptRemote {

    @Resource
    private StockReceiptService service;

    @Resource
    private StockReceiptBiz biz;

    /**
     * 查询WMS库存表列表（不分页）
     *
     * @param queryStockReceiptDto 查询WMS库存表vo
     * @return WMS库存表列表
     */
    @PostMapping("/queryQuantity")
    @Operation(summary = "根据条件查询WMS库存表列表")
    public List<StockReceiptViewDto> queryQuantity(@RequestBody @Valid StockReceiptQueryDto queryStockReceiptDto) {
        //2、查询处理
        List<StockReceipt> viewDtoList = service.queryQuantity(queryStockReceiptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return new ArrayList<>();
        }
        List<StockReceiptViewDto> getVoList = StockReceiptMapper.INSTANCE.entityList2ViewDtoList(viewDtoList);
        return getVoList;
    }


    /**
     * 查询WMS库存表列表（不分页）
     *
     * @param queryStockReceiptDto 查询WMS库存表vo
     * @return WMS库存表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询WMS库存表列表")
    public List<StockReceiptViewDto> queryList(@RequestBody @Valid StockReceiptQueryDto queryStockReceiptDto) {
        //2、查询处理
        List<StockReceipt> viewDtoList = biz.queryList(queryStockReceiptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return new ArrayList<>();
        }
        List<StockReceiptViewDto> getVoList = StockReceiptMapper.INSTANCE.entityList2ViewDtoList(viewDtoList);
        return getVoList;
    }


}
