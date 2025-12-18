package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.PrePlanConfPrintAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanConfPrintModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanConfPrintQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfPrintViewDto;
import com.cnatii.mom.product.biz.PrePlanConfPrintBiz;
import com.cnatii.mom.product.entity.PrePlanConfPrint;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PrePlanConfPrintMapper;
import com.cnatii.mom.product.service.PrePlanConfPrintService;
import com.cnatii.mom.product.vo.input.PrePlanConfPrintPostVo;
import com.cnatii.mom.product.vo.input.PrePlanConfPrintPutVo;
import com.cnatii.mom.product.vo.output.PrePlanConfPrintGetVo;
import com.cnatii.mom.product.vo.query.PrePlanConfPrintQueryVo;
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
 * 产前任务-菲票表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-plan-conf-print")
@Tag(name = " 产前任务-菲票表")
public class PrePlanConfPrintController {

    @Resource
    private PrePlanConfPrintBiz biz;

    @Resource
    private PrePlanConfPrintService service;

    /**
     * 生成 产前任务-菲票表
     *
     * @param postPrePlanConfPrintVo 生成 产前任务-菲票表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增 产前任务-菲票表")
    public RestResult<String> add(@RequestBody @Valid PrePlanConfPrintPostVo postPrePlanConfPrintVo) {

        // 1、新增处理
        PrePlanConfPrintAddDto addDto = PrePlanConfPrintMapper.INSTANCE.postVo2Dto(postPrePlanConfPrintVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新 产前任务-菲票表
     *
     * @param putPrePlanConfPrintVo 更新 产前任务-菲票表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新 产前任务-菲票表")
    public RestResult<String> update(@RequestBody @Valid PrePlanConfPrintPutVo putPrePlanConfPrintVo) {

        // 1、更新处理
        PrePlanConfPrintModifyDto modifyDto = PrePlanConfPrintMapper.INSTANCE.putVo2Dto(putPrePlanConfPrintVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除 产前任务-菲票表
     *
     * @param id 产前任务-菲票表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除 产前任务-菲票表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询 产前任务-菲票表列表
     *
     * @param queryPrePlanConfPrintVo 查询 产前任务-菲票表vo
     * @return 产前任务-菲票表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询 产前任务-菲票表列表")
    public RestResult<List<PrePlanConfPrintGetVo>> queryPage(@RequestBody @Valid PrePlanConfPrintQueryVo queryPrePlanConfPrintVo) {

        //1、信息转换处理
        PrePlanConfPrintQueryDto queryPrePlanConfPrintDto = PrePlanConfPrintMapper.INSTANCE.queryVo2Dto(queryPrePlanConfPrintVo);

        //2、查询处理
        PageInfo<PrePlanConfPrintViewDto> pageInfo = biz.queryPrePlanConfPrintPage(queryPrePlanConfPrintDto);

        List<PrePlanConfPrintGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanConfPrintMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询 产前任务-菲票表列表（不分页）
     *
     * @param queryPrePlanConfPrintVo 查询 产前任务-菲票表vo
     * @return 产前任务-菲票表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询 产前任务-菲票表列表")
    public RestResult<List<PrePlanConfPrintGetVo>> queryList(@RequestBody @Valid PrePlanConfPrintQueryVo queryPrePlanConfPrintVo) {

        //1、信息转换处理
        PrePlanConfPrintQueryDto queryPrePlanConfPrintDto = PrePlanConfPrintMapper.INSTANCE.queryVo2Dto(queryPrePlanConfPrintVo);

        //2、查询处理
        List<PrePlanConfPrint> viewDtoList = biz.queryList(queryPrePlanConfPrintDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PrePlanConfPrintGetVo> getVoList = PrePlanConfPrintMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询 产前任务-菲票表详情
     *
     * @param id 产前任务-菲票表ID
     * @return 产前任务-菲票表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据 产前任务-菲票表ID查询 产前任务-菲票表详情")
    public RestResult<PrePlanConfPrintGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PrePlanConfPrintViewDto viewPrePlanConfPrintDto = service.queryById(id);
        if (viewPrePlanConfPrintDto == null) {
            return RestResult.success(null);
        }

        PrePlanConfPrintGetVo getPrePlanConfPrintVo = PrePlanConfPrintMapper.INSTANCE.viewDto2Vo(viewPrePlanConfPrintDto);
        return RestResult.success(getPrePlanConfPrintVo);
    }


    /**
     * 更新打印次数
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/updatePrintNum")
    @Operation(summary = "更新打印次数")
    public RestResult<String> updatePrintNum(@RequestBody PrePlanConfPrintPostVo postVo){
        service.updatePrintNum(postVo.getPrintIdList());
        return RestResult.success("更新成功");
    }

}
