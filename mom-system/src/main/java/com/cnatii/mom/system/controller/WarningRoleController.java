package com.cnatii.mom.system.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.system.TimeSpace;
import com.cnatii.mom.common.enums.system.WarningRoleEnum;
import com.cnatii.mom.common.system.dto.view.WarningRoleTimeViewDto;
import com.cnatii.mom.system.biz.WarningRoleBiz;
import com.cnatii.mom.common.system.dto.add.WarningRoleAddDto;
import com.cnatii.mom.common.system.dto.modify.WarningRoleModifyDto;
import com.cnatii.mom.common.system.dto.query.WarningRoleQueryDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleViewDto;
import com.cnatii.mom.system.entity.WarningRole;
import com.cnatii.mom.system.entity.WarningRoleTime;
import com.cnatii.mom.system.mapper.PageMapper;
import com.cnatii.mom.system.mapper.WarningRoleMapper;
import com.cnatii.mom.system.mapper.WarningRoleTimeMapper;
import com.cnatii.mom.system.service.WarningRoleService;
import com.cnatii.mom.system.vo.input.WarningRolePostVo;
import com.cnatii.mom.system.vo.input.WarningRolePutVo;
import com.cnatii.mom.system.vo.output.WarningRoleGetVo;
import com.cnatii.mom.system.vo.output.WarningRoleTimeGetVo;
import com.cnatii.mom.system.vo.query.WarningRoleQueryVo;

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
 * 消息预警规则表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/warningRole")
@Tag(name = "消息预警规则表")
public class WarningRoleController {

    @Resource
    private WarningRoleBiz biz;

    @Resource
    private WarningRoleService service;

    /**
     * 生成消息预警规则表
     *
     * @param postWarningRoleVo 生成消息预警规则表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增消息预警规则表")
    public RestResult<String> add(@RequestBody @Valid WarningRolePostVo postWarningRoleVo) {

        // 1、新增处理
        WarningRoleAddDto addDto = WarningRoleMapper.INSTANCE.postVo2Dto(postWarningRoleVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    @PostMapping("/initRole")
    @Operation(summary = "初始化消息预警规则")
    public RestResult<String> initRole(){
        List<WarningRoleAddDto> addDtoList = new ArrayList<>();
        for (WarningRoleEnum value : WarningRoleEnum.values()) {
            WarningRoleAddDto tmpAddDto = new WarningRoleAddDto();
            tmpAddDto.setRoleCode(value.getCode());
            tmpAddDto.setRoleName(value.getName());
            tmpAddDto.setNoticeTeamLeaderFlag(0);
            tmpAddDto.setOpenFlag(0);
            tmpAddDto.setWarningCycle(0);
            tmpAddDto.setWarningCycleUnit(TimeSpace.DAY.getCode());
            addDtoList.add(tmpAddDto);
        }
        return biz.batchAdd(addDtoList)?RestResult.success("新增成功"):RestResult.fail("新增失败");
    }


    /**
     * 更新消息预警规则表
     *
     * @param putWarningRoleVo 更新消息预警规则表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新消息预警规则表")
    public RestResult<String> update(@RequestBody @Valid WarningRolePutVo putWarningRoleVo) {
        // 1、更新处理
        WarningRoleModifyDto modifyDto = WarningRoleMapper.INSTANCE.putVo2Dto(putWarningRoleVo);
        return biz.update(modifyDto)?RestResult.success("更新成功"):RestResult.fail("更新失败");
    }

    /**
     * 批量添加时间间隔
     *
     * @param putVo 把vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/batchAddTime")
    @Operation(summary = "批量添加时间间隔")
    public RestResult<WarningRoleViewDto> batchAddTime(@RequestBody @Valid WarningRolePutVo putVo){
        // 1、更新处理
        WarningRoleModifyDto modifyDto = WarningRoleMapper.INSTANCE.putVo2Dto(putVo);
        WarningRoleViewDto warningRoleViewDto = service.batchAddTime(modifyDto);
        return RestResult.success(warningRoleViewDto);
    }


    /**
     * 删除消息预警规则表
     *
     * @param id 消息预警规则表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除消息预警规则表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询消息预警规则表列表
     *
     * @param queryWarningRoleVo 查询消息预警规则表vo
     * @return 消息预警规则表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询消息预警规则表列表")
    public RestResult<List<WarningRoleGetVo>> queryPage(@RequestBody @Valid WarningRoleQueryVo queryWarningRoleVo) {

        //1、信息转换处理
        WarningRoleQueryDto queryWarningRoleDto = WarningRoleMapper.INSTANCE.queryVo2Dto(queryWarningRoleVo);

        //2、查询处理
        PageInfo<WarningRoleViewDto> pageInfo = biz.queryWarningRolePage(queryWarningRoleDto);

        List<WarningRoleGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = WarningRoleMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询消息预警规则表列表（不分页）
     *
     * @param queryWarningRoleVo 查询消息预警规则表vo
     * @return 消息预警规则表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询消息预警规则表列表")
    public RestResult<List<WarningRoleGetVo>> queryList(@RequestBody @Valid WarningRoleQueryVo queryWarningRoleVo) {

        //1、信息转换处理
        WarningRoleQueryDto queryWarningRoleDto = WarningRoleMapper.INSTANCE.queryVo2Dto(queryWarningRoleVo);

        //2、查询处理
        List<WarningRoleViewDto> viewDtoList = service.queryList(queryWarningRoleDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WarningRoleGetVo> getVoList = WarningRoleMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 根据预警表主键查询预警时间列表
     *
     * @param queryWarningRoleVo 查询警告角色vo
     * @return {@link RestResult }<{@link List }<{@link WarningRoleTimeGetVo }>>
     */
    @PostMapping("/queryTimeList")
    @Operation(summary = "根据预警表主键查询预警时间列表")
    public RestResult<List<WarningRoleTimeGetVo>> queryTimeList(@RequestBody @Valid WarningRoleQueryVo queryWarningRoleVo) {

        //1、信息转换处理
        WarningRoleQueryDto queryWarningRoleDto = WarningRoleMapper.INSTANCE.queryVo2Dto(queryWarningRoleVo);

        //2、查询处理
        List<WarningRoleTimeViewDto> viewDtoList = service.queryTimeList(queryWarningRoleDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WarningRoleTimeGetVo> getVoList = WarningRoleTimeMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询消息预警规则表详情
     *
     * @param id 消息预警规则表ID
     * @return 消息预警规则表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据消息预警规则表ID查询消息预警规则表详情")
    public RestResult<WarningRoleGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        WarningRoleViewDto warningRoleViewDto = service.queryById(id);
        if (warningRoleViewDto == null) {
            return RestResult.success(null);
        }

        WarningRoleGetVo getWarningRoleVo = WarningRoleMapper.INSTANCE.viewDto2Vo(warningRoleViewDto);
        return RestResult.success(getWarningRoleVo);
    }

}
