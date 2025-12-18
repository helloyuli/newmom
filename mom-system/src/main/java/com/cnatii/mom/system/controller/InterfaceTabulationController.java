package com.cnatii.mom.system.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.system.biz.InterfaceTabulationBiz;
import com.cnatii.mom.common.system.dto.add.InterfaceTabulationAddDto;
import com.cnatii.mom.common.system.dto.modify.InterfaceTabulationModifyDto;
import com.cnatii.mom.common.system.dto.query.InterfaceTabulationQueryDto;
import com.cnatii.mom.common.system.dto.view.InterfaceTabulationViewDto;
import com.cnatii.mom.system.entity.InterfaceTabulation;
import com.cnatii.mom.system.mapper.PageMapper;
import com.cnatii.mom.system.mapper.InterfaceTabulationMapper;
import com.cnatii.mom.system.service.InterfaceTabulationService;
import com.cnatii.mom.system.vo.input.InterfaceTabulationPostVo;
import com.cnatii.mom.system.vo.input.InterfaceTabulationPutVo;
import com.cnatii.mom.system.vo.output.InterfaceTabulationGetVo;
import com.cnatii.mom.system.vo.query.InterfaceTabulationQueryVo;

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
 * 接口列表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-09-24
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/interface-tabulation")
@RequiredArgsConstructor
@Tag(name = "接口列表")
public class InterfaceTabulationController {

    private final InterfaceTabulationBiz biz;
    private final InterfaceTabulationService service;


    /**
     * 生成接口列表
     *
     * @param postInterfaceTabulationVo 生成接口列表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增接口列表")
    public RestResult<String> add(@RequestBody @Valid InterfaceTabulationPostVo postInterfaceTabulationVo) {

        // 1、新增处理
        InterfaceTabulationAddDto addDto = InterfaceTabulationMapper.INSTANCE.postVo2Dto(postInterfaceTabulationVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新接口列表
     *
     * @param putInterfaceTabulationVo 更新接口列表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新接口列表")
    public RestResult<String> update(@RequestBody @Valid InterfaceTabulationPutVo putInterfaceTabulationVo) {

        // 1、更新处理
        InterfaceTabulationModifyDto modifyDto = InterfaceTabulationMapper.INSTANCE.putVo2Dto(putInterfaceTabulationVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除接口列表
     *
     * @param id 接口列表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除接口列表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询接口列表列表
     *
     * @param queryInterfaceTabulationVo 查询接口列表vo
     * @return 接口列表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询接口列表列表")
    public RestResult<List<InterfaceTabulationGetVo>> queryPage(@RequestBody @Valid InterfaceTabulationQueryVo queryInterfaceTabulationVo) {

        //1、信息转换处理
        InterfaceTabulationQueryDto queryInterfaceTabulationDto = InterfaceTabulationMapper.INSTANCE.queryVo2Dto(queryInterfaceTabulationVo);

        //2、查询处理
        PageInfo<InterfaceTabulationViewDto> pageInfo = service.queryInterfaceTabulationPage(queryInterfaceTabulationDto);

        List<InterfaceTabulationGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = InterfaceTabulationMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询接口列表列表（不分页）
     *
     * @param queryInterfaceTabulationVo 查询接口列表vo
     * @return 接口列表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询接口列表列表")
    public RestResult<List<InterfaceTabulationGetVo>> queryList(@RequestBody @Valid InterfaceTabulationQueryVo queryInterfaceTabulationVo) {

        //1、信息转换处理
        InterfaceTabulationQueryDto queryInterfaceTabulationDto = InterfaceTabulationMapper.INSTANCE.queryVo2Dto(queryInterfaceTabulationVo);

        //2、查询处理
        List<InterfaceTabulation> viewDtoList = biz.queryList(queryInterfaceTabulationDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<InterfaceTabulationGetVo> getVoList = InterfaceTabulationMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询接口列表详情
     *
     * @param id 接口列表ID
     * @return 接口列表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据接口列表ID查询接口列表详情")
    public RestResult<InterfaceTabulationGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        InterfaceTabulation viewInterfaceTabulationDto = biz.queryById(id);
        if (viewInterfaceTabulationDto == null) {
            return RestResult.success(null);
        }

        InterfaceTabulationGetVo getInterfaceTabulationVo = InterfaceTabulationMapper.INSTANCE.entity2Vo(viewInterfaceTabulationDto);
        return RestResult.success(getInterfaceTabulationVo);
    }

}
