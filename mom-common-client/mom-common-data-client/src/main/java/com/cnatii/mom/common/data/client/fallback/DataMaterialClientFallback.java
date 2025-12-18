package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataMaterialClient;
import com.cnatii.mom.common.data.dto.add.DataMaterialAddDto;
import com.cnatii.mom.common.data.dto.add.DataSyncEScmMaterialDto;
import com.cnatii.mom.common.data.dto.modify.DataMaterialModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 物料档案
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class DataMaterialClientFallback implements DataMaterialClient {

    @Override
    public void addOrUpdate(List<DataMaterialAddDto> list) {
        throw new RuntimeException();
    }

    @Override
    public Boolean syncEscm(DataSyncEScmMaterialDto param) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public DataMaterialViewDto queryById(String materialId) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<DataMaterialViewDto> queryByCode(List<String> codes) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Map<String, DataMaterialViewDto> queryMapByIds(List<String> ids) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<DataMaterialViewDto> queryList(DataMaterialQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean update(DataMaterialModifyDto modifyDto) {
        throw new RuntimeException("访问接口异常");
    }

}
