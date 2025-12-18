package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.query.HangerStationQueryDto;
import com.cnatii.mom.hanger.biz.StorageTaskBiz;
import com.cnatii.mom.common.hanger.dto.add.StorageTaskAddDto;
import com.cnatii.mom.common.hanger.dto.modify.StorageTaskModifyDto;
import com.cnatii.mom.common.hanger.dto.query.StorageTaskQueryDto;
import com.cnatii.mom.common.hanger.dto.view.StorageTaskViewDto;
import com.cnatii.mom.hanger.entity.StorageTask;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.StationMapper;
import com.cnatii.mom.hanger.mapper.StorageTaskMapper;
import com.cnatii.mom.hanger.service.StorageTaskService;
import com.cnatii.mom.hanger.vo.input.StorageTaskPostVo;
import com.cnatii.mom.hanger.vo.input.StorageTaskPutVo;
import com.cnatii.mom.hanger.vo.output.StorageTaskGetVo;
import com.cnatii.mom.hanger.vo.query.StorageTaskQueryVo;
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
 * 存储杆呼叫任务主表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/storage-task")
@Tag(name = "存储杆呼叫任务主表")
public class StorageTaskController {

    private final StorageTaskBiz biz;

    private final StorageTaskService service;

    @Autowired(required = false)
    public StorageTaskController(StorageTaskBiz biz, StorageTaskService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成存储杆呼叫任务主表
     *
     * @param postStorageTaskVo 生成存储杆呼叫任务主表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增存储杆呼叫任务主表")
    public RestResult<String> add(@RequestBody @Valid StorageTaskPostVo postStorageTaskVo) {
        // 1、数据转换
        StorageTaskAddDto addDto = StorageTaskMapper.INSTANCE.postVo2Dto(postStorageTaskVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新存储杆呼叫任务主表
     *
     * @param putStorageTaskVo 更新存储杆呼叫任务主表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新存储杆呼叫任务主表")
    public RestResult<String> update(@RequestBody @Valid StorageTaskPutVo putStorageTaskVo) {

        // 1、更新处理
        StorageTaskModifyDto modifyDto = StorageTaskMapper.INSTANCE.putVo2Dto(putStorageTaskVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除存储杆呼叫任务主表
     *
     * @param id 存储杆呼叫任务主表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除存储杆呼叫任务主表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询存储杆呼叫任务主表列表
     *
     * @param queryStorageTaskVo 查询存储杆呼叫任务主表vo
     * @return 存储杆呼叫任务主表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询存储杆呼叫任务主表列表")
    public RestResult<List<StorageTaskGetVo>> queryPage(@RequestBody @Valid StorageTaskQueryVo queryStorageTaskVo) {

        //1、信息转换处理
        StorageTaskQueryDto queryStorageTaskDto = StorageTaskMapper.INSTANCE.queryVo2Dto(queryStorageTaskVo);

        //2、查询处理
        PageInfo<StorageTaskViewDto> pageInfo = biz.queryStorageTaskPage(queryStorageTaskDto);

        List<StorageTaskGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = StorageTaskMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询存储杆呼叫任务主表列表（不分页）
     *
     * @param queryStorageTaskVo 查询存储杆呼叫任务主表vo
     * @return 存储杆呼叫任务主表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询存储杆呼叫任务主表列表")
    public RestResult<List<StorageTaskGetVo>> queryList(@RequestBody @Valid StorageTaskQueryVo queryStorageTaskVo) {

        //1、信息转换处理
        StorageTaskQueryDto queryStorageTaskDto = StorageTaskMapper.INSTANCE.queryVo2Dto(queryStorageTaskVo);

        //2、查询处理
        List<StorageTask> viewDtoList = biz.queryList(queryStorageTaskDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<StorageTaskGetVo> getVoList = StorageTaskMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询存储杆呼叫任务主表详情
     *
     * @param id 存储杆呼叫任务主表ID
     * @return 存储杆呼叫任务主表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据存储杆呼叫任务主表ID查询存储杆呼叫任务主表详情")
    public RestResult<StorageTaskGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        StorageTask viewStorageTaskDto = biz.queryById(id);
        if (viewStorageTaskDto == null) {
            return RestResult.success(null);
        }

        StorageTaskGetVo getStorageTaskVo = StorageTaskMapper.INSTANCE.entity2Vo(viewStorageTaskDto);
        return RestResult.success(getStorageTaskVo);
    }


    /**
     * 出库方案查询历史呼叫任务数据列表信息
     *
     * @param queryStorageTaskVo 出库方案查询历史呼叫任务列表信息vo
     * @return 出库方案查询历史呼叫任务数据列表
     */
    @PostMapping("/queryByOldModel")
    @Operation(summary = "出库方案查询历史呼叫任务数据列表")
    public RestResult<List<StorageTaskGetVo>> queryByOldModel(@RequestBody @Valid StorageTaskQueryVo queryStorageTaskVo) {

        //1、信息转换处理
        StorageTaskQueryDto queryStorageTaskDto = StorageTaskMapper.INSTANCE.queryVo2Dto(queryStorageTaskVo);

        //2、查询处理
        PageInfo<StorageTaskViewDto> pageInfo = service.queryStorageTaskModel(queryStorageTaskDto);

        List<StorageTaskGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = StorageTaskMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

}
