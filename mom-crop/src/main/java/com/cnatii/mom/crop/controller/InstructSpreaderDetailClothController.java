package com.cnatii.mom.crop.controller;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.InstructSpreaderDetailClothAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructSpreaderDetailClothModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailClothViewDto;
import com.cnatii.mom.crop.biz.InstructSpreaderDetailBiz;
import com.cnatii.mom.crop.biz.InstructSpreaderDetailClothBiz;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailClothQueryDto;
import com.cnatii.mom.crop.entity.InstructSpreaderDetail;
import com.cnatii.mom.crop.entity.InstructSpreaderDetailCloth;
import com.cnatii.mom.crop.mapper.InstructSpreaderDetailClothMapper;
import com.cnatii.mom.crop.service.InstructSpreaderDetailClothService;
import com.cnatii.mom.crop.vo.input.InstructSpreaderDetailClothPostVo;
import com.cnatii.mom.crop.vo.input.InstructSpreaderDetailClothPutVo;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailClothGetVo;
import com.cnatii.mom.crop.vo.query.InstructSpreaderDetailClothQueryVo;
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
 * 拉布记录卷包明细表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-01-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-spreader-detail-cloth")
@Tag(name = "拉布记录卷包明细表")
public class InstructSpreaderDetailClothController {

    private final InstructSpreaderDetailClothBiz biz;
    private final InstructSpreaderDetailBiz instructSpreaderDetailBiz;
    private final InstructSpreaderDetailClothService service;

    @Autowired(required = false)
    public InstructSpreaderDetailClothController(InstructSpreaderDetailClothBiz biz, InstructSpreaderDetailBiz instructSpreaderDetailBiz, InstructSpreaderDetailClothService service) {
        this.biz = biz;
        this.instructSpreaderDetailBiz = instructSpreaderDetailBiz;
        this.service = service;
    }



    /**
     * 查询拉布记录卷包明细表列表（不分页）
     *
     * @param queryInstructSpreaderDetailClothVo 查询拉布记录卷包明细表vo
     * @return 拉布记录卷包明细表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询拉布记录卷包明细表列表")
    public RestResult<List<InstructSpreaderDetailClothGetVo>> queryList(@RequestBody @Valid InstructSpreaderDetailClothQueryVo queryInstructSpreaderDetailClothVo) {
        //1、信息转换处理
        InstructSpreaderDetailClothQueryDto queryInstructSpreaderDetailClothDto = InstructSpreaderDetailClothMapper.INSTANCE.queryVo2Dto(queryInstructSpreaderDetailClothVo);

        List<InstructSpreaderDetailClothViewDto> viewList = service.querySpreaderDetailClothList(queryInstructSpreaderDetailClothDto);
        List<InstructSpreaderDetailClothGetVo> getVoList = InstructSpreaderDetailClothMapper.INSTANCE.viewDtoList2Vo(viewList);
        return RestResult.success(getVoList);

    }


    @PostMapping("/splitCloth")
    @Operation(summary = "拆分卷包数据")
    public RestResult<String> splitCloth(@RequestBody @Valid InstructSpreaderDetailClothPutVo instructSpreaderDetailClothPutVo) {


        List<InstructSpreaderDetailClothPostVo> instructSpreaderDetailClothPostVoList = instructSpreaderDetailClothPutVo.getTotalList();
        if (CollUtil.isEmpty(instructSpreaderDetailClothPostVoList)){
            throw new ServiceException("拆分数据为空");

        }
        if (StrUtil.isBlank(instructSpreaderDetailClothPostVoList.get(0).getId())){
            throw new ServiceException("拆分卷包需要传之前的id数据");
        }
        //1、信息转换处理
        List<InstructSpreaderDetailClothAddDto> detailClothAddDtoList = InstructSpreaderDetailClothMapper.INSTANCE.postListVo2ListDto(instructSpreaderDetailClothPostVoList);

        Boolean splitClothBoolean = service.splitCloth(detailClothAddDtoList);
        return splitClothBoolean ? RestResult.success("拆分成功") : RestResult.fail("拆分失败");
    }

    @PostMapping("/queryClothMarkerList")
    @Operation(summary = "查询卷包唛架关联列表")
    public RestResult<List<Object>> queryMarkerClothList(@RequestBody @Valid InstructSpreaderDetailClothQueryVo queryInstructSpreaderDetailClothVo) {

        //1、信息转换处理
        InstructSpreaderDetailClothQueryDto queryInstructSpreaderDetailClothDto = InstructSpreaderDetailClothMapper.INSTANCE.queryVo2Dto(queryInstructSpreaderDetailClothVo);

        //按照卷号倒序排序
        queryInstructSpreaderDetailClothDto.setSortColumn("+rollsNumber");
        //2、查询处理
        return RestResult.success(service.queryMarkerClothList(queryInstructSpreaderDetailClothDto));
    }



    @PostMapping("/markerPropBedQueryList")
    @Operation(summary = "根据条件查询唛架床次任务->拉布记录卷包明细表列表")
    public RestResult<List<InstructSpreaderDetailClothGetVo>> markerPropBedQueryList(@RequestBody @Valid InstructSpreaderDetailClothQueryVo clothQueryVo) {
        //1、信息转换处理
        InstructSpreaderDetailClothQueryDto queryDto = InstructSpreaderDetailClothMapper.INSTANCE.queryVo2Dto(clothQueryVo);

        List<InstructSpreaderDetailClothViewDto> viewList = service.markerPropBedQueryList(queryDto);
        List<InstructSpreaderDetailClothGetVo> getVoList = InstructSpreaderDetailClothMapper.INSTANCE.viewDtoList2Vo(viewList);
        return RestResult.success(getVoList);

    }

    @PostMapping("/saveOrUpdate")
    @Operation(summary = "床次卷包详情新增、编辑保存")
    public RestResult<String> saveOrUpdate(@RequestBody InstructSpreaderDetailClothPutVo putVo) {
        //1、信息转换处理
        InstructSpreaderDetailClothModifyDto detailClothModifyDto = InstructSpreaderDetailClothMapper.INSTANCE.putVo2Dto(putVo);
        return RestResult.success(service.saveOrUpdate(detailClothModifyDto) ? "保存成功" : "保存失败");

    }

    @DeleteMapping("/taDelete/{id}")
    @Operation(summary = "移除行数据(删除)")
    public RestResult<String> taDelete(@PathVariable String id) {
        //1、信息转换处理
        return RestResult.success(service.taDelete(id) ? "移除成功" : "移除失败");
    }
}
