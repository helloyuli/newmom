package com.cnatii.mom.product.controller;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.TableUpdateColumnLogAddDto;
import com.cnatii.mom.product.biz.PreSampleMaterialManagementBiz;
import com.cnatii.mom.common.product.dto.add.PreSampleMaterialManagementAddDto;
import com.cnatii.mom.common.product.dto.modify.PreSampleMaterialManagementModifyDto;
import com.cnatii.mom.common.product.dto.query.PreSampleMaterialManagementQueryDto;
import com.cnatii.mom.common.product.dto.view.PreSampleMaterialManagementViewDto;
import com.cnatii.mom.product.entity.PreSampleMaterialManagement;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PreSampleMaterialManagementMapper;
import com.cnatii.mom.product.service.PreSampleMaterialManagementService;
import com.cnatii.mom.product.vo.input.PreSampleMaterialManagementPostVo;
import com.cnatii.mom.product.vo.input.PreSampleMaterialManagementPutVo;
import com.cnatii.mom.product.vo.output.PreSampleMaterialManagementGetVo;
import com.cnatii.mom.product.vo.output.TableUpdateColumnLogGetVo;
import com.cnatii.mom.product.vo.query.PreSampleMaterialManagementQueryVo;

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
 * 封样物料管理 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-sample-material-management")
@Tag(name = "封样物料管理")
public class PreSampleMaterialManagementController {

    private final PreSampleMaterialManagementBiz biz;
    private final PreSampleMaterialManagementService service;

    @Autowired(required = false)
    public PreSampleMaterialManagementController(PreSampleMaterialManagementBiz biz, PreSampleMaterialManagementService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成封样物料管理
     *
     * @param postPreSampleMaterialManagementVo 生成封样物料管理vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增封样物料管理")
    public RestResult<String> add(@RequestBody @Valid PreSampleMaterialManagementPostVo postPreSampleMaterialManagementVo) {

        // 1、新增处理
        PreSampleMaterialManagementAddDto addDto = PreSampleMaterialManagementMapper.INSTANCE.postVo2Dto(postPreSampleMaterialManagementVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新封样物料管理
     *
     * @param updateJSON 更新封样物料管理
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新封样物料管理")
    public RestResult<String> update(@RequestBody @Valid JSONObject updateJSON) {

        // 1、更新处理

        Boolean updateFlg = service.update(updateJSON);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除封样物料管理
     *
     * @param id 封样物料管理Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除封样物料管理")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询封样物料管理列表
     *
     * @param queryPreSampleMaterialManagementVo 查询封样物料管理vo
     * @return 封样物料管理列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询封样物料管理列表")
    public RestResult<List<PreSampleMaterialManagementGetVo>> queryPage(@RequestBody @Valid PreSampleMaterialManagementQueryVo queryPreSampleMaterialManagementVo) {

        //1、信息转换处理
        PreSampleMaterialManagementQueryDto queryPreSampleMaterialManagementDto = PreSampleMaterialManagementMapper.INSTANCE.queryVo2Dto(queryPreSampleMaterialManagementVo);

        //2、查询处理
        PageInfo<PreSampleMaterialManagementViewDto> pageInfo = service.queryPreSampleMaterialManagementPage(queryPreSampleMaterialManagementDto);

        List<PreSampleMaterialManagementGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PreSampleMaterialManagementMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }




    /**
     * 查询封样物料管理列表（不分页）
     *
     * @param queryPreSampleMaterialManagementVo 查询封样物料管理vo
     * @return 封样物料管理列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询封样物料管理列表")
    public RestResult<List<PreSampleMaterialManagementGetVo>> queryList(@RequestBody @Valid PreSampleMaterialManagementQueryVo queryPreSampleMaterialManagementVo) {

        //1、信息转换处理
        PreSampleMaterialManagementQueryDto queryPreSampleMaterialManagementDto = PreSampleMaterialManagementMapper.INSTANCE.queryVo2Dto(queryPreSampleMaterialManagementVo);

        //2、查询处理
        List<PreSampleMaterialManagement> viewDtoList = biz.queryList(queryPreSampleMaterialManagementDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PreSampleMaterialManagementGetVo> getVoList = PreSampleMaterialManagementMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询封样物料管理详情
     *
     * @param id 封样物料管理ID
     * @return 封样物料管理信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据封样物料管理ID查询封样物料管理详情")
    public RestResult<PreSampleMaterialManagementGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PreSampleMaterialManagement viewPreSampleMaterialManagementDto = biz.queryById(id);
        if (viewPreSampleMaterialManagementDto == null) {
            return RestResult.success(null);
        }

        PreSampleMaterialManagementGetVo getPreSampleMaterialManagementVo = PreSampleMaterialManagementMapper.INSTANCE.entity2Vo(viewPreSampleMaterialManagementDto);
        return RestResult.success(getPreSampleMaterialManagementVo);
    }



    @PostMapping("/queryUpdateColumnLogList")
    @Operation(summary = "查询字段更改记录")
    public RestResult<List<TableUpdateColumnLogGetVo>> queryUpdateColumnLogList(@RequestBody @Valid PreSampleMaterialManagementQueryVo queryPreSampleMaterialManagementVo) {

        //1、信息转换处理
        PreSampleMaterialManagementQueryDto queryPreSampleMaterialManagementDto = PreSampleMaterialManagementMapper.INSTANCE.queryVo2Dto(queryPreSampleMaterialManagementVo);

        //2、查询处理
        List<TableUpdateColumnLogGetVo> updateColumnLogList = service.queryUpdateColumnLogList(queryPreSampleMaterialManagementDto);

        return RestResult.success(updateColumnLogList);
    }


}
