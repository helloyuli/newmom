package com.cnatii.mom.crop.controller;

import com.cnatii.mom.common.crop.dto.add.AllocationCropBedAddDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.crop.biz.InstructFromAllBiz;
import com.cnatii.mom.common.crop.dto.add.InstructFromAllAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFromAllModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFromAllQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFromAllViewDto;
import com.cnatii.mom.crop.entity.InstructFromAll;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.InstructFromAllMapper;
import com.cnatii.mom.crop.service.InstructFromAllService;
import com.cnatii.mom.crop.vo.input.AllocationCropBedPostVo;
import com.cnatii.mom.crop.vo.input.InstructFromAllPostVo;
import com.cnatii.mom.crop.vo.input.InstructFromAllPutVo;
import com.cnatii.mom.crop.vo.output.InstructFromAllGetVo;
import com.cnatii.mom.crop.vo.query.InstructFromAllQueryVo;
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
 * 裁剪指令任务表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-11-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instructFromAll")
@Tag(name = "裁剪指令任务表")
public class InstructFromAllController {

    private final InstructFromAllBiz biz;

    private final InstructFromAllService service;

    @Autowired(required = false)
    public InstructFromAllController(InstructFromAllBiz biz, InstructFromAllService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成裁剪指令任务表
     *
     * @param postInstructFromAllVo 生成裁剪指令任务表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增裁剪指令任务表")
    public RestResult<String> add(@RequestBody @Valid InstructFromAllPostVo postInstructFromAllVo) {
        log.info("InstructFromAllController#add,请求参数信息为postInstructFromAllVo:{}", JsonUtils.toJsonString(postInstructFromAllVo));

        // 1、新增处理
        InstructFromAllAddDto addDto = InstructFromAllMapper.INSTANCE.postVo2Dto(postInstructFromAllVo);


        InstructFromAll instructFromAll = biz.add(addDto);


        return instructFromAll != null ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新裁剪指令任务表
     *
     * @param putInstructFromAllVo 更新裁剪指令任务表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新裁剪指令任务表")
    public RestResult<String> update(@RequestBody @Valid InstructFromAllPutVo putInstructFromAllVo) {
        log.info("InstructFromAllController#update,请求参数信息为putInstructFromAllVo:{}", JsonUtils.toJsonString(putInstructFromAllVo));

        // 1、更新处理
        InstructFromAllModifyDto modifyDto = InstructFromAllMapper.INSTANCE.putVo2Dto(putInstructFromAllVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除裁剪指令任务表
     *
     * @param id 裁剪指令任务表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁剪指令任务表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("InstructFromAllController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁剪指令任务表列表
     *
     * @param queryInstructFromAllVo 查询裁剪指令任务表vo
     * @return 裁剪指令任务表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁剪指令任务表列表")
    public RestResult<List<InstructFromAllGetVo>> queryPage(@RequestBody @Valid InstructFromAllQueryVo queryInstructFromAllVo) {
        log.info("InstructFromAllController#queryPage,请求参数信息为queryInstructFromAllVo:{}", JsonUtils.toJsonString(queryInstructFromAllVo));

        //1、信息转换处理
        InstructFromAllQueryDto queryInstructFromAllDto = InstructFromAllMapper.INSTANCE.queryVo2Dto(queryInstructFromAllVo);

        //2、校验租户

        //3、查询处理
        PageInfo<InstructFromAllViewDto> pageInfo = service.queryPage(queryInstructFromAllDto);

        List<InstructFromAllGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = InstructFromAllMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁剪指令任务表列表（不分页）
     *
     * @param queryInstructFromAllVo 查询裁剪指令任务表vo
     * @return 裁剪指令任务表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁剪指令任务表列表")
    public RestResult<List<InstructFromAllGetVo>> queryList(@RequestBody @Valid InstructFromAllQueryVo queryInstructFromAllVo) {
        log.info("InstructFromAllController#queryList,请求参数信息为queryInstructFromAllVo:{}", JsonUtils.toJsonString(queryInstructFromAllVo));

        //1、信息转换处理
        InstructFromAllQueryDto queryInstructFromAllDto = InstructFromAllMapper.INSTANCE.queryVo2Dto(queryInstructFromAllVo);

        //2、校验租户

        //3、查询处理
        List<InstructFromAll> viewDtoList = biz.queryList(queryInstructFromAllDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<InstructFromAllGetVo> getVoList = InstructFromAllMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询裁剪指令任务表详情
     *
     * @param id 裁剪指令任务表ID
     * @return 裁剪指令任务表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁剪指令任务表ID查询裁剪指令任务表详情")
    public RestResult<InstructFromAllGetVo> queryById(@PathVariable String id) {
        log.info("InstructFromAllController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        InstructFromAllViewDto viewDto = service.queryById(id);
        if (viewDto == null) {
            return RestResult.success(null);
        }

        InstructFromAllGetVo getInstructFromAllVo = InstructFromAllMapper.INSTANCE.viewDto2Vo(viewDto);
        return RestResult.success(getInstructFromAllVo);
    }

    /**
     * 裁剪分配(批量分配，单条分配公用接口)
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/allocationCropBed")
    @Operation(summary = "裁剪分配(批量分配，单条分配公用接口)")
    public RestResult<String> allocationCropBed(@RequestBody @Valid AllocationCropBedPostVo postVo){
        log.info("InstructFromAllController#allocationCropBed,请求参数信息为postVo:{}", JsonUtils.toJsonString(postVo));

        AllocationCropBedAddDto allocationCropBedAddDto = InstructFromAllMapper.INSTANCE.allVo2Dto(postVo);

        Boolean jobFlag = service.allocationCropBed(allocationCropBedAddDto);
        return jobFlag?RestResult.success("分配成功"):RestResult.fail("分配失败");
    }

}
