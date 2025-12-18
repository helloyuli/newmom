package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.wms.dto.query.StockReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.StockReceiptViewDto;
import com.cnatii.mom.wms.entity.StockReceipt;
import com.cnatii.mom.wms.vo.output.StockReceiptGetVo;
import com.cnatii.mom.wms.vo.query.StockReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * WMS库存表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
public interface StockReceiptService {

    /**
     * 库存信息查询 分页
     * @param queryStockReceiptDto
     * @return
     */
    PageInfo<StockReceiptViewDto> queryStockReceiptPage(StockReceiptQueryDto queryStockReceiptDto);

    /**
     * 库存信息导出
     * @param queryVo2Dto
     * @param response
     */
    void export(StockReceiptQueryDto queryVo2Dto, HttpServletResponse response);

    /**
     * 库存信息查询
     *
     * @param queryStockReceiptDto
     * @return
     */
    List<StockReceipt> queryQuantity(StockReceiptQueryDto queryStockReceiptDto);

    /**
     * 调拨库存查询导出
     *
     * @param stockReceiptQueryDto 库存收据查询dto
     * @param response             回答
     * @author lifuhao
     * @date 2024/07/11 08:54:50
     */
    void transferStockExport(StockReceiptQueryDto stockReceiptQueryDto, HttpServletResponse response);

    /**
     * 新增退货任务选择款式查询接口
     *
     * @param queryStockReceiptVo 查询入库单
     * @return {@link List }<{@link StockReceiptGetVo }>
     * @author lifuhao
     * @date 2024/12/27 18:42:28
     */
    PageInfo<ModelViewDto> returnStockList(StockReceiptQueryVo queryStockReceiptVo);
}
