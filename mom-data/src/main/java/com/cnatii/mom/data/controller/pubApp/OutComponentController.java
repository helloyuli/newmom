package com.cnatii.mom.data.controller.pubApp;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.query.DataComponentQueryDto;
import com.cnatii.mom.common.data.dto.view.DataComponentViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.data.mapper.ComponentMapper;
import com.cnatii.mom.data.service.ComponentService;
import com.cnatii.mom.data.vo.output.ComponentGetVo;
import com.cnatii.mom.data.vo.query.ComponentQueryVo;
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

import java.util.List;

/**
 * <p>
 * app-部件 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/component")
@Tag(name = "app-部件")
public class OutComponentController {

    @Resource
    private ComponentService service;

    /**
     * 查询部件列表（不分页）
     *
     * @param queryComponentVo 查询部件vo
     * @return 部件列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询部件列表")
    public RestResult<List<ComponentGetVo>> queryList(@RequestBody @Valid ComponentQueryVo queryComponentVo) {
        log.info("ComponentController#queryList,请求参数信息为queryComponentVo:{}", JsonUtils.toJsonString(queryComponentVo));

        //1、信息转换处理
        DataComponentQueryDto queryComponentDto = ComponentMapper.INSTANCE.queryVo2Dto(queryComponentVo);
        queryComponentDto.setSortColumn("+sort");

        //3、查询处理
        List<DataComponentViewDto> viewDtoList = service.queryList(queryComponentDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ComponentGetVo> getVoList = ComponentMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

}
