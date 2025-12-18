package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.client.PreSampleMaterialManagementClient;
import com.cnatii.mom.common.product.dto.add.PreSampleMaterialManagementAddDto;
import com.cnatii.mom.common.product.dto.modify.PreSampleMaterialManagementModifyDto;
import com.cnatii.mom.common.product.dto.query.PreSampleMaterialManagementQueryDto;
import com.cnatii.mom.common.product.dto.view.PreSampleMaterialManagementViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;


import java.util.List;

/**
 * <p>
 * 封样物料管理
 * </p>
 *
 * @author lfh
 * @since 2025-10-15
 */
@Component
public class PreSampleMaterialManagementClientFallback implements PreSampleMaterialManagementClient {

    @Override
    public List<PreSampleMaterialManagementViewDto> queryList(PreSampleMaterialManagementQueryDto queryDto) {
        throw new RuntimeException();
    }
}
