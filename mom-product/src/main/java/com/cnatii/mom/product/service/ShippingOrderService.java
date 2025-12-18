package com.cnatii.mom.product.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.ShippingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderViewDto;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 发货单主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
public interface ShippingOrderService {

    /**
     * 批量导入
     * @param file
     * @return
     */
    RestResult<String> importExcel(MultipartFile file);


    /**
     * 生成发货信息
     *
     * @param shippingOrderDetailsAddDtos
     * @return
     */
    RestResult<String> addShippingOrder(List<ShippingOrderDetailsAddDto> shippingOrderDetailsAddDtos);

    /**
     * 批量导出
     * @param shippingOrderQueryDto
     * @param response
     */
    void export(ShippingOrderQueryDto shippingOrderQueryDto, HttpServletResponse response);

    /**
     * 查询采购发货信息 分页
     * @param queryShippingOrderDto
     * @return
     */
    PageInfo<ShippingOrderViewDto> queryShippingOrderPage(ShippingOrderQueryDto queryShippingOrderDto);

    /**
     * 按id查询
     *
     * @param id 身份证件
     * @return {@link ShippingOrderViewDto }
     * @author lifuhao
     * @date 2024/05/28 10:43:53
     */
    ShippingOrderViewDto queryById(String id);

    /**
     * 导入excel提示
     *
     * @param file 文件
     * @return {@link RestResult }<{@link ? }>
     * @author lifuhao
     * @date 2024/08/05 14:42:26
     */
    RestResult<ObjectNode> importExcelPrompt(MultipartFile file);

    /**
     * 根据条件自动匹配导入生成发货信息
     *
     * @param file 文件
     * @return {@link RestResult }<{@link ObjectNode }>
     * @author lifuhao
     * @date 2024/11/13 09:59:27
     */
    RestResult<String> autoImportExcelPrompt(MultipartFile file);
}
