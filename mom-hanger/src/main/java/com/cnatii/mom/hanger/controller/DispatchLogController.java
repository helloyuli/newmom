package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.biz.DispatchLogBiz;
import com.cnatii.mom.common.hanger.dto.add.DispatchLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchLogViewDto;
import com.cnatii.mom.hanger.entity.DispatchLog;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.DispatchLogMapper;
import com.cnatii.mom.hanger.vo.input.DispatchLogPostVo;
import com.cnatii.mom.hanger.vo.input.DispatchLogPutVo;
import com.cnatii.mom.hanger.vo.output.DispatchLogGetVo;
import com.cnatii.mom.hanger.vo.query.DispatchLogQueryVo;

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
 * 派工日志表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Slf4j
    @RestController
@Validated
@RequestMapping("/dispatch-log")
@Tag(name = "派工日志表")
    public class DispatchLogController {

private final DispatchLogBiz biz;

@Autowired(required = false)
public DispatchLogController(DispatchLogBiz biz){
        this.biz=biz;
        }


/**
 * 生成派工日志表
 *
 * @param postDispatchLogVo 生成派工日志表vo
 * @return 新增结果
 */
@PostMapping("/create")
@Operation(summary = "新增派工日志表")
public RestResult<String> add(@RequestBody @Valid DispatchLogPostVo postDispatchLogVo){

        // 1、新增处理
    DispatchLogAddDto addDto= DispatchLogMapper.INSTANCE.postVo2Dto(postDispatchLogVo);

        Boolean addFlg=biz.add(addDto);

        return addFlg?RestResult.success("新增成功"):RestResult.fail("新增失败");
        }


/**
 * 更新派工日志表
 *
 * @param putDispatchLogVo 更新派工日志表vo
 * @return 更新结果
 */
@PutMapping("/update")
@Operation(summary = "更新派工日志表")
public RestResult<String> update(@RequestBody @Valid DispatchLogPutVo putDispatchLogVo){

        // 1、更新处理
    DispatchLogModifyDto modifyDto= DispatchLogMapper.INSTANCE.putVo2Dto(putDispatchLogVo);

        Boolean updateFlg=biz.update(modifyDto);

        return updateFlg?RestResult.success("更新成功"):RestResult.fail("更新失败");
        }


/**
 * 删除派工日志表
 *
 * @param id 派工日志表Id
 * @return 删除结果
 */
@DeleteMapping("/delete/{id}")
@Operation(summary = "删除派工日志表")
public RestResult<String> delete(@PathVariable String id){

        Boolean deleteFlg=biz.delete(id);

        return deleteFlg?RestResult.success("删除成功"):RestResult.fail("删除失败");
        }


/**
 * 分页查询派工日志表列表
 *
 * @param queryDispatchLogVo 查询派工日志表vo
 * @return 派工日志表列表
 */
@PostMapping("/page")
@Operation(summary = "根据条件分页查询派工日志表列表")
public RestResult<List<DispatchLogGetVo>>queryPage(@RequestBody @Valid DispatchLogQueryVo queryDispatchLogVo){

        //1、信息转换处理
    DispatchLogQueryDto queryDispatchLogDto= DispatchLogMapper.INSTANCE.queryVo2Dto(queryDispatchLogVo);

        //2、查询处理
        PageInfo<DispatchLogViewDto> pageInfo=biz.queryDispatchLogPage(queryDispatchLogDto);

        List<DispatchLogGetVo> getVoList=new ArrayList<>();
        if(pageInfo!=null){
        getVoList= DispatchLogMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page=PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList,page);
        }


/**
 * 查询派工日志表列表（不分页）
 *
 * @param queryDispatchLogVo 查询派工日志表vo
 * @return 派工日志表列表
 */
@PostMapping("/queryList")
@Operation(summary = "根据条件查询派工日志表列表")
public RestResult<List<DispatchLogGetVo>>queryList(@RequestBody @Valid DispatchLogQueryVo queryDispatchLogVo){

        //1、信息转换处理
    DispatchLogQueryDto queryDispatchLogDto= DispatchLogMapper.INSTANCE.queryVo2Dto(queryDispatchLogVo);

        //2、查询处理
        List<DispatchLog> viewDtoList=biz.queryList(queryDispatchLogDto);

        if(CollUtil.isEmpty(viewDtoList)){
        return RestResult.success(null);
        }
        List<DispatchLogGetVo> getVoList= DispatchLogMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
        }


/**
 * 查询派工日志表详情
 *
 * @param id 派工日志表ID
 * @return 派工日志表信息
 */
@GetMapping("/queryById/{id}")
@Operation(summary = "根据派工日志表ID查询派工日志表详情")
public RestResult<DispatchLogGetVo> queryById(@PathVariable String id){

        //1、查询处理
    DispatchLog viewDispatchLogDto=biz.queryById(id);
        if(viewDispatchLogDto==null){
        return RestResult.success(null);
        }

    DispatchLogGetVo getDispatchLogVo= DispatchLogMapper.INSTANCE.entity2Vo(viewDispatchLogDto);
        return RestResult.success(getDispatchLogVo);
        }

        }
