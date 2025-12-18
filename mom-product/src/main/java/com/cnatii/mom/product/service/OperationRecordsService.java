package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.OperationRecordsAddDto;
import com.cnatii.mom.common.product.dto.modify.OperationRecordsModifyDto;
import com.cnatii.mom.common.product.dto.query.OperationRecordsQueryDto;
import com.cnatii.mom.common.product.dto.view.OperationRecordsViewDto;
import com.cnatii.mom.product.entity.OperationRecords;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 采购销售订单操作记录 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
public interface OperationRecordsService {


    /**
     * 创建日志
     *
     * @param procurementOrderId 待采购订单id
     * @param nodeStatus         节点状态
     * @param remark             操作记录
     */
    void createLog(String procurementOrderId, Integer nodeStatus, String remark);

    /**
     * 根据订单信息获取待采购订单操作记录
     * @param queryOperationRecordsDto
     * @return
     */
    PageInfo<OperationRecordsViewDto> queryOperationRecordsPage(OperationRecordsQueryDto queryOperationRecordsDto);
}
