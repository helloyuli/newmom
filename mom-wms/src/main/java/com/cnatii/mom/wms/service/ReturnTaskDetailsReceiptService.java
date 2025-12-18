package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.add.ReturnTaskDetailsReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.ReturnTaskDetailsReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.ReturnTaskDetailsReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.ReturnTaskDetailsReceiptViewDto;
import com.cnatii.mom.wms.vo.input.ReturnTaskDetailsReceiptPutVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 退货任务明细(退货单) 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
public interface ReturnTaskDetailsReceiptService {

    /**
     * 查询返回任务详细信息接收页面
     *
     * @param queryReturnTaskDetailsReceiptDto 查询返回任务详细信息收货数据
     * @return {@link PageInfo }<{@link ReturnTaskDetailsReceiptViewDto }>
     * @author lifuhao
     * @date 2024/12/29 13:55:43
     */
    PageInfo<ReturnTaskDetailsReceiptViewDto> queryReturnTaskDetailsReceiptPage(ReturnTaskDetailsReceiptQueryDto queryReturnTaskDetailsReceiptDto);

    /**
     * 查询列表
     *
     * @param queryReturnTaskDetailsReceiptDto 查询返回任务详细信息收货数据
     * @return {@link List }<{@link ReturnTaskDetailsReceiptViewDto }>
     * @author lifuhao
     * @date 2024/12/30 13:50:15
     */
    List<ReturnTaskDetailsReceiptViewDto> queryList(ReturnTaskDetailsReceiptQueryDto queryReturnTaskDetailsReceiptDto);

    /**
     * 确认退货
     *
     * @param putVo 把vo
     * @return boolean
     * @author lifuhao
     * @date 2024/12/30 16:14:07
     */
    Boolean confirmReturn(ReturnTaskDetailsReceiptPutVo putVo);
}
