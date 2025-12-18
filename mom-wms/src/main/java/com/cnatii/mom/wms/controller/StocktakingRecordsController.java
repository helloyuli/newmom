package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.wms.biz.StocktakingRecordsBiz;
import com.cnatii.mom.common.wms.dto.add.StocktakingRecordsAddDto;
import com.cnatii.mom.common.wms.dto.modify.StocktakingRecordsModifyDto;
import com.cnatii.mom.common.wms.dto.query.StocktakingRecordsQueryDto;
import com.cnatii.mom.common.wms.dto.view.StocktakingRecordsViewDto;
import com.cnatii.mom.wms.entity.StocktakingRecords;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.StocktakingRecordsMapper;
import com.cnatii.mom.wms.service.StocktakingRecordsService;
import com.cnatii.mom.wms.vo.input.StocktakingRecordsPostVo;
import com.cnatii.mom.wms.vo.input.StocktakingRecordsPutVo;
import com.cnatii.mom.wms.vo.output.StocktakingRecordsGetVo;
import com.cnatii.mom.wms.vo.query.StocktakingRecordsQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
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
 * 盘点记录 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/stocktaking-records")
@RequiredArgsConstructor
@Tag(name = "盘点记录")
public class StocktakingRecordsController {

    private final StocktakingRecordsBiz biz;
    private final StocktakingRecordsService service;



    /**
     * 生成盘点记录
     *
     * @param postStocktakingRecordsVo 生成盘点记录vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增盘点记录")
    public RestResult<String> add(@RequestBody @Valid StocktakingRecordsPostVo postStocktakingRecordsVo) {

        // 1、新增处理
        StocktakingRecordsAddDto addDto = StocktakingRecordsMapper.INSTANCE.postVo2Dto(postStocktakingRecordsVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新盘点记录
     *
     * @param putStocktakingRecordsVo 更新盘点记录vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新盘点记录")
    public RestResult<String> update(@RequestBody @Valid StocktakingRecordsPutVo putStocktakingRecordsVo) {

        // 1、更新处理
        StocktakingRecordsModifyDto modifyDto = StocktakingRecordsMapper.INSTANCE.putVo2Dto(putStocktakingRecordsVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除盘点记录
     *
     * @param id 盘点记录Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除盘点记录")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询盘点记录列表
     *
     * @param queryStocktakingRecordsVo 查询盘点记录vo
     * @return 盘点记录列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询盘点记录列表")
    public RestResult<List<StocktakingRecordsGetVo>> queryPage(@RequestBody @Valid StocktakingRecordsQueryVo queryStocktakingRecordsVo) {

        //1、信息转换处理
        StocktakingRecordsQueryDto queryStocktakingRecordsDto = StocktakingRecordsMapper.INSTANCE.queryVo2Dto(queryStocktakingRecordsVo);

        //2、查询处理
        PageInfo<StocktakingRecordsViewDto> pageInfo = service.queryStocktakingRecordsPage(queryStocktakingRecordsDto);

        List<StocktakingRecordsGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = StocktakingRecordsMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询盘点记录列表（不分页）
     *
     * @param queryStocktakingRecordsVo 查询盘点记录vo
     * @return 盘点记录列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询盘点记录列表")
    public RestResult<List<StocktakingRecordsGetVo>> queryList(@RequestBody @Valid StocktakingRecordsQueryVo queryStocktakingRecordsVo) {

        //1、信息转换处理
        StocktakingRecordsQueryDto queryStocktakingRecordsDto = StocktakingRecordsMapper.INSTANCE.queryVo2Dto(queryStocktakingRecordsVo);

        //2、查询处理
        List<StocktakingRecords> viewDtoList = biz.queryList(queryStocktakingRecordsDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<StocktakingRecordsGetVo> getVoList = StocktakingRecordsMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询盘点记录详情
     *
     * @param id 盘点记录ID
     * @return 盘点记录信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据盘点记录ID查询盘点记录详情")
    public RestResult<StocktakingRecordsGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        StocktakingRecords viewStocktakingRecordsDto = biz.queryById(id);
        if (viewStocktakingRecordsDto == null) {
            return RestResult.success(null);
        }

        StocktakingRecordsGetVo getStocktakingRecordsVo = StocktakingRecordsMapper.INSTANCE.entity2Vo(viewStocktakingRecordsDto);
        return RestResult.success(getStocktakingRecordsVo);
    }

}
