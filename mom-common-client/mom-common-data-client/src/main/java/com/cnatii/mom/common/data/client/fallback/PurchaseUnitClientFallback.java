package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.PurchaseUnitClient;
import com.cnatii.mom.common.data.dto.add.PurchaseUnitAddDto;
import com.cnatii.mom.common.data.dto.modify.PurchaseUnitModifyDto;
import com.cnatii.mom.common.data.dto.query.PurchaseUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.PurchaseUnitViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;


import java.util.List;

/**
 * <p>
 * 计量单位采购单位关联表
 * </p>
 *
 * @author zyj
 * @since 2025-08-02
 */
@Component
public class PurchaseUnitClientFallback implements PurchaseUnitClient {
    @Override
    public List<PurchaseUnitViewDto> queryList(PurchaseUnitQueryDto queryDto) {
        throw new RuntimeException();
    }
}
