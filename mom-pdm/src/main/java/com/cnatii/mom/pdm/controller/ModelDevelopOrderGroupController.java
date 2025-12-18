package com.cnatii.mom.pdm.controller;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.pdm.dto.add.ModelDevelopOrderGroupAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelDevelopOrderGroupModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDevelopOrderGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityMeasureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDevelopOrderGroupViewDto;
import com.cnatii.mom.pdm.biz.ModelDevelopOrderGroupBiz;
import com.cnatii.mom.pdm.entity.ModelDevelopOrderGroup;
import com.cnatii.mom.pdm.mapper.ModelDevelopOrderGroupMapper;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskQualityMeasureMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.ModelDevelopOrderGroupService;
import com.cnatii.mom.pdm.vo.input.ModelDevelopOrderGroupPostVo;
import com.cnatii.mom.pdm.vo.input.ModelDevelopOrderGroupPutVo;
import com.cnatii.mom.pdm.vo.output.ModelDevelopOrderGroupGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureGetVo;
import com.cnatii.mom.pdm.vo.query.ModelDevelopOrderGroupDeliveryVo;
import com.cnatii.mom.pdm.vo.query.ModelDevelopOrderGroupQueryVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQualityMeasureQueryVo;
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
 * 开发订单货号表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-06-05
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-develop-order-group")
@Tag(name = "开发订单货号表")
public class ModelDevelopOrderGroupController {

    private final ModelDevelopOrderGroupBiz biz;
    private final ModelDevelopOrderGroupService service;

