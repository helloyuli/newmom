package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.product.dto.add.MarkerPropBatchAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBatchModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBatchQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBatchViewDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import com.cnatii.mom.common.product.dto.view.other.CommonSelectDto;
import com.cnatii.mom.product.biz.MarkerPropBatchBiz;
import com.cnatii.mom.product.entity.MarkerPropBatch;
import com.cnatii.mom.product.mapper.MarkerPropBatchMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.MarkerPropBatchService;
import com.cnatii.mom.product.vo.input.MarkerPropBatchPostVo;
import com.cnatii.mom.product.vo.input.MarkerPropBatchPutVo;
import com.cnatii.mom.product.vo.output.MarkerPropBatchGetVo;
import com.cnatii.mom.product.vo.output.MarkerPropBatchGetVoNew;
import com.cnatii.mom.product.vo.query.MarkerPropBatchQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 唛架配比批次表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/markerPropBatch")
@Tag(name = "唛架配比批次表")
public class MarkerPropBatchController {

    private final MarkerPropBatchBiz biz;

    private final MarkerPropBatchService service;

    @Autowired(required = false)
    public MarkerPropBatchController(MarkerPropBatchBiz biz, MarkerPropBatchService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成唛架配比批次表
     *
     * @param postMarkerPropBatchVo 生成唛架配比批次表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增唛架配比批次表")
    public RestResult<String> add(@RequestBody @Valid MarkerPropBatchPostVo postMarkerPropBatchVo) {
        log.info("MarkerPropBatchController#add,请求参数信息为postMarkerPropBatchVo:{}", JsonUtils.toJsonString(postMarkerPropBatchVo));

        // 1、新增处理
        MarkerPropBatchAddDto addDto = MarkerPropBatchMapper.INSTANCE.postVo2Dto(postMarkerPropBatchVo);

        Boolean addFlg = service.addBatch(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新唛架配比批次表
     *
     * @param putMarkerPropBatchVo 更新唛架配比批次表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新唛架配比批次表")
    public RestResult<String> update(@RequestBody @Valid MarkerPropBatchPutVo putMarkerPropBatchVo) {
        log.info("MarkerPropBatchController#update,请求参数信息为putMarkerPropBatchVo:{}", JsonUtils.toJsonString(putMarkerPropBatchVo));

        // 1、更新处理
        MarkerPropBatchModifyDto modifyDto = MarkerPropBatchMapper.INSTANCE.putVo2Dto(putMarkerPropBatchVo);


        Boolean updateFlg = service.updateBatch(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除唛架配比批次表
     *
     * @param id 唛架配比批次表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除唛架配比批次表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("MarkerPropBatchController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = service.deleteBatch(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询唛架配比批次表列表
     *
     * @param queryMarkerPropBatchVo 查询唛架配比批次表vo
     * @return 唛架配比批次表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询唛架配比批次表列表")
    public RestResult<List<MarkerPropBatchGetVo>> queryPage(@RequestBody @Valid MarkerPropBatchQueryVo queryMarkerPropBatchVo) {
        log.info("MarkerPropBatchController#queryPage,请求参数信息为queryMarkerPropBatchVo:{}", JsonUtils.toJsonString(queryMarkerPropBatchVo));

        //1、信息转换处理
        MarkerPropBatchQueryDto queryMarkerPropBatchDto = MarkerPropBatchMapper.INSTANCE.queryVo2Dto(queryMarkerPropBatchVo);

        //2、校验租户

        //3、查询处理
        PageInfo<MarkerPropBatchViewDto> pageInfo = service.queryMarkerPropBatchPage(queryMarkerPropBatchDto);

        List<MarkerPropBatchGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MarkerPropBatchMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询唛架配比批次表列表（不分页）
     *
     * @param queryMarkerPropBatchVo 查询唛架配比批次表vo
     * @return 唛架配比批次表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询唛架配比批次表列表")
    public RestResult<List<MarkerPropBatchGetVo>> queryList(@RequestBody @Valid MarkerPropBatchQueryVo queryMarkerPropBatchVo) {
        log.info("MarkerPropBatchController#queryList,请求参数信息为queryMarkerPropBatchVo:{}", JsonUtils.toJsonString(queryMarkerPropBatchVo));

        //1、信息转换处理
        MarkerPropBatchQueryDto queryMarkerPropBatchDto = MarkerPropBatchMapper.INSTANCE.queryVo2Dto(queryMarkerPropBatchVo);

        //2、校验租户

        //3、查询处理
        List<MarkerPropBatchViewDto> viewDtoList = service.queryList(queryMarkerPropBatchDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MarkerPropBatchGetVo> getVoList = MarkerPropBatchMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    @PostMapping("/queryBatchAndMainPartCodeList")
    @Operation(summary = "查询唛架批次")
    public RestResult<List<MarkerPropBatchGetVo>> queryBatchAndMainPartCodeList(@RequestBody @Valid MarkerPropBatchQueryVo queryMarkerPropBatchVo) {
        log.info("MarkerPropBatchController#queryBatchAndMainPartCodeList,请求参数信息为queryMarkerPropBatchVo:{}", JsonUtils.toJsonString(queryMarkerPropBatchVo));

        //1、信息转换处理
        MarkerPropBatchQueryDto queryMarkerPropBatchDto = MarkerPropBatchMapper.INSTANCE.queryVo2Dto(queryMarkerPropBatchVo);

        //2、校验租户

        //3、查询处理
        List<MarkerPropBatchViewDto> viewDtoList = service.queryBatchAndMainPartCodeList(queryMarkerPropBatchDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MarkerPropBatchGetVo> getVoList = MarkerPropBatchMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    @PostMapping("/queryList/v1")
    @Operation(summary = "根据条件查询唛架配比批次表列表")
    public RestResult<List<MarkerPropBatchGetVoNew>> queryListV1(@RequestBody @Valid MarkerPropBatchQueryVo queryMarkerPropBatchVo) {
        log.info("MarkerPropBatchController#queryList,请求参数信息为queryMarkerPropBatchVo:{}", JsonUtils.toJsonString(queryMarkerPropBatchVo));

        //1、信息转换处理
        MarkerPropBatchQueryDto queryMarkerPropBatchDto = MarkerPropBatchMapper.INSTANCE.queryVo2Dto(queryMarkerPropBatchVo);

        //3、查询处理
        List<MarkerPropBatchGetVoNew> getVoNew = service.queryListV1(queryMarkerPropBatchDto);

        return RestResult.success(getVoNew);
    }


    /**
     * 查询唛架配比批次表详情
     *
     * @param id 唛架配比批次表ID
     * @return 唛架配比批次表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据唛架配比批次表ID查询唛架配比批次表详情")
    public RestResult<MarkerPropBatchGetVo> queryById(@PathVariable String id) {
        log.info("MarkerPropBatchController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        MarkerPropBatch viewMarkerPropBatchDto = biz.queryById(id);
        if (viewMarkerPropBatchDto == null) {
            return RestResult.success(null);
        }

        MarkerPropBatchGetVo getMarkerPropBatchVo = MarkerPropBatchMapper.INSTANCE.entity2Vo(viewMarkerPropBatchDto);
        return RestResult.success(getMarkerPropBatchVo);
    }

    /**
     * 查询款式批次下拉框接口
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link CommonSelectDto}>
     */
    @PostMapping("/querySelect")
    @Operation(summary = "查询款式批次下拉框接口")
    public RestResult<List<CommonSelectDto>> querySelect(@RequestBody MarkerPropBatchQueryVo queryVo){
        log.info("MarkerPropBatchController#querySelect,请求参数信息为queryVo:{}", JSONUtil.toJsonStr(queryVo));
        MarkerPropBatchQueryDto queryDto = MarkerPropBatchMapper.INSTANCE.queryVo2Dto(queryVo);
        List<MarkerPropBatch> batches = biz.queryList(queryDto);
        if (CollUtil.isEmpty(batches)) {
            return RestResult.success(null);
        }
        List<CommonSelectDto> selectDtoList = new ArrayList<>();
        for (MarkerPropBatch batch : batches) {
            CommonSelectDto selectDto = new CommonSelectDto();
            selectDto.setCode(batch.getId());
            selectDto.setName(batch.getBatchName());
            selectDtoList.add(selectDto);
        }
        return RestResult.success(selectDtoList);
    }



}
