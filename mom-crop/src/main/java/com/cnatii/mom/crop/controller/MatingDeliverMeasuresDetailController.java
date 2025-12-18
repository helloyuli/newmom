package com.cnatii.mom.crop.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.crop.biz.MatingDeliverMeasuresDetailBiz;
import com.cnatii.mom.common.crop.dto.add.MatingDeliverMeasuresDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingDeliverMeasuresDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingDeliverMeasuresDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingDeliverMeasuresDetailViewDto;
import com.cnatii.mom.crop.entity.MatingDeliverMeasuresDetail;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.MatingDeliverMeasuresDetailMapper;
import com.cnatii.mom.crop.vo.input.MatingDeliverMeasuresDetailPostVo;
import com.cnatii.mom.crop.vo.input.MatingDeliverMeasuresDetailPutVo;
import com.cnatii.mom.crop.vo.output.MatingDeliverMeasuresDetailGetVo;
import com.cnatii.mom.crop.vo.query.MatingDeliverMeasuresDetailQueryVo;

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
 * 配套交接尺码配套明细 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-08-20
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/mating-deliver-measures-detail")
@Tag(name = "配套交接尺码配套明细")
public class MatingDeliverMeasuresDetailController {

    private final MatingDeliverMeasuresDetailBiz biz;

    @Autowired(required = false)
    public MatingDeliverMeasuresDetailController(MatingDeliverMeasuresDetailBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成配套交接尺码配套明细
     *
     * @param postMatingDeliverMeasuresDetailVo 生成配套交接尺码配套明细vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增配套交接尺码配套明细")
    public RestResult<String> add(@RequestBody @Valid MatingDeliverMeasuresDetailPostVo postMatingDeliverMeasuresDetailVo) {

        // 1、新增处理
        MatingDeliverMeasuresDetailAddDto addDto = MatingDeliverMeasuresDetailMapper.INSTANCE.postVo2Dto(postMatingDeliverMeasuresDetailVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新配套交接尺码配套明细
     *
     * @param putMatingDeliverMeasuresDetailVo 更新配套交接尺码配套明细vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新配套交接尺码配套明细")
    public RestResult<String> update(@RequestBody @Valid MatingDeliverMeasuresDetailPutVo putMatingDeliverMeasuresDetailVo) {

        // 1、更新处理
        MatingDeliverMeasuresDetailModifyDto modifyDto = MatingDeliverMeasuresDetailMapper.INSTANCE.putVo2Dto(putMatingDeliverMeasuresDetailVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除配套交接尺码配套明细
     *
     * @param id 配套交接尺码配套明细Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除配套交接尺码配套明细")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询配套交接尺码配套明细列表
     *
     * @param queryMatingDeliverMeasuresDetailVo 查询配套交接尺码配套明细vo
     * @return 配套交接尺码配套明细列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询配套交接尺码配套明细列表")
    public RestResult<List<MatingDeliverMeasuresDetailGetVo>> queryPage(@RequestBody @Valid MatingDeliverMeasuresDetailQueryVo queryMatingDeliverMeasuresDetailVo) {

        //1、信息转换处理
        MatingDeliverMeasuresDetailQueryDto queryMatingDeliverMeasuresDetailDto = MatingDeliverMeasuresDetailMapper.INSTANCE.queryVo2Dto(queryMatingDeliverMeasuresDetailVo);

        //2、查询处理
        PageInfo<MatingDeliverMeasuresDetailViewDto> pageInfo = biz.queryMatingDeliverMeasuresDetailPage(queryMatingDeliverMeasuresDetailDto);

        List<MatingDeliverMeasuresDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MatingDeliverMeasuresDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询配套交接尺码配套明细列表（不分页）
     *
     * @param queryMatingDeliverMeasuresDetailVo 查询配套交接尺码配套明细vo
     * @return 配套交接尺码配套明细列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询配套交接尺码配套明细列表")
    public RestResult<List<MatingDeliverMeasuresDetailGetVo>> queryList(@RequestBody @Valid MatingDeliverMeasuresDetailQueryVo queryMatingDeliverMeasuresDetailVo) {

        //1、信息转换处理
        MatingDeliverMeasuresDetailQueryDto queryMatingDeliverMeasuresDetailDto = MatingDeliverMeasuresDetailMapper.INSTANCE.queryVo2Dto(queryMatingDeliverMeasuresDetailVo);

        //2、查询处理
        List<MatingDeliverMeasuresDetail> viewDtoList = biz.queryList(queryMatingDeliverMeasuresDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<MatingDeliverMeasuresDetailGetVo> getVoList = MatingDeliverMeasuresDetailMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询配套交接尺码配套明细详情
     *
     * @param id 配套交接尺码配套明细ID
     * @return 配套交接尺码配套明细信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据配套交接尺码配套明细ID查询配套交接尺码配套明细详情")
    public RestResult<MatingDeliverMeasuresDetailGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        MatingDeliverMeasuresDetail viewMatingDeliverMeasuresDetailDto = biz.queryById(id);
        if (viewMatingDeliverMeasuresDetailDto == null) {
            return RestResult.success(null);
        }

        MatingDeliverMeasuresDetailGetVo getMatingDeliverMeasuresDetailVo = MatingDeliverMeasuresDetailMapper.INSTANCE.entity2Vo(viewMatingDeliverMeasuresDetailDto);
        return RestResult.success(getMatingDeliverMeasuresDetailVo);
    }

}
