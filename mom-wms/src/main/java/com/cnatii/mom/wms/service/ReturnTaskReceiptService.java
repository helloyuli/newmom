package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.add.ReturnTaskReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.ReturnTaskReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.ReturnTaskReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.ReturnTaskReceiptViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 退货任务 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
public interface ReturnTaskReceiptService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/29 09:45:58
     */
    Boolean add(ReturnTaskReceiptAddDto addDto);

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/29 10:49:06
     */
    void update(ReturnTaskReceiptModifyDto modifyDto);

    /**
     * 查询返回任务接收页面
     *
     * @param queryReturnTaskReceiptDto 查询返回任务收据数据
     * @return {@link PageInfo }<{@link ReturnTaskReceiptViewDto }>
     * @author lifuhao
     * @date 2024/12/29 15:57:07
     */
    PageInfo<ReturnTaskReceiptViewDto> queryReturnTaskReceiptPage(ReturnTaskReceiptQueryDto queryReturnTaskReceiptDto);

    /**
     * 取消退货任务
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/29 17:14:49
     */
    Boolean cancelReturnTask(ReturnTaskReceiptModifyDto modifyDto);
}
