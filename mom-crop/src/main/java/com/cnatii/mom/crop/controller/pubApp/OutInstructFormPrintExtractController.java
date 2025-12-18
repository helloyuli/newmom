package com.cnatii.mom.crop.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.InstructFormPrintExtractAddDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintExtractQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintExtractViewDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.crop.biz.InstructFormPrintExtractBiz;
import com.cnatii.mom.crop.mapper.InstructFormPrintExtractMapper;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.service.InstructFormPrintExtractService;
import com.cnatii.mom.crop.vo.input.InstructFormPrintExtractPostVo;
import com.cnatii.mom.crop.vo.output.InstructFormPrintExtractGetVo;
import com.cnatii.mom.crop.vo.query.InstructFormPrintExtractQueryVo;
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
 * 裁片抽包记录 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-08-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/instruct-form-print-extract")
@Tag(name = "裁片抽包记录")
public class OutInstructFormPrintExtractController {

    private final InstructFormPrintExtractBiz biz;
    private final InstructFormPrintExtractService service;

    @Autowired(required = false)
    public OutInstructFormPrintExtractController(InstructFormPrintExtractBiz biz, InstructFormPrintExtractService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成裁片抽包记录
     *
     * @param postInstructFormPrintExtractVo 生成裁片抽包记录vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增裁片抽包记录")
    @RepeatSubmit
    public RestResult<String> add(@RequestBody @Valid InstructFormPrintExtractPostVo postInstructFormPrintExtractVo) {

        // 1、新增处理
        InstructFormPrintExtractAddDto addDto = InstructFormPrintExtractMapper.INSTANCE.postVo2Dto(postInstructFormPrintExtractVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }




    /**
     * 分页查询裁片抽包记录列表
     *
     * @param queryInstructFormPrintExtractVo 查询裁片抽包记录vo
     * @return 裁片抽包记录列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁片抽包记录列表")
    public RestResult<List<InstructFormPrintExtractGetVo>> queryPage(@RequestBody @Valid InstructFormPrintExtractQueryVo queryInstructFormPrintExtractVo) {

        //1、信息转换处理
        InstructFormPrintExtractQueryDto queryInstructFormPrintExtractDto = InstructFormPrintExtractMapper.INSTANCE.queryVo2Dto(queryInstructFormPrintExtractVo);

        //2、查询处理
        PageInfo<InstructFormPrintExtractViewDto> pageInfo = service.queryInstructFormPrintExtractPage(queryInstructFormPrintExtractDto);

        List<InstructFormPrintExtractGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = InstructFormPrintExtractMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }



    @PostMapping("/queryPrintList")
    @Operation(summary = "扫码查询抽包菲票包次数据")
    public RestResult<List<InstructFormPrintExtractGetVo>> queryPrintList(@RequestBody @Valid InstructFormPrintExtractQueryVo queryInstructFormPrintExtractVo) {

        //1、信息转换处理
        InstructFormPrintExtractQueryDto queryInstructFormPrintExtractDto = InstructFormPrintExtractMapper.INSTANCE.queryVo2Dto(queryInstructFormPrintExtractVo);

        //2、查询处理
        List<InstructFormPrintExtractViewDto> viewDtoList = service.queryPrintList(queryInstructFormPrintExtractDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<InstructFormPrintExtractGetVo> getVoList = InstructFormPrintExtractMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


}
