package com.cnatii.mom.data.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.data.biz.WorkshopAccountBiz;
import com.cnatii.mom.common.data.dto.add.WorkshopAccountAddDto;
import com.cnatii.mom.common.data.dto.modify.WorkshopAccountModifyDto;
import com.cnatii.mom.common.data.dto.query.WorkshopAccountQueryDto;
import com.cnatii.mom.data.entity.WorkshopAccount;
import com.cnatii.mom.data.mapper.WorkshopAccountMapper;
import com.cnatii.mom.data.service.WorkshopAccountService;
import com.cnatii.mom.data.vo.input.WorkshopAccountPostVo;
import com.cnatii.mom.data.vo.input.WorkshopAccountPutVo;
import com.cnatii.mom.data.vo.output.WorkshopAccountGetVo;
import com.cnatii.mom.data.vo.query.WorkshopAccountQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.List;

/**
 * <p>
 * 工段用户关联表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-02-29
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/workshop-account")
@Tag(name = "工段用户关联表")
public class WorkshopAccountController {

    private final WorkshopAccountBiz biz;
    private final WorkshopAccountService service;

    @Autowired(required = false)
    public WorkshopAccountController(WorkshopAccountBiz biz,WorkshopAccountService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成工段用户关联表
     *
     * @param postWorkshopAccountVo 生成工段用户关联表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增工段用户关联表")
    public RestResult<String> add(@RequestBody @Valid WorkshopAccountPostVo postWorkshopAccountVo) {

        // 1、新增处理
        WorkshopAccountAddDto addDto = WorkshopAccountMapper.INSTANCE.postVo2Dto(postWorkshopAccountVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新工段用户关联表
     *
     * @param putWorkshopAccountVo 更新工段用户关联表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新工段用户关联表")
    public RestResult<String> update(@RequestBody @Valid WorkshopAccountPutVo putWorkshopAccountVo) {

        // 1、更新处理
        WorkshopAccountModifyDto modifyDto = WorkshopAccountMapper.INSTANCE.putVo2Dto(putWorkshopAccountVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除工段用户关联表
     *
     * @param id 工段用户关联表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除工段用户关联表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 查询工段用户关联表列表（不分页）
     *
     * @param queryWorkshopAccountVo 查询工段用户关联表vo
     * @return 工段用户关联表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询工段用户关联表列表")
    public RestResult<List<WorkshopAccountGetVo>> queryList(@RequestBody @Valid WorkshopAccountQueryVo queryWorkshopAccountVo) {

        //1、信息转换处理
        WorkshopAccountQueryDto queryWorkshopAccountDto = WorkshopAccountMapper.INSTANCE.queryVo2Dto(queryWorkshopAccountVo);

        //2、查询处理
        List<WorkshopAccount> viewDtoList = biz.queryList(queryWorkshopAccountDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WorkshopAccountGetVo> getVoList = WorkshopAccountMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询工段用户关联表详情
     *
     * @param id 工段用户关联表ID
     * @return 工段用户关联表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据工段用户关联表ID查询工段用户关联表详情")
    public RestResult<WorkshopAccountGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        WorkshopAccount viewWorkshopAccountDto = biz.queryById(id);
        if (viewWorkshopAccountDto == null) {
            return RestResult.success(null);
        }

        WorkshopAccountGetVo getWorkshopAccountVo = WorkshopAccountMapper.INSTANCE.entity2Vo(viewWorkshopAccountDto);
        return RestResult.success(getWorkshopAccountVo);
    }


    @PostMapping("/queryAccountList")
    @Operation(summary = "根据条件查询工段用户关联表列表")
    public RestResult<Object> queryAccountList(@RequestBody @Valid WorkshopAccountQueryVo queryWorkshopAccountVo) {

        //1、信息转换处理
        WorkshopAccountQueryDto queryWorkshopAccountDto = WorkshopAccountMapper.INSTANCE.queryVo2Dto(queryWorkshopAccountVo);

        //2、查询处理
        Object viewDtoListObj = service.queryAccountList(queryWorkshopAccountDto);
        return RestResult.success(viewDtoListObj);
    }

}
