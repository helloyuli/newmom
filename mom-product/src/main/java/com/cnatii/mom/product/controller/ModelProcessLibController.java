package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.product.dto.add.ModelProcessLibDeleteLineViewDto;
import com.cnatii.mom.common.product.dto.add.ModelProcessLibLineToAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelProcessLibModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelProcessLibQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibShowViewDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibViewDto;
import com.cnatii.mom.product.mapper.ModelPartMapper;
import com.cnatii.mom.product.mapper.ModelProcessLibMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelProcessLibService;
import com.cnatii.mom.product.vo.input.ModelProcessLibAddVo;
import com.cnatii.mom.product.vo.input.ModelProcessLibDeleteLinePostVo;
import com.cnatii.mom.product.vo.input.ModelProcessLibLineToPostVo;
import com.cnatii.mom.product.vo.input.ModelProcessLibPutVo;
import com.cnatii.mom.product.vo.output.ModelProcessLibGetNewVo;
import com.cnatii.mom.product.vo.output.ModelProcessLibGetVo;
import com.cnatii.mom.product.vo.output.ModelProcessLibShowGetVo;
import com.cnatii.mom.product.vo.query.ModelProcessLibQueryVo;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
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
 * 款式信息-工序表 前端控制器
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-process-lib")
@Tag(name = "款式信息-工序表")
public class ModelProcessLibController {

    private final ModelProcessLibService modelProcessLibService;

    @Autowired(required = false)
    public ModelProcessLibController(ModelProcessLibService modelProcessLibService) {
        this.modelProcessLibService = modelProcessLibService;
    }



    /**
     * @describe 获取最新阶段工序
     * @author sxm
     * @date 2024/1/8 15:38
     **/
    @GetMapping("/getLatestStage/{modelId}")
    @Operation(summary = "获取最新阶段")
    public RestResult<JSONObject> getLatestStage(@PathVariable String modelId) {
        return RestResult.success(modelProcessLibService.getLatestStage(modelId));
    }


    /**
     * 更新款式信息-工序表
     *
     * @param putModelProcessLibVo 更新款式信息-工序表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式信息-工序表")
    public RestResult<String> update(@RequestBody @Valid ModelProcessLibPutVo putModelProcessLibVo) {
        log.info("ModelProcessLibController#update,请求参数信息为putModelProcessLibVo:{}", JsonUtils.toJsonString(putModelProcessLibVo));

        // 1、更新处理
        ModelProcessLibModifyDto modifyDto = ModelProcessLibMapper.INSTANCE.putVo2Dto(putModelProcessLibVo);


        Boolean updateFlg = modelProcessLibService.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式信息-工序表
     *
     * @param id 款式信息-工序表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式信息-工序表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("ModelProcessLibController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = modelProcessLibService.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式信息-工序表列表
     *
     * @param queryModelProcessLibVo 查询款式信息-工序表vo
     * @return 款式信息-工序表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式信息-工序表列表")
    public RestResult<List<ModelProcessLibGetNewVo>> queryPage(@RequestBody @Valid ModelProcessLibQueryVo queryModelProcessLibVo) {
        log.info("ModelProcessLibController#queryPage,请求参数信息为queryModelProcessLibVo:{}", JsonUtils.toJsonString(queryModelProcessLibVo));

        //1、信息转换处理
        ModelProcessLibQueryDto queryModelProcessLibDto = ModelProcessLibMapper.INSTANCE.queryVo2Dto(queryModelProcessLibVo);
        queryModelProcessLibDto.setSortColumn("+sortNumber,-createTime,-id");
        //3、查询处理
        PageInfo<ModelProcessLibViewDto> pageInfo = modelProcessLibService.queryPage(queryModelProcessLibDto);

        List<ModelProcessLibGetNewVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelPartMapper.INSTANCE.viewDtoList2NewVo(pageInfo.getList());
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        return RestResult.success(getVoList, page);
    }

    //todo 等和前端确认删除
//    /**
//     * 查询款式信息-工序表列表（不分页）
//     * 参数模板:
//     * {
//     *     "id":"123456",                 款式ID
//     *     "articleNo":"654321"           货号
//     * }
//     * @param dataJson 查询选择的款式对应的款式工序
//     * @return 款式信息-工序表列表
//     */
//    @PostMapping("/queryModelProcessLibTemplate")
//    @Operation(summary = "根据条件查询款式信息-工序表列表")
//    public RestResult<List<ModelProcessLibGetVo>> queryModelProcessLibTemplate(@RequestBody ObjectNode dataJson) {
//        log.info("ModelProcessLibController#queryModelProcessLibTemplate,请求参数信息为dataJson:{}", JsonUtils.toJsonString(dataJson));
//
//        //1、信息转换处理
//
//        //2、校验租户
//
//        //3、查询处理
//
//        List<ModelProcessLib> viewDtoList = modelProcessLibService.queryModelProcessLibTemplate(dataJson);
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<ModelProcessLibGetVo> getVoList = ModelProcessLibMapper.INSTANCE.entityList2VoList(viewDtoList);
//        return RestResult.success(getVoList);
//    }


