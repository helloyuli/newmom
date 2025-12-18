package com.cnatii.mom.report.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.view.MatingStatisticPartOperateViewDto;
import com.cnatii.mom.common.report.dto.add.MatingStatisticPartOperateAddDto;
import com.cnatii.mom.common.report.dto.query.MatingStatisticPartOperateQueryDto;
import com.cnatii.mom.report.mapper.MatingStatisticPartOperateMapper;
import com.cnatii.mom.report.service.MatingStatisticPartOperateService;
import com.cnatii.mom.report.vo.input.MatingStatisticPartOperatePostVo;
import com.cnatii.mom.report.vo.input.MatingStatisticPartOperatePutVo;
import com.cnatii.mom.report.vo.output.MatingStatisticPartOperateGetVo;
import com.cnatii.mom.report.vo.query.MatingStatisticPartOperateQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.List;

/**
 * <p>
 * 报工记录配套裁片参与表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-03-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/mating-statistic-part-operate")
@Tag(name = "报工记录配套裁片参与表")
public class MatingStatisticPartOperateController {

    private final MatingStatisticPartOperateService service;

    @Autowired(required = false)
    public MatingStatisticPartOperateController(MatingStatisticPartOperateService service) {
        this.service = service;
    }


    /**
     * 生成报工记录配套裁片参与表
     *
     * @param postMatingStatisticPartOperateVo 生成报工记录配套裁片参与表vo
     * @return 新增结果
     */
    @PostMapping("/savePartOperate")
    @Operation(summary = "报工记录配套裁片使用情况保存")
    public RestResult<String> savePartOperate(@RequestBody @Valid MatingStatisticPartOperatePostVo postMatingStatisticPartOperateVo) {

        // 1、新增处理
        MatingStatisticPartOperateAddDto addDto = MatingStatisticPartOperateMapper.INSTANCE.postVo2Dto(postMatingStatisticPartOperateVo);

        Boolean addFlg = service.savePartOperate(addDto);


        return addFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


    @PostMapping("/queryPartOperateStatusList")
    @Operation(summary = "根据条件查询报工记录配套裁片参与表列表")
    public RestResult<List<MatingStatisticPartOperateGetVo>> queryPartOperateStatusList(@RequestBody @Valid MatingStatisticPartOperateQueryVo queryMatingStatisticPartOperateVo) {

        //1、信息转换处理
        MatingStatisticPartOperateQueryDto queryMatingStatisticPartOperateDto = MatingStatisticPartOperateMapper.INSTANCE.queryVo2Dto(queryMatingStatisticPartOperateVo);

        //2、查询处理
        List<MatingStatisticPartOperateViewDto> viewDtoList = service.queryPartOperateStatusList(queryMatingStatisticPartOperateDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MatingStatisticPartOperateGetVo> getVoList = MatingStatisticPartOperateMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

}
