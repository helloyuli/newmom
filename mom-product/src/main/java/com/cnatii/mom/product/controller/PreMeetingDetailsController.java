package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.PreMeetingDetailsBiz;
import com.cnatii.mom.common.product.dto.add.PreMeetingDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.PreMeetingDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.PreMeetingDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.PreMeetingDetailsViewDto;
import com.cnatii.mom.product.entity.PreMeetingDetails;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PreMeetingDetailsMapper;
import com.cnatii.mom.product.vo.input.PreMeetingDetailsPostVo;
import com.cnatii.mom.product.vo.input.PreMeetingDetailsPutVo;
import com.cnatii.mom.product.vo.output.PreMeetingDetailsGetVo;
import com.cnatii.mom.product.vo.query.PreMeetingDetailsQueryVo;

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
 * 产前会议记录-会议记录明细 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-meeting-details")
@Tag(name = "产前会议记录-会议记录明细")
public class PreMeetingDetailsController {

    private final PreMeetingDetailsBiz biz;

    @Autowired(required = false)
    public PreMeetingDetailsController(PreMeetingDetailsBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成产前会议记录-会议记录明细
     *
     * @param postPreMeetingDetailsVo 生成产前会议记录-会议记录明细vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增产前会议记录-会议记录明细")
    public RestResult<String> add(@RequestBody @Valid PreMeetingDetailsPostVo postPreMeetingDetailsVo) {

        // 1、新增处理
        PreMeetingDetailsAddDto addDto = PreMeetingDetailsMapper.INSTANCE.postVo2Dto(postPreMeetingDetailsVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新产前会议记录-会议记录明细
     *
     * @param putPreMeetingDetailsVo 更新产前会议记录-会议记录明细vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新产前会议记录-会议记录明细")
    public RestResult<String> update(@RequestBody @Valid PreMeetingDetailsPutVo putPreMeetingDetailsVo) {

        // 1、更新处理
        PreMeetingDetailsModifyDto modifyDto = PreMeetingDetailsMapper.INSTANCE.putVo2Dto(putPreMeetingDetailsVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除产前会议记录-会议记录明细
     *
     * @param id 产前会议记录-会议记录明细Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除产前会议记录-会议记录明细")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询产前会议记录-会议记录明细列表
     *
     * @param queryPreMeetingDetailsVo 查询产前会议记录-会议记录明细vo
     * @return 产前会议记录-会议记录明细列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询产前会议记录-会议记录明细列表")
    public RestResult<List<PreMeetingDetailsGetVo>> queryPage(@RequestBody @Valid PreMeetingDetailsQueryVo queryPreMeetingDetailsVo) {

        //1、信息转换处理
        PreMeetingDetailsQueryDto queryPreMeetingDetailsDto = PreMeetingDetailsMapper.INSTANCE.queryVo2Dto(queryPreMeetingDetailsVo);

        //2、查询处理
        PageInfo<PreMeetingDetailsViewDto> pageInfo = biz.queryPreMeetingDetailsPage(queryPreMeetingDetailsDto);

        List<PreMeetingDetailsGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PreMeetingDetailsMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询产前会议记录-会议记录明细列表（不分页）
     *
     * @param queryPreMeetingDetailsVo 查询产前会议记录-会议记录明细vo
     * @return 产前会议记录-会议记录明细列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询产前会议记录-会议记录明细列表")
    public RestResult<List<PreMeetingDetailsGetVo>> queryList(@RequestBody @Valid PreMeetingDetailsQueryVo queryPreMeetingDetailsVo) {

        //1、信息转换处理
        PreMeetingDetailsQueryDto queryPreMeetingDetailsDto = PreMeetingDetailsMapper.INSTANCE.queryVo2Dto(queryPreMeetingDetailsVo);

        //2、查询处理
        List<PreMeetingDetails> viewDtoList = biz.queryList(queryPreMeetingDetailsDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PreMeetingDetailsGetVo> getVoList = PreMeetingDetailsMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询产前会议记录-会议记录明细详情
     *
     * @param id 产前会议记录-会议记录明细ID
     * @return 产前会议记录-会议记录明细信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据产前会议记录-会议记录明细ID查询产前会议记录-会议记录明细详情")
    public RestResult<PreMeetingDetailsGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PreMeetingDetails viewPreMeetingDetailsDto = biz.queryById(id);
        if (viewPreMeetingDetailsDto == null) {
            return RestResult.success(null);
        }

        PreMeetingDetailsGetVo getPreMeetingDetailsVo = PreMeetingDetailsMapper.INSTANCE.entity2Vo(viewPreMeetingDetailsDto);
        return RestResult.success(getPreMeetingDetailsVo);
    }

}
