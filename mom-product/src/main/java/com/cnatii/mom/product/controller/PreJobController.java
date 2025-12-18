package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.product.dto.add.PreJobAddDto;
import com.cnatii.mom.common.product.dto.modify.PreJobModifyDto;
import com.cnatii.mom.common.product.dto.query.PreJobQueryDto;
import com.cnatii.mom.common.product.dto.query.PreSampleMaterialManagementQueryDto;
import com.cnatii.mom.common.product.dto.view.PreJobViewDto;
import com.cnatii.mom.product.biz.PreJobBiz;
import com.cnatii.mom.product.entity.PreJob;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PreJobMapper;
import com.cnatii.mom.product.mapper.PreSampleMaterialManagementMapper;
import com.cnatii.mom.product.service.PreJobService;
import com.cnatii.mom.product.vo.input.PreJobPostVo;
import com.cnatii.mom.product.vo.input.PreJobPutVo;
import com.cnatii.mom.product.vo.output.PreJobGetVo;
import com.cnatii.mom.product.vo.output.TableUpdateColumnLogGetVo;
import com.cnatii.mom.product.vo.query.PreJobQueryVo;
import com.cnatii.mom.product.vo.query.PreSampleMaterialManagementQueryVo;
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
 * 产前任务 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-job")
@Tag(name = "产前任务")
public class PreJobController {

    @Resource
    private PreJobBiz biz;

    @Resource
    private PreJobService service;


    /**
     * 生成产前任务
     *
     * @param postPreJobVo 生成产前任务vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增产前任务")
    public RestResult<String> add(@RequestBody @Valid PreJobPostVo postPreJobVo) {

        // 1、新增处理
        PreJobAddDto addDto = PreJobMapper.INSTANCE.postVo2Dto(postPreJobVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新产前任务
     *
     * @param putPreJobVo 更新产前任务vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新产前任务")
    public RestResult<String> update(@RequestBody @Valid PreJobPutVo putPreJobVo) {

        // 1、更新处理
        PreJobModifyDto modifyDto = PreJobMapper.INSTANCE.putVo2Dto(putPreJobVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除产前任务
     *
     * @param id 产前任务Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除产前任务")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询产前任务列表
     *
     * @param queryPreJobVo 查询产前任务vo
     * @return 产前任务列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询产前任务列表")
    public RestResult<List<PreJobGetVo>> queryPage(@RequestBody @Valid PreJobQueryVo queryPreJobVo) {

        //1、信息转换处理
        PreJobQueryDto queryPreJobDto = PreJobMapper.INSTANCE.queryVo2Dto(queryPreJobVo);

        //2、查询处理
        PageInfo<PreJobViewDto> pageInfo = service.queryPage(queryPreJobDto);

        List<PreJobGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PreJobMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询产前任务列表（不分页）
     *
     * @param queryPreJobVo 查询产前任务vo
     * @return 产前任务列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询产前任务列表")
    public RestResult<List<PreJobGetVo>> queryList(@RequestBody @Valid PreJobQueryVo queryPreJobVo) {

        //1、信息转换处理
        PreJobQueryDto queryPreJobDto = PreJobMapper.INSTANCE.queryVo2Dto(queryPreJobVo);

        //2、查询处理
        List<PreJob> viewDtoList = biz.queryList(queryPreJobDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PreJobGetVo> getVoList = PreJobMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询产前任务详情
     *
     * @param id 产前任务ID
     * @return 产前任务信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据产前任务ID查询产前任务详情")
    public RestResult<PreJobGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PreJobViewDto viewPreJobDto = service.queryById(id);
        if (viewPreJobDto == null) {
            return RestResult.success(null);
        }

        PreJobGetVo getPreJobVo = PreJobMapper.INSTANCE.viewDto2Vo(viewPreJobDto);
        return RestResult.success(getPreJobVo);
    }

    /**
     * 分页查询产前任务列表 (同安)
     *
     * @param queryPreJobVo 查询产前任务vo
     * @return 产前任务列表
     */
    @PostMapping("/taPage")
    @Operation(summary = "根据条件分页查询产前任务列表 (同安)")
    public RestResult<List<PreJobGetVo>> taQueryPage(@RequestBody @Valid PreJobQueryVo queryPreJobVo) {
        // 1、查询处理
        PageInfo<PreJobViewDto> pageInfo = service.taQueryPage(PreJobMapper.INSTANCE.queryVo2Dto(queryPreJobVo));

        // 2、信息转换处理
        List<PreJobGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PreJobMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }
        return RestResult.success(getVoList, PageMapper.INSTANCE.mapping(pageInfo));
    }

    /**
     * 产前任务确认 (同安)
     *
     * @param putPreJobVo 产前任务确认提交vo
     * @return 确认结果
     */
    @PostMapping("/taPreTaskConfirmation")
    @Operation(summary = "产前任务确认(同安)")
    public RestResult<String> taPreTaskConfirmation(@RequestBody @Valid PreJobPutVo putPreJobVo) {
        return service.taPreTaskConfirmation(PreJobMapper.INSTANCE.putVo2Dto(putPreJobVo)) ?
                RestResult.success("确认成功") : RestResult.fail("确认失败");
    }


    /**
     * 新增产前品检分页查询产前任务信息 (同安)
     *
     * @param queryPreJobVo 查询产前任务vo
     * @return 产前任务列表
     */
    @PostMapping("/taAddInspectPage")
    @Operation(summary = "新增产前品检分页查询产前任务信息 (同安)")
    public RestResult<List<PreJobGetVo>> taAddInspectPage(@RequestBody @Valid PreJobQueryVo queryPreJobVo) {
        // 1、查询处理
        PageInfo<PreJobViewDto> pageInfo = service.taAddInspectPage(PreJobMapper.INSTANCE.queryVo2Dto(queryPreJobVo));

        // 2、信息转换处理
        List<PreJobGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PreJobMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }
        return RestResult.success(getVoList, PageMapper.INSTANCE.mapping(pageInfo));
    }


    /**
     * 更新产前任务(同安)
     *
     * @param putPreJobVo 更新产前任务vo
     * @return 更新结果
     */
    @PutMapping("/taUpdate")
    @Operation(summary = "更新产前任务(同安)")
    public RestResult<String> taUpdate(@RequestBody @Valid PreJobPutVo putPreJobVo) {

        // 1、更新处理
        PreJobModifyDto modifyDto = PreJobMapper.INSTANCE.putVo2Dto(putPreJobVo);

        Boolean updateFlg = service.taUpdate(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }



    @PostMapping("/queryUpdateColumnLogList")
    @Operation(summary = "查询字段更改记录")
    public RestResult<List<TableUpdateColumnLogGetVo>> queryUpdateColumnLogList(@RequestBody @Valid PreJobQueryVo preJobQueryVo) {

        //1、信息转换处理
        PreJobQueryDto preJobQueryDto = PreJobMapper.INSTANCE.queryVo2Dto(preJobQueryVo);

        //2、查询处理
        List<TableUpdateColumnLogGetVo> updateColumnLogList = service.queryUpdateColumnLogList(preJobQueryDto);

        return RestResult.success(updateColumnLogList);
    }



    @PutMapping("/updatePrePlanSize")
    @Operation(summary = "按照尺码分类-编辑产前尺码数据(同安)")
    @RepeatSubmit
    public RestResult<String> updatePrePlanSize(@RequestBody String param) {
        // 1、更新处理
        Boolean updateFlg = service.updatePrePlanSize(param);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


}
