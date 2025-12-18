package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.product.dto.add.MarkerPropAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import com.cnatii.mom.product.biz.MarkerPropBiz;
import com.cnatii.mom.product.entity.MarkerProp;
import com.cnatii.mom.product.mapper.MarkerPropMapper;
import com.cnatii.mom.product.mapper.ModelBomMapper;
import com.cnatii.mom.product.mapper.OrderMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.MarkerPropImportService;
import com.cnatii.mom.product.service.MarkerPropService;
import com.cnatii.mom.product.vo.input.MarkerPropPostVo;
import com.cnatii.mom.product.vo.input.MarkerPropPutVo;
import com.cnatii.mom.product.vo.output.MarkerPropGetVo;
import com.cnatii.mom.product.vo.output.ModelBomGetVo;
import com.cnatii.mom.product.vo.query.MarkerPropQueryVo;
import com.cnatii.mom.product.vo.query.ModelBomQueryVo;
import com.cnatii.mom.product.vo.query.OrderQueryVo;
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
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 唛架配比主表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/markerProp")
@Tag(name = "唛架配比主表")
public class MarkerPropController {

    private final MarkerPropBiz biz;

    private final MarkerPropService service;

    private final MarkerPropImportService importService;

    @Autowired(required = false)
    public MarkerPropController(MarkerPropBiz biz, MarkerPropService service,MarkerPropImportService importService) {
        this.biz = biz;
        this.service = service;
        this.importService = importService;
    }


