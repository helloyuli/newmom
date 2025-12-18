package com.cnatii.mom.pdm.controller;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBomBiz;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskBomAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskBomModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskBomQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskBomViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskBom;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskBomMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskBomService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskBomPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskBomPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskBomGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskBomQueryVo;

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
 * 开发订单打样物料数据 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-06-08
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-sampling-task-bom")
@Tag(name = "开发订单打样物料数据")
public class ModelSamplingTaskBomController {

    private final ModelSamplingTaskBomBiz biz;
    private final ModelSamplingTaskBomService service;

    @Autowired(required = false)
    public ModelSamplingTaskBomController(ModelSamplingTaskBomBiz biz, ModelSamplingTaskBomService service) {
        this.biz = biz;
        this.service = service;
    }


//    /**
//     * 生成开发订单打样物料数据
//     *
//     * @param postModelSamplingTaskBomVo 生成开发订单打样物料数据vo
//     * @return 新增结果
//     */
//    @PostMapping("/create")
//    @Operation(summary = "新增开发订单打样物料数据")
//    public RestResult<String> add(@RequestBody @Valid ModelSamplingTaskBomPostVo postModelSamplingTaskBomVo) {
//
//        // 1、新增处理
//        ModelSamplingTaskBomAddDto addDto = ModelSamplingTaskBomMapper.INSTANCE.postVo2Dto(postModelSamplingTaskBomVo);
//
//        Boolean addFlg = biz.add(addDto);
//
//        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
//    }
//

