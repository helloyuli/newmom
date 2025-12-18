package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataMergingRuleCountryClientFallback;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleCountryViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 合并规则(品牌国家)表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-11-02
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/mergingRuleCountry", contextId = "DataMergingRuleCountryClient", fallback = DataMergingRuleCountryClientFallback.class)
public interface DataMergingRuleCountryClient {

    /**
     * 根据条件查询列表
     *
     * @param queryDto 查询dto
     * @return 返回列表
     */
    @PostMapping("/queryList")
    List<DataMergingRuleCountryViewDto> queryList(@RequestBody DataMergingRuleCountryQueryDto queryDto);

    /**
     * 根据合并规则品牌表主键查询合并规则(品牌国家)表信息
     *
     * @param brandId
     * @return
     */
    @GetMapping(value = "/queryGroupByBrandId/{brandId}")
    List<DataMergingRuleCountryViewDto> queryGroupByRuleBrandId(@PathVariable(value = "brandId") String brandId);

}
