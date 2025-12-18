package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.wms.biz.FabricAdjustmentBiz;
import com.cnatii.mom.common.wms.dto.add.FabricAdjustmentAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricAdjustmentModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricAdjustmentQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricAdjustmentViewDto;
import com.cnatii.mom.wms.entity.FabricAdjustment;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.FabricAdjustmentMapper;
import com.cnatii.mom.wms.service.FabricAdjustmentService;
import com.cnatii.mom.wms.vo.input.FabricAdjustmentPostVo;
import com.cnatii.mom.wms.vo.input.FabricAdjustmentPutVo;
import com.cnatii.mom.wms.vo.output.FabricAdjustmentGetVo;
import com.cnatii.mom.wms.vo.query.FabricAdjustmentQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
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
 * 面料调整单 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
@Slf4j
@RestController
@Validated
@RequiredArgsConstructor
@RequestMapping("/fabric-adjustment")
@Tag(name = "面料调整单")
public class FabricAdjustmentController {

    private final FabricAdjustmentBiz biz;
    private final FabricAdjustmentService service;


    /**
     * 生成面料调整单
     *
     * @param postFabricAdjustmentVo 生成面料调整单vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增面料调整单")
    public RestResult<String> add(@RequestBody @Valid FabricAdjustmentPostVo postFabricAdjustmentVo) {

        // 1、新增处理
        FabricAdjustmentAddDto addDto = FabricAdjustmentMapper.INSTANCE.postVo2Dto(postFabricAdjustmentVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新面料调整单
     *
     * @param putFabricAdjustmentVo 更新面料调整单vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新面料调整单")
    public RestResult<String> update(@RequestBody @Valid FabricAdjustmentPutVo putFabricAdjustmentVo) {

        // 1、更新处理
        FabricAdjustmentModifyDto modifyDto = FabricAdjustmentMapper.INSTANCE.putVo2Dto(putFabricAdjustmentVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除面料调整单
     *
     * @param id 面料调整单Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除面料调整单")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询面料调整单列表
     *
     * @param queryFabricAdjustmentVo 查询面料调整单vo
     * @return 面料调整单列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询面料调整单列表")
    public RestResult<List<FabricAdjustmentGetVo>> queryPage(@RequestBody @Valid FabricAdjustmentQueryVo queryFabricAdjustmentVo) {

        //1、信息转换处理
        FabricAdjustmentQueryDto queryFabricAdjustmentDto = FabricAdjustmentMapper.INSTANCE.queryVo2Dto(queryFabricAdjustmentVo);

        //2、查询处理
        PageInfo<FabricAdjustmentViewDto> pageInfo = biz.queryFabricAdjustmentPage(queryFabricAdjustmentDto);

        List<FabricAdjustmentGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = FabricAdjustmentMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询面料调整单列表（不分页）
     *
     * @param queryFabricAdjustmentVo 查询面料调整单vo
     * @return 面料调整单列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询面料调整单列表")
    public RestResult<List<FabricAdjustmentGetVo>> queryList(@RequestBody @Valid FabricAdjustmentQueryVo queryFabricAdjustmentVo) {

        //1、信息转换处理
        FabricAdjustmentQueryDto queryFabricAdjustmentDto = FabricAdjustmentMapper.INSTANCE.queryVo2Dto(queryFabricAdjustmentVo);

        //2、查询处理
        List<FabricAdjustment> viewDtoList = biz.queryList(queryFabricAdjustmentDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<FabricAdjustmentGetVo> getVoList = FabricAdjustmentMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询面料调整单详情
     *
     * @param id 面料调整单ID
     * @return 面料调整单信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据面料调整单ID查询面料调整单详情")
    public RestResult<FabricAdjustmentGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        FabricAdjustment viewFabricAdjustmentDto = biz.queryById(id);
        if (viewFabricAdjustmentDto == null) {
            return RestResult.success(null);
        }

        FabricAdjustmentGetVo getFabricAdjustmentVo = FabricAdjustmentMapper.INSTANCE.entity2Vo(viewFabricAdjustmentDto);
        return RestResult.success(getFabricAdjustmentVo);
    }

}
