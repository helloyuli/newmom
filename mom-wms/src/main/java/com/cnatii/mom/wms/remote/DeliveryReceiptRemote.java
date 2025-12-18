package com.cnatii.mom.wms.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.wms.dto.add.DeliveryReceiptAddDto;
import com.cnatii.mom.common.wms.dto.add.FabricPickingAddDto;
import com.cnatii.mom.common.wms.dto.modify.DeliveryReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingModifyDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingQueryDto;
import com.cnatii.mom.common.wms.dto.view.DeliveryReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailViewDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingViewDto;
import com.cnatii.mom.wms.biz.DeliveryReceiptBiz;
import com.cnatii.mom.wms.biz.FabricPickingBiz;
import com.cnatii.mom.wms.entity.DeliveryReceipt;
import com.cnatii.mom.wms.entity.FabricPicking;
import com.cnatii.mom.wms.mapper.DeliveryReceiptMapper;
import com.cnatii.mom.wms.mapper.FabricPickingMapper;
import com.cnatii.mom.wms.service.DeliveryReceiptService;
import com.cnatii.mom.wms.service.FabricPickingService;
import com.cnatii.mom.wms.vo.output.DeliveryReceiptGetVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
@RequestMapping("/remote/wms_delivery_receipt")
public class DeliveryReceiptRemote {

    @Resource
    private DeliveryReceiptService deliveryReceiptService;

    @Resource
    private DeliveryReceiptBiz deliveryReceiptBiz;

    /**
     * 批量新增收货单
     *
     * @param deliveryReceiptAddDtos
     * @return
     */
    @PostMapping("/batchAdd")
    public Boolean batchAdd(@RequestBody List<DeliveryReceiptAddDto> deliveryReceiptAddDtos) {
        log.info("DeliveryReceiptRemote#batchAdd,请求参数信息为deliveryReceiptAddDtos:{}", JsonUtils.toJsonString(deliveryReceiptAddDtos));

        Boolean flag = deliveryReceiptService.batchAdd(deliveryReceiptAddDtos);

        return flag;
    }

    /**
     * 批量修改收货单
     *
     * @param deliveryReceiptUpdateDtos
     * @return
     */
    @PostMapping("/batchUpdate")
    public Boolean batchUpdate(@RequestBody List<DeliveryReceiptViewDto> deliveryReceiptUpdateDtos) {
        log.info("DeliveryReceiptRemote#batchAdd,请求参数信息为deliveryReceiptAddDtos:{}", JsonUtils.toJsonString(deliveryReceiptUpdateDtos));
        if (CollUtil.isEmpty(deliveryReceiptUpdateDtos)){
            return false;
        }
        List<DeliveryReceipt> deliveryReceipts = DeliveryReceiptMapper.INSTANCE.viewDtoList2EntityList(deliveryReceiptUpdateDtos);
        Boolean flag = deliveryReceiptService.batchUpdate(deliveryReceipts);

        return flag;
    }



    /**
     * 查询WMS收货单主表列表（不分页）
     *
     * @param queryDeliveryReceiptDto
     * @return
     */
    @PostMapping("/queryList")
    public List<DeliveryReceiptViewDto> queryList(@RequestBody DeliveryReceiptQueryDto queryDeliveryReceiptDto) {
        log.info("DeliveryReceiptRemote#queryList,请求参数信息为queryDeliveryReceiptDto:{}", JsonUtils.toJsonString(queryDeliveryReceiptDto));
        List<DeliveryReceipt> deliveryReceipts = deliveryReceiptBiz.queryList(queryDeliveryReceiptDto);

        if (CollUtil.isEmpty(deliveryReceipts)) {
            return null;
        }

        List<DeliveryReceiptViewDto> getVoList = DeliveryReceiptMapper.INSTANCE.entityList2ViewDtoList(deliveryReceipts);
        return getVoList;

    }


}