    @Autowired(required = false)
    public ModelDevelopOrderGroupController(ModelDevelopOrderGroupBiz biz, ModelDevelopOrderGroupService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成开发订单货号表
     *
     * @param postModelDevelopOrderGroupVo 生成开发订单货号表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增开发订单货号表")
    public RestResult<String> add(@RequestBody @Valid ModelDevelopOrderGroupPostVo postModelDevelopOrderGroupVo) {

        // 1、新增处理
        ModelDevelopOrderGroupAddDto addDto = ModelDevelopOrderGroupMapper.INSTANCE.postVo2Dto(postModelDevelopOrderGroupVo);

        Boolean addFlg = service.addModelDevelopOrderGroup(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新开发订单货号表
     *
     * @param putModelDevelopOrderGroupVo 更新开发订单货号表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新开发订单货号表")
    public RestResult<String> update(@RequestBody @Valid ModelDevelopOrderGroupPutVo putModelDevelopOrderGroupVo) {

        // 1、更新处理
        ModelDevelopOrderGroupModifyDto modifyDto = ModelDevelopOrderGroupMapper.INSTANCE.putVo2Dto(putModelDevelopOrderGroupVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除开发订单货号表
     *
     * @param id 开发订单货号表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除开发订单货号表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询开发订单货号表列表
     *
     * @param queryModelDevelopOrderGroupVo 查询开发订单货号表vo
     * @return 开发订单货号表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询开发订单货号表列表")
    public RestResult<List<ModelDevelopOrderGroupGetVo>> queryPage(@RequestBody @Valid ModelDevelopOrderGroupQueryVo queryModelDevelopOrderGroupVo) {

        //1、信息转换处理
        ModelDevelopOrderGroupQueryDto queryModelDevelopOrderGroupDto = ModelDevelopOrderGroupMapper.INSTANCE.queryVo2Dto(queryModelDevelopOrderGroupVo);

        //2、查询处理
        PageInfo<ModelDevelopOrderGroupViewDto> pageInfo = biz.queryModelDevelopOrderGroupPage(queryModelDevelopOrderGroupDto);

        List<ModelDevelopOrderGroupGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelDevelopOrderGroupMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


//    /**
//     * 查询开发订单货号表列表（不分页）
//     *
//     * @param queryModelDevelopOrderGroupVo 查询开发订单货号表vo
//     * @return 开发订单货号表列表
//     */
//    @PostMapping("/queryList")
//    @Operation(summary = "根据条件查询开发订单货号表列表")
//    public RestResult<List<ModelDevelopOrderGroupGetVo>> queryList(@RequestBody @Valid ModelDevelopOrderGroupQueryVo queryModelDevelopOrderGroupVo) {
//
//        //1、信息转换处理
//        ModelDevelopOrderGroupQueryDto queryModelDevelopOrderGroupDto = ModelDevelopOrderGroupMapper.INSTANCE.queryVo2Dto(queryModelDevelopOrderGroupVo);
//
//        //2、查询处理
//        List<ModelDevelopOrderGroup> viewDtoList = biz.queryList(queryModelDevelopOrderGroupDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<ModelDevelopOrderGroupGetVo> getVoList = ModelDevelopOrderGroupMapper.INSTANCE.entityList2VoList(viewDtoList);
//        return RestResult.success(getVoList);
//    }


    /**
     * 查询开发订单货号表详情
     *
     * @param id 开发订单货号表ID
     * @return 开发订单货号表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据开发订单货号表ID查询开发订单货号表详情")
    public RestResult<ModelDevelopOrderGroupGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ModelDevelopOrderGroup viewModelDevelopOrderGroupDto = biz.queryById(id);
        if (viewModelDevelopOrderGroupDto == null) {
            return RestResult.success(null);
        }

        ModelDevelopOrderGroupGetVo getModelDevelopOrderGroupVo = ModelDevelopOrderGroupMapper.INSTANCE.entity2Vo(viewModelDevelopOrderGroupDto);
        return RestResult.success(getModelDevelopOrderGroupVo);
    }




//    /**
//     * 分页订单细码列表
//     *
//     */
//    @PostMapping("/measurePageTitle")
//    @Operation(summary = "订单细码列表")
//    public RestResult<JSONObject> measurePageTitle(@RequestBody @Valid ModelDevelopOrderGroupQueryVo queryVo) {
//
//        //1、信息转换处理
//        ModelDevelopOrderGroupQueryDto queryModelDevelopOrderGroupDto = ModelDevelopOrderGroupMapper.INSTANCE.queryVo2Dto(queryVo);
//
//        //2、查询处理
//        JSONObject returnObject = service.measurePageTitle(queryModelDevelopOrderGroupDto);
//        return RestResult.success(returnObject);
//    }
    /**
     * 分页订单细码列表
     *
     */
    @PostMapping("/measurePage")
    @Operation(summary = "订单细码列表")
    public RestResult<List<JSONObject>> measurePage(@RequestBody @Valid ModelDevelopOrderGroupQueryVo queryVo) {

        //1、信息转换处理
        ModelDevelopOrderGroupQueryDto queryModelDevelopOrderGroupDto = ModelDevelopOrderGroupMapper.INSTANCE.queryVo2Dto(queryVo);

        //2、查询处理
        PageInfo<JSONObject> pageInfo = service.measurePage(queryModelDevelopOrderGroupDto);
        if (pageInfo == null){
            return RestResult.success(null);
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }


    @PostMapping("/delivery")
    @Operation(summary = "订单细码-送出")
    public RestResult<String> measureDelivery(@RequestBody @Valid ModelDevelopOrderGroupDeliveryVo queryVo) {
        service.measureDelivery(queryVo);
        return RestResult.success("送出成功");
    }


    /**
     * 确认开发订单货号表
     * @param param
     * @return
     * {
     *     "id": "",
     *     "sizeType": "routine",
     *     "sizeList": [
     *         {
     *             "measure": "M",
     *             "quantity": 1
     *         },
     *         {
     *             "measure": "L",
     *             "quantity": 1
     *         }
     *     ]
     * }
     */
    @PutMapping("/updateDetailSize")
    @Operation(summary = "按照尺码分类-编辑细码数据")
    @RepeatSubmit
    public RestResult<String> updateDetailSize(@RequestBody  String param) {
        // 1、更新处理
        Boolean updateFlg = service.updateDetailSize(param);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 确认开发订单货号表
     * @param putModelDevelopOrderGroupVo
     * @return
     */
    @PutMapping("/confirm")
    @Operation(summary = "确认开发订单货号表")
    @RepeatSubmit
    public RestResult<String> confirm(@RequestBody @Valid ModelDevelopOrderGroupPutVo putModelDevelopOrderGroupVo) {
        // 1、更新处理
        Boolean updateFlg = service.batchConfirm(ModelDevelopOrderGroupModifyDto.builder().idList(List.of(putModelDevelopOrderGroupVo.getId())).build());

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 批量确认开发订单货号表
     * @param putModelDevelopOrderGroupVo
     * @return
     */
    @PutMapping("/batchConfirm")
    @Operation(summary = "批量确认开发订单货号表")
    @RepeatSubmit
    public RestResult<String> batchConfirm(@RequestBody @Valid ModelDevelopOrderGroupPutVo putModelDevelopOrderGroupVo) {
        // 1、更新处理
        ModelDevelopOrderGroupModifyDto modifyDto = ModelDevelopOrderGroupMapper.INSTANCE.putVo2Dto(putModelDevelopOrderGroupVo);
        Boolean updateFlg = service.batchConfirm(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     *  批量确认开发订单货号表-长汀
     *
     * @param putModelDevelopOrderGroupVo vo
     * @return {@link RestResult }<{@link String }>
     */
    @PutMapping("/ctBatchConfirm")
    @Operation(summary = "批量确认开发订单货号表-长汀")
    @RepeatSubmit
    public RestResult<String> ctBatchConfirm(@RequestBody @Valid ModelDevelopOrderGroupPutVo putModelDevelopOrderGroupVo) {
        // 1、更新处理
        ModelDevelopOrderGroupModifyDto modifyDto = ModelDevelopOrderGroupMapper.INSTANCE.putVo2Dto(putModelDevelopOrderGroupVo);
        Boolean updateFlg = service.ctBatchConfirm(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     *  确认开发订单货号表-长汀
     *
     * @param vo 更新vo
     * @return {@link RestResult }<{@link String }>
     */
    @PutMapping("/ctConfirm")
    @Operation(summary = "确认开发订单货号表-长汀")
    @RepeatSubmit
    public RestResult<String> ctConfirm(@RequestBody @Valid ModelDevelopOrderGroupPutVo vo) {
        // 1、更新处理
        Boolean updateFlg = service.ctBatchConfirm(ModelDevelopOrderGroupModifyDto.builder().idList(List.of(vo.getId())).build());
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PostMapping("/exportDevelopOrderGroup")
    @Operation(summary = "导出开发订单货号表")
    @RepeatSubmit
    public void exportDevelopOrderGroup(@RequestBody @Valid ModelDevelopOrderGroupQueryVo queryVo, HttpServletResponse response) {
        // 1.信息转换
        ModelDevelopOrderGroupQueryDto queryDto = ModelDevelopOrderGroupMapper.INSTANCE.queryVo2Dto(queryVo);

        service.exportDevelopOrderGroup(queryDto, response);


    }


    @PostMapping("/querySizeGroupListBatch")
    @Operation(summary = "批量查询样衣码规格打印数据")
    public RestResult<List<ModelSamplingTaskQualityMeasureGetVo>> querySizeGroupListBatch(@RequestBody @Valid ModelDevelopOrderGroupQueryVo queryVo) {
        // 信息转换处理
        return RestResult.success(service.querySizeGroupListBatch(queryVo));
    }
}