    /**
     * 更新开发订单打样物料数据
     *
     * @param putModelSamplingTaskBomVo 更新开发订单打样物料数据vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新开发订单打样物料数据")
    public RestResult<String> update(@RequestBody @Valid ModelSamplingTaskBomPutVo putModelSamplingTaskBomVo) {

        // 1、更新处理
        ModelSamplingTaskBomModifyDto modifyDto = ModelSamplingTaskBomMapper.INSTANCE.putVo2Dto(putModelSamplingTaskBomVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 更新开发订单打样物料数据
     *
     * @param putModelSamplingTaskBomVo 更新开发订单打样物料数据vo
     * @return 更新结果
     */
    @PostMapping("/syncUpdateInventory")
    @Operation(summary = "自动更新库存(内部调用三放接口)")
    public RestResult<String> updateInventory(@RequestBody @Valid ModelSamplingTaskBomPutVo putModelSamplingTaskBomVo) {

        // 1、更新处理
        ModelSamplingTaskBomModifyDto modifyDto = ModelSamplingTaskBomMapper.INSTANCE.putVo2Dto(putModelSamplingTaskBomVo);

        Boolean updateFlg = service.updateInventory(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PostMapping("/batchSyncUpdateInventory")
    @Operation(summary = "批量自动更新库存(内部调用三放接口)")
    public RestResult<String> batchUpdateInventory(@RequestBody @Valid ModelSamplingTaskBomPutVo putModelSamplingTaskBomVo) {

        // 1、更新处理
        ModelSamplingTaskBomModifyDto modifyDto = ModelSamplingTaskBomMapper.INSTANCE.putVo2Dto(putModelSamplingTaskBomVo);

        Boolean updateFlg = service.batchUpdateInventory(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


//    /**
//     * 删除开发订单打样物料数据
//     *
//     * @param id 开发订单打样物料数据Id
//     * @return 删除结果
//     */
//    @DeleteMapping("/delete/{id}")
//    @Operation(summary = "删除开发订单打样物料数据")
//    public RestResult<String> delete(@PathVariable String id) {
//
//        Boolean deleteFlg = biz.delete(id);
//
//        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
//    }


    /**
     * 分页查询开发订单打样物料数据列表
     *
     * @param queryModelSamplingTaskBomVo 查询开发订单打样物料数据vo
     * @return 开发订单打样物料数据列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询开发订单打样物料数据列表")
    public RestResult<List<ModelSamplingTaskBomGetVo>> queryPage(@RequestBody @Valid ModelSamplingTaskBomQueryVo queryModelSamplingTaskBomVo) {

        //1、信息转换处理
        ModelSamplingTaskBomQueryDto queryModelSamplingTaskBomDto = ModelSamplingTaskBomMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskBomVo);

        //2、查询处理
        PageInfo<ModelSamplingTaskBomViewDto> pageInfo = biz.queryModelSamplingTaskBomPage(queryModelSamplingTaskBomDto);

        List<ModelSamplingTaskBomGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelSamplingTaskBomMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询开发订单打样物料数据列表（不分页）
     *
     * @param queryVo 查询开发订单打样物料数据vo
     * @return 开发订单打样物料数据列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询开发订单打样物料数据列表")
    public RestResult<List<ModelSamplingTaskBomGetVo>> queryTaskMaterialList(@RequestBody @Valid ModelSamplingTaskBomQueryVo queryVo) {
        //2、查询处理
        return RestResult.success(service.queryTaskMaterialList(queryVo));
    }


    @PostMapping("/queryTaskAndPreBomList")
    @Operation(summary = "根据条件查询开发订单打样物料数据列表(结合封样物料和其他物料)")
    public RestResult<List<ModelSamplingTaskBomGetVo>> queryTaskAndPreBomList(@RequestBody @Valid ModelSamplingTaskBomQueryVo queryVo) {
        //2、查询处理
        return RestResult.success(service.queryTaskAndPreBomList(queryVo));
    }


    /**
     * 查询开发订单打样物料数据详情
     *
     * @param id 开发订单打样物料数据ID
     * @return 开发订单打样物料数据信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据开发订单打样物料数据ID查询开发订单打样物料数据详情")
    public RestResult<ModelSamplingTaskBomGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ModelSamplingTaskBom viewModelSamplingTaskBomDto = biz.queryById(id);
        if (viewModelSamplingTaskBomDto == null) {
            return RestResult.success(null);
        }

        ModelSamplingTaskBomGetVo getModelSamplingTaskBomVo = ModelSamplingTaskBomMapper.INSTANCE.entity2Vo(viewModelSamplingTaskBomDto);
        return RestResult.success(getModelSamplingTaskBomVo);
    }



    /**
     *
     * 查询对应任务的部位、代码
     *
     * @param queryModelSamplingTaskBomVo 查询开发订单打样物料数据vo
     * @return 部位、代码列表
     * {
     *     "sampleingTaskId": ""
     * }
     */
    @PostMapping("/queryBomPartNameList")
    @Operation(summary = "查询对应任务的部位、代码")
    public RestResult<List<JSONObject>> queryBomPartNameList(@RequestBody @Valid ModelSamplingTaskBomQueryVo queryModelSamplingTaskBomVo) {

        //1、信息转换处理
        ModelSamplingTaskBomQueryDto queryModelSamplingTaskBomDto = ModelSamplingTaskBomMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskBomVo);
        //2、查询处理
        return RestResult.success(service.queryBomPartNameList(queryModelSamplingTaskBomDto));
    }

    /**
     *
     * 查询对应任务的部位、代码
     *
     * @param queryModelSamplingTaskBomVo 查询开发订单打样物料数据vo
     * @return 部位、代码列表
     * {
     *     "sampleingTaskId": ""
     * }
     */
    @PostMapping("/queryPartNameAndDefectList")
    @Operation(summary = "查询对应任务的部位、代码")
    public RestResult<List<JSONObject>> queryPartNameAndDefectList(@RequestBody @Valid ModelSamplingTaskBomQueryVo queryModelSamplingTaskBomVo) {

        //1、信息转换处理
        ModelSamplingTaskBomQueryDto queryModelSamplingTaskBomDto = ModelSamplingTaskBomMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskBomVo);
        //2、查询处理
        return RestResult.success(service.queryQualityRecord(queryModelSamplingTaskBomDto));
    }
    
}
