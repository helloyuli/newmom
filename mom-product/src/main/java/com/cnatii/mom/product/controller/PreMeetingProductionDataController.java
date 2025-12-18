package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.PreMeetingProductionDataBiz;
import com.cnatii.mom.common.product.dto.add.PreMeetingProductionDataAddDto;
import com.cnatii.mom.common.product.dto.modify.PreMeetingProductionDataModifyDto;
import com.cnatii.mom.common.product.dto.query.PreMeetingProductionDataQueryDto;
import com.cnatii.mom.common.product.dto.view.PreMeetingProductionDataViewDto;
import com.cnatii.mom.product.entity.PreMeetingProductionData;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PreMeetingProductionDataMapper;
import com.cnatii.mom.product.vo.input.PreMeetingProductionDataPostVo;
import com.cnatii.mom.product.vo.input.PreMeetingProductionDataPutVo;
import com.cnatii.mom.product.vo.output.PreMeetingProductionDataGetVo;
import com.cnatii.mom.product.vo.query.PreMeetingProductionDataQueryVo;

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
 * 产前会议记录-生产信息 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2025-10-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-meeting-production-data")
@Tag(name = "产前会议记录-生产信息")
public class PreMeetingProductionDataController {

    private final PreMeetingProductionDataBiz biz;

    @Autowired(required = false)
    public PreMeetingProductionDataController(PreMeetingProductionDataBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成产前会议记录-生产信息
     *
     * @param postPreMeetingProductionDataVo 生成产前会议记录-生产信息vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增产前会议记录-生产信息")
    public RestResult<String> add(@RequestBody @Valid PreMeetingProductionDataPostVo postPreMeetingProductionDataVo) {

        // 1、新增处理
        PreMeetingProductionDataAddDto addDto = PreMeetingProductionDataMapper.INSTANCE.postVo2Dto(postPreMeetingProductionDataVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新产前会议记录-生产信息
     *
     * @param putPreMeetingProductionDataVo 更新产前会议记录-生产信息vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新产前会议记录-生产信息")
    public RestResult<String> update(@RequestBody @Valid PreMeetingProductionDataPutVo putPreMeetingProductionDataVo) {

        // 1、更新处理
        PreMeetingProductionDataModifyDto modifyDto = PreMeetingProductionDataMapper.INSTANCE.putVo2Dto(putPreMeetingProductionDataVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除产前会议记录-生产信息
     *
     * @param id 产前会议记录-生产信息Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除产前会议记录-生产信息")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询产前会议记录-生产信息列表
     *
     * @param queryPreMeetingProductionDataVo 查询产前会议记录-生产信息vo
     * @return 产前会议记录-生产信息列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询产前会议记录-生产信息列表")
    public RestResult<List<PreMeetingProductionDataGetVo>> queryPage(@RequestBody @Valid PreMeetingProductionDataQueryVo queryPreMeetingProductionDataVo) {

        //1、信息转换处理
        PreMeetingProductionDataQueryDto queryPreMeetingProductionDataDto = PreMeetingProductionDataMapper.INSTANCE.queryVo2Dto(queryPreMeetingProductionDataVo);

        //2、查询处理
        PageInfo<PreMeetingProductionDataViewDto> pageInfo = biz.queryPreMeetingProductionDataPage(queryPreMeetingProductionDataDto);

        List<PreMeetingProductionDataGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PreMeetingProductionDataMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询产前会议记录-生产信息列表（不分页）
     *
     * @param queryPreMeetingProductionDataVo 查询产前会议记录-生产信息vo
     * @return 产前会议记录-生产信息列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询产前会议记录-生产信息列表")
    public RestResult<List<PreMeetingProductionDataGetVo>> queryList(@RequestBody @Valid PreMeetingProductionDataQueryVo queryPreMeetingProductionDataVo) {

        //1、信息转换处理
        PreMeetingProductionDataQueryDto queryPreMeetingProductionDataDto = PreMeetingProductionDataMapper.INSTANCE.queryVo2Dto(queryPreMeetingProductionDataVo);

        //2、查询处理
        List<PreMeetingProductionData> viewDtoList = biz.queryList(queryPreMeetingProductionDataDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PreMeetingProductionDataGetVo> getVoList = PreMeetingProductionDataMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询产前会议记录-生产信息详情
     *
     * @param id 产前会议记录-生产信息ID
     * @return 产前会议记录-生产信息信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据产前会议记录-生产信息ID查询产前会议记录-生产信息详情")
    public RestResult<PreMeetingProductionDataGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PreMeetingProductionData viewPreMeetingProductionDataDto = biz.queryById(id);
        if (viewPreMeetingProductionDataDto == null) {
            return RestResult.success(null);
        }

        PreMeetingProductionDataGetVo getPreMeetingProductionDataVo = PreMeetingProductionDataMapper.INSTANCE.entity2Vo(viewPreMeetingProductionDataDto);
        return RestResult.success(getPreMeetingProductionDataVo);
    }

}
