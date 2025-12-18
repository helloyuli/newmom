package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.PatchManageAddDto;
import com.cnatii.mom.common.product.dto.modify.PatchManageModifyDto;
import com.cnatii.mom.common.product.dto.query.PatchManageQueryDto;
import com.cnatii.mom.product.biz.PatchManageBiz;
import com.cnatii.mom.product.entity.PatchManage;
import com.cnatii.mom.product.mapper.PatchManageMapper;
import com.cnatii.mom.product.service.PatchManageService;
import com.cnatii.mom.product.vo.input.PatchManagePostVo;
import com.cnatii.mom.product.vo.input.PatchManagePutVo;
import com.cnatii.mom.product.vo.output.PatchManageGetVo;
import com.cnatii.mom.product.vo.query.PatchManageQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 补片管理表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-09-13
 */
@Slf4j
@RestController
@Validated
@RequiredArgsConstructor
@RequestMapping("/patch-manage")
@Tag(name = "补片管理表")
public class PatchManageController {

    private final PatchManageBiz biz;
    private final PatchManageService service;


    /**
     * 生成补片管理表
     *
     * @param postPatchManageVo 生成补片管理表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增补片管理表")
    public RestResult<String> add(@RequestBody @Valid PatchManagePostVo postPatchManageVo) {
        // 1、新增处理
        PatchManageAddDto addDto = PatchManageMapper.INSTANCE.postVo2Dto(postPatchManageVo);
        return service.add(addDto) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新补片管理表
     *
     * @param putPatchManageVo 更新补片管理表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新补片管理表")
    public RestResult<String> update(@RequestBody @Valid PatchManagePutVo putPatchManageVo) {

        // 1、更新处理
        PatchManageModifyDto modifyDto = PatchManageMapper.INSTANCE.putVo2Dto(putPatchManageVo);
        return service.update(modifyDto) ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除补片管理表
     *
     * @param id 补片管理表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除补片管理表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 查询补片管理动态表标题
     *
     * @return {@link RestResult }<{@link ? }>
     * @author lifuhao
     * @date 2024/09/13 21:24:02
     */
    @PostMapping("/queryPatchManageTableTitle")
    @Operation(summary = "查询补片管理动态表标题")
    public RestResult<ObjectNode> queryPatchManageTableTitle() {
        return service.queryPatchManageTableTitle();
    }

    /**
     * 分页查询补片管理表列表
     *
     * @param queryPatchManageVo 查询补片管理表vo
     * @return 补片管理表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询补片管理表列表")
    public RestResult<ObjectNode> queryPage(@RequestBody @Valid PatchManageQueryVo queryPatchManageVo) {
        //1、信息转换处理
        PatchManageQueryDto queryPatchManageDto = PatchManageMapper.INSTANCE.queryVo2Dto(queryPatchManageVo);
        return service.queryPatchManagePage(queryPatchManageDto);
    }


    /**
     * 查询补片管理表列表（不分页）
     *
     * @param queryPatchManageVo 查询补片管理表vo
     * @return 补片管理表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询补片管理表列表")
    public RestResult<List<PatchManageGetVo>> queryList(@RequestBody @Valid PatchManageQueryVo queryPatchManageVo) {

        //1、信息转换处理
        PatchManageQueryDto queryPatchManageDto = PatchManageMapper.INSTANCE.queryVo2Dto(queryPatchManageVo);

        //2、查询处理
        List<PatchManage> viewDtoList = biz.queryList(queryPatchManageDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PatchManageGetVo> getVoList = PatchManageMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询补片管理表详情
     *
     * @param id 补片管理表ID
     * @return 补片管理表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据补片管理表ID查询补片管理表详情")
    public RestResult<PatchManageGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PatchManage viewPatchManageDto = biz.queryById(id);
        if (viewPatchManageDto == null) {
            return RestResult.success(null);
        }

        PatchManageGetVo getPatchManageVo = PatchManageMapper.INSTANCE.entity2Vo(viewPatchManageDto);
        return RestResult.success(getPatchManageVo);
    }

}
