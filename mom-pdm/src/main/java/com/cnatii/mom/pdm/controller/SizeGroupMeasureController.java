package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.SizeGroupMeasureBiz;
import com.cnatii.mom.common.pdm.dto.add.SizeGroupMeasureAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupMeasureModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupMeasureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupMeasureViewDto;
import com.cnatii.mom.pdm.entity.SizeGroupMeasure;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.SizeGroupMeasureMapper;
import com.cnatii.mom.pdm.vo.input.SizeGroupMeasurePostVo;
import com.cnatii.mom.pdm.vo.input.SizeGroupMeasurePutVo;
import com.cnatii.mom.pdm.vo.output.SizeGroupMeasureGetVo;
import com.cnatii.mom.pdm.vo.query.SizeGroupMeasureQueryVo;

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
 * 款式尺寸库-关联尺码 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-07-04
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/size-group-measure")
@Tag(name = "款式尺寸库-关联尺码")
public class SizeGroupMeasureController {

    private final SizeGroupMeasureBiz biz;

    @Autowired(required = false)
    public SizeGroupMeasureController(SizeGroupMeasureBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成款式尺寸库-关联尺码
     *
     * @param postSizeGroupMeasureVo 生成款式尺寸库-关联尺码vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增款式尺寸库-关联尺码")
    public RestResult<String> add(@RequestBody @Valid SizeGroupMeasurePostVo postSizeGroupMeasureVo) {

        // 1、新增处理
        SizeGroupMeasureAddDto addDto = SizeGroupMeasureMapper.INSTANCE.postVo2Dto(postSizeGroupMeasureVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式尺寸库-关联尺码
     *
     * @param putSizeGroupMeasureVo 更新款式尺寸库-关联尺码vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式尺寸库-关联尺码")
    public RestResult<String> update(@RequestBody @Valid SizeGroupMeasurePutVo putSizeGroupMeasureVo) {

        // 1、更新处理
        SizeGroupMeasureModifyDto modifyDto = SizeGroupMeasureMapper.INSTANCE.putVo2Dto(putSizeGroupMeasureVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式尺寸库-关联尺码
     *
     * @param id 款式尺寸库-关联尺码Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式尺寸库-关联尺码")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式尺寸库-关联尺码列表
     *
     * @param querySizeGroupMeasureVo 查询款式尺寸库-关联尺码vo
     * @return 款式尺寸库-关联尺码列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式尺寸库-关联尺码列表")
    public RestResult<List<SizeGroupMeasureGetVo>> queryPage(@RequestBody @Valid SizeGroupMeasureQueryVo querySizeGroupMeasureVo) {

        //1、信息转换处理
        SizeGroupMeasureQueryDto querySizeGroupMeasureDto = SizeGroupMeasureMapper.INSTANCE.queryVo2Dto(querySizeGroupMeasureVo);

        //2、查询处理
        PageInfo<SizeGroupMeasureViewDto> pageInfo = biz.querySizeGroupMeasurePage(querySizeGroupMeasureDto);

        List<SizeGroupMeasureGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SizeGroupMeasureMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询款式尺寸库-关联尺码列表（不分页）
     *
     * @param querySizeGroupMeasureVo 查询款式尺寸库-关联尺码vo
     * @return 款式尺寸库-关联尺码列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式尺寸库-关联尺码列表")
    public RestResult<List<SizeGroupMeasureGetVo>> queryList(@RequestBody @Valid SizeGroupMeasureQueryVo querySizeGroupMeasureVo) {

        //1、信息转换处理
        SizeGroupMeasureQueryDto querySizeGroupMeasureDto = SizeGroupMeasureMapper.INSTANCE.queryVo2Dto(querySizeGroupMeasureVo);

        //2、查询处理
        List<SizeGroupMeasure> viewDtoList = biz.queryList(querySizeGroupMeasureDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SizeGroupMeasureGetVo> getVoList = SizeGroupMeasureMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询款式尺寸库-关联尺码详情
     *
     * @param id 款式尺寸库-关联尺码ID
     * @return 款式尺寸库-关联尺码信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式尺寸库-关联尺码ID查询款式尺寸库-关联尺码详情")
    public RestResult<SizeGroupMeasureGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        SizeGroupMeasure viewSizeGroupMeasureDto = biz.queryById(id);
        if (viewSizeGroupMeasureDto == null) {
            return RestResult.success(null);
        }

        SizeGroupMeasureGetVo getSizeGroupMeasureVo = SizeGroupMeasureMapper.INSTANCE.entity2Vo(viewSizeGroupMeasureDto);
        return RestResult.success(getSizeGroupMeasureVo);
    }

}
