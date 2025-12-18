package com.cnatii.mom.product.controller;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSON;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopCourseViewDto;
import com.cnatii.mom.product.biz.ModelWorkshopAllocationBiz;
import com.cnatii.mom.common.product.dto.add.ModelWorkshopAllocationAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkshopAllocationModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopAllocationQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopAllocationViewDto;
import com.cnatii.mom.product.entity.ModelWorkshopAllocation;
import com.cnatii.mom.product.mapper.ModelMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ModelWorkshopAllocationMapper;
import com.cnatii.mom.product.service.ModelWorkshopAllocationService;
import com.cnatii.mom.product.vo.input.ModelPutVo;
import com.cnatii.mom.product.vo.input.ModelWorkshopAllocationPostVo;
import com.cnatii.mom.product.vo.input.ModelWorkshopAllocationPutVo;
import com.cnatii.mom.product.vo.output.ModelWorkshopAllocationGetVo;
import com.cnatii.mom.product.vo.query.ModelWorkshopAllocationQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.collections4.map.HashedMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 款式-加工方案-工段分配表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2023-12-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-workshop-allocation")
@Tag(name = "款式-加工方案-工段分配表")
public class ModelWorkshopAllocationController {

    private final ModelWorkshopAllocationBiz biz;
    private final ModelWorkshopAllocationService service;

    @Autowired(required = false)
    public ModelWorkshopAllocationController(ModelWorkshopAllocationBiz biz, ModelWorkshopAllocationService service) {
        this.biz = biz;
        this.service = service;
    }



    @PostMapping("/getAllocationUser")
    @Operation(summary = "0.3.4-查询加工方案-用户")
    public RestResult<Object> getAllocationUser() {
        log.info("ModelWorkshopAllocationController#getAllocationUser");

        return RestResult.success(service.getAllocationUser());
    }


    /**
     * 查询基础数据的 已被设置的裁片流向模板
     * @return
     */
    @PostMapping("/allocationTemplate")
    @Operation(summary = "0.3.4-查询加工方案-流向任务分配模板")
    public RestResult<Object> allocationTemplate() {
        log.info("ModelWorkshopAllocationController#allocationTemplate");

        return RestResult.success(service.allocationTemplate());
    }

    /**
     * 0.3.4 ---> 根据加工方案主表id查询分配任务列表
     * @return
     */
    @PostMapping("/allocationListByWorkSchemeId")
    @Operation(summary = "0.3.4-根据加工方案主表id查询分配任务列表")
    public RestResult<List<ModelWorkshopAllocationGetVo>> allocationListByWorkSchemeId(@RequestBody ModelWorkshopAllocationQueryVo queryVo) {
        log.info("ModelWorkshopAllocationController#allocationListByWorkSchemeId,请求参数queryVo:{}",queryVo);

        String workSchemeId = queryVo.getWorkSchemeId();
        List<ModelWorkshopAllocationViewDto> modelWorkshopAllocationViewDtos =  service.allocationListByWorkSchemeId(workSchemeId);

        if (CollUtil.isEmpty(modelWorkshopAllocationViewDtos)){
            return RestResult.success(null);
        }

        List<ModelWorkshopAllocationGetVo> modelWorkshopAllocationGetVos = ModelWorkshopAllocationMapper.INSTANCE.viewDtoList2Vo(modelWorkshopAllocationViewDtos);

        return RestResult.success(modelWorkshopAllocationGetVos);
    }



