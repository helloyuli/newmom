package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 吊挂产线管理
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Component
public class HangerLineClientFallback implements HangerLineClient {

    @Override
    public List<HangerLineViewDto> queryList(HangerLineQueryDto dto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public HangerLineViewDto queryById(String id) {
        throw new RuntimeException();
    }


}
