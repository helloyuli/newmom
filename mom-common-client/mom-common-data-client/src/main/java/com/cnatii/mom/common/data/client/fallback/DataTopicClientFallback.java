package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataTopicClient;
import com.cnatii.mom.common.data.dto.add.DataTopicAddDto;
import com.cnatii.mom.common.data.dto.query.DataTopicQueryDto;
import com.cnatii.mom.common.data.dto.view.DataTopicViewDto;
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
public class DataTopicClientFallback implements DataTopicClient {

    @Override
    public String add(DataTopicAddDto addDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public DataTopicViewDto queryById(String topicId) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public DataTopicViewDto queryByModel(DataTopicQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DataTopicViewDto }>
     */
    @Override
    public List<DataTopicViewDto> queryList(DataTopicQueryDto queryDto) {
        throw new RuntimeException();
    }
}
