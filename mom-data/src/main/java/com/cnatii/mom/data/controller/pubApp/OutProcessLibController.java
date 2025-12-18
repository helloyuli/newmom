package com.cnatii.mom.data.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.ProcessLibMapper;
import com.cnatii.mom.data.service.ProcessLibService;
import com.cnatii.mom.data.vo.output.ProcessLibGetVo;
import com.cnatii.mom.data.vo.query.ProcessLibQueryVo;
import com.github.pagehelper.PageInfo;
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
import java.util.List;

/**
 * APP-临时工序库控制器
 *
 * @author WangY
 * @date 2024/10/12
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/processLib")
@Tag(name = "APP-临时工序库控制器")
public class OutProcessLibController {

    @Resource
    private ProcessLibService service;


    /**
     * 查询工序库列表（不分页）
     *
     * @param queryProcessLibVo 查询工序库vo
     * @return 工序库列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询工序库列表")
    public RestResult<List<ProcessLibGetVo>> queryList(@RequestBody @Valid ProcessLibQueryVo queryProcessLibVo) {
        log.info("ProcessLibController#queryList,请求参数信息为queryProcessLibVo:{}", JsonUtils.toJsonString(queryProcessLibVo));

        //1、信息转换处理
        DataProcessLibQueryDto queryProcessLibDto = ProcessLibMapper.INSTANCE.queryVo2Dto(queryProcessLibVo);

        //2、校验租户

        //3、查询处理
        List<DataProcessLibViewDto> viewDtoList = service.queryList(queryProcessLibDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ProcessLibGetVo> getVoList = ProcessLibMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 分页查询工序库列表
     *
     * @param queryProcessLibVo 查询工序库vo
     * @return 工序库列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询工序库列表")
    public RestResult<List<ProcessLibGetVo>> queryPage(@RequestBody @Valid ProcessLibQueryVo queryProcessLibVo) {
        log.info("ProcessLibController#queryPage,请求参数信息为queryProcessLibVo:{}", JsonUtils.toJsonString(queryProcessLibVo));

        //1、信息转换处理
        DataProcessLibQueryDto queryProcessLibDto = ProcessLibMapper.INSTANCE.queryVo2Dto(queryProcessLibVo);
        queryProcessLibDto.setSortColumn("-createTime,-id");
        //2、校验租户

        //3、查询处理
        PageInfo<DataProcessLibViewDto> pageInfo = service.queryPage(queryProcessLibDto);

        List<ProcessLibGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ProcessLibMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


}
