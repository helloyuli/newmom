package com.cnatii.mom.report.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.report.biz.DailyAssetVolumeBiz;
import com.cnatii.mom.common.report.dto.add.DailyAssetVolumeAddDto;
import com.cnatii.mom.common.report.dto.modify.DailyAssetVolumeModifyDto;
import com.cnatii.mom.common.report.dto.query.DailyAssetVolumeQueryDto;
import com.cnatii.mom.common.report.dto.view.DailyAssetVolumeViewDto;
import com.cnatii.mom.report.entity.DailyAssetVolume;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.mapper.DailyAssetVolumeMapper;
import com.cnatii.mom.report.vo.input.DailyAssetVolumePostVo;
import com.cnatii.mom.report.vo.input.DailyAssetVolumePutVo;
import com.cnatii.mom.report.vo.output.DailyAssetVolumeGetVo;
import com.cnatii.mom.report.vo.query.DailyAssetVolumeQueryVo;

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
 * 日件资产量报表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-09-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/daily-asset-volume")
@Tag(name = "日件资产量报表")
public class DailyAssetVolumeController {

    private final DailyAssetVolumeBiz biz;

    @Autowired(required = false)
    public DailyAssetVolumeController(DailyAssetVolumeBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成日件资产量报表
     *
     * @param postDailyAssetVolumeVo 生成日件资产量报表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增日件资产量报表")
    public RestResult<String> add(@RequestBody @Valid DailyAssetVolumePostVo postDailyAssetVolumeVo) {

        // 1、新增处理
        DailyAssetVolumeAddDto addDto = DailyAssetVolumeMapper.INSTANCE.postVo2Dto(postDailyAssetVolumeVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新日件资产量报表
     *
     * @param putDailyAssetVolumeVo 更新日件资产量报表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新日件资产量报表")
    public RestResult<String> update(@RequestBody @Valid DailyAssetVolumePutVo putDailyAssetVolumeVo) {

        // 1、更新处理
        DailyAssetVolumeModifyDto modifyDto = DailyAssetVolumeMapper.INSTANCE.putVo2Dto(putDailyAssetVolumeVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除日件资产量报表
     *
     * @param id 日件资产量报表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除日件资产量报表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询日件资产量报表列表
     *
     * @param queryDailyAssetVolumeVo 查询日件资产量报表vo
     * @return 日件资产量报表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询日件资产量报表列表")
    public RestResult<List<DailyAssetVolumeGetVo>> queryPage(@RequestBody @Valid DailyAssetVolumeQueryVo queryDailyAssetVolumeVo) {

        //1、信息转换处理
        DailyAssetVolumeQueryDto queryDailyAssetVolumeDto = DailyAssetVolumeMapper.INSTANCE.queryVo2Dto(queryDailyAssetVolumeVo);

        //2、查询处理
        PageInfo<DailyAssetVolumeViewDto> pageInfo = biz.queryDailyAssetVolumePage(queryDailyAssetVolumeDto);

        List<DailyAssetVolumeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DailyAssetVolumeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询日件资产量报表列表（不分页）
     *
     * @param queryDailyAssetVolumeVo 查询日件资产量报表vo
     * @return 日件资产量报表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询日件资产量报表列表")
    public RestResult<List<DailyAssetVolumeGetVo>> queryList(@RequestBody @Valid DailyAssetVolumeQueryVo queryDailyAssetVolumeVo) {

        //1、信息转换处理
        DailyAssetVolumeQueryDto queryDailyAssetVolumeDto = DailyAssetVolumeMapper.INSTANCE.queryVo2Dto(queryDailyAssetVolumeVo);

        //2、查询处理
        List<DailyAssetVolume> viewDtoList = biz.queryList(queryDailyAssetVolumeDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<DailyAssetVolumeGetVo> getVoList = DailyAssetVolumeMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询日件资产量报表详情
     *
     * @param id 日件资产量报表ID
     * @return 日件资产量报表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据日件资产量报表ID查询日件资产量报表详情")
    public RestResult<DailyAssetVolumeGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        DailyAssetVolume viewDailyAssetVolumeDto = biz.queryById(id);
        if (viewDailyAssetVolumeDto == null) {
            return RestResult.success(null);
        }

        DailyAssetVolumeGetVo getDailyAssetVolumeVo = DailyAssetVolumeMapper.INSTANCE.entity2Vo(viewDailyAssetVolumeDto);
        return RestResult.success(getDailyAssetVolumeVo);
    }

}
