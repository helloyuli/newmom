package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.add.OutReceiptDetailAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutReceiptDetailModifyDto;
import com.cnatii.mom.common.wms.dto.query.OutReceiptDetailQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutReceiptDetailViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 出库单明细 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-06-21
 */
public interface OutReceiptDetailService {

    /**
     * 查询出入库明细页
     *
     * @param queryOutReceiptDetailDto 查询出收据明细dto
     * @return {@link PageInfo }<{@link OutReceiptDetailViewDto }>
     * @author lifuhao
     * @date 2024/08/02 19:14:31
     */
    PageInfo<OutReceiptDetailViewDto> queryOutReceiptDetailPage(OutReceiptDetailQueryDto queryOutReceiptDetailDto);
}
