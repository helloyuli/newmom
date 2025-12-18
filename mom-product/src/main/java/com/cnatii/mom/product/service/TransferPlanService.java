package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.TransferPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.TransferPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.TransferPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.TransferPlanViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 转款计划表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
public interface TransferPlanService {

    Boolean update(TransferPlanModifyDto modifyDto);
}
