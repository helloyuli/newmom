package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson2.JSON;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.MarkerPropBedNumAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedNumModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedNumQueryDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedNumViewDto;
import com.cnatii.mom.product.biz.MarkerPropBedNumBiz;
import com.cnatii.mom.product.entity.MarkerPropBedNum;
import com.cnatii.mom.product.mapper.MarkerPropBedNumMapper;
import com.cnatii.mom.product.mapper.MarkerPropMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.MarkerPropBedNumService;
import com.cnatii.mom.product.vo.input.*;
import com.cnatii.mom.product.vo.output.MarkerPropBedNumGetVo;
import com.cnatii.mom.product.vo.query.MarkerPropBedNumQueryVo;
import com.cnatii.mom.product.vo.query.MarkerPropBedNumTableQueryVo;
import com.cnatii.mom.product.vo.query.MarkerPropBedQueryVo;
import com.cnatii.mom.product.vo.query.MarkerPropQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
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
 * 唛架配比床次尺码数量表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/marker-prop-bed-num")
@Tag(name = "唛架配比床次尺码数量表")
public class MarkerPropBedNumController {

    private final MarkerPropBedNumBiz biz;
    @Resource
    private MarkerPropBedNumService bedNumService;

    @Autowired(required = false)
    public MarkerPropBedNumController(MarkerPropBedNumBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成唛架配比床次尺码数量表
     *
     * @param postMarkerPropBedNumVo 生成唛架配比床次尺码数量表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增唛架配比床次尺码数量表")
    public RestResult<String> add(@RequestBody @Valid MarkerPropBedNumPostVo postMarkerPropBedNumVo) {
        log.info("MarkerPropBedNumController#add,请求参数信息为postMarkerPropBedNumVo:{}", JsonUtils.toJsonString(postMarkerPropBedNumVo));

        // 1、新增处理
        MarkerPropBedNumAddDto addDto = MarkerPropBedNumMapper.INSTANCE.postVo2Dto(postMarkerPropBedNumVo);


        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新唛架配比床次尺码数量表
     *
     * @param putMarkerPropBedNumVo 更新唛架配比床次尺码数量表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新唛架配比床次尺码数量表")
    public RestResult<String> update(@RequestBody @Valid MarkerPropBedNumPutVo putMarkerPropBedNumVo) {
        log.info("MarkerPropBedNumController#update,请求参数信息为putMarkerPropBedNumVo:{}", JsonUtils.toJsonString(putMarkerPropBedNumVo));

        // 1、更新处理
        MarkerPropBedNumModifyDto modifyDto = MarkerPropBedNumMapper.INSTANCE.putVo2Dto(putMarkerPropBedNumVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除唛架配比床次尺码数量表
     *
     * @param id 唛架配比床次尺码数量表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除唛架配比床次尺码数量表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("MarkerPropBedNumController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询唛架配比床次尺码数量表列表
     *
     * @param queryMarkerPropBedNumVo 查询唛架配比床次尺码数量表vo
     * @return 唛架配比床次尺码数量表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询唛架配比床次尺码数量表列表")
    public RestResult<List<MarkerPropBedNumGetVo>> queryPage(@RequestBody @Valid MarkerPropBedNumQueryVo queryMarkerPropBedNumVo) {
        log.info("MarkerPropBedNumController#queryPage,请求参数信息为queryMarkerPropBedNumVo:{}", JsonUtils.toJsonString(queryMarkerPropBedNumVo));

        //1、信息转换处理
        MarkerPropBedNumQueryDto queryMarkerPropBedNumDto = MarkerPropBedNumMapper.INSTANCE.queryVo2Dto(queryMarkerPropBedNumVo);

        //2、校验租户

        //3、查询处理
        PageInfo<MarkerPropBedNumViewDto> pageInfo = biz.queryMarkerPropBedNumPage(queryMarkerPropBedNumDto);

        List<MarkerPropBedNumGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MarkerPropBedNumMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询唛架配比床次尺码数量表列表（不分页）
     *
     * @param queryMarkerPropBedNumVo 查询唛架配比床次尺码数量表vo
     * @return 唛架配比床次尺码数量表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询唛架配比床次尺码数量表列表")
    public RestResult<List<MarkerPropBedNumGetVo>> queryList(@RequestBody @Valid MarkerPropBedNumQueryVo queryMarkerPropBedNumVo) {
        log.info("MarkerPropBedNumController#queryList,请求参数信息为queryMarkerPropBedNumVo:{}", JsonUtils.toJsonString(queryMarkerPropBedNumVo));

        //1、信息转换处理
        MarkerPropBedNumQueryDto queryMarkerPropBedNumDto = MarkerPropBedNumMapper.INSTANCE.queryVo2Dto(queryMarkerPropBedNumVo);

        //2、校验租户

        //3、查询处理
        List<MarkerPropBedNum> viewDtoList = biz.queryList(queryMarkerPropBedNumDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MarkerPropBedNumGetVo> getVoList = MarkerPropBedNumMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询唛架配比床次尺码数量表详情
     *
     * @param id 唛架配比床次尺码数量表ID
     * @return 唛架配比床次尺码数量表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据唛架配比床次尺码数量表ID查询唛架配比床次尺码数量表详情")
    public RestResult<MarkerPropBedNumGetVo> queryById(@PathVariable String id) {
        log.info("MarkerPropBedNumController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        MarkerPropBedNum viewMarkerPropBedNumDto = biz.queryById(id);
        if (viewMarkerPropBedNumDto == null) {
            return RestResult.success(null);
        }

        MarkerPropBedNumGetVo getMarkerPropBedNumVo = MarkerPropBedNumMapper.INSTANCE.entity2Vo(viewMarkerPropBedNumDto);
        return RestResult.success(getMarkerPropBedNumVo);
    }

    @PostMapping("/table")
    @Operation(summary = "订单信息-麦架配比")
    public RestResult<Object> queryTable(@RequestBody @Valid MarkerPropBedNumTableQueryVo vo) {

        return RestResult.success(bedNumService.markerView(vo.getBatchId(), vo.getArticleNo(), vo.getPartCode(), Boolean.TRUE));
    }

    @PostMapping("/taNewTable")
    @Operation(summary = "(同安)订单信息-麦架配比")
    public RestResult<Object> taNewTable(@RequestBody @Valid MarkerPropBedNumTableQueryVo vo) {

        return RestResult.success(bedNumService.taNewTableMarkerView(vo.getProductInstructCropId(), vo.getArticleNo(), vo.getPartCode(), Boolean.TRUE));
    }


    @PostMapping("/tableSuitPartCode")
    @Operation(summary = "订单信息-货号套装布种")
    public RestResult<JSONArray> tableSuitPartCode(@RequestBody @Valid MarkerPropBedNumTableQueryVo vo) {

        return RestResult.success(bedNumService.tableSuitPartCode(vo.getBatchId(), vo.getArticleNo()));
    }

    @PostMapping("/tableSuitPartCodeByCropId")
    @Operation(summary = "裁剪指令单信息-货号套装布种")
    public RestResult<JSONArray> tableSuitPartCodeByCropId(@RequestBody @Valid MarkerPropBedNumTableQueryVo vo) {

        return RestResult.success(bedNumService.tableSuitPartCodeByCropId(vo.getProductInstructCropId(), vo.getArticleNo()));
    }

    @PostMapping("/saveSuitPartCode")
    @Operation(summary = "订单信息-货号套装布种-保存单个")
    public RestResult<String> saveSuitPartCode(@RequestBody MarkerPropBedBunSaveSuitVo suitVo) {

        return bedNumService.saveSuitPartCode(suitVo) ? RestResult.success("保存成功") : RestResult.fail("保存失败");

    }

//    @PostMapping("/saveSuitPartCodeByCropId")
//    @Operation(summary = "订单信息-货号套装布种-保存单个(按照裁剪单主键)")
//    public RestResult<String> saveSuitPartCodeByCropId(@RequestBody MarkerPropBedBunSaveSuitVo suitVo) {
//
//        return bedNumService.saveSuitPartCodeByCropId(suitVo) ? RestResult.success("保存成功") : RestResult.fail("保存失败");
//
//    }

    @PostMapping("/exportMarker")
    @Operation(summary = "按照货号导出唛架")
    public void exportMarker(@RequestBody MarkerPropBedNumTableQueryVo vo, HttpServletResponse response){
        log.info("MarkerPropBedNumController#exportMarker,请求参数信息为vo:{}", JsonUtils.toJsonString(vo));

//        MarkerPropQueryDto queryMarkerPropDto = MarkerPropMapper.INSTANCE.queryVo2Dto(queryMarkerPropVo);

        if (StrUtil.isBlank(vo.getBatchId()) || StrUtil.isBlank(vo.getArticleNo())){
            throw new ServiceException("货号和批次不能为空");
        }
        bedNumService.exportMarker(null,vo.getBatchId(),vo.getArticleNo(),response);
    }

    @PostMapping("/deleteBatchMarker")
    @Operation(summary = "删除当前批次下面的唛架信息")
    public RestResult<Object> deleteBatchMarker(@RequestBody @Valid MarkerPropBatchVo markerPropBatchVo) {
        log.info("MarkerPropBedNumController#deleteBatchMarker,请求参数信息为markerPropBatchVo:{}", JSON.toJSONString(markerPropBatchVo));
        Boolean deleteFlg = bedNumService.deleteBatchMarker(markerPropBatchVo.getBatchId(), markerPropBatchVo.getArticleNo());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");

    }


/*    @PostMapping("/table/instruct")
    @Operation(summary = "工作指令单-裁剪信息设置-麦架配比")
    public RestResult<Object> queryInstructTable(@RequestBody @Valid MarkerPropBedNumTableQueryVo vo) {
        if (CommonStringUtils.isEmpty(vo.getPartCode())) {
            throw new ServiceException("部位代码不能为空！");
        }
        return RestResult.success(bedNumService.markerView(vo.getBatchId(), vo.getArticleNo(), vo.getPartCode(), Boolean.FALSE));
    }*/


    /**
     * 按单床层数平均拆分为多个床次。
     * 例：当前第1床，100层，设置单床层数为40，则确认后为第1床为40，第2床为40，第3床位20.
     * @return
     */
    @PostMapping("/splitBed")
    @Operation(summary = "唛架床次拆分")
    public RestResult<String> splitBed(@RequestBody MarkerPropBedSplitPutVo putVo) {
        return bedNumService.splitBed(putVo) ? RestResult.success("拆分成功") : RestResult.fail("拆分失败");
    }

    @PostMapping("/batchsplitBed")
    @Operation(summary = "唛架床次拆分")
    public RestResult<String> batchsplitBed(@RequestBody MarkerPropBedSplitPutVo putVo) {
        return bedNumService.batchsplitBed(putVo) ? RestResult.success("拆分成功") : RestResult.fail("拆分失败");
    }


    @PostMapping("/taExportMarker")
    @Operation(summary = "(同安)按照条件导出唛架")
    public void taExportMarker(@RequestBody MarkerPropBedNumTableQueryVo vo, HttpServletResponse response){

        bedNumService.taExportMarker(vo,response);
    }


    @PostMapping("/queryCorrelationSourceBed")
    @Operation(summary = "查询关联的源床次数据")
    public RestResult<JSONObject> queryCorrelationSourceBed(@RequestBody MarkerPropBedQueryVo queryVo) {
        return RestResult.success(bedNumService.queryCorrelationSourceBed(queryVo));
    }
}
