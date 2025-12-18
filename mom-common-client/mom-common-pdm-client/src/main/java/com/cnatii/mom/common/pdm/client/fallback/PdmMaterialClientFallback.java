package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.PdmMaterialClient;
import com.cnatii.mom.common.pdm.dto.query.MaterialQueryDto;
import com.cnatii.mom.common.pdm.dto.view.MaterialViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * pdm物料档案
 * </p>
 *
 * @author hcy
 * @since 2024-07-09
 */
@Component
public class PdmMaterialClientFallback implements PdmMaterialClient {


    @Override
    public List<MaterialViewDto> queryList(MaterialQueryDto queryDto) {
        throw new RuntimeException();
    }
}
