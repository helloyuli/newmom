package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.hanger.biz.LineMonthlyProductionBiz;
import com.cnatii.mom.common.hanger.dto.add.LineMonthlyProductionAddDto;
import com.cnatii.mom.common.hanger.dto.modify.LineMonthlyProductionModifyDto;
import com.cnatii.mom.common.hanger.dto.query.LineMonthlyProductionQueryDto;
import com.cnatii.mom.common.hanger.dto.view.LineMonthlyProductionViewDto;
import com.cnatii.mom.hanger.entity.LineMonthlyProduction;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.LineMonthlyProductionMapper;
import com.cnatii.mom.hanger.service.LineMonthlyProductionService;
import com.cnatii.mom.hanger.vo.input.LineMonthlyProductionPostVo;
import com.cnatii.mom.hanger.vo.input.LineMonthlyProductionPutVo;
import com.cnatii.mom.hanger.vo.output.LineMonthlyProductionGetVo;
import com.cnatii.mom.hanger.vo.query.LineMonthlyProductionQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 吊挂产线月计划产值表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2025-03-20
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/line-monthly-production")
@Tag(name = "吊挂产线月计划产值表")
public class LineMonthlyProductionController {

    private final LineMonthlyProductionBiz biz;

    private final LineMonthlyProductionService service;

    @Autowired(required = false)
    public LineMonthlyProductionController(LineMonthlyProductionBiz biz, LineMonthlyProductionService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成吊挂产线月计划产值表
     *
     * @param postLineMonthlyProductionVo 生成吊挂产线月计划产值表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增吊挂产线月计划产值表")
    public RestResult<String> add(@RequestBody @Valid LineMonthlyProductionPostVo postLineMonthlyProductionVo) {

        // 1、新增处理
        LineMonthlyProductionAddDto addDto = LineMonthlyProductionMapper.INSTANCE.postVo2Dto(postLineMonthlyProductionVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新吊挂产线月计划产值表
     *
     * @param putLineMonthlyProductionVo 更新吊挂产线月计划产值表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新吊挂产线月计划产值表")
    public RestResult<String> update(@RequestBody @Valid LineMonthlyProductionPutVo putLineMonthlyProductionVo) {

        // 1、更新处理
        LineMonthlyProductionModifyDto modifyDto = LineMonthlyProductionMapper.INSTANCE.putVo2Dto(putLineMonthlyProductionVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除吊挂产线月计划产值表
     *
     * @param id 吊挂产线月计划产值表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除吊挂产线月计划产值表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询吊挂产线月计划产值表列表
     *
     * @param queryLineMonthlyProductionVo 查询吊挂产线月计划产值表vo
     * @return 吊挂产线月计划产值表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询吊挂产线月计划产值表列表")
    public RestResult<List<LineMonthlyProductionGetVo>> queryPage(@RequestBody @Valid LineMonthlyProductionQueryVo queryLineMonthlyProductionVo) {

        //1、信息转换处理
        LineMonthlyProductionQueryDto queryLineMonthlyProductionDto = LineMonthlyProductionMapper.INSTANCE.queryVo2Dto(queryLineMonthlyProductionVo);

        //2、查询处理
        PageInfo<LineMonthlyProductionViewDto> pageInfo = service.queryLineMonthlyProductionPage(queryLineMonthlyProductionDto);

        List<LineMonthlyProductionGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = LineMonthlyProductionMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询吊挂产线月计划产值表列表（不分页）
     *
     * @param queryLineMonthlyProductionVo 查询吊挂产线月计划产值表vo
     * @return 吊挂产线月计划产值表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询吊挂产线月计划产值表列表")
    public RestResult<List<LineMonthlyProductionGetVo>> queryList(@RequestBody @Valid LineMonthlyProductionQueryVo queryLineMonthlyProductionVo) {

        //1、信息转换处理
        LineMonthlyProductionQueryDto queryLineMonthlyProductionDto = LineMonthlyProductionMapper.INSTANCE.queryVo2Dto(queryLineMonthlyProductionVo);

        //2、查询处理
        List<LineMonthlyProduction> viewDtoList = biz.queryList(queryLineMonthlyProductionDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<LineMonthlyProductionGetVo> getVoList = LineMonthlyProductionMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询吊挂产线月计划产值表详情
     *
     * @param id 吊挂产线月计划产值表ID
     * @return 吊挂产线月计划产值表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据吊挂产线月计划产值表ID查询吊挂产线月计划产值表详情")
    public RestResult<LineMonthlyProductionGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        LineMonthlyProduction viewLineMonthlyProductionDto = biz.queryById(id);
        if (viewLineMonthlyProductionDto == null) {
            return RestResult.success(null);
        }

        LineMonthlyProductionGetVo getLineMonthlyProductionVo = LineMonthlyProductionMapper.INSTANCE.entity2Vo(viewLineMonthlyProductionDto);
        return RestResult.success(getLineMonthlyProductionVo);
    }


    /**
     * 导入
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     * @author lifuhao
     * @date 2025/03/27 14:04:52
     */
    @PostMapping("/importValue")
    @Operation(summary = "导入")
    public RestResult<String> importValue(@RequestPart(name = "file") MultipartFile file) {
        return service.importValue(file) ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }


}