    /**
     * 生成唛架配比主表
     *
     * @param postMarkerPropVo 生成唛架配比主表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增唛架配比主表")
    public RestResult<String> add(@RequestBody @Valid MarkerPropPostVo postMarkerPropVo) {
        log.info("MarkerPropController#add,请求参数信息为postMarkerPropVo:{}", JsonUtils.toJsonString(postMarkerPropVo));

        // 1、新增处理
        MarkerPropAddDto addDto = MarkerPropMapper.INSTANCE.postVo2Dto(postMarkerPropVo);


        String addFlg = service.create(addDto);

        return StrUtil.isNotBlank(addFlg) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }
    /**
     * 生成唛架配比主表(同安新接口)
     *
     * @param postMarkerPropVo 生成唛架配比主表vo
     * @return 新增结果
     */
    @PostMapping("/taCreateNaw")
    @Operation(summary = "(同安新接口)新增唛架配比主表")
    public RestResult<String> taCreateNaw(@RequestBody @Valid MarkerPropPostVo postMarkerPropVo) {
        // 1、新增处理
        MarkerPropAddDto addDto = MarkerPropMapper.INSTANCE.postVo2Dto(postMarkerPropVo);
        if (StrUtil.isNotBlank(postMarkerPropVo.getModelId())){
            addDto.setStyleId(postMarkerPropVo.getModelId());
        }

        String addFlg = service.taCreateNaw(addDto);

        return StrUtil.isNotBlank(addFlg) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    @PostMapping("/batchTaCreateNaw")
    @Operation(summary = "(同安新接口)新增唛架配比主表")
    public RestResult<String> batchTaCreateNaw(@RequestBody @Valid MarkerPropPostVo markerPropPostVo) {

        String addFlg = service.batchTaCreateNaw(markerPropPostVo);

        return StrUtil.isNotBlank(addFlg) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    @PostMapping("/mergeTaCreateNaw")
    @Operation(summary = "(同安新接口)新增布种合并裁剪")
    public RestResult<String> mergeTaCreateNaw(@RequestBody @Valid MarkerPropPostVo markerPropPostVo) {

        String addFlg = service.mergeTaCreateNaw(markerPropPostVo);

        return StrUtil.isNotBlank(addFlg) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 更新唛架配比主表
     *
     * @param putMarkerPropVo 更新唛架配比主表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新唛架配比主表")
    public RestResult<String> update(@RequestBody @Valid MarkerPropPutVo putMarkerPropVo) {
        log.info("MarkerPropController#update,请求参数信息为putMarkerPropVo:{}", JsonUtils.toJsonString(putMarkerPropVo));

        // 1、更新处理
        MarkerPropModifyDto modifyDto = MarkerPropMapper.INSTANCE.putVo2Dto(putMarkerPropVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除唛架配比主表
     *
     * @param id 唛架配比主表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除唛架配比主表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("MarkerPropController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = service.deleteMarkerProp(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 删除唛架配比主表(同安)
     *
     * @param id 唛架配比主表Id
     * @return 删除结果
     */
    @DeleteMapping("/taDeleteNew/{id}")
    @Operation(summary = "(同安)删除唛架配比主表")
    public RestResult<String> taDeleteNew(@PathVariable String id) {

        Boolean deleteFlg = service.taNewDeleteMarkerProp(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 分页查询唛架配比主表列表
     *
     * @param queryMarkerPropVo 查询唛架配比主表vo
     * @return 唛架配比主表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询唛架配比主表列表")
    public RestResult<List<MarkerPropGetVo>> queryPage(@RequestBody @Valid MarkerPropQueryVo queryMarkerPropVo) {
        log.info("MarkerPropController#queryPage,请求参数信息为queryMarkerPropVo:{}", JsonUtils.toJsonString(queryMarkerPropVo));

        //1、信息转换处理
        MarkerPropQueryDto queryMarkerPropDto = MarkerPropMapper.INSTANCE.queryVo2Dto(queryMarkerPropVo);

        //2、校验租户

        //3、查询处理
        PageInfo<MarkerPropViewDto> pageInfo = biz.queryMarkerPropPage(queryMarkerPropDto);

        List<MarkerPropGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MarkerPropMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 分页查询已有唛架配比数据(已有唛架复制功能展示)
     *
     * @param queryMarkerPropVo 查询唛架配比主表vo
     * @return 唛架配比主表列表
     */
    @PostMapping("/queryCopyMarkerPropPage")
    @Operation(summary = "分页查询已有唛架配比数据(已有唛架复制功能展示)")
    public RestResult<List<MarkerPropGetVo>> queryCopyMarkerPropPage(@RequestBody @Valid MarkerPropQueryVo queryMarkerPropVo) {
        //1、信息转换处理
        MarkerPropQueryDto queryMarkerPropDto = MarkerPropMapper.INSTANCE.queryVo2Dto(queryMarkerPropVo);

        //2、查询处理
        PageInfo<MarkerPropViewDto> pageInfo = service.queryCopyMarkerPropPage(queryMarkerPropDto);

        //3,结果转换
        List<MarkerPropGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MarkerPropMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 分页查询已有唛架配比数据(已有唛架复制功能展示)
     *
     * @param queryMarkerPropVo 查询唛架配比主表vo
     * @return 唛架配比主表列表
     */
    @PostMapping("/copyMarkerPropSubmit")
    @Operation(summary = "工序复制提交")
    public RestResult<String> copyMarkerPropSubmit(@RequestBody @Valid MarkerPropQueryVo queryMarkerPropVo) {
        //1、信息转换处理
        MarkerPropQueryDto queryMarkerPropDto = MarkerPropMapper.INSTANCE.queryVo2Dto(queryMarkerPropVo);
        return service.copyMarkerPropSubmit(queryMarkerPropDto)? RestResult.success("复制成功") : RestResult.fail("复制失败");
    }

    /**
     * 查询唛架配比主表列表（不分页）
     *
     * @param queryMarkerPropVo 查询唛架配比主表vo
     * @return 唛架配比主表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询唛架配比主表列表")
    public RestResult<List<MarkerPropGetVo>> queryList(@RequestBody @Valid MarkerPropQueryVo queryMarkerPropVo) {
        log.info("MarkerPropController#queryList,请求参数信息为queryMarkerPropVo:{}", JsonUtils.toJsonString(queryMarkerPropVo));

        //1、信息转换处理
        MarkerPropQueryDto queryMarkerPropDto = MarkerPropMapper.INSTANCE.queryVo2Dto(queryMarkerPropVo);

        //2、校验租户

        //3、查询处理
        List<MarkerProp> viewDtoList = biz.queryList(queryMarkerPropDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MarkerPropGetVo> getVoList = MarkerPropMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询唛架配比主表详情
     *
     * @param id 唛架配比主表ID
     * @return 唛架配比主表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据唛架配比主表ID查询唛架配比主表详情")
    public RestResult<MarkerPropGetVo> queryById(@PathVariable String id) {
        log.info("MarkerPropController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        MarkerProp viewMarkerPropDto = biz.queryById(id);
        if (viewMarkerPropDto == null) {
            return RestResult.success(null);
        }

        MarkerPropGetVo getMarkerPropVo = MarkerPropMapper.INSTANCE.entity2Vo(viewMarkerPropDto);
        return RestResult.success(getMarkerPropVo);
    }



    /**
     * 唛架带入
     * @param file
     * @param batchId
     * @param styleId
     * @return
     */
    @PostMapping("/importMarker")
    @Operation(summary = "唛架批量导入接口")
    @RepeatSubmit
    public RestResult<String> importMarker(@Valid @RequestParam("file") MultipartFile file,
                                   @RequestParam("batchId") String batchId,
                                   @RequestParam("styleId") String styleId) {
        service.importMarker(file, batchId, styleId);

        return RestResult.success("导入成功");
    }


    /**
     * 校验唛架导入
     *
     * @param file    文件
     * @param batchId 批次id
     * @param styleId 样式id
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/checkImportMarker")
    @Operation(summary = "校验唛架导入")
    public RestResult<List<String>> checkImportMarker(@Valid @RequestParam("file") MultipartFile file,
                                           @RequestParam("batchId") String batchId,
                                           @RequestParam("styleId") String styleId){
        List<String> returnMsg = service.checkImportMarker(file, batchId, styleId);
        return RestResult.success(returnMsg);
    }

    /**
     * 唛架用量更新
     * @param file
     * @param batchId
     * @param styleId
     * @return
     */
    @PostMapping("/importUpdateMarker")
    @Operation(summary = "唛架批量导入更新接口")
    @RepeatSubmit
    public RestResult<String> importUpdateMarker(@Valid @RequestParam("file") MultipartFile file,
                                      @RequestParam("batchId") String batchId,
                                      @RequestParam("styleId") String styleId) {
        service.importUpdateMarker(file, batchId, styleId);

        return RestResult.success("导入成功");
    }


    /**
     * 唛架更新（针对非A）
     * @param file
     * @param batchId
     * @param styleId
     * @return
     */
    @PostMapping("/importReplaceMarker")
    @Operation(summary = "唛架更新（针对非A）")
    @RepeatSubmit
    public RestResult<String> importreplaceMarker(@Valid @RequestParam("file") MultipartFile file,
                                      @RequestParam("batchId") String batchId,
                                      @RequestParam("styleId") String styleId) {
        service.importReplaceMarker(file, batchId, styleId);

        return RestResult.success("导入成功");
    }


    /**
     * 更新及解析动态马克配比的表格
     * @param param  动态表格报文
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/updateMarkerProp")
    @Operation(summary = "唛架更新接口")
    public RestResult<String> updateMarkerProp(@RequestBody String param){
        log.info("MarkerPropController#updateMarkerProp,请求参数信息为param:{}", param);
        Boolean updateFlag = service.updateMarkerProp(param);

        return updateFlag ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PostMapping("/taNewUpdateMarkerProp")
    @Operation(summary = "(同安更新保存唛架优化)唛架更新接口")
    public RestResult<String> taNewUpdateMarkerProp(@RequestBody String param){
        log.info("MarkerPropController#taNewUpdateMarkerProp,请求参数信息为param:{}", param);
        Boolean updateFlag = service.taNewUpdateMarkerProp(param);

        return updateFlag ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 查询唛架动态表格接口
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link Object}>
     */
    @PostMapping("/queryDynamicMarkerProp")
    @Operation(summary = "查询唛架动态表格接口")
    public RestResult<Object> queryDynamicMarkerProp(@RequestBody MarkerPropQueryVo queryVo){
        log.info("MarkerPropController#queryDynamicMarkerProp,请求参数信息为queryVo:{}", JSONUtil.toJsonStr(queryVo));
        MarkerPropQueryDto markerPropQueryDto = MarkerPropMapper.INSTANCE.queryVo2Dto(queryVo);
        Object object = service.queryDynamicMarkerProp(markerPropQueryDto);
        if (object == null) {
            return RestResult.success(null);
        }
        return RestResult.success(object);
    }


    /**
     * 只有混排且自由一床的前提可以正常生成
     * @param markerPropPutVo
     * @return
     */
    @PostMapping("/makeCodeGenerate")
    @Operation(summary = "通码计算重新生成")
    public RestResult<Object> newMakeCodeGenerate(@RequestBody MarkerPropPutVo markerPropPutVo){
        log.info("MarkerPropController#makeCodeGenerate,请求参数信息为markerPropPutVo:{}", JSONUtil.toJsonStr(markerPropPutVo));
        MarkerPropModifyDto markerPropModifyDto = MarkerPropMapper.INSTANCE.putVo2Dto(markerPropPutVo);
        Boolean updateFlag = service.newMakeCodeGenerate(markerPropModifyDto);
        return updateFlag ? RestResult.success("通码排版更新成功") : RestResult.fail("通码排版更新失败");
    }

    /**
     * 取消通码标志
     *
     * @param markerPropPutVo 标记道具放vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/cancelCodeGenerate")
    @Operation(summary = "取消通码标志")
    public RestResult<String> cancelCodeGenerate(@RequestBody MarkerPropPutVo markerPropPutVo){
        MarkerPropModifyDto markerPropModifyDto = MarkerPropMapper.INSTANCE.putVo2Dto(markerPropPutVo);
        service.cancelCodeGenerate(markerPropModifyDto);
        return RestResult.success("取消通码标志成功");
    }

    @PostMapping("/checkAndPush")
    @Operation(summary = "检查并推送计划")
    public RestResult<Object> checkAndPush(@RequestBody String param){


        List<ObjectNode> checkAndPush = service.checkAndPush(param);
        return RestResult.success(checkAndPush);
    }

    @PostMapping("/pushPlan")
    @Operation(summary = "检查并推送计划")
    public RestResult<String> pushPlan(@RequestBody String param){

        Boolean  pushPlanFlag = service.pushPlan(param);
        return pushPlanFlag ? RestResult.success("推送成功成功") : RestResult.fail("推送失败");
    }



    /**
     * 唛架带入
     * @param file
     * @param batchId
     * @param styleId
     * @return
     */
    @PostMapping("/etImportMarker")
    @Operation(summary = "ET 唛架批量导入接口")
    @RepeatSubmit
    public RestResult<String> etImportMarker(@Valid @RequestParam("file") MultipartFile file,
                                      @RequestParam("batchId") String batchId,
                                      @RequestParam("styleId") String styleId,@RequestParam("articleNo") String articleNo) {
        importService.etImportMarker(file, batchId, styleId,articleNo);

        return RestResult.success("导入成功");
    }

    /**
     * 唛架更新（针对非A）
     * @param file
     * @param batchId
     * @param styleId
     * @return
     */
    @PostMapping("/etImportReplaceMarker")
    @Operation(summary = "ET  唛架更新（针对非A）")
    @RepeatSubmit
    public RestResult<String> etImportReplaceMarker(@Valid @RequestParam("file") MultipartFile file,
                                               @RequestParam("batchId") String batchId,
                                               @RequestParam("styleId") String styleId,
                                               @RequestParam("articleNo") String articleNo) {
        importService.importReplaceMarker(file, batchId, styleId,articleNo);

        return RestResult.success("导入成功");
    }



    /**
     * 校验唛架导入
     *
     * @param file    文件
     * @param batchId 批次id
     * @param styleId 样式id
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/etCheckImportMarker")
    @Operation(summary = "ET  校验唛架导入")
    public RestResult<List<String>> etCheckImportMarker(@Valid @RequestParam("file") MultipartFile file,
                                           @RequestParam("batchId") String batchId,
                                           @RequestParam("styleId") String styleId,
                                             @RequestParam("articleNo") String articleNo){
        List<String> returnMsg = importService.checkImportMarker(file, batchId, styleId,articleNo);
        return RestResult.success(returnMsg);
    }

    /**
     * 唛架用量更新
     * @param file
     * @param batchId
     * @param styleId
     * @return
     */
    @PostMapping("/etImportUpdateMarker")
    @Operation(summary = "ET  唛架批量导入更新用量")
    @RepeatSubmit
    public RestResult<String> etImportUpdateMarker(@Valid @RequestParam("file") MultipartFile file,
                                            @RequestParam("batchId") String batchId,
                                            @RequestParam("styleId") String styleId,
                                              @RequestParam("articleNo") String articleNo) {
        importService.importUpdateMarker(file, batchId, styleId,articleNo);

        return RestResult.success("导入成功");
    }


    @PostMapping("/updateSeparateStatus")
    @Operation(summary = "设置唛架分部件排版")
    public RestResult<String> updateSeparateStatus(@RequestBody MarkerPropPutVo markerPropPutVo){
        MarkerPropModifyDto markerPropModifyDto = MarkerPropMapper.INSTANCE.putVo2Dto(markerPropPutVo);
        service.updateSeparateStatus(markerPropModifyDto);
        return RestResult.success("设置成功");
    }

    @PostMapping("/markerHandPushMessage")
    @Operation(summary = "唛架、用量更新(手动消息推送)")
    public RestResult<String> markerHandPushMessage(@RequestBody String param){
        service.markerHandPushMessage(param);

        return RestResult.success("推送成功");

    }

    /**
     * 更新唛架状态
     *
     * @param markerPropPutVo 更新vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/updateMarkerStatus")
    @Operation(summary = "更新唛架状态")
    public RestResult<String> updateMarkerStatus(@RequestBody MarkerPropPutVo markerPropPutVo){
        // 1.信息转换
        MarkerPropModifyDto markerPropModifyDto = MarkerPropMapper.INSTANCE.putVo2Dto(markerPropPutVo);

        boolean flag = service.updateMarkerStatus(markerPropModifyDto);
        return flag ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }







    @PostMapping("/confirmMarkerPartCode")
    @Operation(summary = "确认唛架(布种)")
    public RestResult<String> confirmMarkerPartCode(@RequestBody MarkerPropPutVo putMarkerPropVo) {
        MarkerPropModifyDto modifyDto = MarkerPropMapper.INSTANCE.putVo2Dto(putMarkerPropVo);
        Boolean cancelCropFlg = service.confirmMarkerPartCode(modifyDto);
        return cancelCropFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    @PostMapping("/confirmMarkerArticleNo")
    @Operation(summary = "确认唛架(货号)")
    public RestResult<String> confirmMarkerArticleNo(@RequestBody MarkerPropPutVo putMarkerPropVo) {
        // 1、更新处理
        MarkerPropModifyDto modifyDto = MarkerPropMapper.INSTANCE.putVo2Dto(putMarkerPropVo);
        Boolean cancelCropFlg = service.confirmMarkerArticleNo(modifyDto);
        return cancelCropFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    @PostMapping("/pushTaskMarkerPartCode")
    @Operation(summary = "下发裁剪(布种)")
    public RestResult<String> pushTaskMarkerPartCode(@RequestBody MarkerPropPutVo putMarkerPropVo) {
        MarkerPropModifyDto modifyDto = MarkerPropMapper.INSTANCE.putVo2Dto(putMarkerPropVo);
        Boolean cancelCropFlg = service.pushTaskMarkerPartCode(modifyDto);
        return cancelCropFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }


    @PostMapping("/pushTaskMarkerArticleNo")
    @Operation(summary = "下发裁剪(货号)")
    public RestResult<String> pushTaskMarkerArticleNo(@RequestBody MarkerPropPutVo putMarkerPropVo) {
        MarkerPropModifyDto modifyDto = MarkerPropMapper.INSTANCE.putVo2Dto(putMarkerPropVo);
        Boolean cancelCropFlg = service.pushTaskMarkerArticleNo(modifyDto);
        return cancelCropFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }




    @PostMapping("/updateCropLoss")
    @Operation(summary = "更新裁剪损耗")
    public RestResult<String> updateCropLoss(@RequestBody @Valid MarkerPropPutVo putMarkerPropVo) {
        // 1、更新处理
//        Boolean updateFlg = biz.update(MarkerPropModifyDto.builder().id(putMarkerPropVo.getId()).cropLoss(putMarkerPropVo.getCropLoss()).build());

        //修改唛架损耗
        Boolean updateFlg = service.updateCropLoss(MarkerPropModifyDto.builder().id(putMarkerPropVo.getId()).cropLoss(putMarkerPropVo.getCropLoss()).build());

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PostMapping("/updateUnit")
    @Operation(summary = "更新唛架单位")
    public RestResult<String> updateUnit(@RequestBody @Valid MarkerPropPutVo putMarkerPropVo) {
        // 1、更新处理
        Boolean updateFlg = biz.update(MarkerPropModifyDto.builder().id(putMarkerPropVo.getId()).unit(putMarkerPropVo.getUnit()).build());

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }



    /**
     * 裁剪指令单唛架批量导入接口
     * @param file
     * @param productInstructCropId 裁剪指令单主键
     * @return
     */
    @PostMapping("/instructCropImportMarker")
    @Operation(summary = "裁剪指令单唛架批量导入接口(同安)")
    @RepeatSubmit
    public RestResult<String> instructCropImportMarker(@RequestParam("file") MultipartFile file,
                                                       @RequestParam("productInstructCropId") String productInstructCropId) {
        service.instructCropImportMarker(file, productInstructCropId);
        return RestResult.success("导入成功");
    }




}
