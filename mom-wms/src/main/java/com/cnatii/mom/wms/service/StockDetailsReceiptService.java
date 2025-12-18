package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.add.StockDetailsReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.StockDetailsReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.StockDetailsReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.StockDetailsReceiptViewDto;
import com.cnatii.mom.wms.entity.StockDetailsReceipt;
import com.cnatii.mom.wms.vo.query.StockDetailsReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 库存详情表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-07-24
 */
public interface StockDetailsReceiptService {

    /**
     * 查询库存明细页面
     *
     * @param queryStockDetailsReceiptDto 查询库存明细收货数据
     * @return {@link PageInfo }<{@link StockDetailsReceiptViewDto }>
     * @author lifuhao
     * @date 2024/07/25 08:52:31
     */
    PageInfo<StockDetailsReceiptViewDto> queryStockDetailsReceiptPage(StockDetailsReceiptQueryDto queryStockDetailsReceiptDto);

    List<StockDetailsReceiptViewDto> queryList(StockDetailsReceiptQueryDto queryStockDetailsReceiptDto);

    /**
     * 退货查询库存明细库存信息
     *
     * @param queryStockDetailsReceiptDto 退货查询库存明细库存信息
     * @return {@link PageInfo }<{@link StockDetailsReceiptViewDto }>
     * @author lifuhao
     * @date 2024/12/27 19:05:56
     */
    PageInfo<StockDetailsReceiptViewDto> returnQueryStockDetailsReceiptPage(StockDetailsReceiptQueryDto queryStockDetailsReceiptDto);
}
