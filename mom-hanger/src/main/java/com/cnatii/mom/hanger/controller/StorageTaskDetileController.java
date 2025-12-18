package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.biz.StorageTaskDetileBiz;
import com.cnatii.mom.common.hanger.dto.add.StorageTaskDetileAddDto;
import com.cnatii.mom.common.hanger.dto.modify.StorageTaskDetileModifyDto;
import com.cnatii.mom.common.hanger.dto.query.StorageTaskDetileQueryDto;
import com.cnatii.mom.common.hanger.dto.view.StorageTaskDetileViewDto;
import com.cnatii.mom.hanger.entity.StorageTaskDetile;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.StorageTaskDetileMapper;
import com.cnatii.mom.hanger.vo.input.StorageTaskDetilePostVo;
import com.cnatii.mom.hanger.vo.input.StorageTaskDetilePutVo;
import com.cnatii.mom.hanger.vo.output.StorageTaskDetileGetVo;
import com.cnatii.mom.hanger.vo.query.StorageTaskDetileQueryVo;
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
 * 存储杆呼叫任务从表（任务衣架） 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/storage-task-detile")
@Tag(name = "存储杆呼叫任务从表（任务衣架）")
public class StorageTaskDetileController {

    private final StorageTaskDetileBiz biz;

    @Autowired(required = false)
    public StorageTaskDetileController(StorageTaskDetileBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成存储杆呼叫任务从表（任务衣架）
     *
     * @param postStorageTaskDetileVo 生成存储杆呼叫任务从表（任务衣架）vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增存储杆呼叫任务从表（任务衣架）")
    public RestResult<String> add(@RequestBody @Valid StorageTaskDetilePostVo postStorageTaskDetileVo) {

        // 1、新增处理
        StorageTaskDetileAddDto addDto = StorageTaskDetileMapper.INSTANCE.postVo2Dto(postStorageTaskDetileVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新存储杆呼叫任务从表（任务衣架）
     *
     * @param putStorageTaskDetileVo 更新存储杆呼叫任务从表（任务衣架）vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新存储杆呼叫任务从表（任务衣架）")
    public RestResult<String> update(@RequestBody @Valid StorageTaskDetilePutVo putStorageTaskDetileVo) {

        // 1、更新处理
        StorageTaskDetileModifyDto modifyDto = StorageTaskDetileMapper.INSTANCE.putVo2Dto(putStorageTaskDetileVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除存储杆呼叫任务从表（任务衣架）
     *
     * @param id 存储杆呼叫任务从表（任务衣架）Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除存储杆呼叫任务从表（任务衣架）")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询存储杆呼叫任务从表（任务衣架）列表
     *
     * @param queryStorageTaskDetileVo 查询存储杆呼叫任务从表（任务衣架）vo
     * @return 存储杆呼叫任务从表（任务衣架）列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询存储杆呼叫任务从表（任务衣架）列表")
    public RestResult<List<StorageTaskDetileGetVo>> queryPage(@RequestBody @Valid StorageTaskDetileQueryVo queryStorageTaskDetileVo) {

        //1、信息转换处理
        StorageTaskDetileQueryDto queryStorageTaskDetileDto = StorageTaskDetileMapper.INSTANCE.queryVo2Dto(queryStorageTaskDetileVo);

        //2、查询处理
        PageInfo<StorageTaskDetileViewDto> pageInfo = biz.queryStorageTaskDetilePage(queryStorageTaskDetileDto);

        List<StorageTaskDetileGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = StorageTaskDetileMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询存储杆呼叫任务从表（任务衣架）列表（不分页）
     *
     * @param queryStorageTaskDetileVo 查询存储杆呼叫任务从表（任务衣架）vo
     * @return 存储杆呼叫任务从表（任务衣架）列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询存储杆呼叫任务从表（任务衣架）列表")
    public RestResult<List<StorageTaskDetileGetVo>> queryList(@RequestBody @Valid StorageTaskDetileQueryVo queryStorageTaskDetileVo) {

        //1、信息转换处理
        StorageTaskDetileQueryDto queryStorageTaskDetileDto = StorageTaskDetileMapper.INSTANCE.queryVo2Dto(queryStorageTaskDetileVo);

        //2、查询处理
        List<StorageTaskDetile> viewDtoList = biz.queryList(queryStorageTaskDetileDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<StorageTaskDetileGetVo> getVoList = StorageTaskDetileMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询存储杆呼叫任务从表（任务衣架）详情
     *
     * @param id 存储杆呼叫任务从表（任务衣架）ID
     * @return 存储杆呼叫任务从表（任务衣架）信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据存储杆呼叫任务从表（任务衣架）ID查询存储杆呼叫任务从表（任务衣架）详情")
    public RestResult<StorageTaskDetileGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        StorageTaskDetile viewStorageTaskDetileDto = biz.queryById(id);
        if (viewStorageTaskDetileDto == null) {
            return RestResult.success(null);
        }

        StorageTaskDetileGetVo getStorageTaskDetileVo = StorageTaskDetileMapper.INSTANCE.entity2Vo(viewStorageTaskDetileDto);
        return RestResult.success(getStorageTaskDetileVo);
    }

}
