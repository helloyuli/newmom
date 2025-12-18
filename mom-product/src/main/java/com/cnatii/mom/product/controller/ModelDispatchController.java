package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.product.dto.modify.ModelDispatchModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelDispatchQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.product.biz.ModelDispatchBiz;
import com.cnatii.mom.product.entity.ModelDispatch;
import com.cnatii.mom.product.mapper.ModelDispatchMapper;
import com.cnatii.mom.product.mapper.ModelMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelDispatchService;
import com.cnatii.mom.product.service.ReportGroupService;
import com.cnatii.mom.product.vo.input.ModelDispatchBatchPostVo;
import com.cnatii.mom.product.vo.input.ModelDispatchPutVo;
import com.cnatii.mom.product.vo.output.ModelDispatchGetVo;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.output.ModelProcessLibGetNewVo;
import com.cnatii.mom.product.vo.query.ModelDispatchQueryVo;
import com.cnatii.mom.product.vo.query.ModelQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 款式信息-派工 前端控制器
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-dispatch")
@Tag(name = "款式信息-派工")
public class ModelDispatchController {

    private final ModelDispatchBiz biz;
    @Resource
    private ModelDispatchService modelDispatchService;

    @Resource
    private ReportGroupService reportGroupService;

    @Autowired(required = false)
    public ModelDispatchController(ModelDispatchBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成款式信息-派工
     *
     * @param vo 生成款式信息-派工vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增款式信息-派工")
    public RestResult<String> add(@RequestBody @Valid ModelDispatchBatchPostVo vo) {

        Boolean addFlg = modelDispatchService.add(vo);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式信息-派工
     *
     * @param putModelDispatchVo 更新款式信息-派工vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式信息-派工")
    public RestResult<String> update(@RequestBody @Valid ModelDispatchPutVo putModelDispatchVo) {
        log.info("ModelDispatchController#update,请求参数信息为putModelDispatchVo:{}", JsonUtils.toJsonString(putModelDispatchVo));

        // 1、更新处理
        ModelDispatchModifyDto modifyDto = ModelDispatchMapper.INSTANCE.putVo2Dto(putModelDispatchVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式信息-派工
     *
     * @param id 款式信息-派工Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式信息-派工")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("ModelDispatchController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 分页查询款式基础信息列表
     *
     * @param queryModelVo 查询款式基础信息vo
     * @return 款式基础信息列表
     */
    @PostMapping("/page")
    @Operation(summary = "配套线外派工列表")
    public RestResult<List<ModelGetVo>> queryPage(@RequestBody @Valid ModelQueryVo queryModelVo) {
        log.info("ModelController#queryPage,请求参数信息为queryModelVo:{}", JsonUtils.toJsonString(queryModelVo));

        //1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);

        //3、查询处理
        PageInfo<ModelViewDto> pageInfo = modelDispatchService.queryModelPage(queryModelDto);

        List<ModelGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @PostMapping("/page/cf")
    @Operation(summary = "车缝线外派工列表")
    public RestResult<List<ModelGetVo>> queryPageCF(@RequestBody @Valid ModelQueryVo queryModelVo) {
        log.info("ModelController#queryPage,请求参数信息为queryModelVo:{}", JsonUtils.toJsonString(queryModelVo));

        //1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);

        //2、查询 车缝 工段的 id
        String workshopId = reportGroupService.queryCfId();
        queryModelDto.setWorkshopId(workshopId);

        //3、查询处理
        PageInfo<ModelViewDto> pageInfo = modelDispatchService.queryModelPage(queryModelDto);

        List<ModelGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询款式信息-派工列表（不分页）
     *
     * @param queryModelDispatchVo 查询款式信息-派工vo
     * @return 款式信息-派工列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式信息-派工列表")
    public RestResult<List<ModelDispatchGetVo>> queryList(@RequestBody @Valid ModelDispatchQueryVo queryModelDispatchVo) {
        log.info("ModelDispatchController#queryList,请求参数信息为queryModelDispatchVo:{}", JsonUtils.toJsonString(queryModelDispatchVo));

        //1、信息转换处理
        ModelDispatchQueryDto queryModelDispatchDto = ModelDispatchMapper.INSTANCE.queryVo2Dto(queryModelDispatchVo);

        //2、校验租户

        //3、查询处理
        List<ModelDispatch> viewDtoList = biz.queryList(queryModelDispatchDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelDispatchGetVo> getVoList = ModelDispatchMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询款式信息-派工详情
     *
     * @param id 款式信息-派工ID
     * @return 款式信息-派工信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式信息-派工ID查询款式信息-派工详情")
    public RestResult<ModelDispatchGetVo> queryById(@PathVariable String id) {
        log.info("ModelDispatchController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ModelDispatch viewModelDispatchDto = biz.queryById(id);
        if (viewModelDispatchDto == null) {
            return RestResult.success(null);
        }

        ModelDispatchGetVo getModelDispatchVo = ModelDispatchMapper.INSTANCE.entity2Vo(viewModelDispatchDto);
        return RestResult.success(getModelDispatchVo);
    }

    @PostMapping("/dispatch/{modelId}")
    @Operation(summary = "配套线外派工工序列表")
    public RestResult<List<ModelProcessLibGetNewVo>> queryListDispatch(@PathVariable("modelId") String modelId) {
        //3、查询处理
        List<ModelProcessLibGetNewVo> viewDtoList = modelDispatchService.queryListDispatch(modelId);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        return RestResult.success(viewDtoList);
    }

}
