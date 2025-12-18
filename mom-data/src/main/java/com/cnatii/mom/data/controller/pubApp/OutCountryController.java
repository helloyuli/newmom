package com.cnatii.mom.data.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataCountryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataCountryModifyDto;
import com.cnatii.mom.common.data.dto.query.DataCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCountryViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.data.biz.CountryBiz;
import com.cnatii.mom.data.entity.Country;
import com.cnatii.mom.data.mapper.CountryMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.CountryService;
import com.cnatii.mom.data.vo.input.CountryPostVo;
import com.cnatii.mom.data.vo.input.CountryPutVo;
import com.cnatii.mom.data.vo.output.CountryGetVo;
import com.cnatii.mom.data.vo.query.CountryQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 国家 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE +"/country")
@Tag(name = "APP-国家")
public class OutCountryController {

    private final CountryBiz biz;

    private final CountryService service;

    @Autowired(required = false)
    public OutCountryController(CountryBiz biz, CountryService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 分页查询国家列表
     *
     * @param queryCountryVo 查询国家vo
     * @return 国家列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询国家列表")
    public RestResult<List<CountryGetVo>> queryPage(@RequestBody @Valid CountryQueryVo queryCountryVo) {
        log.info("CountryController#queryPage,请求参数信息为queryCountryVo:{}", JsonUtils.toJsonString(queryCountryVo));

        //1、信息转换处理
        DataCountryQueryDto queryCountryDto = CountryMapper.INSTANCE.queryVo2Dto(queryCountryVo);
        queryCountryDto.setSortColumn("+sort");

        //3、查询处理
        PageInfo<DataCountryViewDto> pageInfo = service.queryPage(queryCountryDto);

        List<CountryGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = CountryMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询国家列表（不分页）
     *
     * @param queryCountryVo 查询国家vo
     * @return 国家列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询国家列表")
    public RestResult<List<CountryGetVo>> queryList(@RequestBody @Valid CountryQueryVo queryCountryVo) {
        log.info("CountryController#queryList,请求参数信息为queryCountryVo:{}", JsonUtils.toJsonString(queryCountryVo));

        //1、信息转换处理
        DataCountryQueryDto queryCountryDto = CountryMapper.INSTANCE.queryVo2Dto(queryCountryVo);
        queryCountryDto.setSortColumn("+sort");
        //3、查询处理
        List<DataCountryViewDto> viewDtoList = service.queryList(queryCountryDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<CountryGetVo> getVoList = CountryMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

}
