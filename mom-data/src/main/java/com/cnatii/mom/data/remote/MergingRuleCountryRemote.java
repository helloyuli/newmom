package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleCountryViewDto;
import com.cnatii.mom.data.biz.MergingRuleCountryBiz;
import com.cnatii.mom.data.entity.MergingRuleCountry;
import com.cnatii.mom.data.mapper.MergingRuleCountryMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Coke
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/mergingRuleCountry")
@Slf4j
public class MergingRuleCountryRemote {

    private final MergingRuleCountryBiz mergingRuleCountryBiz;

    /**
     * 根据合并规则品牌表主键查询合并规则(品牌国家)表信息
     * @param brandId
     * @return
     */
    @GetMapping(value = "/queryGroupByBrandId/{brandId}")
    public List<DataMergingRuleCountryViewDto> queryGroupByRuleBrandId(@PathVariable("brandId") String brandId) {
        return mergingRuleCountryBiz.queryGroupByRuleBrandId(brandId);
    }

    /**
     * 根据条件查询列表
     *
     * @param queryDto 查询dto
     * @return 返回列表
     */
    @PostMapping("/queryList")
    List<DataMergingRuleCountryViewDto> queryList(@RequestBody DataMergingRuleCountryQueryDto queryDto){
        List<MergingRuleCountry> mergingRuleCountries = mergingRuleCountryBiz.queryList(queryDto);
        if (CollUtil.isEmpty(mergingRuleCountries)){
            return null;
        }

        return MergingRuleCountryMapper.INSTANCE.entityList2ViewDtoList(mergingRuleCountries);

    }

}
