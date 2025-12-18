package com.cnatii.mom.crop.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson.JSON;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.MatingKittingProgressAddDto;
import com.cnatii.mom.common.crop.dto.query.MatingKittingProgressQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingKittingProgressViewDto;
import com.cnatii.mom.crop.biz.MatingKittingProgressBiz;
import com.cnatii.mom.crop.mapper.MatingKittingProgressMapper;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.service.MatingKittingProgressService;
import com.cnatii.mom.crop.vo.input.MatingKittingProgressPostVo;
import com.cnatii.mom.crop.vo.output.MatingKittingProgressGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketMatingDeliverGetVo;
import com.cnatii.mom.crop.vo.query.MatingKittingProgressQueryVo;
import com.github.pagehelper.PageInfo;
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

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 配套齐套进度记录表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-08-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/mating-kitting-progress")
@Tag(name = "配套齐套进度记录表")
public class OutMatingKittingProgressController {

    private final MatingKittingProgressService service;

    @Autowired(required = false)
    public OutMatingKittingProgressController(MatingKittingProgressService service) {
        this.service = service;
    }


    /**
     * 通过传入的条件校验配套是否齐套
     */
    @PostMapping("/checkSupermarket")
    @Operation(summary = "通过传入的条件校验配套是否齐套")
    public RestResult<String> checkSupermarket(@RequestBody @Valid List<SupermarketMatingDeliverGetVo.SupermarketSummaryInfo> supermarketSummaryList) {
        List<String> checkList = service.checkSupermarket(supermarketSummaryList);
        if (CollUtil.isNotEmpty(checkList)){
            return RestResult.fail(JSON.toJSONString(checkList));
        }
        return  RestResult.success("校验成功");
    }

}
