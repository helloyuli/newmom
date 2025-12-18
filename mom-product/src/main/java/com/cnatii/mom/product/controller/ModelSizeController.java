package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;
import com.cnatii.mom.product.mapper.ModelSizeMapper;
import com.cnatii.mom.product.service.ModelSizeService;
import com.cnatii.mom.product.vo.output.ModelSizeGetVo;
import com.cnatii.mom.product.vo.query.ModelSizeQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 款式基础信息-关联尺码 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2023-09-26
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-size")
@Tag(name = "款式基础信息-关联尺码")
public class ModelSizeController {

    private final ModelSizeService service;

    @Autowired(required = false)
    public ModelSizeController(ModelSizeService service) {
        this.service = service;
    }

/*

    */
/**
     * 分页查询款式基础信息-关联尺码列表
     *
     * @param queryModelSizeVo 查询款式基础信息-关联尺码vo
     * @return 款式基础信息-关联尺码列表
     */

/*    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式基础信息-关联尺码列表")
    public RestResult<List<ModelSizeGetVo>> queryPage(@RequestBody @Valid ModelSizeQueryVo queryModelSizeVo) {
        log.info("ModelSizeController#queryPage,请求参数信息为queryModelSizeVo:{}", JsonUtils.toJsonString(queryModelSizeVo));

        //1、信息转换处理
        ModelSizeQueryDto queryModelSizeDto = ModelSizeMapper.INSTANCE.queryVo2Dto(queryModelSizeVo);

        //2、校验租户

        //3、查询处理
        PageInfo<ModelSizeViewDto> pageInfo = biz.queryModelSizePage(queryModelSizeDto);

        List<ModelSizeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelSizeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }*/


/**
     * 查询款式基础信息-关联尺码列表（不分页）
     *
     * @param queryModelSizeVo 查询款式基础信息-关联尺码vo
     * @return 款式基础信息-关联尺码列表
     */

    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式基础信息-关联尺码列表")
    public RestResult<List<ModelSizeGetVo>> queryList(@RequestBody @Valid ModelSizeQueryVo queryModelSizeVo) {
        log.info("ModelSizeController#queryList,请求参数信息为queryModelSizeVo:{}", JsonUtils.toJsonString(queryModelSizeVo));

        //1、信息转换处理
        ModelSizeQueryDto queryModelSizeDto = ModelSizeMapper.INSTANCE.queryVo2Dto(queryModelSizeVo);
        //2、校验租户
        //3、查询处理
        List<ModelSizeViewDto> viewDtoList = service.queryList(queryModelSizeDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelSizeGetVo> getVoList = ModelSizeMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


/**
     * 查询款式基础信息-关联尺码详情
     *
     * @param id 款式基础信息-关联尺码ID
     * @return 款式基础信息-关联尺码信息
     *//*

    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式基础信息-关联尺码ID查询款式基础信息-关联尺码详情")
    public RestResult<ModelSizeGetVo> queryById(@PathVariable String id) {
        log.info("ModelSizeController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ModelSize viewModelSizeDto = biz.queryById(id);
        if (viewModelSizeDto == null) {
            return RestResult.success(null);
        }

        ModelSizeGetVo getModelSizeVo = ModelSizeMapper.INSTANCE.entity2Vo(viewModelSizeDto);
        return RestResult.success(getModelSizeVo);
    }
*/

}
