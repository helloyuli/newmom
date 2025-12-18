package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.DispatchProcessPersonAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchProcessPersonModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchProcessPersonQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchProcessPersonViewDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.hanger.biz.DispatchProcessPersonBiz;
import com.cnatii.mom.hanger.entity.DispatchProcessPerson;
import com.cnatii.mom.hanger.mapper.DispatchProcessPersonMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.service.DispatchProcessPersonService;
import com.cnatii.mom.hanger.vo.input.DispatchProcessPersonPostVo;
import com.cnatii.mom.hanger.vo.input.DispatchProcessPersonPutVo;
import com.cnatii.mom.hanger.vo.output.DispatchProcessPersonGetVo;
import com.cnatii.mom.hanger.vo.query.DispatchProcessPersonQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 派工工序员工表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/dispatch-process-person")
@Tag(name = "派工工序员工表")
public class DispatchProcessPersonController {

    @Resource
    private DispatchProcessPersonBiz biz;

    @Resource
    private DispatchProcessPersonService service;

    /**
     * 生成派工工序员工表
     *
     * @param postDispatchProcessPersonVo 生成派工工序员工表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增派工工序员工表")
    @RepeatSubmit
    public RestResult<String> add(@RequestBody @Valid DispatchProcessPersonPostVo postDispatchProcessPersonVo) {
        // 1、新增处理
        DispatchProcessPersonAddDto addDto = DispatchProcessPersonMapper.INSTANCE.postVo2Dto(postDispatchProcessPersonVo);
        service.create(addDto);
        return RestResult.success("新增成功");
    }


    /**
     * 更新派工工序员工表
     *
     * @param putDispatchProcessPersonVo 更新派工工序员工表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新派工工序员工表")
    @RepeatSubmit
    public RestResult<String> update(@RequestBody @Valid DispatchProcessPersonPutVo putDispatchProcessPersonVo) {

        // 1、更新处理
        DispatchProcessPersonModifyDto modifyDto = DispatchProcessPersonMapper.INSTANCE.putVo2Dto(putDispatchProcessPersonVo);

        service.update(modifyDto);

        return RestResult.success("更新成功");
    }


    /**
     * 删除派工工序员工表
     *
     * @param id 派工工序员工表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除派工工序员工表")
    public RestResult<String> delete(@PathVariable String id) {
        service.delete(id);
        return RestResult.success("删除成功");
    }


    /**
     * 分页查询派工工序员工表列表
     *
     * @param queryDispatchProcessPersonVo 查询派工工序员工表vo
     * @return 派工工序员工表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询派工工序员工表列表")
    public RestResult<List<DispatchProcessPersonGetVo>> queryPage(@RequestBody @Valid DispatchProcessPersonQueryVo queryDispatchProcessPersonVo) {

        //1、信息转换处理
        DispatchProcessPersonQueryDto queryDispatchProcessPersonDto = DispatchProcessPersonMapper.INSTANCE.queryVo2Dto(queryDispatchProcessPersonVo);

        //2、查询处理
        PageInfo<DispatchProcessPersonViewDto> pageInfo = biz.queryDispatchProcessPersonPage(queryDispatchProcessPersonDto);

        List<DispatchProcessPersonGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DispatchProcessPersonMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询派工工序员工表列表（不分页）
     *
     * @param queryDispatchProcessPersonVo 查询派工工序员工表vo
     * @return 派工工序员工表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询派工工序员工表列表")
    public RestResult<List<DispatchProcessPersonGetVo>> queryList(@RequestBody @Valid DispatchProcessPersonQueryVo queryDispatchProcessPersonVo) {

        //1、信息转换处理
        DispatchProcessPersonQueryDto queryDispatchProcessPersonDto = DispatchProcessPersonMapper.INSTANCE.queryVo2Dto(queryDispatchProcessPersonVo);

        //2、查询处理
        List<DispatchProcessPerson> viewDtoList = biz.queryList(queryDispatchProcessPersonDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<DispatchProcessPersonGetVo> getVoList = DispatchProcessPersonMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询派工工序员工表详情
     *
     * @param id 派工工序员工表ID
     * @return 派工工序员工表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据派工工序员工表ID查询派工工序员工表详情")
    public RestResult<DispatchProcessPersonGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        DispatchProcessPerson viewDispatchProcessPersonDto = biz.queryById(id);
        if (viewDispatchProcessPersonDto == null) {
            return RestResult.success(null);
        }

        DispatchProcessPersonGetVo getDispatchProcessPersonVo = DispatchProcessPersonMapper.INSTANCE.entity2Vo(viewDispatchProcessPersonDto);
        return RestResult.success(getDispatchProcessPersonVo);
    }


    /**
     * 查询当前员工，当前工序报工详情列表
     *
     * @param id 本我
     * @return {@link RestResult }<{@link DispatchProcessPerson }>
     */
    @GetMapping("/queryPersonReport/{id}")
    @Operation(summary = "查询当前员工，当前工序报工详情列表")
    public RestResult<DispatchProcessPersonGetVo> queryPersonReport(@PathVariable("id")String id){
        DispatchProcessPersonGetVo getVo = service.queryPersonReport(id);
        if (getVo == null) {
            return RestResult.success(null);
        }
        return RestResult.success(getVo);
    }
}
