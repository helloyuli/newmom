package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.PrePlanMeetingNotesBiz;
import com.cnatii.mom.common.product.dto.add.PrePlanMeetingNotesAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingNotesModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingNotesQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingNotesViewDto;
import com.cnatii.mom.product.entity.PrePlanMeetingNotes;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PrePlanMeetingNotesMapper;
import com.cnatii.mom.product.vo.input.PrePlanMeetingNotesPostVo;
import com.cnatii.mom.product.vo.input.PrePlanMeetingNotesPutVo;
import com.cnatii.mom.product.vo.output.PrePlanMeetingNotesGetVo;
import com.cnatii.mom.product.vo.query.PrePlanMeetingNotesQueryVo;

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
 * 会议注意事项表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-plan-meeting-notes")
@Tag(name = "会议注意事项表")
public class PrePlanMeetingNotesController {

    private final PrePlanMeetingNotesBiz biz;

    @Autowired(required = false)
    public PrePlanMeetingNotesController(PrePlanMeetingNotesBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成会议注意事项表
     *
     * @param postPrePlanMeetingNotesVo 生成会议注意事项表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增会议注意事项表")
    public RestResult<String> add(@RequestBody @Valid PrePlanMeetingNotesPostVo postPrePlanMeetingNotesVo) {

        // 1、新增处理
        PrePlanMeetingNotesAddDto addDto = PrePlanMeetingNotesMapper.INSTANCE.postVo2Dto(postPrePlanMeetingNotesVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新会议注意事项表
     *
     * @param putPrePlanMeetingNotesVo 更新会议注意事项表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新会议注意事项表")
    public RestResult<String> update(@RequestBody @Valid PrePlanMeetingNotesPutVo putPrePlanMeetingNotesVo) {

        // 1、更新处理
        PrePlanMeetingNotesModifyDto modifyDto = PrePlanMeetingNotesMapper.INSTANCE.putVo2Dto(putPrePlanMeetingNotesVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除会议注意事项表
     *
     * @param id 会议注意事项表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除会议注意事项表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询会议注意事项表列表
     *
     * @param queryPrePlanMeetingNotesVo 查询会议注意事项表vo
     * @return 会议注意事项表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询会议注意事项表列表")
    public RestResult<List<PrePlanMeetingNotesGetVo>> queryPage(@RequestBody @Valid PrePlanMeetingNotesQueryVo queryPrePlanMeetingNotesVo) {

        //1、信息转换处理
        PrePlanMeetingNotesQueryDto queryPrePlanMeetingNotesDto = PrePlanMeetingNotesMapper.INSTANCE.queryVo2Dto(queryPrePlanMeetingNotesVo);

        //2、查询处理
        PageInfo<PrePlanMeetingNotesViewDto> pageInfo = biz.queryPrePlanMeetingNotesPage(queryPrePlanMeetingNotesDto);

        List<PrePlanMeetingNotesGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanMeetingNotesMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询会议注意事项表列表（不分页）
     *
     * @param queryPrePlanMeetingNotesVo 查询会议注意事项表vo
     * @return 会议注意事项表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询会议注意事项表列表")
    public RestResult<List<PrePlanMeetingNotesGetVo>> queryList(@RequestBody @Valid PrePlanMeetingNotesQueryVo queryPrePlanMeetingNotesVo) {

        //1、信息转换处理
        PrePlanMeetingNotesQueryDto queryPrePlanMeetingNotesDto = PrePlanMeetingNotesMapper.INSTANCE.queryVo2Dto(queryPrePlanMeetingNotesVo);

        //2、查询处理
        List<PrePlanMeetingNotes> viewDtoList = biz.queryList(queryPrePlanMeetingNotesDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PrePlanMeetingNotesGetVo> getVoList = PrePlanMeetingNotesMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询会议注意事项表详情
     *
     * @param id 会议注意事项表ID
     * @return 会议注意事项表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据会议注意事项表ID查询会议注意事项表详情")
    public RestResult<PrePlanMeetingNotesGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PrePlanMeetingNotes viewPrePlanMeetingNotesDto = biz.queryById(id);
        if (viewPrePlanMeetingNotesDto == null) {
            return RestResult.success(null);
        }

        PrePlanMeetingNotesGetVo getPrePlanMeetingNotesVo = PrePlanMeetingNotesMapper.INSTANCE.entity2Vo(viewPrePlanMeetingNotesDto);
        return RestResult.success(getPrePlanMeetingNotesVo);
    }

}
