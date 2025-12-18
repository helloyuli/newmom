package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.pdm.biz.SizeGroupBiz;
import com.cnatii.mom.common.pdm.dto.add.SizeGroupAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupQueryDto;
import com.cnatii.mom.pdm.mapper.SizeGroupMapper;
import com.cnatii.mom.pdm.service.SizeGroupService;
import com.cnatii.mom.pdm.vo.input.SizeGroupPostVo;
import com.cnatii.mom.pdm.vo.input.SizeGroupPutVo;
import com.cnatii.mom.pdm.vo.output.SizeGroupGetVo;
import com.cnatii.mom.pdm.vo.query.SizeGroupQueryVo;

import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.List;

/**
 * <p>
 * 款式尺寸库 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/size-group")
@Tag(name = "款式尺寸库")
public class SizeGroupController {

    private final SizeGroupBiz biz;
    private final SizeGroupService service;

    @Autowired(required = false)
    public SizeGroupController(SizeGroupBiz biz, SizeGroupService service) {
        this.biz = biz;
        this.service = service;
    }



    /**
     * 分页查询款式尺寸库列表
     *
     * @param querySizeGroupVo 查询款式尺寸库vo
     * @return 款式尺寸库列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式尺寸库列表")
    public RestResult<List<SizeGroupGetVo>> queryPage(@RequestBody @Valid SizeGroupQueryVo querySizeGroupVo) {

        //1、信息转换处理
        SizeGroupQueryDto querySizeGroupDto = SizeGroupMapper.INSTANCE.queryVo2Dto(querySizeGroupVo);

        return service.querySizeGroupPage(querySizeGroupDto);
    }

    @PostMapping("/queryList")
    @Operation(summary = "不分页查询列表")
    public RestResult<List<SizeGroupGetVo>> queryList(@RequestBody @Valid SizeGroupQueryVo querySizeGroupVo) {

        //1、信息转换处理
        SizeGroupQueryDto querySizeGroupDto = SizeGroupMapper.INSTANCE.queryVo2Dto(querySizeGroupVo);

        return service.queryList(querySizeGroupDto);
    }


    /**
     * 删除款式尺寸库
     *
     * @param id 款式尺寸库Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式尺寸库")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 生成款式尺寸库
     *
     * @param postSizeGroupVo 生成款式尺寸库vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @RepeatSubmit
    @Operation(summary = "新增款式尺寸库")
    public RestResult<String> add(@RequestBody @Valid SizeGroupPostVo postSizeGroupVo) {

        // 1、新增处理
        SizeGroupAddDto addDto = SizeGroupMapper.INSTANCE.postVo2Dto(postSizeGroupVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式尺寸库
     *
     * @param putSizeGroupVo 更新款式尺寸库vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式尺寸库")
    public RestResult<String> update(@RequestBody @Valid SizeGroupPutVo putSizeGroupVo) {

        // 1、更新处理
        SizeGroupModifyDto modifyDto = SizeGroupMapper.INSTANCE.putVo2Dto(putSizeGroupVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 查询款式尺寸库详情
     *
     * @param id 款式尺寸库ID
     * @return 款式尺寸库信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式尺寸库ID查询款式尺寸库详情")
    public RestResult<SizeGroupGetVo> queryById(@PathVariable String id) {


        return RestResult.success(service.queryById(id));
    }

}
