package com.cnatii.mom.pdm.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskEmbroideryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskEmbroideryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskEmbroideryViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskEmbroideryBiz;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskEmbroidery;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskEmbroideryMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskEmbroideryService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskEmbroideryBatchUpdateDateVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskEmbroideryPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskEmbroideryGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskEmbroideryQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 开发订单印绣花任务表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-06-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-sampling-task-embroidery")
@Tag(name = "开发订单印绣花任务表")
public class ModelSamplingTaskEmbroideryController {

    private final ModelSamplingTaskEmbroideryBiz biz;
    private final ModelSamplingTaskEmbroideryService service;

    @Autowired(required = false)
    public ModelSamplingTaskEmbroideryController(ModelSamplingTaskEmbroideryBiz biz, ModelSamplingTaskEmbroideryService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 更新开发订单印绣花任务表
     *
     * @param putModelSamplingTaskEmbroideryVo 更新开发订单印绣花任务表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新开发订单印绣花任务表")
    public RestResult<String> update(@RequestBody @Valid ModelSamplingTaskEmbroideryPutVo putModelSamplingTaskEmbroideryVo) {

        // 1、更新处理
        ModelSamplingTaskEmbroideryModifyDto modifyDto = ModelSamplingTaskEmbroideryMapper.INSTANCE.putVo2Dto(putModelSamplingTaskEmbroideryVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 分页查询开发订单印绣花任务表列表
     *
     * @param queryVo 查询开发订单印绣花任务表vo
     * @return 开发订单印绣花任务表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询开发订单印绣花任务表列表")
    public RestResult<List<ModelSamplingTaskEmbroideryGetVo>> queryPage(@RequestBody @Valid ModelSamplingTaskEmbroideryQueryVo queryVo) {

        //1、信息转换处理
        ModelSamplingTaskEmbroideryQueryDto queryDto = ModelSamplingTaskEmbroideryMapper.INSTANCE.queryVo2Dto(queryVo);

        //2、查询处理
        PageInfo<ModelSamplingTaskEmbroideryViewDto> pageInfo = service.queryModelSamplingTaskEmbroideryPage(queryDto);

        List<ModelSamplingTaskEmbroideryGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelSamplingTaskEmbroideryMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询开发订单印绣花任务表列表（不分页）
     *
     * @param queryModelSamplingTaskEmbroideryVo 查询开发订单印绣花任务表vo
     * @return 开发订单印绣花任务表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询开发订单印绣花任务表列表")
    public RestResult<List<ModelSamplingTaskEmbroideryGetVo>> queryList(@RequestBody @Valid ModelSamplingTaskEmbroideryQueryVo queryModelSamplingTaskEmbroideryVo) {

        //1、信息转换处理
        ModelSamplingTaskEmbroideryQueryDto queryModelSamplingTaskEmbroideryDto = ModelSamplingTaskEmbroideryMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskEmbroideryVo);

        //2、查询处理
        List<ModelSamplingTaskEmbroidery> viewDtoList = biz.queryList(queryModelSamplingTaskEmbroideryDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelSamplingTaskEmbroideryGetVo> getVoList = ModelSamplingTaskEmbroideryMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询开发订单印绣花任务表详情
     *
     * @param id 开发订单印绣花任务表ID
     * @return 开发订单印绣花任务表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据开发订单印绣花任务表ID查询开发订单印绣花任务表详情")
    public RestResult<ModelSamplingTaskEmbroideryGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ModelSamplingTaskEmbroidery viewModelSamplingTaskEmbroideryDto = biz.queryById(id);
        if (viewModelSamplingTaskEmbroideryDto == null) {
            return RestResult.success(null);
        }

        ModelSamplingTaskEmbroideryGetVo getModelSamplingTaskEmbroideryVo = ModelSamplingTaskEmbroideryMapper.INSTANCE.entity2Vo(viewModelSamplingTaskEmbroideryDto);
        return RestResult.success(getModelSamplingTaskEmbroideryVo);
    }



    /**
     * 删除开发订单印绣花任务表详情
     *
     * @param id 开发订单印绣花任务表详情Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除开发订单印绣花任务表详情")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     *  批量删除开发订单印绣花任务表详情
     *
     * @param putVo vo
     * @return {@link Boolean }
     */
    @PostMapping("/batchDelete")
    @Operation(summary = "批量删除开发订单印绣花任务表详情")
    public RestResult<String> batchDelete(@RequestBody @Valid ModelSamplingTaskEmbroideryPutVo putVo){
        Boolean deleteFlg = service.batchDelete(putVo.getIdList());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 批量修改日期信息
     *
     * @param vo 批量修改日期VO
     * @return 修改结果
     */
    @PutMapping("/batchUpdateDates")
    @Operation(summary = "批量修改日期信息（送出时间、预计回期、实际回期），支持通过空字符串清空字段")
    public RestResult<String> batchUpdateDates(@RequestBody @Valid ModelSamplingTaskEmbroideryBatchUpdateDateVo vo) {
        Boolean updateFlg = service.batchUpdateDates(vo.getIdList(), vo.getSendOutTime(), vo.getExpectRecycleTime(), vo.getActualRecycleTime());
        return Boolean.TRUE.equals(updateFlg) ? RestResult.success("批量修改日期成功") : RestResult.fail("批量修改日期失败");
    }


    /**
     * 查询开发订单印绣花任务表列表（不分页）
     *
     * @param queryVo 查询开发订单印绣花任务表vo
     * @return 开发订单印绣花任务表列表
     */
    @PostMapping("/export")
    @Operation(summary = "根据条件查询开发订单印绣花任务表列表")
    public void export(@RequestBody @Valid ModelSamplingTaskEmbroideryQueryVo queryVo, HttpServletResponse response) {

        //1、信息转换处理
        ModelSamplingTaskEmbroideryQueryDto queryVo2Dto = ModelSamplingTaskEmbroideryMapper.INSTANCE.queryVo2Dto(queryVo);

        //2、查询处理
        service.export(queryVo2Dto,response);
    }
}
