package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataCountryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataCountryModifyDto;
import com.cnatii.mom.common.data.dto.query.DataCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCountryViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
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
@RequestMapping("/country")
@Tag(name = "国家")
public class CountryController {

    private final CountryBiz biz;

    private final CountryService service;

    @Autowired(required = false)
    public CountryController(CountryBiz biz, CountryService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 同步SAP国家数据
     *
     * @return 新增结果
     */
    @PostMapping("/syncSap")
    @Operation(summary = "同步SAP国家数据")
    public RestResult<String> sync() {
        return service.syncSap() ? RestResult.success("同步成功") : RestResult.fail("同步失败");
    }


    /**
     * 生成国家
     *
     * @param postCountryVo 生成国家vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增国家")
    public RestResult<String> add(@RequestBody @Valid CountryPostVo postCountryVo) {
        log.info("CountryController#add,请求参数信息为postCountryVo:{}", JsonUtils.toJsonString(postCountryVo));

        // 1、新增处理
        DataCountryAddDto addDto = CountryMapper.INSTANCE.postVo2Dto(postCountryVo);
        addDto.setSource(Source.INSERT.getCode());
//        DpsUser user=SecurityUtils.getUser();
//        log.info("CountryController#add,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = service.createCountry(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新国家
     *
     * @param putCountryVo 更新国家vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新国家")
    public RestResult<String> update(@RequestBody @Valid CountryPutVo putCountryVo) {
        log.info("CountryController#update,请求参数信息为putCountryVo:{}", JsonUtils.toJsonString(putCountryVo));

        // 1、更新处理
        DataCountryModifyDto modifyDto = CountryMapper.INSTANCE.putVo2Dto(putCountryVo);

//        DpsUser user=SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("CountryController#update,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean updateFlg = service.modifyCountry(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除国家
     *
     * @param id 国家Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除国家")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("CountryController#delete,请求参数信息为id:{}", id);

//        DpsUser user=SecurityUtils.getUser();
//        log.info("CountryController#delete,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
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
        //2、校验租户
//        DpsUser user=SecurityUtils.getUser();
//        if(user!=null){
//        queryCountryDto.setTenantId(user.getTenantId());
//        }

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
        //2、校验租户
//        DpsUser user=SecurityUtils.getUser();
//        if(user!=null){
//        queryCountryDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        List<DataCountryViewDto> viewDtoList = service.queryList(queryCountryDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<CountryGetVo> getVoList = CountryMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询国家详情
     *
     * @param id 国家ID
     * @return 国家信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据国家ID查询国家详情")
    public RestResult<CountryGetVo> queryById(@PathVariable String id) {
        log.info("CountryController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        Country viewCountryDto = biz.queryById(id);
        if (viewCountryDto == null) {
            return RestResult.success(null);
        }

        CountryGetVo getCountryVo = CountryMapper.INSTANCE.entity2Vo(viewCountryDto);
        return RestResult.success(getCountryVo);
    }

}
