package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.PrePlanConfJobBiz;
import com.cnatii.mom.common.product.dto.add.PrePlanConfJobAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanConfJobModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanConfJobQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfJobViewDto;
import com.cnatii.mom.product.entity.PrePlanConfJob;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PrePlanConfJobMapper;
import com.cnatii.mom.product.vo.input.PrePlanConfJobPostVo;
import com.cnatii.mom.product.vo.input.PrePlanConfJobPutVo;
import com.cnatii.mom.product.vo.output.PrePlanConfJobGetVo;
import com.cnatii.mom.product.vo.query.PrePlanConfJobQueryVo;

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
 * 产前计划-当前计划任务表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-plan-conf-job")
@Tag(name = "产前计划-当前计划任务表")
public class PrePlanConfJobController {

    private final PrePlanConfJobBiz biz;

    @Autowired(required = false)
    public PrePlanConfJobController(PrePlanConfJobBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成产前计划-当前计划任务表
     *
     * @param postPrePlanConfJobVo 生成产前计划-当前计划任务表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增产前计划-当前计划任务表")
    public RestResult<String> add(@RequestBody @Valid PrePlanConfJobPostVo postPrePlanConfJobVo) {

        // 1、新增处理
        PrePlanConfJobAddDto addDto = PrePlanConfJobMapper.INSTANCE.postVo2Dto(postPrePlanConfJobVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新产前计划-当前计划任务表
     *
     * @param putPrePlanConfJobVo 更新产前计划-当前计划任务表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新产前计划-当前计划任务表")
    public RestResult<String> update(@RequestBody @Valid PrePlanConfJobPutVo putPrePlanConfJobVo) {

        // 1、更新处理
        PrePlanConfJobModifyDto modifyDto = PrePlanConfJobMapper.INSTANCE.putVo2Dto(putPrePlanConfJobVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除产前计划-当前计划任务表
     *
     * @param id 产前计划-当前计划任务表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除产前计划-当前计划任务表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询产前计划-当前计划任务表列表
     *
     * @param queryPrePlanConfJobVo 查询产前计划-当前计划任务表vo
     * @return 产前计划-当前计划任务表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询产前计划-当前计划任务表列表")
    public RestResult<List<PrePlanConfJobGetVo>> queryPage(@RequestBody @Valid PrePlanConfJobQueryVo queryPrePlanConfJobVo) {

        //1、信息转换处理
        PrePlanConfJobQueryDto queryPrePlanConfJobDto = PrePlanConfJobMapper.INSTANCE.queryVo2Dto(queryPrePlanConfJobVo);

        //2、查询处理
        PageInfo<PrePlanConfJobViewDto> pageInfo = biz.queryPrePlanConfJobPage(queryPrePlanConfJobDto);

        List<PrePlanConfJobGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanConfJobMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询产前计划-当前计划任务表列表（不分页）
     *
     * @param queryPrePlanConfJobVo 查询产前计划-当前计划任务表vo
     * @return 产前计划-当前计划任务表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询产前计划-当前计划任务表列表")
    public RestResult<List<PrePlanConfJobGetVo>> queryList(@RequestBody @Valid PrePlanConfJobQueryVo queryPrePlanConfJobVo) {

        //1、信息转换处理
        PrePlanConfJobQueryDto queryPrePlanConfJobDto = PrePlanConfJobMapper.INSTANCE.queryVo2Dto(queryPrePlanConfJobVo);

        //2、查询处理
        List<PrePlanConfJob> viewDtoList = biz.queryList(queryPrePlanConfJobDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PrePlanConfJobGetVo> getVoList = PrePlanConfJobMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询产前计划-当前计划任务表详情
     *
     * @param id 产前计划-当前计划任务表ID
     * @return 产前计划-当前计划任务表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据产前计划-当前计划任务表ID查询产前计划-当前计划任务表详情")
    public RestResult<PrePlanConfJobGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PrePlanConfJob viewPrePlanConfJobDto = biz.queryById(id);
        if (viewPrePlanConfJobDto == null) {
            return RestResult.success(null);
        }

        PrePlanConfJobGetVo getPrePlanConfJobVo = PrePlanConfJobMapper.INSTANCE.entity2Vo(viewPrePlanConfJobDto);
        return RestResult.success(getPrePlanConfJobVo);
    }

}
