package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.crop.client.InstructSpreaderDetailClient;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 拉布详情
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */
@Component
public class InstructSpreaderDetailClientFallback implements InstructSpreaderDetailClient {

    @Override
    public List<InstructSpreaderDetailViewDto> queryList(InstructSpreaderDetailQueryDto build) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean updateReportStatus(List<String> spreaderDetailIdList) {
        throw new RuntimeException("访问接口异常");
    }
}
