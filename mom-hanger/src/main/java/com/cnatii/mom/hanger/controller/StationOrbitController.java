package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.StationOrbitAddDto;
import com.cnatii.mom.common.hanger.dto.modify.StationOrbitModifyDto;
import com.cnatii.mom.common.hanger.dto.query.StationOrbitQueryDto;
import com.cnatii.mom.common.hanger.dto.view.StationOrbitViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.hanger.biz.StationOrbitBiz;
import com.cnatii.mom.hanger.entity.StationOrbit;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.StationOrbitMapper;
import com.cnatii.mom.hanger.vo.input.StationOrbitPostVo;
import com.cnatii.mom.hanger.vo.input.StationOrbitPutVo;
import com.cnatii.mom.hanger.vo.output.StationOrbitGetVo;
import com.cnatii.mom.hanger.vo.query.StationOrbitQueryVo;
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
 * 吊挂站位轨道配置 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2023-12-12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/station-orbit")
@Tag(name = "吊挂站位轨道配置")
public class StationOrbitController {

    private final StationOrbitBiz biz;

    @Autowired(required = false)
    public StationOrbitController(StationOrbitBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成吊挂站位轨道配置
     *
     * @param postStationOrbitVo 生成吊挂站位轨道配置vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增吊挂站位轨道配置")
    public RestResult<String> add(@RequestBody @Valid StationOrbitPostVo postStationOrbitVo) {
        log.info("StationOrbitController#add,请求参数信息为postStationOrbitVo:{}", JsonUtils.toJsonString(postStationOrbitVo));

        // 1、新增处理
        StationOrbitAddDto addDto = StationOrbitMapper.INSTANCE.postVo2Dto(postStationOrbitVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新吊挂站位轨道配置
     *
     * @param putStationOrbitVo 更新吊挂站位轨道配置vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新吊挂站位轨道配置")
    public RestResult<String> update(@RequestBody @Valid StationOrbitPutVo putStationOrbitVo) {
        log.info("StationOrbitController#update,请求参数信息为putStationOrbitVo:{}", JsonUtils.toJsonString(putStationOrbitVo));

        // 1、更新处理
        StationOrbitModifyDto modifyDto = StationOrbitMapper.INSTANCE.putVo2Dto(putStationOrbitVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除吊挂站位轨道配置
     *
     * @param id 吊挂站位轨道配置Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除吊挂站位轨道配置")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("StationOrbitController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询吊挂站位轨道配置列表
     *
     * @param queryStationOrbitVo 查询吊挂站位轨道配置vo
     * @return 吊挂站位轨道配置列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询吊挂站位轨道配置列表")
    public RestResult<List<StationOrbitGetVo>> queryPage(@RequestBody @Valid StationOrbitQueryVo queryStationOrbitVo) {
        log.info("StationOrbitController#queryPage,请求参数信息为queryStationOrbitVo:{}", JsonUtils.toJsonString(queryStationOrbitVo));

        //1、信息转换处理
        StationOrbitQueryDto queryStationOrbitDto = StationOrbitMapper.INSTANCE.queryVo2Dto(queryStationOrbitVo);

        //2、查询处理
        PageInfo<StationOrbitViewDto> pageInfo = biz.queryStationOrbitPage(queryStationOrbitDto);

        List<StationOrbitGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = StationOrbitMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询吊挂站位轨道配置列表（不分页）
     *
     * @param queryStationOrbitVo 查询吊挂站位轨道配置vo
     * @return 吊挂站位轨道配置列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询吊挂站位轨道配置列表")
    public RestResult<List<StationOrbitGetVo>> queryList(@RequestBody @Valid StationOrbitQueryVo queryStationOrbitVo) {
        log.info("StationOrbitController#queryList,请求参数信息为queryStationOrbitVo:{}", JsonUtils.toJsonString(queryStationOrbitVo));

        //1、信息转换处理
        StationOrbitQueryDto queryStationOrbitDto = StationOrbitMapper.INSTANCE.queryVo2Dto(queryStationOrbitVo);

        //2、查询处理
        List<StationOrbit> viewDtoList = biz.queryList(queryStationOrbitDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<StationOrbitGetVo> getVoList = StationOrbitMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询吊挂站位轨道配置详情
     *
     * @param id 吊挂站位轨道配置ID
     * @return 吊挂站位轨道配置信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据吊挂站位轨道配置ID查询吊挂站位轨道配置详情")
    public RestResult<StationOrbitGetVo> queryById(@PathVariable String id) {
        log.info("StationOrbitController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        StationOrbit viewStationOrbitDto = biz.queryById(id);
        if (viewStationOrbitDto == null) {
            return RestResult.success(null);
        }

        StationOrbitGetVo getStationOrbitVo = StationOrbitMapper.INSTANCE.entity2Vo(viewStationOrbitDto);
        return RestResult.success(getStationOrbitVo);
    }

}
