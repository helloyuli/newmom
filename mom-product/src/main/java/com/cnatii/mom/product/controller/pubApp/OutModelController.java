package com.cnatii.mom.product.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONObject;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.product.mapper.ModelMapper;
import com.cnatii.mom.product.service.ModelService;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.query.ModelQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * <p>
 * 款式基础信息 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/model")
@Tag(name = "app-款式基础信息")
public class OutModelController {
    @Resource
    private ModelService service;
    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;



    /**
     * 查询款式列表
     *
     * @param queryModelVo 查询款式基础信息vo
     * @return 款式基础信息列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "查询款式列表")
    public RestResult<List<ModelGetVo>> queryList(@RequestBody @Valid ModelQueryVo queryModelVo) {
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)){
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }

        //1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);
        queryModelDto.setNotStageDictionaryDetailCodeList(dictCodeList);
        //3、查询处理
        List<ModelViewDto> modelViewDtoList = service.queryModelSimpleList(queryModelDto);
        List<ModelGetVo> getVoList = ModelMapper.INSTANCE.viewDtoList2Vo(modelViewDtoList);
        return RestResult.success(getVoList);
    }


    @PostMapping("/queryPage")
    @Operation(summary = "查询款式列表")
    public RestResult<List<JSONObject>>  queryPage(@RequestBody @Valid ModelQueryVo queryModelVo) {
        //1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);
       return service.queryModelCodePage(queryModelDto);
    }

}
