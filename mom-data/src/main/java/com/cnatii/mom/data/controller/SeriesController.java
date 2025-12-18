package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataSeriesAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSeriesModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSeriesQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSeriesViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.SeriesMapper;
import com.cnatii.mom.data.service.SeriesService;
import com.cnatii.mom.data.vo.input.SeriesPostVo;
import com.cnatii.mom.data.vo.input.SeriesPutVo;
import com.cnatii.mom.data.vo.output.CommonSelectVo;
import com.cnatii.mom.data.vo.output.SeriesGetVo;
import com.cnatii.mom.data.vo.query.SeriesQueryVo;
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
 * 系列表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/series")
@Tag(name = "系列表")
public class SeriesController {


    private final SeriesService service;

    @Autowired(required = false)
    public SeriesController(SeriesService service) {
        this.service = service;
    }


    /**
     * 生成系列表
     *
     * @param postSeriesVo 生成系列表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增系列表")
    public RestResult<String> add(@RequestBody @Valid SeriesPostVo postSeriesVo) {
        log.info("SeriesController#add,请求参数信息为postSeriesVo:{}", JsonUtils.toJsonString(postSeriesVo));

        // 1、新增处理
        DataSeriesAddDto addDto = SeriesMapper.INSTANCE.postVo2Dto(postSeriesVo);
        addDto.setSource(Source.INSERT.getCode());
//        DpsUser user=SecurityUtils.getUser();
//        log.info("SeriesController#add,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());
//
//        addDto.setTenantId(user.getTenantId());
//        addDto.setCreator(user.getAccountId());
//        addDto.setUpdater(user.getAccountId());

        Boolean addFlg = service.insertSeries(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新系列表
     *
     * @param putSeriesVo 更新系列表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新系列表")
    public RestResult<String> update(@RequestBody @Valid SeriesPutVo putSeriesVo) {
        log.info("SeriesController#update,请求参数信息为putSeriesVo:{}", JsonUtils.toJsonString(putSeriesVo));

        // 1、更新处理
        DataSeriesModifyDto modifyDto = SeriesMapper.INSTANCE.putVo2Dto(putSeriesVo);

//        DpsUser user=SecurityUtils.getUser();
//        modifyDto.setTenantId(user.getTenantId());
//        modifyDto.setUpdater(user.getAccountId());
//        log.info("SeriesController#update,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean updateFlg = service.updateSeries(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除系列表
     *
     * @param id 系列表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除系列表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("SeriesController#delete,请求参数信息为id:{}", id);

//        DpsUser user=SecurityUtils.getUser();
//        log.info("SeriesController#delete,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = service.deleteSeries(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询系列表列表
     *
     * @param querySeriesVo 查询系列表vo
     * @return 系列表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询系列表列表")
    public RestResult<List<SeriesGetVo>> queryPage(@RequestBody @Valid SeriesQueryVo querySeriesVo) {
        log.info("SeriesController#queryPage,请求参数信息为querySeriesVo:{}", JsonUtils.toJsonString(querySeriesVo));

        //1、信息转换处理
        DataSeriesQueryDto querySeriesDto = SeriesMapper.INSTANCE.queryVo2Dto(querySeriesVo);
        querySeriesDto.setSortColumn("+sort");

        //3、查询处理
        PageInfo<DataSeriesViewDto> pageInfo = service.querySeriesPage(querySeriesDto);

        List<SeriesGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SeriesMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询系列表列表（不分页）
     *
     * @param querySeriesVo 查询系列表vo
     * @return 系列表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询系列表列表")
    public RestResult<List<SeriesGetVo>> queryList(@RequestBody @Valid SeriesQueryVo querySeriesVo) {
        log.info("SeriesController#queryList,请求参数信息为querySeriesVo:{}", JsonUtils.toJsonString(querySeriesVo));

        //1、信息转换处理
        DataSeriesQueryDto querySeriesDto = SeriesMapper.INSTANCE.queryVo2Dto(querySeriesVo);
        querySeriesDto.setSortColumn("+sort");

        //3、查询处理
        List<DataSeriesViewDto> dataSeriesViewDtoList = service.querySeriesList(querySeriesDto);

        if (CollUtil.isEmpty(dataSeriesViewDtoList)) {
            return RestResult.success(null);
        }
        List<SeriesGetVo> getVoList = SeriesMapper.INSTANCE.viewDtoList2Vo(dataSeriesViewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询系列表详情
     *
     * @param id 系列表ID
     * @return 系列表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据系列表ID查询系列表详情")
    public RestResult<SeriesGetVo> queryById(@PathVariable String id) {
        log.info("SeriesController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        DataSeriesViewDto dataSeriesViewDto = service.querySeriesById(id);
        if (dataSeriesViewDto == null) {
            return RestResult.success(null);
        }

        SeriesGetVo getSeriesVo = SeriesMapper.INSTANCE.viewDto2Vo(dataSeriesViewDto);
        return RestResult.success(getSeriesVo);
    }

    /**
     * 主题下拉框接口
     *
     * @return {@link RestResult}<{@link CommonSelectVo}>
     */
    @PostMapping("/commonSelect/queryList")
    @Operation(summary = "系列下拉框接口")
    public RestResult<List<CommonSelectVo>> querySelectList(@RequestBody @Valid SeriesQueryVo querySeriesVo) {
        DataSeriesQueryDto dataSeriesQueryDto = SeriesMapper.INSTANCE.queryVo2Dto(querySeriesVo);
        dataSeriesQueryDto.setSortColumn("+sort");
        List<DataSeriesViewDto> dataSeriesViewDtoList = service.querySeriesList(dataSeriesQueryDto);
        List<CommonSelectVo> returnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(dataSeriesViewDtoList)) {
            for (DataSeriesViewDto viewDto : dataSeriesViewDtoList) {
                CommonSelectVo tmpVo = new CommonSelectVo();
                tmpVo.setCode(viewDto.getId());
                tmpVo.setName(viewDto.getName());
                returnList.add(tmpVo);
            }
        }
        return RestResult.success(returnList);
    }
}
