package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.common.data.dto.query.DataCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCountryViewDto;
import com.cnatii.mom.data.biz.CountryBiz;
import com.cnatii.mom.data.entity.Country;
import com.cnatii.mom.data.mapper.CountryMapper;
import com.cnatii.mom.data.service.CountryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 国家 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2023-10-28
 */
@RestController
@RequestMapping("/remote/country")
public class CountryRemote {
    private final CountryService countryService;
    private final CountryBiz countryBiz;

    @Autowired
    public CountryRemote(CountryService countryService, CountryBiz countryBiz) {
        this.countryService = countryService;
        this.countryBiz = countryBiz;
    }

    /**
     * 同步SAP数据
     *
     * @return 新增结果
     */
    @PostMapping("/syncSap")
    public Boolean syncSap() {
        return countryService.syncSap();
    }


    /**
     * 根据id查询国家
     * @param id
     * @return
     */
    @GetMapping("/queryById/{id}")
    DataCountryViewDto queryById(@PathVariable String id){
        Country country = countryBiz.queryById(id);
        if (ObjectUtil.isEmpty(country)){
            return null;
        }
        return CountryMapper.INSTANCE.entity2ViewDto(country);
    }

    /**
     * 根据条件查询国家
     * @param queryDto
     * @return
     */
    @PostMapping("/queryList")
    List<DataCountryViewDto> queryList(@RequestBody DataCountryQueryDto queryDto){
        List<Country> countries = countryBiz.queryList(queryDto);
        if (CollUtil.isEmpty(countries)){
            return null;
        }

        return CountryMapper.INSTANCE.entityList2ViewDtoList(countries);
    }

}
