package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingProgressQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingProgressViewDto;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.SampleClothingProgressMapper;
import com.cnatii.mom.pdm.service.SampleClothingProgressService;
import com.cnatii.mom.pdm.vo.output.SampleClothingProgressGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingProgressQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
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

@Slf4j
@RestController
@Validated
@RequestMapping("/sample-clothing-progress")
@Tag(name = "样衣进度表")
public class SampleClothingProgressController {

    private final SampleClothingProgressService service;

    @Autowired
    public SampleClothingProgressController(SampleClothingProgressService service) {
        this.service = service;
    }

    /**
     * 分页查询样衣进度
     */
    @PostMapping("/page")
    @Operation(summary = "分页查询样衣进度")
    public RestResult<List<SampleClothingProgressGetVo>> queryPageList(@RequestBody @Valid SampleClothingProgressQueryVo queryVo) {

        SampleClothingProgressQueryDto queryDto = SampleClothingProgressMapper.INSTANCE.queryVo2Dto(queryVo);
        PageInfo<SampleClothingProgressViewDto> pageInfo = service.queryPageList(queryDto);

        List<SampleClothingProgressGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SampleClothingProgressMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 样衣进度导出
     */
    @PostMapping("/exportExcel")
    @Operation(summary = "样衣进度导出")
    public void exportExcel(@RequestBody @Valid SampleClothingProgressQueryVo queryVo, HttpServletResponse response) {
        SampleClothingProgressQueryDto queryDto = SampleClothingProgressMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportExcel(queryDto, response);
    }
} 