package com.cnatii.mom.system.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.system.biz.WarningRoleTimeBiz;
import com.cnatii.mom.common.system.dto.add.WarningRoleTimeAddDto;
import com.cnatii.mom.common.system.dto.modify.WarningRoleTimeModifyDto;
import com.cnatii.mom.common.system.dto.query.WarningRoleTimeQueryDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleTimeViewDto;
import com.cnatii.mom.system.entity.WarningRoleTime;
import com.cnatii.mom.system.mapper.PageMapper;
import com.cnatii.mom.system.mapper.WarningRoleTimeMapper;
import com.cnatii.mom.system.service.WarningRoleTimeService;
import com.cnatii.mom.system.vo.input.WarningRoleTimePostVo;
import com.cnatii.mom.system.vo.input.WarningRoleTimePutVo;
import com.cnatii.mom.system.vo.output.WarningRoleTimeGetVo;
import com.cnatii.mom.system.vo.query.WarningRoleTimeQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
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
 * 消息预警规则时间表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/warningRoleTime")
@Tag(name = "消息预警规则时间表")
public class WarningRoleTimeController {

    @Resource
    private WarningRoleTimeBiz biz;

    @Resource
    private WarningRoleTimeService service;

    /**
     * 生成消息预警规则时间表
     *
     * @param postWarningRoleTimeVo 生成消息预警规则时间表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增消息预警规则时间表")
    public RestResult<String> add(@RequestBody @Valid WarningRoleTimePostVo postWarningRoleTimeVo) {

        // 1、新增处理
        WarningRoleTimeAddDto addDto = WarningRoleTimeMapper.INSTANCE.postVo2Dto(postWarningRoleTimeVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新消息预警规则时间表
     *
     * @param putWarningRoleTimeVo 更新消息预警规则时间表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新消息预警规则时间表")
    public RestResult<String> update(@RequestBody @Valid WarningRoleTimePutVo putWarningRoleTimeVo) {

        // 1、更新处理
        WarningRoleTimeModifyDto modifyDto = WarningRoleTimeMapper.INSTANCE.putVo2Dto(putWarningRoleTimeVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除消息预警规则时间表
     *
     * @param id 消息预警规则时间表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除消息预警规则时间表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询消息预警规则时间表列表
     *
     * @param queryWarningRoleTimeVo 查询消息预警规则时间表vo
     * @return 消息预警规则时间表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询消息预警规则时间表列表")
    public RestResult<List<WarningRoleTimeGetVo>> queryPage(@RequestBody @Valid WarningRoleTimeQueryVo queryWarningRoleTimeVo) {

        //1、信息转换处理
        WarningRoleTimeQueryDto queryWarningRoleTimeDto = WarningRoleTimeMapper.INSTANCE.queryVo2Dto(queryWarningRoleTimeVo);

        //2、查询处理
        PageInfo<WarningRoleTimeViewDto> pageInfo = biz.queryWarningRoleTimePage(queryWarningRoleTimeDto);

        List<WarningRoleTimeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = WarningRoleTimeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询消息预警规则时间表列表（不分页）
     *
     * @param queryWarningRoleTimeVo 查询消息预警规则时间表vo
     * @return 消息预警规则时间表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询消息预警规则时间表列表")
    public RestResult<List<WarningRoleTimeGetVo>> queryList(@RequestBody @Valid WarningRoleTimeQueryVo queryWarningRoleTimeVo) {

        //1、信息转换处理
        WarningRoleTimeQueryDto queryWarningRoleTimeDto = WarningRoleTimeMapper.INSTANCE.queryVo2Dto(queryWarningRoleTimeVo);

        //2、查询处理
        List<WarningRoleTimeViewDto> viewDtoList = service.queryList(queryWarningRoleTimeDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WarningRoleTimeGetVo> getVoList = WarningRoleTimeMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询消息预警规则时间表详情
     *
     * @param id 消息预警规则时间表ID
     * @return 消息预警规则时间表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据消息预警规则时间表ID查询消息预警规则时间表详情")
    public RestResult<WarningRoleTimeGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        WarningRoleTime viewWarningRoleTimeDto = biz.queryById(id);
        if (viewWarningRoleTimeDto == null) {
            return RestResult.success(null);
        }

        WarningRoleTimeGetVo getWarningRoleTimeVo = WarningRoleTimeMapper.INSTANCE.entity2Vo(viewWarningRoleTimeDto);
        return RestResult.success(getWarningRoleTimeVo);
    }

}
