package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.BiweeklyPlanDateSnapshotBiz;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanDateSnapshotAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanDateSnapshotModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanDateSnapshotQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanDateSnapshotViewDto;
import com.cnatii.mom.product.entity.BiweeklyPlanDateSnapshot;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.BiweeklyPlanDateSnapshotMapper;
import com.cnatii.mom.product.vo.input.BiweeklyPlanDateSnapshotPostVo;
import com.cnatii.mom.product.vo.input.BiweeklyPlanDateSnapshotPutVo;
import com.cnatii.mom.product.vo.output.BiweeklyPlanDateSnapshotGetVo;
import com.cnatii.mom.product.vo.query.BiweeklyPlanDateSnapshotQueryVo;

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
 * 双周计划日期关联表推送副本 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/biweekly-plan-date-snapshot")
@Tag(name = "双周计划日期关联表推送副本")
public class BiweeklyPlanDateSnapshotController {

    private final BiweeklyPlanDateSnapshotBiz biz;

    @Autowired(required = false)
    public BiweeklyPlanDateSnapshotController(BiweeklyPlanDateSnapshotBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成双周计划日期关联表推送副本
     *
     * @param postBiweeklyPlanDateSnapshotVo 生成双周计划日期关联表推送副本vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增双周计划日期关联表推送副本")
    public RestResult<String> add(@RequestBody @Valid BiweeklyPlanDateSnapshotPostVo postBiweeklyPlanDateSnapshotVo) {

        // 1、新增处理
        BiweeklyPlanDateSnapshotAddDto addDto = BiweeklyPlanDateSnapshotMapper.INSTANCE.postVo2Dto(postBiweeklyPlanDateSnapshotVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新双周计划日期关联表推送副本
     *
     * @param putBiweeklyPlanDateSnapshotVo 更新双周计划日期关联表推送副本vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新双周计划日期关联表推送副本")
    public RestResult<String> update(@RequestBody @Valid BiweeklyPlanDateSnapshotPutVo putBiweeklyPlanDateSnapshotVo) {

        // 1、更新处理
        BiweeklyPlanDateSnapshotModifyDto modifyDto = BiweeklyPlanDateSnapshotMapper.INSTANCE.putVo2Dto(putBiweeklyPlanDateSnapshotVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除双周计划日期关联表推送副本
     *
     * @param id 双周计划日期关联表推送副本Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除双周计划日期关联表推送副本")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询双周计划日期关联表推送副本列表
     *
     * @param queryBiweeklyPlanDateSnapshotVo 查询双周计划日期关联表推送副本vo
     * @return 双周计划日期关联表推送副本列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询双周计划日期关联表推送副本列表")
    public RestResult<List<BiweeklyPlanDateSnapshotGetVo>> queryPage(@RequestBody @Valid BiweeklyPlanDateSnapshotQueryVo queryBiweeklyPlanDateSnapshotVo) {

        //1、信息转换处理
        BiweeklyPlanDateSnapshotQueryDto queryBiweeklyPlanDateSnapshotDto = BiweeklyPlanDateSnapshotMapper.INSTANCE.queryVo2Dto(queryBiweeklyPlanDateSnapshotVo);

        //2、查询处理
        PageInfo<BiweeklyPlanDateSnapshotViewDto> pageInfo = biz.queryBiweeklyPlanDateSnapshotPage(queryBiweeklyPlanDateSnapshotDto);

        List<BiweeklyPlanDateSnapshotGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = BiweeklyPlanDateSnapshotMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询双周计划日期关联表推送副本列表（不分页）
     *
     * @param queryBiweeklyPlanDateSnapshotVo 查询双周计划日期关联表推送副本vo
     * @return 双周计划日期关联表推送副本列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询双周计划日期关联表推送副本列表")
    public RestResult<List<BiweeklyPlanDateSnapshotGetVo>> queryList(@RequestBody @Valid BiweeklyPlanDateSnapshotQueryVo queryBiweeklyPlanDateSnapshotVo) {

        //1、信息转换处理
        BiweeklyPlanDateSnapshotQueryDto queryBiweeklyPlanDateSnapshotDto = BiweeklyPlanDateSnapshotMapper.INSTANCE.queryVo2Dto(queryBiweeklyPlanDateSnapshotVo);

        //2、查询处理
        List<BiweeklyPlanDateSnapshot> viewDtoList = biz.queryList(queryBiweeklyPlanDateSnapshotDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<BiweeklyPlanDateSnapshotGetVo> getVoList = BiweeklyPlanDateSnapshotMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询双周计划日期关联表推送副本详情
     *
     * @param id 双周计划日期关联表推送副本ID
     * @return 双周计划日期关联表推送副本信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据双周计划日期关联表推送副本ID查询双周计划日期关联表推送副本详情")
    public RestResult<BiweeklyPlanDateSnapshotGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        BiweeklyPlanDateSnapshot viewBiweeklyPlanDateSnapshotDto = biz.queryById(id);
        if (viewBiweeklyPlanDateSnapshotDto == null) {
            return RestResult.success(null);
        }

        BiweeklyPlanDateSnapshotGetVo getBiweeklyPlanDateSnapshotVo = BiweeklyPlanDateSnapshotMapper.INSTANCE.entity2Vo(viewBiweeklyPlanDateSnapshotDto);
        return RestResult.success(getBiweeklyPlanDateSnapshotVo);
    }

}