    /**
     * 0.3.4--->保存审核加工方案信息
     *
     * @param putVo 更新VO
     * @return 更新结果
     */
    @RepeatSubmit
    @PutMapping("/saveAudited")
    @Operation(summary = "0.3.4--->保存审核加工方案信息 ")
    public RestResult<String> saveAudited(@RequestBody @Valid ModelWorkshopAllocationPutVo putVo) {
        log.info("ModelWorkshopAllocationController#saveAudited,请求参数信息为putVo:{}", JsonUtils.toJsonString(putVo));

        // 1、更新处理
        ModelWorkshopAllocationModifyDto modifyDto = ModelWorkshopAllocationMapper.INSTANCE.putVo2Dto(putVo);

        Boolean updateFlg = service.saveAudited(modifyDto);


        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @RepeatSubmit
    @PutMapping("/saveRevoke")
    @Operation(summary = "撤销审核")
    public RestResult<String> saveRevoke(@RequestBody @Valid ModelWorkshopAllocationPutVo putVo) {
        log.info("ModelWorkshopAllocationController#saveRevoke,请求参数信息为putVo:{}", JsonUtils.toJsonString(putVo));

        // 1、更新处理
        ModelWorkshopAllocationModifyDto modifyDto = ModelWorkshopAllocationMapper.INSTANCE.putVo2Dto(putVo);

        Boolean updateFlg = service.saveRevoke(modifyDto);


        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     *
     * 0.3.4 ---> 0.3.4-->查看加工方案-->任务id查询裁片动向信息
     *
     * @param id 加工方案主表id
     * @return
     */
    @GetMapping("/queryWorkSchemeAllocationByAllocationId/{id}")
    @Operation(summary = "0.3.4-->查看加工方案-->任务id查询裁片动向信息")
    public RestResult<Object> queryWorkSchemeAllocationByAllocationId(@PathVariable String id){
        log.info("ModelWorkshopAllocationController#queryWorkSchemeAllocationByAllocationId,请求参数信息为id:{}", id);

        return RestResult.success(service.queryWorkSchemeAllocationByAllocationId(id));
    }



    @RepeatSubmit
    @PutMapping("/updateAllocation")
    @Operation(summary = "0.3.4--->更改责任人 ")
    public RestResult<String> updateAllocation(@RequestBody @Valid ModelWorkshopAllocationPutVo putVo) {
        log.info("ModelWorkshopAllocationController#updateAllocation,请求参数信息为putVo:{}", JsonUtils.toJsonString(putVo));

        // 1、更新处理
        ModelWorkshopAllocationModifyDto modifyDto = ModelWorkshopAllocationMapper.INSTANCE.putVo2Dto(putVo);

        Boolean updateFlg = service.updateAllocation(modifyDto);


        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @RepeatSubmit
    @PutMapping("/update")
    @Operation(summary = "加工方案-工段分配表修改 ")
    public RestResult<String> update(@RequestBody @Valid ModelWorkshopAllocationPutVo putVo) {
        log.info("ModelWorkshopAllocationController#updateAllocation,请求参数信息为putVo:{}", JsonUtils.toJsonString(putVo));

        // 1、更新处理
        ModelWorkshopAllocationModifyDto modifyDto = ModelWorkshopAllocationMapper.INSTANCE.putVo2Dto(putVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PutMapping("/notUpholdCourse")
    @Operation(summary = "加工方案维护-删除不审核工段")
    public RestResult<String> notUpholdCourse(@RequestBody @Valid ModelWorkshopAllocationPutVo putVo) {

        // 1、更新处理
        ModelWorkshopAllocationModifyDto modifyDto = ModelWorkshopAllocationMapper.INSTANCE.putVo2Dto(putVo);

        Boolean updateFlg = service.notUpholdCourse(modifyDto);


        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @GetMapping("/queryAllocationCourse/{id}")
    @Operation(summary = "根据分配id查询已勾选的裁片数据")
    public RestResult<List<ObjectNode>> queryAllocationCourse(@PathVariable String id){

        return RestResult.success(service.queryAllocationCourse(id));
    }


    @GetMapping("/queryAllocationPartList/{id}")
    @Operation(summary = "根据分配id查询未勾选的裁片数据")
    public RestResult<List<ObjectNode>> queryAllocationPartList(@PathVariable String id){

        return RestResult.success(service.queryAllocationPartList(id));
    }

    @PostMapping("/saveAllocationCourse")
    @Operation(summary = "待审核-已审核---保存修改好的裁片流向")
    public RestResult<String> saveAllocationCourse(@RequestBody String param){

        return RestResult.success(service.saveAllocationCourse(param));
    }

}
