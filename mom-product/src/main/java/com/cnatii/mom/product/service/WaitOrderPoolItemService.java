package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.WaitOrderPoolItemAddDto;
import com.cnatii.mom.common.product.dto.modify.WaitOrderPoolItemModifyDto;
import com.cnatii.mom.common.product.dto.query.WaitOrderPoolItemQueryDto;
import com.cnatii.mom.common.product.dto.query.WaitOrderPoolQueryDto;
import com.cnatii.mom.common.product.dto.view.WaitOrderPoolItemViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 待排产订单池订单明细表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
public interface WaitOrderPoolItemService {

    Boolean updateItem(WaitOrderPoolItemModifyDto modifyDto);

    /**
     * 查询拆分合并订单的交期列表
     * @param itemQueryDto
     * @return
     */
    List<WaitOrderPoolItemViewDto> querySplitDeliveryTimeList(WaitOrderPoolItemQueryDto itemQueryDto);

    Boolean splitDeliveryTime(List<WaitOrderPoolItemModifyDto> modifyDtoList);

    /**
     * 更新待排产订单SAH
     * @param modifyDto
     * @return
     */
    Boolean updateSah(WaitOrderPoolItemModifyDto modifyDto);
}
