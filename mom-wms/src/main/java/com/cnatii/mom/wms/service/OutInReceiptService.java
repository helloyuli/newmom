package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.add.OutInReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutInReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.OutInReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutInReceiptViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * WMS出入库汇总 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-06-12
 */
public interface OutInReceiptService {

    /**
     * 导出出入库汇总数据
     *
     * @param outInReceiptQueryDto 导出出入库汇总数据dto
     * @param response             回答
     * @author lifuhao
     * @date 2024/06/12 20:14:20
     */
    void export(OutInReceiptQueryDto outInReceiptQueryDto, HttpServletResponse response);

    /**
     * 在出入库汇总查询出来
     *
     * @param queryOutInReceiptDto 查询出入库dto
     * @return {@link PageInfo }<{@link OutInReceiptViewDto }>
     * @author lifuhao
     * @date 2024/06/13 11:05:01
     */
    PageInfo<OutInReceiptViewDto> queryOutInReceiptPage(OutInReceiptQueryDto queryOutInReceiptDto);
}
