package com.cnatii.mom.product.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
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
import com.cnatii.mom.product.vo.output.PrePlanReportRecordGetVo;
import com.cnatii.mom.product.vo.query.PrePlanReportRecordQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * app-产前报工记录表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE +"/pre-plan-report-record")
@Tag(name = "app-产前报工记录表")
public class OutPrePlanReportRecordController {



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
     * 批量新增报工记录表
     *
     * @param postPrePlanReportRecordVoList 批量新增报工记录表
     * @return 新增结果
     */
    @PostMapping("/batchCreate")
    @Operation(summary = "批量新增报工记录表")
    public RestResult<String> batchCreate(@RequestBody @Valid List<PrePlanReportRecordPostVo> postPrePlanReportRecordVoList) {
        // 1、新增处理
        service.batchCreate(postPrePlanReportRecordVoList);
        return RestResult.success("新增成功");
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
     * 批量生成报工记录表 (同安)
     *
     * @param prePlanReportRecordModifyDtos 生成报工记录表dto
     * @return 新增结果
     */
    @PostMapping("/taBatchCreate")
    @Operation(summary = "批量生成报工记录表 (同安)")
    public RestResult<String> taBatchAdd(@RequestBody @Valid List<PrePlanReportRecordModifyDto> prePlanReportRecordModifyDtos) {
        return service.taBatchAdd(prePlanReportRecordModifyDtos) ? RestResult.success("报工成功") : RestResult.fail("报工失败");
    }

    /**
     * 分页查询报工记录表列表 (同安)
     *
     * @param queryPrePlanReportRecordVo 查询报工记录表vo
     * @return 报工记录表列表
     */
    @PostMapping("/taQueryPage")
    @Operation(summary = "根据条件分页查询报工记录表列表")
    public RestResult<List<PrePlanReportRecordGetVo>> taQueryPage(@RequestBody @Valid PrePlanReportRecordQueryVo queryPrePlanReportRecordVo) {

        //1、信息转换处理
        PrePlanReportRecordQueryDto queryPrePlanReportRecordDto = PrePlanReportRecordMapper.INSTANCE.queryVo2Dto(queryPrePlanReportRecordVo);

        //2、查询处理
        PageInfo<PrePlanReportRecordViewDto> pageInfo = service.taQueryPage(queryPrePlanReportRecordDto);

        List<PrePlanReportRecordGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanReportRecordMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }



}
