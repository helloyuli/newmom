package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataMergingRuleCountryClient;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleCountryViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 合并规则(品牌国家)表
 * </p>
 *
 * @author hcy
 * @since 2023-11-02
 */
@Component
public class DataMergingRuleCountryClientFallback implements DataMergingRuleCountryClient {

    @Override
    public List<DataMergingRuleCountryViewDto> queryList(DataMergingRuleCountryQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<DataMergingRuleCountryViewDto> queryGroupByRuleBrandId(String brandId) {
        throw new RuntimeException("访问接口异常");
    }
}
