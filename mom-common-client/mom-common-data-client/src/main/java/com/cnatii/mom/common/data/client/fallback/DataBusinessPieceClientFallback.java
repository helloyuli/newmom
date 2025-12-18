package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataBusinessPieceClient;
import com.cnatii.mom.common.data.dto.add.DataBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.query.DataBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBusinessPieceViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 业务板块库
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Component
public class DataBusinessPieceClientFallback implements DataBusinessPieceClient {

    @Override
    public String add(DataBusinessPieceAddDto addDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public DataBusinessPieceViewDto queryByModel(DataBusinessPieceQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public DataBusinessPieceViewDto queryById(String id) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 查询业务系列列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DataBusinessPieceViewDto }>
     */
    @Override
    public List<DataBusinessPieceViewDto> queryList(DataBusinessPieceQueryDto queryDto) {
        throw new RuntimeException();
    }
}