    /**
     * 参数模板:
     * {
     * "id":"123456",                 款式ID
     * "articleNo":"654321"           货号
     * }
     *
     * @param dataJson 查询选择的款式对应的款式工序
     * @return 返回状态
     */
    @PostMapping("/create/selectSaveModelArticleNo")
    @Operation(summary = "创建选择的款式货号模板")
    public RestResult<String> selectSaveModelArticleNo(@RequestBody ObjectNode dataJson) {
        log.info("ModelProcessLibController#selectSaveModelArticleNo,请求参数信息为dataJson:{}", JsonUtils.toJsonString(dataJson));

        //查询处理
        Boolean saveFlg = modelProcessLibService.selectSaveModelArticleNo(dataJson);
        return saveFlg ? RestResult.success("选择保存成功") : RestResult.fail("选择保存失败");

    }


    /**
     * 查询款式信息-工序表详情
     *
     * @param id 款式信息-工序表ID
     * @return 款式信息-工序表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式信息-工序表ID查询款式信息-工序表详情")
    public RestResult<ModelProcessLibGetVo> queryById(@PathVariable String id) {
        log.info("ModelProcessLibController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ModelProcessLibViewDto viewDto = modelProcessLibService.queryById(id);
        if (viewDto == null) {
            return RestResult.success(null);
        }

        ModelProcessLibGetVo getModelProcessLibVo = ModelProcessLibMapper.INSTANCE.viewDto2Vo(viewDto);
        return RestResult.success(getModelProcessLibVo);
    }


    @PostMapping("/create/batch")
    @Operation(summary = "款式工序-工序-工序库选择-提交")
    public RestResult<String> batchAdd(@RequestBody @Valid ModelProcessLibAddVo vo) {

        Boolean addFlg = modelProcessLibService.batchAdd(vo);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 款式工序抽屉滑出详情
     *
     * @param modelId 款式id
     * @return 模板详情
     */
    @GetMapping("/queryProcessTemplateByModelId/{modelId}")
    @Operation(summary = "工序查看-抽屉滑出查询工序模板-根据款式id")
    public RestResult<ArrayNode> queryModelProcessLibByModelId(@PathVariable String modelId) {

        ArrayNode processLibByModel = modelProcessLibService.queryModelProcessLibByModelId(modelId);

        return RestResult.success(processLibByModel);
    }

