package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.wms.dto.view.FabricPickingViewDto;
import com.cnatii.mom.wms.biz.FabricPickingHeaderBiz;
import com.cnatii.mom.common.wms.dto.add.FabricPickingHeaderAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingHeaderModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingHeaderQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingHeaderViewDto;
import com.cnatii.mom.wms.entity.FabricPickingHeader;
import com.cnatii.mom.wms.mapper.FabricPickingMapper;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.FabricPickingHeaderMapper;
import com.cnatii.mom.wms.service.FabricPickingHeaderService;
import com.cnatii.mom.wms.service.FabricPickingService;
import com.cnatii.mom.wms.vo.input.FabricPickingHeaderPostVo;
import com.cnatii.mom.wms.vo.input.FabricPickingHeaderPutVo;
import com.cnatii.mom.wms.vo.output.FabricPickingGetVo;
import com.cnatii.mom.wms.vo.output.FabricPickingHeaderGetVo;
import com.cnatii.mom.wms.vo.query.FabricPickingHeaderQueryVo;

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
 * 面料领料单主表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-08-09
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/fabric-picking-header")
@Tag(name = "面料领料单主表")
public class FabricPickingHeaderController {

    private final FabricPickingHeaderBiz biz;

    private final FabricPickingHeaderService service;

    @Autowired(required = false)
    public FabricPickingHeaderController(FabricPickingHeaderBiz biz, FabricPickingHeaderService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成面料领料单主表
     *
     * @param postFabricPickingHeaderVo 生成面料领料单主表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增面料领料单主表")
    public RestResult<String> add(@RequestBody @Valid FabricPickingHeaderPostVo postFabricPickingHeaderVo) {

        // 1、新增处理
        FabricPickingHeaderAddDto addDto = FabricPickingHeaderMapper.INSTANCE.postVo2Dto(postFabricPickingHeaderVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新面料领料单主表
     *
     * @param putFabricPickingHeaderVo 更新面料领料单主表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新面料领料单主表")
    public RestResult<String> update(@RequestBody @Valid FabricPickingHeaderPutVo putFabricPickingHeaderVo) {

        // 1、更新处理
        FabricPickingHeaderModifyDto modifyDto = FabricPickingHeaderMapper.INSTANCE.putVo2Dto(putFabricPickingHeaderVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除面料领料单主表
     *
     * @param id 面料领料单主表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除面料领料单主表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询面料领料单主表列表
     *
     * @param queryFabricPickingHeaderVo 查询面料领料单主表vo
     * @return 面料领料单主表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询面料领料单主表列表")
    public RestResult<List<FabricPickingHeaderGetVo>> queryPage(@RequestBody @Valid FabricPickingHeaderQueryVo queryFabricPickingHeaderVo) {

        //1、信息转换处理
        FabricPickingHeaderQueryDto queryFabricPickingHeaderDto = FabricPickingHeaderMapper.INSTANCE.queryVo2Dto(queryFabricPickingHeaderVo);

        //2、查询处理
        PageInfo<FabricPickingHeaderViewDto> pageInfo = service.queryFabricPickingHeaderPage(queryFabricPickingHeaderDto);

        List<FabricPickingHeaderGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = FabricPickingHeaderMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询面料领料单主表列表（不分页）
     *
     * @param queryFabricPickingHeaderVo 查询面料领料单主表vo
     * @return 面料领料单主表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询面料领料单主表列表")
    public RestResult<List<FabricPickingHeaderGetVo>> queryList(@RequestBody @Valid FabricPickingHeaderQueryVo queryFabricPickingHeaderVo) {

        //1、信息转换处理
        FabricPickingHeaderQueryDto queryFabricPickingHeaderDto = FabricPickingHeaderMapper.INSTANCE.queryVo2Dto(queryFabricPickingHeaderVo);

        //2、查询处理
        List<FabricPickingHeader> viewDtoList = biz.queryList(queryFabricPickingHeaderDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<FabricPickingHeaderGetVo> getVoList = FabricPickingHeaderMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询面料领料单主表详情
     *
     * @param id 面料领料单主表ID
     * @return 面料领料单主表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据面料领料单主表ID查询面料领料单主表详情")
    public RestResult<FabricPickingHeaderGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        FabricPickingHeader viewFabricPickingHeaderDto = biz.queryById(id);
        if (viewFabricPickingHeaderDto == null) {
            return RestResult.success(null);
        }

        FabricPickingHeaderGetVo getFabricPickingHeaderVo = FabricPickingHeaderMapper.INSTANCE.entity2Vo(viewFabricPickingHeaderDto);
        return RestResult.success(getFabricPickingHeaderVo);
    }

}
