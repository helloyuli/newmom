package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.wms.dto.add.OutReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.OutReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.StockDetailsReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.StockReceiptViewDto;
import com.cnatii.mom.wms.entity.OutReceipt;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * WMS出库单 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
public interface OutReceiptService {


    /**
     * 确认出库
     * @param modifyDto
     * @return
     */
    Boolean outBound(OutReceiptModifyDto modifyDto);

    /**
     * 出库信息导出
     * @param queryVo2Dto
     * @param response
     */
    void export(OutReceiptQueryDto queryVo2Dto, HttpServletResponse response);

    /**
     * 查询出收据页面
     *
     * @param queryOutReceiptDto 查询出收据dto
     * @return {@link PageInfo }<{@link OutReceiptViewDto }>
     * @author lifuhao
     * @date 2024/06/18 19:47:21
     */
    PageInfo<OutReceiptViewDto> queryOutReceiptPage(OutReceiptQueryDto queryOutReceiptDto);


    /**
     * 查询库存页面
     *
     * @param queryOutReceiptDto 查询出收据dto
     * @return {@link PageInfo }<{@link OutReceiptViewDto }>
     * @author lifuhao
     * @date 2024/06/18 20:07:51
     */
    PageInfo<StockDetailsReceiptViewDto> queryStockPage(OutReceiptQueryDto queryOutReceiptDto);

    /**
     * 修改
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/06/18 20:58:51
     */
    Boolean update(OutReceiptModifyDto modifyDto);

    /**
     * 取消出库
     *
     * @param id 身份证件
     * @return boolean
     * @author lifuhao
     * @date 2024/06/19 15:52:21
     */
    boolean cancelOutBound(String id);

    /**
     * 按id查询
     *
     * @param id 身份证件
     * @return {@link OutReceipt }
     * @author lifuhao
     * @date 2024/06/28 11:14:09
     */
    OutReceiptViewDto queryById(String id);

    /**
     * 扫描查询库存
     *
     * @param queryOutReceiptDto 查询出收据数据
     * @return {@link List }<{@link OutReceipt }>
     * @author lifuhao
     * @date 2024/07/25 16:06:23
     */
    List<StockDetailsReceiptViewDto> scanQueryStock(OutReceiptQueryDto queryOutReceiptDto);

    /**
     * 手持确认出库
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/07/26 13:49:57
     */
    Boolean handConfirmOutBound(OutReceiptModifyDto modifyDto);

    /**
     * 出入库计划任务
     *
     * @author lifuhao
     * @date 2024/07/29 21:51:12
     */
    void outReceiptScheduledTasks();

    /**
     * 二次校验接口
     *
     * @param modifyDto 修改数据
     * @return {@link String }
     * @author lifuhao
     * @date 2024/08/30 17:31:52
     */
    String secondaryOutBound(OutReceiptModifyDto modifyDto);
}
