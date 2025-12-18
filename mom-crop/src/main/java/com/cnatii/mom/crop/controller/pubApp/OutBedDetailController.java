package com.cnatii.mom.crop.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.modify.BedDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.BedDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.BedDetailViewDto;
import com.cnatii.mom.crop.mapper.BedDetailMapper;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.service.BedDetailService;
import com.cnatii.mom.crop.vo.input.BedDetailPutVo;
import com.cnatii.mom.crop.vo.output.BedDetailGetVo;
import com.cnatii.mom.crop.vo.query.BedDetailQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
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
 * 裁剪指令床次表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-11-04
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/bedDetail")
@Tag(name = "APP-裁剪指令床次表")
public class OutBedDetailController {

    private final BedDetailService service;

    @Autowired(required = false)
    public OutBedDetailController(BedDetailService service) {
        this.service = service;
    }


    /**
     * 分页查询裁剪指令床次表列表
     *
     * @param queryBedDetailVo 查询裁剪指令床次表vo
     * @return 裁剪指令床次表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁剪指令床次表列表")
    public RestResult<List<BedDetailGetVo>> queryPage(@RequestBody @Valid BedDetailQueryVo queryBedDetailVo) {

        //1、信息转换处理
        BedDetailQueryDto queryBedDetailDto = BedDetailMapper.INSTANCE.queryVo2Dto(queryBedDetailVo);

        //3、查询处理
        PageInfo<BedDetailViewDto> pageInfo = service.queryPage(queryBedDetailDto);

        List<BedDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = BedDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁剪指令床次表详情
     *
     * @param id 裁剪指令床次表ID
     * @return 裁剪指令床次表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁剪指令床次表ID查询裁剪指令床次表详情")
    public RestResult<BedDetailGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        BedDetailViewDto viewDto = service.queryById(id);
        if (viewDto == null) {
            return RestResult.success(null);
        }

        BedDetailGetVo getBedDetailVo = BedDetailMapper.INSTANCE.viewDto2Vo(viewDto);
        return RestResult.success(getBedDetailVo);
    }

    @PostMapping("/cropStart")
    @Operation(summary = "裁剪开始")
    public RestResult<String> cropStart(@RequestBody BedDetailPutVo putVo) {

        BedDetailModifyDto bedDetailModifyDto = BedDetailMapper.INSTANCE.putVo2Dto(putVo);

        Boolean startFlag = service.cropStart(bedDetailModifyDto);

        return startFlag ? RestResult.success("成功") : RestResult.fail("失败");
    }

    @PostMapping("/cropEnd")
    @Operation(summary = "裁剪结束")
    public RestResult<String> cropEnd(@RequestBody @Valid BedDetailPutVo putVo) {
        if (putVo.getIdList() == null || putVo.getIdList().isEmpty()) {
            return RestResult.fail("裁剪指令床次表ID列表不能为空");
        }

        BedDetailModifyDto bedDetailModifyDto = BedDetailMapper.INSTANCE.putVo2Dto(putVo);

        Boolean endFlag = service.cropEnd(bedDetailModifyDto);

        return endFlag ? RestResult.success("成功") : RestResult.fail("失败");

    }


    /**
     * 不影响其他接口优化
     *
     * @param queryBedDetailVo
     * @return
     */
    @PostMapping("/queryCropNewPage")
    @Operation(summary = "裁剪报工列表-查询裁剪指令床次新")
    public RestResult<List<BedDetailGetVo>> queryCropNewPage(@RequestBody @Valid BedDetailQueryVo queryBedDetailVo) {

        //1、信息转换处理
        BedDetailQueryDto queryBedDetailDto = BedDetailMapper.INSTANCE.queryVo2Dto(queryBedDetailVo);

        //3、查询处理
        PageInfo<BedDetailViewDto> pageInfo = service.queryCropNewPage(queryBedDetailDto);

        List<BedDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = BedDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 不影响其他接口优化
     *
     * @param queryBedDetailVo
     * @return
     */
    @PostMapping("/queryCropPopUpPrompt")
    @Operation(summary = "裁剪报工列表-查询裁剪指令床次 弹框提示")
    public RestResult<ObjectNode> queryCropPopUpPrompt(@RequestBody @Valid BedDetailQueryVo queryBedDetailVo) {
        ObjectNode objectNode = service.queryCropPopUpPrompt(BedDetailMapper.INSTANCE.queryVo2Dto(queryBedDetailVo));
        return RestResult.success(objectNode);
    }



    /**
     * 裁剪报工列表-查询裁剪指令床次 不分页
     *
     * @param queryBedDetailVo
     * @return
     */
    @PostMapping("/queryCropNewList")
    @Operation(summary = "裁剪报工列表-查询裁剪指令床次 不分页")
    public RestResult<List<BedDetailGetVo>> queryCropNewList(@RequestBody @Valid BedDetailQueryVo queryBedDetailVo) {

        //1、信息转换处理
        BedDetailQueryDto queryBedDetailDto = BedDetailMapper.INSTANCE.queryVo2Dto(queryBedDetailVo);

        //3、查询处理
        List<BedDetailViewDto> bedDetailViewDtoList = service.queryCropNewList(queryBedDetailDto);

        List<BedDetailGetVo> getVoList = new ArrayList<>();
        if (bedDetailViewDtoList != null) {
            getVoList = BedDetailMapper.INSTANCE.viewDtoList2Vo(bedDetailViewDtoList);
        }
        return RestResult.success(getVoList);
    }
}
