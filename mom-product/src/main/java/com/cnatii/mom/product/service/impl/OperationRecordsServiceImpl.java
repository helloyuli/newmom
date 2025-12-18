package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.enums.product.RecordsStatusEnum;
import com.cnatii.mom.common.enums.product.RequestStatusEnum;
import com.cnatii.mom.common.product.dto.add.OperationRecordsAddDto;
import com.cnatii.mom.common.product.dto.query.OperationRecordsQueryDto;
import com.cnatii.mom.common.product.dto.query.ProcurementOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.OperationRecordsViewDto;
import com.cnatii.mom.product.biz.OperationRecordsBiz;
import com.cnatii.mom.product.biz.ProcurementOrderBiz;
import com.cnatii.mom.product.entity.OperationRecords;
import com.cnatii.mom.product.entity.ProcurementOrder;
import com.cnatii.mom.product.service.OperationRecordsService;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 采购销售订单操作记录 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Service
public class OperationRecordsServiceImpl implements OperationRecordsService {

    private final OperationRecordsBiz biz;

    private final ProcurementOrderBiz procurementOrderBiz;

    public OperationRecordsServiceImpl(OperationRecordsBiz biz, ProcurementOrderBiz procurementOrderBiz) {
        this.biz = biz;
        this.procurementOrderBiz = procurementOrderBiz;
    }

    /**
     * 创建日志
     *
     * @param procurementOrderId 待采购订单id
     * @param nodeStatus         节点状态
     * @param remark             操作记录
     */
    @Override
    public void createLog(String procurementOrderId, Integer nodeStatus, String remark) {
        OperationRecordsAddDto addDto = new OperationRecordsAddDto();
        addDto.setProcurementOrderId(procurementOrderId);
        addDto.setNodeStatus(nodeStatus);
        addDto.setRemark(remark);

        biz.add(addDto);
    }

    /**
     * 根据订单信息获取待采购订单操作记录
     * @param queryOperationRecordsDto
     * @return
     */
    @Override
    public PageInfo<OperationRecordsViewDto> queryOperationRecordsPage(OperationRecordsQueryDto queryOperationRecordsDto) {
        if (CollUtil.isEmpty(queryOperationRecordsDto.getProcurementOrderIdList())){
            return null;
        }
        List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(queryOperationRecordsDto.getProcurementOrderIdList()).build());
        Map<String, ProcurementOrder> procurementOrderMap = new HashMap<>();
        if (CollUtil.isNotEmpty(procurementOrders)){
            procurementOrderMap = procurementOrders.stream().collect(Collectors.toMap(ProcurementOrder::getId, Function.identity()));
        }

        PageInfo<OperationRecordsViewDto> operationRecordsViewDtoPageInfo = biz.queryOperationRecordsPage(queryOperationRecordsDto);

        if (operationRecordsViewDtoPageInfo == null){
            return null;
        }

        Map<String, ProcurementOrder> finalProcurementOrderMap = procurementOrderMap;
        operationRecordsViewDtoPageInfo.getList().forEach(operationRecordsViewDto -> {
            if (finalProcurementOrderMap.containsKey(operationRecordsViewDto.getProcurementOrderId())){
                ProcurementOrder procurementOrder = finalProcurementOrderMap.get(operationRecordsViewDto.getProcurementOrderId());
                operationRecordsViewDto.setModelCode(procurementOrder.getModelCode());
            }
            operationRecordsViewDto.setApprovalStatusName(RequestStatusEnum.getNameByCode(operationRecordsViewDto.getApprovalStatus()));
            operationRecordsViewDto.setNodeStatusName(RecordsStatusEnum.getNameByCode(operationRecordsViewDto.getNodeStatus()));
        });

        return operationRecordsViewDtoPageInfo;
    }
}
