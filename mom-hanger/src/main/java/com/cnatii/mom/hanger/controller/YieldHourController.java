package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.biz.YieldHourBiz;
import com.cnatii.mom.common.hanger.dto.add.YieldHourAddDto;
import com.cnatii.mom.common.hanger.dto.modify.YieldHourModifyDto;
import com.cnatii.mom.common.hanger.dto.query.YieldHourQueryDto;
import com.cnatii.mom.common.hanger.dto.view.YieldHourViewDto;
import com.cnatii.mom.hanger.entity.YieldHour;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.YieldHourMapper;
import com.cnatii.mom.hanger.vo.input.YieldHourPostVo;
import com.cnatii.mom.hanger.vo.input.YieldHourPutVo;
import com.cnatii.mom.hanger.vo.output.YieldHourGetVo;
import com.cnatii.mom.hanger.vo.query.YieldHourQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 时段产量汇总表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-11-12
 */
@Slf4j
    @RestController
@Validated
@RequestMapping("/yield-hour")
@Tag(name = "时段产量汇总表")
    public class YieldHourController {

private final YieldHourBiz biz;

@Autowired(required = false)
public YieldHourController(YieldHourBiz biz){
        this.biz=biz;
        }


/**
 * 生成时段产量汇总表
 *
 * @param postYieldHourVo 生成时段产量汇总表vo
 * @return 新增结果
 */
@PostMapping("/create")
@Operation(summary = "新增时段产量汇总表")
public RestResult<String> add(@RequestBody @Valid YieldHourPostVo postYieldHourVo){

        // 1、新增处理
    YieldHourAddDto addDto= YieldHourMapper.INSTANCE.postVo2Dto(postYieldHourVo);

        Boolean addFlg=biz.add(addDto);

        return addFlg?RestResult.success("新增成功"):RestResult.fail("新增失败");
        }


/**
 * 更新时段产量汇总表
 *
 * @param putYieldHourVo 更新时段产量汇总表vo
 * @return 更新结果
 */
@PutMapping("/update")
@Operation(summary = "更新时段产量汇总表")
public RestResult<String> update(@RequestBody @Valid YieldHourPutVo putYieldHourVo){

        // 1、更新处理
    YieldHourModifyDto modifyDto= YieldHourMapper.INSTANCE.putVo2Dto(putYieldHourVo);

        Boolean updateFlg=biz.update(modifyDto);

        return updateFlg?RestResult.success("更新成功"):RestResult.fail("更新失败");
        }


/**
 * 删除时段产量汇总表
 *
 * @param id 时段产量汇总表Id
 * @return 删除结果
 */
@DeleteMapping("/delete/{id}")
@Operation(summary = "删除时段产量汇总表")
public RestResult<String> delete(@PathVariable String id){

        Boolean deleteFlg=biz.delete(id);

        return deleteFlg?RestResult.success("删除成功"):RestResult.fail("删除失败");
        }


/**
 * 分页查询时段产量汇总表列表
 *
 * @param queryYieldHourVo 查询时段产量汇总表vo
 * @return 时段产量汇总表列表
 */
@PostMapping("/page")
@Operation(summary = "根据条件分页查询时段产量汇总表列表")
public RestResult<List<YieldHourGetVo>>queryPage(@RequestBody @Valid YieldHourQueryVo queryYieldHourVo){

        //1、信息转换处理
    YieldHourQueryDto queryYieldHourDto= YieldHourMapper.INSTANCE.queryVo2Dto(queryYieldHourVo);

        //2、查询处理
        PageInfo<YieldHourViewDto> pageInfo=biz.queryYieldHourPage(queryYieldHourDto);

        List<YieldHourGetVo> getVoList=new ArrayList<>();
        if(pageInfo!=null){
        getVoList= YieldHourMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page=PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList,page);
        }


/**
 * 查询时段产量汇总表列表（不分页）
 *
 * @param queryYieldHourVo 查询时段产量汇总表vo
 * @return 时段产量汇总表列表
 */
@PostMapping("/queryList")
@Operation(summary = "根据条件查询时段产量汇总表列表")
public RestResult<List<YieldHourGetVo>>queryList(@RequestBody @Valid YieldHourQueryVo queryYieldHourVo){

        //1、信息转换处理
    YieldHourQueryDto queryYieldHourDto= YieldHourMapper.INSTANCE.queryVo2Dto(queryYieldHourVo);

        //2、查询处理
        List<YieldHour> viewDtoList=biz.queryList(queryYieldHourDto);

        if(CollUtil.isEmpty(viewDtoList)){
        return RestResult.success(null);
        }
        List<YieldHourGetVo> getVoList= YieldHourMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
        }


/**
 * 查询时段产量汇总表详情
 *
 * @param id 时段产量汇总表ID
 * @return 时段产量汇总表信息
 */
@GetMapping("/queryById/{id}")
@Operation(summary = "根据时段产量汇总表ID查询时段产量汇总表详情")
public RestResult<YieldHourGetVo> queryById(@PathVariable String id){

        //1、查询处理
    YieldHour viewYieldHourDto=biz.queryById(id);
        if(viewYieldHourDto==null){
        return RestResult.success(null);
        }

    YieldHourGetVo getYieldHourVo= YieldHourMapper.INSTANCE.entity2Vo(viewYieldHourDto);
        return RestResult.success(getYieldHourVo);
        }

        }
