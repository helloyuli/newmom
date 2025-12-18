package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.PreMeetingParticipantsBiz;
import com.cnatii.mom.common.product.dto.add.PreMeetingParticipantsAddDto;
import com.cnatii.mom.common.product.dto.modify.PreMeetingParticipantsModifyDto;
import com.cnatii.mom.common.product.dto.query.PreMeetingParticipantsQueryDto;
import com.cnatii.mom.common.product.dto.view.PreMeetingParticipantsViewDto;
import com.cnatii.mom.product.entity.PreMeetingParticipants;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PreMeetingParticipantsMapper;
import com.cnatii.mom.product.service.PreMeetingParticipantsService;
import com.cnatii.mom.product.vo.input.PreMeetingParticipantsPostVo;
import com.cnatii.mom.product.vo.input.PreMeetingParticipantsPutVo;
import com.cnatii.mom.product.vo.output.PreMeetingParticipantsGetVo;
import com.cnatii.mom.product.vo.query.PreMeetingParticipantsQueryVo;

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
 * 产前会议-参会人员 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2025-10-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-meeting-participants")
@Tag(name = "产前会议-参会人员")
public class PreMeetingParticipantsController {

    private final PreMeetingParticipantsBiz biz;

    private final PreMeetingParticipantsService service;

    @Autowired(required = false)
    public PreMeetingParticipantsController(PreMeetingParticipantsBiz biz, PreMeetingParticipantsService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成产前会议-参会人员
     *
     * @param postPreMeetingParticipantsVo 生成产前会议-参会人员vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增产前会议-参会人员")
    public RestResult<String> add(@RequestBody @Valid PreMeetingParticipantsPostVo postPreMeetingParticipantsVo) {

        // 1、新增处理
        PreMeetingParticipantsAddDto addDto = PreMeetingParticipantsMapper.INSTANCE.postVo2Dto(postPreMeetingParticipantsVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新产前会议-参会人员
     *
     * @param putPreMeetingParticipantsVo 更新产前会议-参会人员vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新产前会议-参会人员")
    public RestResult<String> update(@RequestBody @Valid PreMeetingParticipantsPutVo putPreMeetingParticipantsVo) {

        // 1、更新处理
        PreMeetingParticipantsModifyDto modifyDto = PreMeetingParticipantsMapper.INSTANCE.putVo2Dto(putPreMeetingParticipantsVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除产前会议-参会人员
     *
     * @param id 产前会议-参会人员Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除产前会议-参会人员")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询产前会议-参会人员列表
     *
     * @param queryPreMeetingParticipantsVo 查询产前会议-参会人员vo
     * @return 产前会议-参会人员列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询产前会议-参会人员列表")
    public RestResult<List<PreMeetingParticipantsGetVo>> queryPage(@RequestBody @Valid PreMeetingParticipantsQueryVo queryPreMeetingParticipantsVo) {

        //1、信息转换处理
        PreMeetingParticipantsQueryDto queryPreMeetingParticipantsDto = PreMeetingParticipantsMapper.INSTANCE.queryVo2Dto(queryPreMeetingParticipantsVo);

        //2、查询处理
        PageInfo<PreMeetingParticipantsViewDto> pageInfo = biz.queryPreMeetingParticipantsPage(queryPreMeetingParticipantsDto);

        List<PreMeetingParticipantsGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PreMeetingParticipantsMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询产前会议-参会人员列表（不分页）
     *
     * @param queryPreMeetingParticipantsVo 查询产前会议-参会人员vo
     * @return 产前会议-参会人员列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询产前会议-参会人员列表")
    public RestResult<List<PreMeetingParticipantsGetVo>> queryList(@RequestBody @Valid PreMeetingParticipantsQueryVo queryPreMeetingParticipantsVo) {

        //1、信息转换处理
        PreMeetingParticipantsQueryDto queryPreMeetingParticipantsDto = PreMeetingParticipantsMapper.INSTANCE.queryVo2Dto(queryPreMeetingParticipantsVo);

        //2、查询处理
        List<PreMeetingParticipants> viewDtoList = biz.queryList(queryPreMeetingParticipantsDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PreMeetingParticipantsGetVo> getVoList = PreMeetingParticipantsMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询产前会议-参会人员详情
     *
     * @param id 产前会议-参会人员ID
     * @return 产前会议-参会人员信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据产前会议-参会人员ID查询产前会议-参会人员详情")
    public RestResult<PreMeetingParticipantsGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PreMeetingParticipants viewPreMeetingParticipantsDto = biz.queryById(id);
        if (viewPreMeetingParticipantsDto == null) {
            return RestResult.success(null);
        }

        PreMeetingParticipantsGetVo getPreMeetingParticipantsVo = PreMeetingParticipantsMapper.INSTANCE.entity2Vo(viewPreMeetingParticipantsDto);
        return RestResult.success(getPreMeetingParticipantsVo);
    }


    /**
     * 通过产前会议id查询参会人员详情
     *
     * @param id 产前会议-参会人员ID
     * @return 产前会议-参会人员信息
     */
    @GetMapping("/queryByMeetingId/{id}")
    @Operation(summary = "通过产前会议id查询参会人员详情")
    public RestResult<List<PreMeetingParticipantsGetVo>> queryByMeetingId(@PathVariable String id) {

        //1、查询处理
        List<PreMeetingParticipantsViewDto> preMeetingParticipantsViewDtoList = service.queryByMeetingId(id);
        if (CollUtil.isEmpty(preMeetingParticipantsViewDtoList)) {
            return RestResult.success(null);
        }
        return RestResult.success(PreMeetingParticipantsMapper.INSTANCE.viewDtoList2Vo(preMeetingParticipantsViewDtoList));
    }

}