    /**
     * 拷贝其他款式货号下的工序顺序
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/copyOtherModelProcessLib")
    @Operation(summary = "拷贝其他款式货号下的工序顺序")
    public RestResult<String> copyOtherModelProcessLib(@RequestBody ModelProcessLibPutVo putVo) {
        log.info("ModelProcessLibController#queryById,请求参数信息为putVo:{}", JSONUtil.toJsonStr(putVo));
        ModelProcessLibModifyDto modifyDto = ModelProcessLibMapper.INSTANCE.putVo2Dto(putVo);
        Boolean copyFlag = modelProcessLibService.copyOtherModelProcessLib(modifyDto);
        return copyFlag ? RestResult.success("复制成功") : RestResult.fail("复制失败");
    }


    /**
     * 加载款式工序流
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/queryProcessLibFlow")
    @Operation(summary = "加载款式工序流")
    public RestResult<List<ModelProcessLibShowGetVo>> queryProcessLibFlow(@RequestBody ModelProcessLibQueryVo queryVo) {
        log.info("ModelProcessLibController#queryProcessLibFlow,请求参数信息为queryVo:{}", JSONUtil.toJsonStr(queryVo));
        ModelProcessLibQueryDto modelProcessLibQueryDto = ModelProcessLibMapper.INSTANCE.queryVo2Dto(queryVo);

        List<ModelProcessLibShowViewDto> showViewDtoList = modelProcessLibService.queryProcessLibFlow(modelProcessLibQueryDto);
        if (CollUtil.isEmpty(showViewDtoList)) {
            return RestResult.success();
        }
        List<ModelProcessLibShowGetVo> getVoList = ModelProcessLibMapper.INSTANCE.showView2ShowVo(showViewDtoList);

        return RestResult.success(getVoList);
    }


    /**
     * 款式工序流连线方法
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/lineTo")
    @Operation(summary = "款式工序流连线")
    public RestResult<List<ModelProcessLibShowGetVo>> lineTo(@RequestBody ModelProcessLibLineToPostVo postVo) {
        log.info("ModelProcessLibController#lineTo,请求参数信息为postVo:{}", JSONUtil.toJsonStr(postVo));

        ModelProcessLibLineToAddDto addDto = ModelProcessLibMapper.INSTANCE.lineToVo2Dto(postVo);

        List<ModelProcessLibShowViewDto> showViewDtoList = modelProcessLibService.lineTo(addDto);
        if (CollUtil.isEmpty(showViewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelProcessLibShowGetVo> getVoList = ModelProcessLibMapper.INSTANCE.showView2ShowVo(showViewDtoList);

        return RestResult.success(getVoList);
    }


    /**
     * 款式工序流删除连线方法
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link List}<{@link ModelProcessLibShowGetVo}>>
     */
    @PostMapping("/deleteLine")
    @Operation(summary = "款式工序流删除连线")
    public RestResult<List<ModelProcessLibShowGetVo>> deleteLine(@RequestBody ModelProcessLibDeleteLinePostVo postVo) {
        log.info("ModelProcessLibController#deleteLine,请求参数信息为postVo:{}", JSONUtil.toJsonStr(postVo));

        ModelProcessLibDeleteLineViewDto deleteDto = ModelProcessLibMapper.INSTANCE.deleteVo2Dto(postVo);

        List<ModelProcessLibShowViewDto> showViewDtoList = modelProcessLibService.deleteLine(deleteDto);
        if (CollUtil.isEmpty(showViewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelProcessLibShowGetVo> getVoList = ModelProcessLibMapper.INSTANCE.showView2ShowVo(showViewDtoList);

        return RestResult.success(getVoList);
    }


    /**
     * @describe 工序汇总表格
     * @author sxm
     * @date 2023/12/6 19:00
     **/
    @PostMapping("/initSummarySheet")
    @Operation(summary = "工序汇总表格")
    public RestResult<JSONArray> initSummarySheet(@RequestBody ModelProcessLibQueryVo queryVo) {
        log.info("ModelProcessLibController#initSummarySheet,请求参数信息为queryVo:{}", JsonUtils.toJsonString(queryVo));
        //1、信息转换处理
        ModelProcessLibQueryDto queryModelProcessLibDto = ModelProcessLibMapper.INSTANCE.queryVo2Dto(queryVo);

        //3、查询处理
        JSONArray jb = modelProcessLibService.initSummarySheet(queryModelProcessLibDto);

        return RestResult.success(jb);
    }

    /**
     * 获取款式下配置的工序(拼装过数据的)远程调用
     *
     * @param queryDto 查询模型进程lib-dto
     * @return {@link List}<{@link ModelProcessLibViewDto}>
     */
    @PostMapping("/queryHttpAllList")
    public RestResult<List<ModelProcessLibViewDto>> queryHttpAllList(@RequestBody ModelProcessLibQueryDto queryDto) {
        return RestResult.success(modelProcessLibService.queryList(queryDto));
    }

    /**
     * 工序导出
     *
     * @param requestVo 请求vo
     * @param response  回答
     */
    @PostMapping("/exportExcel")
    @Operation(summary = "工序导出")
    public void exportExcel(@RequestBody ModelProcessLibQueryVo requestVo, HttpServletResponse response){
        log.info("ModelProcessLibController#exportExcel,请求参数信息为queryVo:{}", JsonUtils.toJsonString(requestVo));
        ModelProcessLibQueryDto queryDto = ModelProcessLibMapper.INSTANCE.queryVo2Dto(requestVo);
        modelProcessLibService.exportExcel(queryDto, response);
    }

}
