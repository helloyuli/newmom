package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.MarkerPropBedAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedViewDto;
import com.cnatii.mom.product.biz.MarkerPropBedBiz;
import com.cnatii.mom.product.entity.MarkerPropBed;
import com.cnatii.mom.product.mapper.MarkerPropBedMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.vo.input.MarkerPropBedPostVo;
import com.cnatii.mom.product.vo.input.MarkerPropBedPutVo;
import com.cnatii.mom.product.vo.output.MarkerPropBedGetVo;
import com.cnatii.mom.product.vo.query.MarkerPropBedQueryVo;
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
 * 唛架床次表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/marker-prop-bed")
@Tag(name = "唛架床次表")
public class MarkerPropBedController {

    private final MarkerPropBedBiz biz;

    @Autowired(required = false)
    public MarkerPropBedController(MarkerPropBedBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成唛架床次表
     *
     * @param postMarkerPropBedVo 生成唛架床次表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增唛架床次表")
    public RestResult<String> add(@RequestBody @Valid MarkerPropBedPostVo postMarkerPropBedVo) {
        log.info("MarkerPropBedController#add,请求参数信息为postMarkerPropBedVo:{}", JsonUtils.toJsonString(postMarkerPropBedVo));

        // 1、新增处理
        MarkerPropBedAddDto addDto = MarkerPropBedMapper.INSTANCE.postVo2Dto(postMarkerPropBedVo);

        String id =  biz.add(addDto);
        Boolean addFlg = CommonStringUtils.isNotEmpty(id);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新唛架床次表
     *
     * @param putMarkerPropBedVo 更新唛架床次表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新唛架床次表")
    public RestResult<String> update(@RequestBody @Valid MarkerPropBedPutVo putMarkerPropBedVo) {
        log.info("MarkerPropBedController#update,请求参数信息为putMarkerPropBedVo:{}", JsonUtils.toJsonString(putMarkerPropBedVo));

        // 1、更新处理
        MarkerPropBedModifyDto modifyDto = MarkerPropBedMapper.INSTANCE.putVo2Dto(putMarkerPropBedVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除唛架床次表
     *
     * @param id 唛架床次表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除唛架床次表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("MarkerPropBedController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询唛架床次表列表
     *
     * @param queryMarkerPropBedVo 查询唛架床次表vo
     * @return 唛架床次表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询唛架床次表列表")
    public RestResult<List<MarkerPropBedGetVo>> queryPage(@RequestBody @Valid MarkerPropBedQueryVo queryMarkerPropBedVo) {
        log.info("MarkerPropBedController#queryPage,请求参数信息为queryMarkerPropBedVo:{}", JsonUtils.toJsonString(queryMarkerPropBedVo));

        //1、信息转换处理
        MarkerPropBedQueryDto queryMarkerPropBedDto = MarkerPropBedMapper.INSTANCE.queryVo2Dto(queryMarkerPropBedVo);

        //2、校验租户

        //3、查询处理
        PageInfo<MarkerPropBedViewDto> pageInfo = biz.queryMarkerPropBedPage(queryMarkerPropBedDto);

        List<MarkerPropBedGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MarkerPropBedMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询唛架床次表列表（不分页）
     *
     * @param queryMarkerPropBedVo 查询唛架床次表vo
     * @return 唛架床次表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询唛架床次表列表")
    public RestResult<List<MarkerPropBedGetVo>> queryList(@RequestBody @Valid MarkerPropBedQueryVo queryMarkerPropBedVo) {
        log.info("MarkerPropBedController#queryList,请求参数信息为queryMarkerPropBedVo:{}", JsonUtils.toJsonString(queryMarkerPropBedVo));

        //1、信息转换处理
        MarkerPropBedQueryDto queryMarkerPropBedDto = MarkerPropBedMapper.INSTANCE.queryVo2Dto(queryMarkerPropBedVo);

        //2、校验租户

        //3、查询处理
        List<MarkerPropBed> viewDtoList = biz.queryList(queryMarkerPropBedDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MarkerPropBedGetVo> getVoList = MarkerPropBedMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询唛架床次表详情
     *
     * @param id 唛架床次表ID
     * @return 唛架床次表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据唛架床次表ID查询唛架床次表详情")
    public RestResult<MarkerPropBedGetVo> queryById(@PathVariable String id) {
        log.info("MarkerPropBedController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        MarkerPropBed viewMarkerPropBedDto = biz.queryById(id);
        if (viewMarkerPropBedDto == null) {
            return RestResult.success(null);
        }

        MarkerPropBedGetVo getMarkerPropBedVo = MarkerPropBedMapper.INSTANCE.entity2Vo(viewMarkerPropBedDto);
        return RestResult.success(getMarkerPropBedVo);
    }

}
