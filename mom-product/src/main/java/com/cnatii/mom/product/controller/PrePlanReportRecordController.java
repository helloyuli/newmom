package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.PrePlanReportRecordAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanReportRecordModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanReportRecordViewDto;
import com.cnatii.mom.product.biz.PrePlanReportRecordBiz;
import com.cnatii.mom.product.entity.PrePlanReportRecord;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PrePlanReportRecordMapper;
import com.cnatii.mom.product.service.PrePlanReportRecordService;
import com.cnatii.mom.product.vo.input.PrePlanReportRecordPostVo;
import com.cnatii.mom.product.vo.input.PrePlanReportRecordPutVo;
import com.cnatii.mom.product.vo.output.PrePlanReportRecordGetVo;
import com.cnatii.mom.product.vo.query.PrePlanReportRecordQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 产前任务报工记录表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-plan-report-record")
@Tag(name = "产前任务报工记录表")
public class PrePlanReportRecordController {

    @Resource
    private PrePlanReportRecordBiz biz;

    @Resource
    private PrePlanReportRecordService service;

    /**
     * 生成报工记录表
     *
     * @param postPrePlanReportRecordVo 生成报工记录表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增报工记录表")
    public RestResult<String> add(@RequestBody @Valid PrePlanReportRecordPostVo postPrePlanReportRecordVo) {
        // 1、新增处理
        PrePlanReportRecordAddDto addDto = PrePlanReportRecordMapper.INSTANCE.postVo2Dto(postPrePlanReportRecordVo);
        service.add(addDto);
        return RestResult.success("新增成功");
    }


    /**
     * 更新报工记录表
     *
     * @param putPrePlanReportRecordVo 更新报工记录表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新报工记录表")
    public RestResult<String> update(@RequestBody @Valid PrePlanReportRecordPutVo putPrePlanReportRecordVo) {

        // 1、更新处理
        PrePlanReportRecordModifyDto modifyDto = PrePlanReportRecordMapper.INSTANCE.putVo2Dto(putPrePlanReportRecordVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除报工记录表
     *
     * @param id 报工记录表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除报工记录表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询报工记录表列表
     *
     * @param queryPrePlanReportRecordVo 查询报工记录表vo
     * @return 报工记录表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询报工记录表列表")
    public RestResult<List<PrePlanReportRecordGetVo>> queryPage(@RequestBody @Valid PrePlanReportRecordQueryVo queryPrePlanReportRecordVo) {

        //1、信息转换处理
        PrePlanReportRecordQueryDto queryPrePlanReportRecordDto = PrePlanReportRecordMapper.INSTANCE.queryVo2Dto(queryPrePlanReportRecordVo);

        //2、查询处理
        PageInfo<PrePlanReportRecordViewDto> pageInfo = biz.queryPrePlanReportRecordPage(queryPrePlanReportRecordDto);

        List<PrePlanReportRecordGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanReportRecordMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询报工记录表列表（不分页）
     *
     * @param queryPrePlanReportRecordVo 查询报工记录表vo
     * @return 报工记录表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询报工记录表列表")
    public RestResult<List<PrePlanReportRecordGetVo>> queryList(@RequestBody @Valid PrePlanReportRecordQueryVo queryPrePlanReportRecordVo) {

        //1、信息转换处理
        PrePlanReportRecordQueryDto queryPrePlanReportRecordDto = PrePlanReportRecordMapper.INSTANCE.queryVo2Dto(queryPrePlanReportRecordVo);

        //2、查询处理
        List<PrePlanReportRecord> viewDtoList = biz.queryList(queryPrePlanReportRecordDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PrePlanReportRecordGetVo> getVoList = PrePlanReportRecordMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询报工记录表详情
     *
     * @param id 报工记录表ID
     * @return 报工记录表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据报工记录表ID查询报工记录表详情")
    public RestResult<PrePlanReportRecordGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PrePlanReportRecord viewPrePlanReportRecordDto = biz.queryById(id);
        if (viewPrePlanReportRecordDto == null) {
            return RestResult.success(null);
        }

        PrePlanReportRecordGetVo getPrePlanReportRecordVo = PrePlanReportRecordMapper.INSTANCE.entity2Vo(viewPrePlanReportRecordDto);
        return RestResult.success(getPrePlanReportRecordVo);
    }

}
