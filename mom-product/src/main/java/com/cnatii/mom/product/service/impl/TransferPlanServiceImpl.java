package com.cnatii.mom.product.service.impl;

import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.dto.modify.TransferPlanModifyDto;
import com.cnatii.mom.product.biz.TransferPlanBiz;
import com.cnatii.mom.product.entity.TransferPlan;
import com.cnatii.mom.product.service.TransferPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 转款计划表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
@Service
@RequiredArgsConstructor
public class TransferPlanServiceImpl implements TransferPlanService {

    private final TransferPlanBiz transferPlanBiz;

    @Override
    public Boolean update(TransferPlanModifyDto modifyDto) {

        //校验上线状态
        TransferPlan transferPlan = transferPlanBiz.queryById(modifyDto.getId());
        if (transferPlan.getStartLineStatus()){
            throw new ServiceException("已上线不可更新数据");
        }

        return transferPlanBiz.update(modifyDto);
    }
}
